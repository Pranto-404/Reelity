package io.github.pranto404.reelity.a11y

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.graphics.Rect
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import io.github.pranto404.reelity.apps.TargetApp
import io.github.pranto404.reelity.block.BlockActivity
import io.github.pranto404.reelity.block.Gate
import io.github.pranto404.reelity.core.detect.Bounds
import io.github.pranto404.reelity.core.detect.IdCoverageDetector
import io.github.pranto404.reelity.core.detect.Node
import io.github.pranto404.reelity.core.detect.WindowSnapshot
import io.github.pranto404.reelity.store.ReelStats

/**
 * "Reelity reel blocker". Hears only the 8 target apps (res/xml/reel_service.xml). After each change it looks at the
 * ids and sizes of the screen parts (never words) to see whether a Reels/Shorts viewer fills the screen. On a reel it
 * counts time and reels (a reel counts after 2 s; a swipe starts the next one) and, when the user's limit is reached,
 * shows the block screen. "Leave reels" presses Back, so the rest of the app stays usable.
 */
class ReelService : AccessibilityService() {
    private val main = Handler(Looper.getMainLooper())
    private val detector = IdCoverageDetector(minCoverage = 0.5)
    private var app: TargetApp? = null
    private var onReel = false
    private var reelSince = 0L
    private var counted = false
    private var lastScroll = 0L
    private var lastTick = 0L
    private var ticks = 0
    private var suppressUntil = 0L

    private val scan = Runnable { scanNow() }
    private val tick = object : Runnable {
        override fun run() {
            onTick()
            if (onReel) main.postDelayed(this, 1_000L)
        }
    }

    override fun onServiceConnected() {
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        event ?: return
        if (TargetApp.ofPackage(event.packageName?.toString()) == null) return
        if (event.eventType == AccessibilityEvent.TYPE_VIEW_SCROLLED && onReel) {
            val now = SystemClock.elapsedRealtime()
            if (now - lastScroll > SWIPE_GAP_MS) newReel(now)
            lastScroll = now
        }
        main.removeCallbacks(scan)
        main.postDelayed(scan, SCAN_DELAY_MS)
    }

    private fun scanNow() {
        val root = rootInActiveWindow
        val pkg = root?.packageName?.toString()
        val current = TargetApp.ofPackage(pkg)
        val reel = current != null && root != null && isReel(root, pkg!!)
        if (current != app || reel != onReel) {
            save()
            app = current
            onReel = reel
            main.removeCallbacks(tick)
            if (reel) {
                lastTick = SystemClock.elapsedRealtime()
                newReel(lastTick)
                main.postDelayed(tick, 1_000L)
            }
        }
        if (onReel) enforce()
    }

    private fun isReel(root: AccessibilityNodeInfo, pkg: String): Boolean {
        val rect = Rect().also { root.getBoundsInScreen(it) }
        val bounds = Bounds(rect.left, rect.top, rect.right, rect.bottom)
        val window = WindowSnapshot(
            packageName = pkg, windowClass = null, windowType = 1, bounds = bounds, active = true, focused = true,
            pictureInPicture = false, root = Scan().node(root, 0), truncated = false, capturedAtMillis = System.currentTimeMillis(),
        )
        return detector.detect(window).onReel
    }

    private fun newReel(now: Long) {
        reelSince = now
        counted = false
    }

    private fun onTick() {
        val a = app ?: return
        if (!onReel) return
        val now = SystemClock.elapsedRealtime()
        add(a, 0, now - lastTick)
        lastTick = now
        if (!counted && now - reelSince >= COUNT_AFTER_MS) {
            counted = true
            add(a, 1, 0)
        }
        if (++ticks % SAVE_EVERY_TICKS == 0) save()
        enforce()
    }

    private fun enforce() {
        val a = app ?: return
        if (BlockActivity.showing || SystemClock.elapsedRealtime() < suppressUntil) return
        if (Gate.shouldBlock(Gate.view(this, a))) {
            save()
            startActivity(
                Intent(this, BlockActivity::class.java)
                    .putExtra(BlockActivity.EXTRA_APP, a.key)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_NO_ANIMATION),
            )
        }
    }

    /** Writes the unsaved reels and whole seconds; the remainder stays for the next save. */
    private fun save() {
        val stats = ReelStats(this)
        synchronized(PENDING) {
            for ((a, p) in PENDING) {
                val wholeMs = p.ms / 1000L * 1000L
                stats.add(a, p.reels, wholeMs)
                p.reels = 0
                p.ms -= wholeMs
            }
        }
    }

    private fun goBack() {
        suppressUntil = SystemClock.elapsedRealtime() + SUPPRESS_MS
        main.postDelayed({
            performGlobalAction(GLOBAL_ACTION_BACK)
            main.postDelayed({ scanNow(); if (onReel) performGlobalAction(GLOBAL_ACTION_BACK) }, 700L)
        }, 250L)
    }

    override fun onInterrupt() = Unit

    override fun onDestroy() {
        save()
        main.removeCallbacksAndMessages(null)
        if (instance === this) instance = null
        super.onDestroy()
    }

    /** Copies the window into the :core model: ids, classes and geometry only, capped for CPU. */
    private class Scan {
        private var remaining = MAX_NODES
        private val rect = Rect()

        fun node(info: AccessibilityNodeInfo, depth: Int): Node {
            remaining--
            info.getBoundsInScreen(rect)
            val bounds = Bounds(rect.left, rect.top, rect.right, rect.bottom)
            val children = ArrayList<Node>()
            val count = info.childCount
            if (depth < MAX_DEPTH) {
                for (i in 0 until count) {
                    if (remaining <= 0) break
                    val child = info.getChild(i) ?: continue
                    children += node(child, depth + 1)
                }
            }
            return Node(info.viewIdResourceName, info.className?.toString(), bounds, info.isVisibleToUser, info.isScrollable, count, children)
        }
    }

    private class Pending(var reels: Int = 0, var ms: Long = 0L)

    companion object {
        private const val SCAN_DELAY_MS = 250L
        private const val SWIPE_GAP_MS = 700L
        private const val COUNT_AFTER_MS = 2_000L
        private const val SAVE_EVERY_TICKS = 10
        private const val SUPPRESS_MS = 1_500L
        private const val MAX_NODES = 400
        private const val MAX_DEPTH = 30

        private val PENDING = HashMap<TargetApp, Pending>()

        @Volatile
        private var instance: ReelService? = null

        private fun add(a: TargetApp, reels: Int, ms: Long) = synchronized(PENDING) {
            val p = PENDING.getOrPut(a) { Pending() }
            p.reels += reels
            p.ms += ms
        }

        fun unsavedMs(a: TargetApp): Long = synchronized(PENDING) { PENDING[a]?.ms ?: 0L }

        fun unsavedReels(a: TargetApp): Int = synchronized(PENDING) { PENDING[a]?.reels ?: 0 }

        /** Called by the block screen's Leave: step back out of the reel viewer. */
        fun leaveReels() {
            instance?.goBack()
        }
    }
}
