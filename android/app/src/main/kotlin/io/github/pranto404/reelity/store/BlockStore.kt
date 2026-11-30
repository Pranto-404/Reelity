package io.github.pranto404.reelity.store

import android.content.Context
import android.util.AtomicFile
import io.github.pranto404.reelity.apps.TargetApp
import io.github.pranto404.reelity.core.AppBlockState
import java.io.File
import java.io.FileNotFoundException
import org.json.JSONArray
import org.json.JSONObject

/** The blocker's running state per app in `blockstate.json` (breaks, lockouts, recent unblocks), written atomically. */
class BlockStore(context: Context) {
    private val file = AtomicFile(File(context.filesDir, "blockstate.json"))

    @Synchronized
    fun read(): Map<TargetApp, AppBlockState> {
        val json = try {
            JSONObject(String(file.readFully(), Charsets.UTF_8)).optJSONObject("apps") ?: JSONObject()
        } catch (_: FileNotFoundException) {
            JSONObject()
        } catch (_: org.json.JSONException) {
            JSONObject()
        }
        return TargetApp.entries.associateWith { app ->
            val o = json.optJSONObject(app.key) ?: return@associateWith AppBlockState()
            val arr = o.optJSONArray("unlocks") ?: JSONArray()
            AppBlockState(
                breakUntil = o.optLong("breakUntil", 0L),
                lockUntil = o.optLong("lockUntil", 0L),
                unlocks = (0 until arr.length()).map { arr.optLong(it) }.filter { it > 0 },
            )
        }
    }

    fun get(app: TargetApp): AppBlockState = read()[app] ?: AppBlockState()

    @Synchronized
    fun put(app: TargetApp, state: AppBlockState) {
        val all = read().toMutableMap().apply { this[app] = state }
        val apps = JSONObject()
        all.forEach { (a, s) ->
            apps.put(a.key, JSONObject().put("breakUntil", s.breakUntil).put("lockUntil", s.lockUntil).put("unlocks", JSONArray(s.unlocks)))
        }
        val out = file.startWrite()
        try {
            out.write(JSONObject().put("apps", apps).toString().toByteArray(Charsets.UTF_8))
            file.finishWrite(out)
        } catch (e: java.io.IOException) {
            file.failWrite(out)
            throw e
        }
    }
}
