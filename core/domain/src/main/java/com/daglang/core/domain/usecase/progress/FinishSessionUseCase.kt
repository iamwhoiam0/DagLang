package com.daglang.core.domain.usecase.progress

import com.daglang.core.domain.repository.LessonProgressRepository
import com.daglang.core.domain.repository.ReviewRepository
import com.daglang.core.domain.repository.StudyStatsRepository
import java.time.LocalDate
import javax.inject.Inject

/** Повторение ценится не меньше нового урока. */
private const val SESSION_XP = 10

/** Сохраняет итог урока или повторения и возвращает заработанные XP. */
class FinishSessionUseCase
    @Inject
    constructor(
        private val lessonProgressRepository: LessonProgressRepository,
        private val reviewRepository: ReviewRepository,
        private val studyStatsRepository: StudyStatsRepository,
    ) {
        /**
         * [lessonId] равен null для повторения. [learnedItemIds] — слова повторения, пройденные без ошибок.
         */
        suspend operator fun invoke(
            lessonId: Long?,
            learnedItemIds: Set<Long>,
            today: LocalDate = LocalDate.now(),
        ): Int {
            if (lessonId == null) {
                reviewRepository.remove(learnedItemIds)
            } else {
                lessonProgressRepository.markCompleted(lessonId)
            }

            val stats = studyStatsRepository.getStats()
            studyStatsRepository.save(stats.afterSession(today, SESSION_XP))

            return SESSION_XP
        }
    }
