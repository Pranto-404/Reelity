package io.github.pranto404.reelity.usage

import android.annotation.SuppressLint
import android.app.AppOpsManager
import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.Context
import android.os.Build
import android.os.Process
import io.github.pranto404.reelity.apps.TargetApp
import java.time.LocalDate
import java.time.ZoneId

/**
 * Time each reel app was on screen, read on demand from Android's own usage history (Usage access).
 * Nothing is stored or sent: the numbers are computed when a screen asks for them. Only the four target apps count.
 */
// Callers check hasAccess() first; the Reels build never calls this (it has no Usage access permission).
@SuppressLint("MissingPermission")
object UsageReader {
    // UsageEvents.Event types as plain numbers, so the code also compiles cleanly for minSdk 26
    // (ACTIVITY_RESUMED/PAUSED are the API 29 names of MOVE_TO_FOREGROUND/BACKGROUND).
    private const val RESUMED = 1
    private const val PAUSED = 2
    private const val SCREEN_OFF = 16
    private const val SHUTDOWN = 26

    /** A session that started before the window can still count; look this far back for its start. */
    private const val LOOK_BACK_MS = 6 * 60 * 60 * 1000L

    fun hasAccess(context: Context): Boolean {
        val ops = context.getSystemService(AppOpsManager::class.java) ?: return false
        val mode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            ops.unsafeCheckOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), context.packageName)
        } else {
            @Suppress("DEPRECATION")
            ops.checkOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), context.packageName)
        }
        return mode == AppOpsManager.MODE_ALLOWED
    }

    /** Milliseconds each target app was in front between [from] and [to] (wall-clock ms). Apps with 0 are left out. */
    fun foregroundMs(context: Context, from: Long, to: Long): Map<TargetApp, Long> {
        val usm = context.getSystemService(UsageStatsManager::class.java) ?: return emptyMap()
        val events = usm.queryEvents(from - LOOK_BACK_MS, to) ?: return emptyMap()
        val sessions = ArrayList<Session>()
        val open = HashMap<String, Long>()
        val e = UsageEvents.Event()
        while (events.hasNextEvent()) {
            events.getNextEvent(e)
            when (e.eventType) {
                RESUMED -> if (e.packageName in TargetApp.allPackages) open.putIfAbsent(e.packageName, e.timeStamp)
                PAUSED -> open.remove(e.packageName)?.let { sessions += Session(e.packageName, it, e.timeStamp) }
                SCREEN_OFF, SHUTDOWN -> {
                    open.forEach { (pkg, start) -> sessions += Session(pkg, start, e.timeStamp) }
                    open.clear()
                }
            }
        }
        open.forEach { (pkg, start) -> sessions += Session(pkg, start, to) }
        return sumByApp(sessions, from, to)
    }

    /** The package that most recently came to the front between [from] and [now] (any app), or null if none did. */
    fun lastResumedPackage(context: Context, from: Long, now: Long = System.currentTimeMillis()): String? {
        val usm = context.getSystemService(UsageStatsManager::class.java) ?: return null
        val events = usm.queryEvents(from, now) ?: return null
        var last: String? = null
        val e = UsageEvents.Event()
        while (events.hasNextEvent()) {
            events.getNextEvent(e)
            if (e.eventType == RESUMED) last = e.packageName
        }
        return last
    }

    /** Today's time per app, from local midnight until now. */
    fun today(context: Context, now: Long = System.currentTimeMillis()): Map<TargetApp, Long> =
        foregroundMs(context, startOfDay(LocalDate.now()), now)

    /** Total time on all four apps for each of the last [days] days, oldest first (the last entry is today). */
    fun lastDays(context: Context, days: Int = 7, now: Long = System.currentTimeMillis()): List<Pair<LocalDate, Long>> {
        val today = LocalDate.now()
        return (days - 1 downTo 0).map { back ->
            val day = today.minusDays(back.toLong())
            val end = if (back == 0) now else startOfDay(day.plusDays(1))
            day to foregroundMs(context, startOfDay(day), end).values.sum()
        }
    }

    private fun startOfDay(day: LocalDate): Long = day.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()

    internal data class Session(val pkg: String, val start: Long, val end: Long)

    /** Adds up the part of each session that lies inside [from, to]. Pure, so it is unit-tested. */
    internal fun sumByApp(sessions: List<Session>, from: Long, to: Long): Map<TargetApp, Long> {
        val total = HashMap<TargetApp, Long>()
        for (s in sessions) {
            val app = TargetApp.ofPackage(s.pkg) ?: continue
            val ms = minOf(s.end, to) - maxOf(s.start, from)
            if (ms > 0) total[app] = (total[app] ?: 0L) + ms
        }
        return total
    }
}
