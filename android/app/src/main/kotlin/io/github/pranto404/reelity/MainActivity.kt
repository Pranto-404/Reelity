package io.github.pranto404.reelity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableIntStateOf
import io.github.pranto404.reelity.ui.HomeScreen
import io.github.pranto404.reelity.ui.theme.ReelityTheme
import io.github.pranto404.reelity.watch.WatchService

class MainActivity : ComponentActivity() {
    /** Bumped every time the app comes to the front, so the home screen re-reads usage (e.g. after granting access). */
    private val refresh = mutableIntStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            ReelityTheme {
                HomeScreen(refresh = refresh.intValue)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        refresh.intValue++
        WatchService.startIfReady(this)
    }
}
