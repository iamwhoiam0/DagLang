package com.daglang.core.model.progress

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class StudyStatsTest {
    private val monday = LocalDate.of(2026, 3, 2)
    private val afterFirstDay = StudyStats().afterSession(monday, earnedXp = 10)

    @Test
    fun nextDay_extendsStreak() {
        val result = afterFirstDay.afterSession(monday.plusDays(1), earnedXp = 10)

        assertEquals(2, result.streakDays)
        assertEquals(20, result.totalXp)
    }

    @Test
    fun sameDay_addsOnlyXp() {
        val result = afterFirstDay.afterSession(monday, earnedXp = 10)

        assertEquals(1, result.streakDays)
        assertEquals(1, result.totalDays)
        assertEquals(20, result.totalXp)
    }

    @Test
    fun twoMissedDays_areCoveredByFreezes() {
        val result = afterFirstDay.afterSession(monday.plusDays(3), earnedXp = 10)

        assertEquals(2, result.streakDays)
        assertEquals(2, result.freezesUsed)
    }

    @Test
    fun longBreak_restartsStreakButKeepsTotals() {
        val later = monday.plusDays(10)

        assertEquals(0, afterFirstDay.currentStreak(later))
        val result = afterFirstDay.afterSession(later, earnedXp = 10)
        assertEquals(1, result.streakDays)
        assertEquals(2, result.totalDays)
        assertEquals(20, result.totalXp)
    }
}
