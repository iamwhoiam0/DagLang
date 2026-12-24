package com.daglang.core.domain.usecase.progress

import com.daglang.core.domain.repository.LessonProgressRepository
import javax.inject.Inject

class CompleteLessonUseCase
    @Inject
    constructor(
        private val repository: LessonProgressRepository,
    ) {
        suspend operator fun invoke(lessonId: Long) = repository.markCompleted(lessonId)
    }
