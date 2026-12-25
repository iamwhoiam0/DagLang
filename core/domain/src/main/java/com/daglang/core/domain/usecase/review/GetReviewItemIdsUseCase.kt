package com.daglang.core.domain.usecase.review

import com.daglang.core.domain.repository.ReviewRepository
import javax.inject.Inject

class GetReviewItemIdsUseCase
    @Inject
    constructor(
        private val repository: ReviewRepository,
    ) {
        suspend operator fun invoke(): Set<Long> = repository.getItemIds()
    }
