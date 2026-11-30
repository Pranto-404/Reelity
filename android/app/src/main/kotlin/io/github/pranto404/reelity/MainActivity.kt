package io.github.pranto404.reelity

import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableIntStateOf
import io.github.pranto404.reelity.ui.HomeScreen
import io.github.pranto404.reelity.ui.theme.ReelityTheme

class MainActivity : ComponentActivity() {
    /** Bumped every time the app comes to the front, so the home screen re-reads usage (e.g. after granting access). */
    private val refresh = mutableIntStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        // Lite on Android 13+: the limit watcher's quiet notification needs this permission to show.
        if (Mode.NEEDS_NOTIFICATIONS && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            checkSelfPermission(NOTIFICATION_PERMISSION) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(NOTIFICATION_PERMISSION), 1)
        }
        setContent {
            ReelityTheme {
                HomeScreen(refresh = refresh.intValue)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        refresh.intValue++
        Mode.start(this)
    }

    private companion object {
        const val NOTIFICATION_PERMISSION = "android.permission.POST_NOTIFICATIONS"
    }
}
