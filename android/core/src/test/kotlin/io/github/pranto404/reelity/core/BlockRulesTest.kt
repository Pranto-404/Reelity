package io.github.pranto404.reelity.core

import io.github.pranto404.reelity.core.BlockRules.HOUR
import io.github.pranto404.reelity.core.BlockRules.MINUTE
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BlockRulesTest {
    private val restricted = BlockLevel.BALANCED.rules
    private val t0 = 1_800_000_000_000L

    @Test
    fun underTheLimitNothingHappens() {
        assertEquals(BlockStatus.Open, BlockRules.status(AppBlockState(), overLimit = false, rules = restricted, now = t0))
    }

    @Test
    fun overTheLimitBlocksWithAllStrikesLeft() {
        assertEquals(BlockStatus.Blocked(canUnlock = true, strikesLeft = 3), BlockRules.status(AppBlockState(), true, restricted, t0))
    }

    @Test
    fun anUnlockGivesAFiveMinuteBreak() {
        val s = BlockRules.unlock(AppBlockState(), restricted, t0)!!
        assertEquals(t0 + 5 * MINUTE, s.breakUntil)
        assertEquals(0L, s.lockUntil)
        assertEquals(BlockStatus.OnBreak(t0 + 5 * MINUTE), BlockRules.status(s, true, restricted, t0 + MINUTE))
        assertEquals(BlockStatus.Blocked(true, 2), BlockRules.status(s, true, restricted, t0 + 6 * MINUTE))
    }

    @Test
    fun theThirdUnlockLocksForSixHoursAfterItsBreak() {
        var s = AppBlockState()
        var now = t0
        repeat(3) {
            s = BlockRules.unlock(s, restricted, now)!!
            now += 10 * MINUTE
        }
        val third = t0 + 20 * MINUTE
        assertEquals(third + 5 * MINUTE + 6 * HOUR, s.lockUntil)
        assertEquals("strikes start clean after a lockout", emptyList<Long>(), s.unlocks)
        assertEquals(BlockStatus.OnBreak(third + 5 * MINUTE), BlockRules.status(s, true, restricted, third + MINUTE))
        assertEquals(BlockStatus.Locked(s.lockUntil), BlockRules.status(s, false, restricted, third + HOUR))
        assertNull("no unblocking during a lockout", BlockRules.unlock(s, restricted, third + HOUR))
        assertEquals(BlockStatus.Open, BlockRules.status(s, false, restricted, s.lockUntil + 1))
    }

    @Test
    fun oldUnlocksFallOutOfTheWindow() {
        var s = BlockRules.unlock(AppBlockState(), restricted, t0)!!
        s = BlockRules.unlock(s, restricted, t0 + 10 * MINUTE)!!
        // 3 h later the first two no longer count, so this one is not a third strike.
        s = BlockRules.unlock(s, restricted, t0 + 4 * HOUR)!!
        assertEquals(0L, s.lockUntil)
    }

    @Test
    fun fullRestrictionCannotBeUnblocked() {
        val strict = BlockLevel.STRICT.rules
        assertEquals(BlockStatus.Blocked(false, 2), BlockRules.status(AppBlockState(), true, strict, t0))
        assertNull(BlockRules.unlock(AppBlockState(), strict, t0))
    }

    @Test
    fun blockNowEndsTheBreak() {
        val s = BlockRules.endBreak(BlockRules.unlock(AppBlockState(), restricted, t0)!!, t0 + MINUTE)
        assertEquals(BlockStatus.Blocked(true, 2), BlockRules.status(s, true, restricted, t0 + MINUTE + 1))
    }

    @Test
    fun clockTricksAreClamped() {
        val far = t0 + 1000 * HOUR
        val s = BlockRules.normalize(AppBlockState(breakUntil = far, lockUntil = far, unlocks = listOf(far, t0 - 1)), restricted, t0)
        assertTrue(s.breakUntil <= t0 + 5 * MINUTE)
        assertTrue(s.lockUntil <= t0 + 5 * MINUTE + 12 * HOUR)
        assertEquals(listOf(t0 - 1), s.unlocks)
    }

    @Test
    fun sentenceForgivesCaseSpacingAndPunctuation() {
        assertTrue(BlockRules.sentenceMatches("  i choose to KEEP scrolling. ", "I choose to keep scrolling"))
        assertFalse(BlockRules.sentenceMatches("I choose to keep", "I choose to keep scrolling"))
    }
}
