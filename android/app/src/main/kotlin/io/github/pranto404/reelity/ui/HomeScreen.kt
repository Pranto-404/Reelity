package io.github.pranto404.reelity.ui

import android.content.Context
import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import io.github.pranto404.reelity.DebugMenu
import io.github.pranto404.reelity.Mode
import io.github.pranto404.reelity.R
import io.github.pranto404.reelity.apps.TargetApp
import io.github.pranto404.reelity.block.Gate
import io.github.pranto404.reelity.core.BlockLevel
import io.github.pranto404.reelity.core.BlockStatus
import io.github.pranto404.reelity.store.SettingsStore
import io.github.pranto404.reelity.usage.UsageReader
import java.text.DateFormat
import java.time.LocalDate
import java.util.Date
import java.time.format.TextStyle

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private data class HomeData(
    val access: Boolean,
    val today: Map<TargetApp, Long> = emptyMap(),
    val week: List<Pair<LocalDate, Long>> = emptyList(),
    val installed: Set<TargetApp> = emptySet(),
    val limits: Map<TargetApp, Int> = emptyMap(),
    val status: Map<TargetApp, BlockStatus> = emptyMap(),
    val level: BlockLevel = BlockLevel.DEFAULT,
    val serviceOn: Boolean = false,
    val blocking: Boolean = false,
    val reels: Map<TargetApp, Int> = emptyMap(),
) {
    /** Something is blocked, locked or on a break: settings may not be loosened now. */
    val active: Boolean get() = status.values.any { it !is BlockStatus.Open }
}

/**
 * The first real screen: today's time on each reel app, the daily limits and the last 7 days.
 * [refresh] changes every time the app comes back to the front (MainActivity), so the numbers stay current.
 */
@Composable
fun HomeScreen(refresh: Int, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val store = remember { SettingsStore(context.applicationContext) }
    var data by remember { mutableStateOf<HomeData?>(null) }
    var reload by remember { mutableStateOf(0) }
    var editing by remember { mutableStateOf<TargetApp?>(null) }
    var notice by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(refresh, reload) {
        data = withContext(Dispatchers.Default) {
            val access = !Mode.NEEDS_USAGE_ACCESS || UsageReader.hasAccess(context)
            HomeData(
                access = access,
                today = TargetApp.entries.associateWith { Mode.usedMsToday(context, it) },
                week = Mode.lastDays(context),
                reels = TargetApp.entries.associateWith { Mode.reelsToday(context, it) },
                blocking = store.blockingOn(),
                installed = TargetApp.entries.filter { it.isInstalled(context) }.toSet(),
                limits = store.limitsMin(),
                status = TargetApp.entries.associateWith { Gate.view(context, it).status },
                level = store.level(),
                serviceOn = Mode.blockerOn(context),
            )
        }
    }

    val colors = MaterialTheme.colorScheme
    Box(modifier.fillMaxSize().background(colors.background).safeDrawingPadding(), contentAlignment = Alignment.TopCenter) {
        Column(
            Modifier.widthIn(max = 560.dp).fillMaxWidth().verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Header()
            val d = data
            when {
                d == null -> Unit
                !d.access -> AccessCard { context.startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)) }
                else -> {
                    TodayCard(d.today.values.sum(), if (Mode.REELS) d.reels.values.sum() else null)
                    if (!d.serviceOn) BlockerCard { context.startActivity(Mode.blockerSettings(context)) }
                    notice?.let { Text(stringResource(it), color = colors.error, style = MaterialTheme.typography.bodyMedium) }
                    TargetApp.entries.forEach { app ->
                        AppRow(
                            app, d.today[app] ?: 0L, d.limits[app] ?: 0, app in d.installed, d.status[app] ?: BlockStatus.Open,
                            reels = if (Mode.REELS) d.reels[app] ?: 0 else null,
                            onBlockNow = { Gate.endBreak(context, app); reload++ },
                        ) { editing = app }
                    }
                    LevelCard(if (d.blocking) d.level else null) { level ->
                        // null = No restriction (count only). Moving to a weaker setting waits while anything is active.
                        val weaker = when {
                            level == null -> d.blocking
                            !d.blocking -> false
                            else -> level.ordinal < d.level.ordinal
                        }
                        if (weaker && d.active) {
                            notice = R.string.notice_no_loosen
                        } else {
                            if (level == null) store.setBlocking(false) else {
                                store.setLevel(level)
                                store.setBlocking(true)
                            }
                            notice = null
                            reload++
                        }
                    }
                    WeekCard(d.week)
                }
            }
            Text(stringResource(R.string.home_next), style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant)
            Text(stringResource(R.string.welcome_privacy), style = MaterialTheme.typography.labelLarge, color = colors.secondary)
            DebugMenu.WelcomeEntry()
        }
    }

    editing?.let { app ->
        val current = data?.limits?.get(app) ?: 0
        LimitDialog(app, current, onDismiss = { editing = null }) { minutes ->
            val weakens = current > 0 && (minutes == 0 || minutes > current)
            editing = null
            if (weakens && data?.active == true) {
                notice = R.string.notice_no_loosen
            } else {
                store.setLimitMin(app, minutes)
                notice = null
                reload++
            }
        }
    }
}

