package io.github.pranto404.reelity

import android.app.Activity
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.provider.Settings
import io.github.pranto404.reelity.a11y.ReelService
import io.github.pranto404.reelity.apps.TargetApp
import io.github.pranto404.reelity.store.ReelStats
import java.time.LocalDate

/**
 * Reels download: an accessibility service recognises the Reels/Shorts screens, counts reels and reel time, and blocks
 * only those screens. The rest of each app stays usable. Same API as the lite twin in src/lite.
 */
object Mode {
    const val REELS = true
    const val NEEDS_USAGE_ACCESS = false
    const val NEEDS_NOTIFICATIONS = false

    fun usedMsToday(context: Context, app: TargetApp, now: Long = System.currentTimeMillis()): Long =
        ReelStats(context).today(app).second + ReelService.unsavedMs(app)

    fun reelsToday(context: Context, app: TargetApp): Int = ReelStats(context).today(app).first + ReelService.unsavedReels(app)

    fun lastDays(context: Context): List<Pair<LocalDate, Long>> = ReelStats(context).lastDays()

    fun blockerOn(context: Context): Boolean {
        val enabled = Settings.Secure.getString(context.contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES) ?: return false
        val mine = ComponentName(context, ReelService::class.java)
        return enabled.split(':').any { ComponentName.unflattenFromString(it) == mine }
    }

    fun blockerSettings(context: Context): Intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)

    fun start(context: Context) = Unit

    /** Leave reels: close the block screen and step back out of the reel viewer; the rest of the app stays open. */
    fun leave(activity: Activity) {
        activity.finish()
        ReelService.leaveReels()
    }
}
