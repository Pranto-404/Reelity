package io.github.pranto404.reelity.core

/** The blocker's running state for one app (the Android twin of one app inside the extension's `blockState`). */
data class AppBlockState(
    /** End of the current 5-minute break, ms since the epoch; 0 = none. */
    val breakUntil: Long = 0L,
    /** End of a lockout, ms; 0 = none. A lockout starts when the break that caused it ends. */
    val lockUntil: Long = 0L,
    /** Times of recent unblocks (strikes), oldest first, at most [MAX_UNLOCKS]. */
    val unlocks: List<Long> = emptyList(),
) {
    companion object {
        const val MAX_UNLOCKS = 20
    }
}

/** What the app should do right now. */
sealed interface BlockStatus {
    /** Nothing to do: under the limit (or no limit). */
    data object Open : BlockStatus

    /** The user unblocked; the app is free until [until]. */
    data class OnBreak(val until: Long) : BlockStatus

    /** Over the daily limit. [canUnlock] is false on Full restriction. [strikesLeft] unblocks remain before a lockout. */
    data class Blocked(val canUnlock: Boolean, val strikesLeft: Int) : BlockStatus

    /** Too many unblocks: blocked until [until], whatever the limit says. */
    data class Locked(val until: Long) : BlockStatus
}

/**
 * Pure blocking rules for the whole-app mode (port of the per-app parts of `handleBlock` / `applyUnlock` in
 * extension/src/core.js). Every function takes `now` so tests and clock checks stay explicit.
 */
object BlockRules {
    /** Clamps times that lie impossibly far ahead (someone moved the clock forward, then back). */
    fun normalize(state: AppBlockState, rules: LevelRules, now: Long): AppBlockState {
        val maxBreak = now + rules.breakMin * MINUTE
        val maxLock = now + rules.breakMin * MINUTE + MAX_LOCK_HOURS * HOUR
        return AppBlockState(
            breakUntil = state.breakUntil.coerceAtMost(maxBreak).coerceAtLeast(0L),
            lockUntil = state.lockUntil.coerceAtMost(maxLock).coerceAtLeast(0L),
            unlocks = state.unlocks.filter { it in 1..now }.sorted().takeLast(AppBlockState.MAX_UNLOCKS),
        )
    }

    /** Unblocks inside the level's strike window ending at [now]. */
    fun recentUnlocks(state: AppBlockState, rules: LevelRules, now: Long): Int =
        state.unlocks.count { it > now - rules.strikeWindowMin * MINUTE && it <= now }

    fun status(state: AppBlockState, overLimit: Boolean, rules: LevelRules, now: Long): BlockStatus = when {
        state.breakUntil > now -> BlockStatus.OnBreak(state.breakUntil)
        state.lockUntil > now -> BlockStatus.Locked(state.lockUntil)
        !overLimit -> BlockStatus.Open
        else -> BlockStatus.Blocked(
            canUnlock = rules.timedUnlock,
            strikesLeft = (rules.strikes - recentUnlocks(state, rules, now)).coerceAtLeast(0),
        )
    }

    /**
     * The user waited and typed the sentence: a break starts. The unblock counts as a strike; when it is the last one
     * the level allows, a lockout of `lockHours` follows the break. Returns null when unblocking is not allowed.
     */
    fun unlock(state: AppBlockState, rules: LevelRules, now: Long): AppBlockState? {
        val current = status(state, overLimit = true, rules = rules, now = now)
        if (current !is BlockStatus.Blocked || !current.canUnlock) return null
        val breakUntil = now + rules.breakMin * MINUTE
        val unlocks = (state.unlocks + now).takeLast(AppBlockState.MAX_UNLOCKS)
        val strikes = recentUnlocks(state, rules, now) + 1
        if (strikes >= rules.strikes) {
            // Last strike: a lockout follows the break, and the strike history starts clean (as core.js applyUnlock).
            return AppBlockState(breakUntil = breakUntil, lockUntil = breakUntil + rules.lockHours * HOUR, unlocks = emptyList())
        }
        return AppBlockState(breakUntil = breakUntil, lockUntil = state.lockUntil, unlocks = unlocks)
    }

    /** "Block now": ends a running break early (a lockout that follows it starts now). */
    fun endBreak(state: AppBlockState, now: Long): AppBlockState =
        if (state.breakUntil > now) state.copy(breakUntil = now) else state

    /** Case, spacing and punctuation are forgiven, as in the extension. */
    fun sentenceMatches(typed: String, sentence: String): Boolean = simplify(typed) == simplify(sentence)

    private fun simplify(s: String): String =
        s.lowercase().replace(Regex("""[^\p{L}\p{N}]+"""), " ").trim()

    const val MINUTE = 60_000L
    const val HOUR = 60 * MINUTE
    private const val MAX_LOCK_HOURS = 12L
}
