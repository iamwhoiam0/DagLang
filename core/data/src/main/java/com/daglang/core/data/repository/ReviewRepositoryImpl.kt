package com.daglang.core.data.repository

import com.daglang.core.data.datasource.ReviewDataSource
import com.daglang.core.domain.repository.ReviewRepository
import javax.inject.Inject

class ReviewRepositoryImpl
    @Inject
    constructor(
        private val dataSource: ReviewDataSource,
    ) : ReviewRepository {
        override suspend fun getItemIds(): Set<Long> = dataSource.getItemIds()

        override suspend fun add(itemId: Long) = dataSource.add(itemId)

        override suspend fun remove(itemIds: Set<Long>) = dataSource.remove(itemIds)
    }
