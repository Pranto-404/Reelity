package io.github.pranto404.reelity.watch

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/** Starts the limit watcher again after the phone restarts or Reelity is updated. */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED || intent.action == Intent.ACTION_MY_PACKAGE_REPLACED) {
            WatchService.startIfReady(context)
        }
    }
}
