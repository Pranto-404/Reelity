package io.github.pranto404.reelity.block

import android.content.Context
import io.github.pranto404.reelity.apps.TargetApp
import io.github.pranto404.reelity.core.AppBlockState
import io.github.pranto404.reelity.core.BlockLevel
import io.github.pranto404.reelity.core.BlockRules
import io.github.pranto404.reelity.core.BlockStatus
import io.github.pranto404.reelity.store.BlockStore
import io.github.pranto404.reelity.store.SettingsStore
import io.github.pranto404.reelity.usage.UsageReader

/** Everything the block screen and the service need to know about one app right now. */
data class GateView(
    val app: TargetApp,
    val status: BlockStatus,
    val level: BlockLevel,
    val usedMs: Long,
    val limitMin: Int,
    val state: AppBlockState,
)

/** Joins settings, usage and block state into one decision (the role of the extension's background worker). */
object Gate {
    fun view(context: Context, app: TargetApp, now: Long = System.currentTimeMillis()): GateView {
        val settings = SettingsStore(context)
        val level = settings.level()
        val limit = settings.limitsMin()[app] ?: 0
        val used = if (limit > 0 && UsageReader.hasAccess(context)) UsageReader.today(context, now)[app] ?: 0L else 0L
        val state = BlockRules.normalize(BlockStore(context).get(app), level.rules, now)
        val over = limit > 0 && used >= limit * BlockRules.MINUTE
        return GateView(app, BlockRules.status(state, over, level.rules, now), level, used, limit, state)
    }

    /** Milliseconds until this app's status may change on its own (limit reached, break or lockout ends); null = never. */
    fun msUntilChange(v: GateView, now: Long = System.currentTimeMillis()): Long? = when (val s = v.status) {
        is BlockStatus.OnBreak -> s.until - now
        is BlockStatus.Locked -> s.until - now
        is BlockStatus.Open -> if (v.limitMin > 0) v.limitMin * BlockRules.MINUTE - v.usedMs else null
        is BlockStatus.Blocked -> null
    }?.coerceAtLeast(1_000L)

    fun shouldBlock(v: GateView): Boolean = v.status is BlockStatus.Blocked || v.status is BlockStatus.Locked

    /** Runs an unblock for [app]; returns false when it is not allowed (locked, Full restriction). */
    fun unlock(context: Context, app: TargetApp, now: Long = System.currentTimeMillis()): Boolean {
        val v = view(context, app, now)
        val next = BlockRules.unlock(v.state, v.level.rules, now) ?: return false
        BlockStore(context).put(app, next)
        return true
    }

    /** Ends a running break now ("Block now"). */
    fun endBreak(context: Context, app: TargetApp, now: Long = System.currentTimeMillis()) {
        val store = BlockStore(context)
        store.put(app, BlockRules.endBreak(store.get(app), now))
    }

    /** True while anything is blocked, locked or on a break, so weakening settings must wait. */
    fun anyActive(context: Context, now: Long = System.currentTimeMillis()): Boolean =
        TargetApp.entries.any { view(context, it, now).status !is BlockStatus.Open }
}
