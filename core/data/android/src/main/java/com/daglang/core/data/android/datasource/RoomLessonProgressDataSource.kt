package com.daglang.core.data.android.datasource

import com.daglang.core.data.android.dao.LessonProgressDao
import com.daglang.core.data.android.entity.LessonProgressEntity
import com.daglang.core.data.datasource.LessonProgressDataSource
import javax.inject.Inject

class RoomLessonProgressDataSource
    @Inject
    constructor(
        private val dao: LessonProgressDao,
    ) : LessonProgressDataSource {
        override suspend fun getCompletedLessonIds(): Set<Long> = dao.getCompletedLessonIds().toSet()

        override suspend fun markCompleted(lessonId: Long) {
            dao.upsert(LessonProgressEntity(lessonId, System.currentTimeMillis()))
        }
    }
