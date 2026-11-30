package io.github.pranto404.reelity.block

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.pranto404.reelity.Mode
import io.github.pranto404.reelity.R
import io.github.pranto404.reelity.apps.TargetApp
import io.github.pranto404.reelity.core.BlockRules
import io.github.pranto404.reelity.core.BlockStatus
import io.github.pranto404.reelity.ui.theme.ReelityTheme
import java.text.DateFormat
import java.util.Date
import kotlinx.coroutines.delay

/**
 * The calm block screen. "Leave" is the big, first button and goes to the home screen. Unblocking takes a wait and a
 * typed sentence, gives a 5-minute break and counts as a strike (BlockRules). Back also leaves.
 */
class BlockActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val app = TargetApp.ofKey(intent.getStringExtra(EXTRA_APP))
        if (app == null) {
            finish()
            return
        }
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() = leave()
        })
        setContent { ReelityTheme { BlockScreen(app, onLeave = ::leave, onUnlocked = ::finish) } }
    }

    override fun onStart() {
        super.onStart()
        showing = true
    }

    override fun onStop() {
        showing = false
        super.onStop()
        // Leaving the screen any other way than an unblock also leaves the reel app behind.
        if (!isFinishing && !isChangingConfigurations) finish()
    }

    /** A second block request (another app) while this screen is open: show that app instead. */
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        recreate()
    }

    /** Lite: go home. Reels: close and step back out of the reel viewer only. */
    private fun leave() = Mode.leave(this)

    companion object {
        const val EXTRA_APP = "app"

        /** True while the block screen is on screen, so the service does not stack a second one. */
        @Volatile
        var showing = false
    }
}

private enum class Step { MAIN, WAIT, TYPE }

@Composable
private fun BlockScreen(app: TargetApp, onLeave: () -> Unit, onUnlocked: () -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var view by remember { mutableStateOf(Gate.view(context, app)) }
    var step by rememberSaveable { mutableStateOf(Step.MAIN) }
    var left by rememberSaveable { mutableIntStateOf(view.level.rules.waitSec) }
    var typed by rememberSaveable { mutableStateOf("") }
    var refused by remember { mutableStateOf(false) }
    val colors = MaterialTheme.colorScheme
    val locale = androidx.compose.ui.platform.LocalConfiguration.current.locales[0]
    val field = remember { FocusRequester() }
    val time = remember(locale) { DateFormat.getTimeInstance(DateFormat.SHORT, locale) }

    LaunchedEffect(step) {
        if (step == Step.WAIT) {
            while (left > 0) {
                delay(1_000L)
                left--
            }
            step = Step.TYPE
        }
        if (step == Step.TYPE) field.requestFocus()
    }

    Box(Modifier.fillMaxSize().background(colors.surface).safeDrawingPadding(), contentAlignment = Alignment.Center) {
        Column(
            Modifier.widthIn(max = 480.dp).verticalScroll(rememberScrollState()).padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            val s = view.status
            val title = if (s is BlockStatus.Locked) stringResource(R.string.block_locked_title, app.label)
            else stringResource(R.string.block_title, app.label)
            Text(title, Modifier.semantics { heading() }, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            when (s) {
                is BlockStatus.Locked -> Text(stringResource(R.string.block_locked_body, time.format(Date(s.until))), textAlign = TextAlign.Center)
                else -> Text(stringResource(R.string.block_used, (view.usedMs / BlockRules.MINUTE).toInt(), view.limitMin), textAlign = TextAlign.Center)
            }

            Button(onClick = onLeave, modifier = Modifier.fillMaxWidth().height(56.dp)) {
                Text(stringResource(R.string.block_leave, app.label), style = MaterialTheme.typography.titleMedium)
            }

            if (s is BlockStatus.Blocked) {
                val rules = view.level.rules
                if (!s.canUnlock) {
                    Text(stringResource(R.string.block_strict), style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant, textAlign = TextAlign.Center)
                } else when (step) {
                    Step.MAIN -> {
                        Text(
                            stringResource(R.string.block_strikes, s.strikesLeft, rules.strikes, rules.strikeWindowMin / 60, rules.lockHours),
                            style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant, textAlign = TextAlign.Center,
                        )
                        TextButton(onClick = { left = rules.waitSec; step = Step.WAIT }) { Text(stringResource(R.string.block_continue)) }
                    }
                    Step.WAIT -> {
                        CircularProgressIndicator(progress = { 1f - left.toFloat() / rules.waitSec })
                        Text(stringResource(R.string.block_wait, left), textAlign = TextAlign.Center)
                    }
                    Step.TYPE -> {
                        Text(stringResource(R.string.block_type), textAlign = TextAlign.Center)
                        Text("“${rules.sentence}”", fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)
                        val matches = BlockRules.sentenceMatches(typed, rules.sentence)
                        val tryUnlock = {
                            if (Gate.unlock(context, app)) onUnlocked() else {
                                refused = true
                                view = Gate.view(context, app)
                            }
                        }
                        OutlinedTextField(
                            value = typed,
                            onValueChange = { typed = it },
                            modifier = Modifier.fillMaxWidth().focusRequester(field),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.None,
                                autoCorrectEnabled = false,
                                imeAction = ImeAction.Done,
                            ),
                            keyboardActions = KeyboardActions(onDone = { if (matches) tryUnlock() }),
                        )
                        Button(
                            enabled = matches,
                            onClick = tryUnlock,
                        ) { Text(stringResource(R.string.block_unlock, rules.breakMin)) }
                        if (refused) Text(stringResource(R.string.block_refused), color = colors.error, textAlign = TextAlign.Center)
                    }
                }
            }
            Text(stringResource(R.string.block_privacy), style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant, textAlign = TextAlign.Center)
        }
    }
}
