package com.daglang.core.data.datasource

interface LessonProgressDataSource {
    suspend fun getCompletedLessonIds(): Set<Long>

    suspend fun markCompleted(lessonId: Long)
}
