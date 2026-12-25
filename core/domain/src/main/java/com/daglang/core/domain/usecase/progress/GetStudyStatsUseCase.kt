package com.daglang.core.domain.usecase.progress

import com.daglang.core.domain.repository.StudyStatsRepository
import com.daglang.core.model.progress.StudyStats
import java.time.LocalDate
import javax.inject.Inject

class GetStudyStatsUseCase
    @Inject
    constructor(
        private val repository: StudyStatsRepository,
    ) {
        /** Серия возвращается на сегодняшний день: прерванная равна нулю. */
        suspend operator fun invoke(today: LocalDate = LocalDate.now()): StudyStats {
            val stats = repository.getStats()

            return stats.copy(streakDays = stats.currentStreak(today))
        }
    }
