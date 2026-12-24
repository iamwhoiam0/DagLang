package com.daglang.core.domain.usecase.learningitem

import com.daglang.core.domain.repository.LearningItemRepository
import com.daglang.core.model.learningitem.LearningItem
import javax.inject.Inject

class GetLearningItemsByLessonIdUseCase
    @Inject
    constructor(
        private val repository: LearningItemRepository,
    ) {
        suspend operator fun invoke(lessonId: Long): List<LearningItem> =
            repository.getLearningItemsByLessonId(lessonId)
    }
