package io.github.pranto404.reelity.store

import android.content.Context
import android.util.AtomicFile
import io.github.pranto404.reelity.apps.TargetApp
import java.io.File
import java.io.FileNotFoundException
import java.time.LocalDate
import org.json.JSONObject

/**
 * Daily reel totals per app in `stats.json`: `{ "YYYY-MM-DD": { "youtube": { "r": reels, "s": seconds } } }`.
 * Only counts and times are kept, never which reel. Days older than 400 are dropped.
 */
class ReelStats(context: Context) {
    private val file = AtomicFile(File(context.filesDir, "stats.json"))

    private fun read(): JSONObject = try {
        JSONObject(String(file.readFully(), Charsets.UTF_8))
    } catch (_: FileNotFoundException) {
        JSONObject()
    } catch (_: org.json.JSONException) {
        JSONObject()
    }

    /** Reels and milliseconds for [app] on [day]. */
    fun day(app: TargetApp, day: LocalDate): Pair<Int, Long> = synchronized(LOCK) {
        val o = read().optJSONObject(day.toString())?.optJSONObject(app.key) ?: return Pair(0, 0L)
        Pair(o.optInt("r", 0), o.optLong("s", 0L) * 1000L)
    }

    fun today(app: TargetApp): Pair<Int, Long> = day(app, LocalDate.now())

    /** Total reel time of all apps for each of the last [days] days, oldest first. */
    fun lastDays(days: Int = 7): List<Pair<LocalDate, Long>> = synchronized(LOCK) {
        val json = read()
        (days - 1 downTo 0).map { back ->
            val d = LocalDate.now().minusDays(back.toLong())
            val o = json.optJSONObject(d.toString())
            d to TargetApp.entries.sumOf { (o?.optJSONObject(it.key)?.optLong("s", 0L) ?: 0L) * 1000L }
        }
    }

    /** Adds [reels] and [ms] to today's totals of [app]. */
    fun add(app: TargetApp, reels: Int, ms: Long) {
        if (reels <= 0 && ms < 1000L) return
        synchronized(LOCK) {
            val json = read()
            val key = LocalDate.now().toString()
            val dayObj = json.optJSONObject(key) ?: JSONObject().also { json.put(key, it) }
            val o = dayObj.optJSONObject(app.key) ?: JSONObject().also { dayObj.put(app.key, it) }
            o.put("r", o.optInt("r", 0) + reels)
            o.put("s", o.optLong("s", 0L) + ms / 1000L)
            val oldest = LocalDate.now().minusDays(400).toString()
            json.keys().asSequence().toList().filter { it < oldest }.forEach { json.remove(it) }
            val out = file.startWrite()
            try {
                out.write(json.toString().toByteArray(Charsets.UTF_8))
                file.finishWrite(out)
            } catch (e: java.io.IOException) {
                file.failWrite(out)
            }
        }
    }

    private companion object {
        val LOCK = Any()
    }
}
