package io.github.pranto404.reelity.watch

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.Handler
import android.os.HandlerThread
import android.os.IBinder
import android.os.PowerManager
import android.provider.Settings
import io.github.pranto404.reelity.MainActivity
import io.github.pranto404.reelity.R
import io.github.pranto404.reelity.apps.TargetApp
import io.github.pranto404.reelity.block.BlockActivity
import io.github.pranto404.reelity.block.Gate
import io.github.pranto404.reelity.usage.UsageReader

/**
 * Keeps the user's daily limits without an accessibility service (so the app installs from the web on any phone).
 * While the screen is on it looks every 2 seconds at Android's own usage history for the app that came to the front
 * (package names only). When a reel app is over its limit or locked, it opens the block screen; "Display over other
 * apps" is what allows a background service to do that. A quiet notification shows that it is running.
 */
class WatchService : Service() {
    private lateinit var thread: HandlerThread
    private lateinit var handler: Handler
    private var front: String? = null
    private var lastQuery = 0L
    /** When the app in front may next need blocking (limit runs out, break or lockout ends); 0 = check now. */
    private var deadline = 0L

    private val screen = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            handler.removeCallbacks(tick)
            if (intent.action == Intent.ACTION_SCREEN_ON) handler.post(tick)
        }
    }

    private val tick = object : Runnable {
        override fun run() {
            try {
                check()
            } finally {
                handler.removeCallbacks(this)
                handler.postDelayed(this, TICK_MS)
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        startInForeground()
        thread = HandlerThread("reelity-watch").also { it.start() }
        handler = Handler(thread.looper)
        val filter = IntentFilter().apply {
            addAction(Intent.ACTION_SCREEN_ON)
            addAction(Intent.ACTION_SCREEN_OFF)
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) registerReceiver(screen, filter, RECEIVER_NOT_EXPORTED) else registerReceiver(screen, filter)
        if (getSystemService(PowerManager::class.java)?.isInteractive != false) handler.post(tick)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        handler.post { deadline = 0L }
        return START_STICKY
    }

    private fun check() {
        if (!UsageReader.hasAccess(this) || !Settings.canDrawOverlays(this)) return
        val now = System.currentTimeMillis()
        val from = if (lastQuery == 0L) now - FIRST_LOOK_MS else lastQuery - OVERLAP_MS
        UsageReader.lastResumedPackage(this, from, now)?.let { pkg ->
            if (pkg != front) {
                front = pkg
                deadline = 0L
            }
        }
        lastQuery = now
        val app = TargetApp.ofPackage(front) ?: return
        if (BlockActivity.showing || now < deadline) return
        val v = Gate.view(this, app, now)
        if (Gate.shouldBlock(v)) {
            startActivity(
                Intent(this, BlockActivity::class.java)
                    .putExtra(BlockActivity.EXTRA_APP, app.key)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_NO_ANIMATION),
            )
            deadline = now + REBLOCK_MS
        } else {
            deadline = now + (Gate.msUntilChange(v, now) ?: MAX_WAIT_MS).coerceAtMost(MAX_WAIT_MS)
        }
    }

    private fun startInForeground() {
        val nm = getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            nm.createNotificationChannel(
                NotificationChannel(CHANNEL, getString(R.string.watch_channel), NotificationManager.IMPORTANCE_MIN).apply {
                    setShowBadge(false)
                },
            )
        }
        val open = PendingIntent.getActivity(
            this, 0, Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) Notification.Builder(this, CHANNEL) else {
            @Suppress("DEPRECATION")
            Notification.Builder(this)
        }
        val notification = builder
            .setSmallIcon(R.drawable.ic_logo)
            .setContentTitle(getString(R.string.watch_title))
            .setContentText(getString(R.string.watch_text))
            .setContentIntent(open)
            .setOngoing(true)
            .build()
        // Android 12+ refuses a foreground start from the background (e.g. a sticky restart); then stop quietly and
        // let the app or the boot receiver start it again.
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                startForeground(NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
            } else {
                startForeground(NOTIFICATION_ID, notification)
            }
        } catch (e: IllegalStateException) {
            stopSelf()
        }
    }

    override fun onDestroy() {
        unregisterReceiver(screen)
        handler.removeCallbacksAndMessages(null)
        thread.quitSafely()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        private const val CHANNEL = "watch"
        private const val NOTIFICATION_ID = 1
        private const val TICK_MS = 2_000L
        private const val FIRST_LOOK_MS = 30 * 60 * 1000L
        private const val OVERLAP_MS = 5_000L
        private const val REBLOCK_MS = 3_000L
        private const val MAX_WAIT_MS = 60_000L

        /** Starts the watcher when both permissions are granted; safe to call often. */
        fun startIfReady(context: Context) {
            if (!UsageReader.hasAccess(context) || !Settings.canDrawOverlays(context)) return
            val intent = Intent(context, WatchService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) context.startForegroundService(intent) else context.startService(intent)
        }
    }
}
