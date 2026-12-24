package com.daglang.core.domain.repository

interface LessonProgressRepository {
    suspend fun getCompletedLessonIds(): Set<Long>

    suspend fun markCompleted(lessonId: Long)
}
