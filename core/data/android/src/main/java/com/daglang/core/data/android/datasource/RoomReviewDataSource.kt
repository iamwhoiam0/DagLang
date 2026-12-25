package com.daglang.core.data.android.datasource

import com.daglang.core.data.android.dao.ReviewDao
import com.daglang.core.data.android.entity.ReviewItemEntity
import com.daglang.core.data.datasource.ReviewDataSource
import javax.inject.Inject

class RoomReviewDataSource
    @Inject
    constructor(
        private val dao: ReviewDao,
    ) : ReviewDataSource {
        override suspend fun getItemIds(): Set<Long> = dao.getItemIds().toSet()

        override suspend fun add(itemId: Long) = dao.insert(ReviewItemEntity(itemId))

        override suspend fun remove(itemIds: Set<Long>) = dao.delete(itemIds.toList())
    }
