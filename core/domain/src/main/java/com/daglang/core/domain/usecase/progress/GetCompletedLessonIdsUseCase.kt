package com.daglang.core.domain.usecase.progress

import com.daglang.core.domain.repository.LessonProgressRepository
import javax.inject.Inject

class GetCompletedLessonIdsUseCase
    @Inject
    constructor(
        private val repository: LessonProgressRepository,
    ) {
        suspend operator fun invoke(): Set<Long> = repository.getCompletedLessonIds()
    }
