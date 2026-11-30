package io.github.pranto404.reelity.a11y

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent
import io.github.pranto404.reelity.apps.TargetApp
import io.github.pranto404.reelity.block.BlockActivity
import io.github.pranto404.reelity.block.Gate
import io.github.pranto404.reelity.usage.UsageReader
import java.util.concurrent.Executors

/**
 * Whole-app watcher. Android tells it only when a window of one of the 8 target apps comes to the front
 * (res/xml/app_watch_service.xml); it reads the package name and nothing else: no screen content, no text.
 * When that app is over its limit or locked, it opens the block screen. While a target app stays in front, a timer
 * re-checks at the moment the limit runs out or a break ends.
 */
class AppWatchService : AccessibilityService() {
    private val main = Handler(Looper.getMainLooper())
    private val worker = Executors.newSingleThreadExecutor()
    private var current: TargetApp? = null
    private val recheck = Runnable { worker.execute { checkStillInFront() } }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val app = TargetApp.ofPackage(event?.packageName?.toString()) ?: return
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        current = app
        worker.execute { check(app) }
    }

    private fun check(app: TargetApp) {
        val v = Gate.view(this, app)
        main.removeCallbacks(recheck)
        if (Gate.shouldBlock(v)) {
            if (!BlockActivity.showing) {
                startActivity(
                    Intent(this, BlockActivity::class.java)
                        .putExtra(BlockActivity.EXTRA_APP, app.key)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_NO_ANIMATION),
                )
            }
            return
        }
        Gate.msUntilChange(v)?.takeIf { it < MAX_TIMER_MS }?.let { main.postDelayed(recheck, it + 500L) }
    }

    /** The timer fired: block only if the same app is still the one in front. */
    private fun checkStillInFront() {
        val app = current ?: return
        if (TargetApp.ofPackage(UsageReader.lastResumedPackage(this)) == app) check(app) else current = null
    }

    override fun onInterrupt() = Unit

    override fun onDestroy() {
        main.removeCallbacks(recheck)
        worker.shutdownNow()
        super.onDestroy()
    }

    private companion object {
        const val MAX_TIMER_MS = 6 * 60 * 60 * 1000L
    }
}
