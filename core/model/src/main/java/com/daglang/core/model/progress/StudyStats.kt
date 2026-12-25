package com.daglang.core.model.progress

import java.time.LocalDate

private const val FREEZES_PER_MONTH = 2
private const val MONTHS_IN_YEAR = 12

/**
 * Статистика занятий. Пропущенный день закрывается «заморозкой», их две в месяц.
 * После долгого перерыва серия начинается заново, но XP и число дней занятий не сбрасываются.
 */
data class StudyStats(
    val totalXp: Int = 0,
    val totalDays: Int = 0,
    val streakDays: Int = 0,
    val lastStudyDay: Long? = null,
    val freezeMonth: Int = 0,
    val freezesUsed: Int = 0,
) {
    fun currentStreak(today: LocalDate): Int = if (isStreakAlive(today)) streakDays else 0

    fun afterSession(
        today: LocalDate,
        earnedXp: Int,
    ): StudyStats {
        val day = today.toEpochDay()
        val xp = totalXp + earnedXp

        // Второе занятие за день (или переведённые назад часы) добавляет только XP.
        if (lastStudyDay != null && day <= lastStudyDay) return copy(totalXp = xp)

        val isAlive = isStreakAlive(today)

        return StudyStats(
            totalXp = xp,
            totalDays = totalDays + 1,
            streakDays = if (isAlive) streakDays + 1 else 1,
            lastStudyDay = day,
            freezeMonth = monthOf(today),
            freezesUsed = usedFreezes(today) + if (isAlive) missedDays(today) else 0,
        )
    }

    private fun isStreakAlive(today: LocalDate): Boolean =
        lastStudyDay != null && missedDays(today) <= FREEZES_PER_MONTH - usedFreezes(today)

    private fun missedDays(today: LocalDate): Int {
        val last = lastStudyDay ?: return 0

        return (today.toEpochDay() - last - 1).coerceAtLeast(0).toInt()
    }

    private fun usedFreezes(today: LocalDate): Int = if (freezeMonth == monthOf(today)) freezesUsed else 0

    private fun monthOf(date: LocalDate): Int = date.year * MONTHS_IN_YEAR + date.monthValue
}
