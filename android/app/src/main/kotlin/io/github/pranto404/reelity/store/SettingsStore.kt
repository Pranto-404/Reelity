package io.github.pranto404.reelity.store

import android.content.Context
import android.util.AtomicFile
import io.github.pranto404.reelity.apps.TargetApp
import io.github.pranto404.reelity.core.BlockLevel
import java.io.File
import java.io.FileNotFoundException
import org.json.JSONObject

/**
 * The user's settings in `settings.json` (ARCHITECTURE section 6), written atomically. For now it holds only the
 * daily time limit per app, in minutes (0 = no limit), under `android.appLimitsMin`.
 */
class SettingsStore(context: Context) {
    private val file = AtomicFile(File(context.filesDir, "settings.json"))

    private fun read(): JSONObject = try {
        JSONObject(String(file.readFully(), Charsets.UTF_8))
    } catch (_: FileNotFoundException) {
        JSONObject()
    } catch (_: org.json.JSONException) {
        JSONObject()
    }

    private fun write(json: JSONObject) {
        val out = file.startWrite()
        try {
            out.write(json.toString().toByteArray(Charsets.UTF_8))
            file.finishWrite(out)
        } catch (e: java.io.IOException) {
            file.failWrite(out)
            throw e
        }
    }

    fun limitsMin(): Map<TargetApp, Int> {
        val limits = read().optJSONObject("android")?.optJSONObject("appLimitsMin") ?: return emptyMap()
        return TargetApp.entries.mapNotNull { app ->
            val min = limits.optInt(app.key, 0)
            if (min > 0) app to min.coerceAtMost(MAX_LIMIT_MIN) else null
        }.toMap()
    }

    @Synchronized
    fun setLimitMin(app: TargetApp, minutes: Int) {
        val json = read()
        val android = json.optJSONObject("android") ?: JSONObject().also { json.put("android", it) }
        val limits = android.optJSONObject("appLimitsMin") ?: JSONObject().also { android.put("appLimitsMin", it) }
        if (minutes > 0) limits.put(app.key, minutes.coerceAtMost(MAX_LIMIT_MIN)) else limits.remove(app.key)
        write(json)
    }

    /** False = "No restriction": count only, never block (the default, as in the extension). */
    fun blockingOn(): Boolean = read().optJSONObject("block")?.optBoolean("on", false) ?: false

    @Synchronized
    fun setBlocking(on: Boolean) {
        val json = read()
        val block = json.optJSONObject("block") ?: JSONObject().also { json.put("block", it) }
        block.put("on", on)
        write(json)
    }

    /** The restriction level key (`gentle`, `balanced`, `strict`), as in the extension; balanced by default. */
    fun level(): BlockLevel = BlockLevel.fromKey(read().optJSONObject("block")?.optString("level"))

    @Synchronized
    fun setLevel(level: BlockLevel) {
        val json = read()
        val block = json.optJSONObject("block") ?: JSONObject().also { json.put("block", it) }
        block.put("level", level.key)
        write(json)
    }

    companion object {
        const val MAX_LIMIT_MIN = 24 * 60

        /** The choices offered in the limit dialog. */
        val LIMIT_CHOICES = listOf(0, 10, 15, 30, 45, 60, 90, 120)
    }
}
