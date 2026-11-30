package io.github.pranto404.reelity

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import io.github.pranto404.reelity.apps.TargetApp
import io.github.pranto404.reelity.usage.UsageReader
import io.github.pranto404.reelity.watch.WatchService
import java.time.LocalDate

/**
 * Lite download: no accessibility service. Time is whole-app time from Usage access, and the WatchService opens the
 * block screen over an app that is over its limit. Same API as the reels twin in src/reels.
 */
object Mode {
    const val REELS = false
    const val NEEDS_USAGE_ACCESS = true
    const val NEEDS_NOTIFICATIONS = true

    fun usedMsToday(context: Context, app: TargetApp, now: Long = System.currentTimeMillis()): Long =
        if (UsageReader.hasAccess(context)) UsageReader.today(context, now)[app] ?: 0L else 0L

    fun reelsToday(context: Context, app: TargetApp): Int = 0

    fun lastDays(context: Context): List<Pair<LocalDate, Long>> =
        if (UsageReader.hasAccess(context)) UsageReader.lastDays(context) else emptyList()

    /** "Display over other apps" lets the watcher open the block screen. */
    fun blockerOn(context: Context): Boolean = Settings.canDrawOverlays(context)

    fun blockerSettings(context: Context): Intent =
        Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + context.packageName))

    fun start(context: Context) = WatchService.startIfReady(context)

    /** Leave: the whole app is limited, so go to the home screen. */
    fun leave(activity: Activity) {
        activity.startActivity(Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        activity.finish()
    }
}
