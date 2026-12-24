package com.daglang.core.data.repository

import com.daglang.core.data.datasource.LessonProgressDataSource
import com.daglang.core.domain.repository.LessonProgressRepository
import javax.inject.Inject

class LessonProgressRepositoryImpl
    @Inject
    constructor(
        private val dataSource: LessonProgressDataSource,
    ) : LessonProgressRepository {
        override suspend fun getCompletedLessonIds(): Set<Long> = dataSource.getCompletedLessonIds()

        override suspend fun markCompleted(lessonId: Long) = dataSource.markCompleted(lessonId)
    }
