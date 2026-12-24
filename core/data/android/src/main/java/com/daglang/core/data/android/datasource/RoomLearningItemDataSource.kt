package com.daglang.core.data.android.datasource

import com.daglang.core.data.android.dao.LearningItemDao
import com.daglang.core.data.android.mapper.toDomain
import com.daglang.core.data.datasource.LearningItemDataSource
import com.daglang.core.model.learningitem.LearningItem
import javax.inject.Inject

/**
 * Источник учебных элементов, использующий Room для хранения данных.
 *
 * @param learningItemDao DAO для получения учебных элементов.
 */
class RoomLearningItemDataSource
    @Inject
    constructor(
        private val learningItemDao: LearningItemDao,
    ) : LearningItemDataSource {
        override suspend fun getLearningItemById(itemId: Long): LearningItem? =
            learningItemDao.getLearningItemById(itemId)?.toDomain()

        override suspend fun getLearningItemsByLessonId(lessonId: Long): List<LearningItem> =
            learningItemDao.getLearningItemsByLessonId(lessonId).map {
                it.toDomain()
            }
    }
