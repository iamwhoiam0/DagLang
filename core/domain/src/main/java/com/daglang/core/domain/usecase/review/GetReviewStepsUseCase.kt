package com.daglang.core.domain.usecase.review

import com.daglang.core.domain.repository.LearningItemRepository
import com.daglang.core.domain.repository.ReviewRepository
import com.daglang.core.domain.usecase.exercise.CreateLessonStepsUseCase
import com.daglang.core.model.exercise.LessonStep
import javax.inject.Inject

/** Задания по словам с ошибками. Неверные варианты берутся из уроков этих слов. */
class GetReviewStepsUseCase
    @Inject
    constructor(
        private val reviewRepository: ReviewRepository,
        private val learningItemRepository: LearningItemRepository,
        private val createSteps: CreateLessonStepsUseCase,
    ) {
        suspend operator fun invoke(): List<LessonStep> {
            val items =
                reviewRepository
                    .getItemIds()
                    .mapNotNull { learningItemRepository.getLearningItemById(it) }
            val pool =
                items
                    .map { it.lessonId }
                    .distinct()
                    .flatMap { learningItemRepository.getLearningItemsByLessonId(it) }

            return createSteps(items = items, pool = pool, withNewWords = false)
        }
    }