@Composable
private fun Header() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(painterResource(R.drawable.ic_logo), contentDescription = null, modifier = Modifier.size(44.dp))
        Spacer(Modifier.width(12.dp))
        Column {
            Text(
                stringResource(R.string.app_name),
                modifier = Modifier.semantics { heading() },
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
            Text(stringResource(R.string.welcome_tagline), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun AccessCard(onOpen: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(stringResource(R.string.access_title), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(stringResource(R.string.access_body), style = MaterialTheme.typography.bodyMedium)
            Text(stringResource(R.string.access_hint), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            Button(onClick = onOpen) { Text(stringResource(R.string.access_button)) }
        }
    }
}

@Composable
private fun duration(ms: Long): String {
    val totalMin = (ms / 60_000L).toInt()
    return if (totalMin >= 60) {
        stringResource(R.string.duration_hm, totalMin / 60, totalMin % 60)
    } else {
        stringResource(R.string.duration_m, totalMin)
    }
}

@Composable
private fun TodayCard(totalMs: Long, reels: Int?) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
        Column(Modifier.fillMaxWidth().padding(20.dp)) {
            Text(stringResource(R.string.home_today_title), style = MaterialTheme.typography.titleMedium)
            Text(duration(totalMs), style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
            if (reels != null) Text(stringResource(R.string.reels_today, reels), style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun AppRow(
    app: TargetApp,
    ms: Long,
    limitMin: Int,
    installed: Boolean,
    status: BlockStatus,
    reels: Int?,
    onBlockNow: () -> Unit,
    onEdit: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val over = limitMin > 0 && ms >= limitMin * 60_000L
    Card(Modifier.fillMaxWidth().clickable(onClick = onEdit)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(app.label, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                if (reels != null) Text(stringResource(R.string.reels_today, reels) + " · ", style = MaterialTheme.typography.bodyMedium)
                Text(duration(ms), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            if (limitMin > 0) {
                LinearProgressIndicator(
                    progress = { (ms.toFloat() / (limitMin * 60_000f)).coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                    color = if (over) colors.error else colors.primary,
                )
            }
            val note = when {
                over -> stringResource(R.string.limit_over, limitMin)
                limitMin > 0 -> stringResource(R.string.limit_value, limitMin)
                else -> stringResource(R.string.limit_none)
            }
            Row {
                Text(note, style = MaterialTheme.typography.bodySmall, color = if (over) colors.error else colors.onSurfaceVariant, modifier = Modifier.weight(1f))
                if (!installed) Text(stringResource(R.string.not_installed), style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant)
            }
            val clock = DateFormat.getTimeInstance(DateFormat.SHORT, LocalConfiguration.current.locales[0])
            when (status) {
                is BlockStatus.OnBreak -> Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(stringResource(R.string.status_break, clock.format(Date(status.until))), style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                    TextButton(onClick = onBlockNow) { Text(stringResource(R.string.block_now)) }
                }
                is BlockStatus.Locked -> Text(stringResource(R.string.status_locked, clock.format(Date(status.until))), style = MaterialTheme.typography.bodySmall, color = colors.error)
                is BlockStatus.Blocked -> Text(stringResource(R.string.status_blocked), style = MaterialTheme.typography.bodySmall, color = colors.error)
                BlockStatus.Open -> Unit
            }
        }
    }
}

@Composable
private fun WeekCard(week: List<Pair<LocalDate, Long>>) {
    if (week.isEmpty()) return
    val colors = MaterialTheme.colorScheme
    val max = (week.maxOf { it.second }).coerceAtLeast(1L)
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(stringResource(R.string.week_title), style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth().height(120.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Bottom) {
                week.forEachIndexed { i, (day, ms) ->
                    Column(Modifier.weight(1f).fillMaxHeight(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Bottom) {
                        Text((ms / 60_000L).toString(), style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant)
                        Box(
                            Modifier.fillMaxWidth()
                                .height((80f * ms / max).dp.coerceAtLeast(2.dp))
                                .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                .background(if (i == week.lastIndex) colors.primary else colors.primary.copy(alpha = 0.45f)),
                        )
                        Text(day.dayOfWeek.getDisplayName(TextStyle.SHORT, LocalConfiguration.current.locales[0]), style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
            Text(stringResource(R.string.week_unit), style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant)
        }
    }
}

@Composable
private fun LimitDialog(app: TargetApp, current: Int, onDismiss: () -> Unit, onPick: (Int) -> Unit) {
    var choice by remember { mutableStateOf(current) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.limit_dialog_title, app.label)) },
        text = {
            Column(Modifier.selectableGroup()) {
                SettingsStore.LIMIT_CHOICES.forEach { min ->
                    Row(
                        Modifier.fillMaxWidth()
                            .selectable(selected = choice == min, onClick = { choice = min }, role = Role.RadioButton)
                            .padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(selected = choice == min, onClick = null)
                        Spacer(Modifier.width(12.dp))
                        Text(if (min == 0) stringResource(R.string.limit_none) else stringResource(R.string.duration_m, min))
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(stringResource(R.string.limit_dialog_note), style = MaterialTheme.typography.bodySmall)
            }
        },
        confirmButton = { TextButton(onClick = { onPick(choice) }) { Text(stringResource(R.string.save)) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) } },
    )
}


@Composable
private fun BlockerCard(onOpen: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(stringResource(R.string.blocker_title), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(stringResource(R.string.blocker_body), style = MaterialTheme.typography.bodyMedium)
            Text(stringResource(R.string.blocker_hint), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            Button(onClick = onOpen) { Text(stringResource(R.string.access_button)) }
        }
    }
}

@Composable
private fun LevelCard(level: BlockLevel?, onPick: (BlockLevel?) -> Unit) {
    val names = mapOf(
        BlockLevel.GENTLE to R.string.level_gentle,
        BlockLevel.BALANCED to R.string.level_balanced,
        BlockLevel.STRICT to R.string.level_strict,
    )
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp).selectableGroup()) {
            Text(stringResource(R.string.level_title), style = MaterialTheme.typography.titleMedium)
            Row(
                Modifier.fillMaxWidth().selectable(selected = level == null, onClick = { onPick(null) }, role = Role.RadioButton).padding(vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RadioButton(selected = level == null, onClick = null)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(stringResource(R.string.level_none), fontWeight = FontWeight.SemiBold)
                    Text(stringResource(R.string.level_none_rules), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            BlockLevel.entries.forEach { l ->
                val r = l.rules
                Row(
                    Modifier.fillMaxWidth().selectable(selected = l == level, onClick = { onPick(l) }, role = Role.RadioButton).padding(vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    RadioButton(selected = l == level, onClick = null)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(stringResource(names.getValue(l)), fontWeight = FontWeight.SemiBold)
                        Text(
                            stringResource(R.string.level_rules, r.waitSec, r.strikes, r.strikeWindowMin / 60, r.lockHours),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}
