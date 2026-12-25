package com.daglang.core.domain.usecase.review

import com.daglang.core.domain.repository.ReviewRepository
import javax.inject.Inject

class RemoveFromReviewUseCase
    @Inject
    constructor(
        private val repository: ReviewRepository,
    ) {
        suspend operator fun invoke(itemIds: Set<Long>) = repository.remove(itemIds)
    }
