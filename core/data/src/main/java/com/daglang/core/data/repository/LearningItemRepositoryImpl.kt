package com.daglang.core.data.repository

import com.daglang.core.data.datasource.LearningItemDataSource
import com.daglang.core.domain.repository.LearningItemRepository
import com.daglang.core.model.learningitem.ContentStatus
import com.daglang.core.model.learningitem.LearningItem
import javax.inject.Inject

/**
 * Реализация репозитория для получения опубликованных учебных элементов.
 *
 * @param dataSource источник учебных элементов.
 */

class LearningItemRepositoryImpl
    @Inject
    constructor(
        private val dataSource: LearningItemDataSource,
    ) : LearningItemRepository {
        override suspend fun getLearningItemById(itemId: Long): LearningItem? {
            val item = dataSource.getLearningItemById(itemId)

            return item?.takeIf { it.status == ContentStatus.PUBLISHED }
        }

        override suspend fun getLearningItemsByLessonId(lessonId: Long): List<LearningItem> =
            dataSource
                .getLearningItemsByLessonId(lessonId)
                .filter { it.status == ContentStatus.PUBLISHED }
    }
