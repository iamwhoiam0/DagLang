package com.daglang.core.domain.repository

import com.daglang.core.model.Course
import com.daglang.core.model.Language
import com.daglang.core.model.LearningUnit
import com.daglang.core.model.Lesson

/**
 * Каталог учебного контента: языки, курсы, разделы и уроки.
 *
 * Курсы, разделы и уроки возвращаются отсортированными по displayOrder,
 * языки - по названию.
 */
interface CourseContentRepository {
    suspend fun getLanguages(): List<Language>

    suspend fun getCoursesByLanguageId(languageId: Long): List<Course>

    suspend fun getCourseById(courseId: Long): Course?

    suspend fun getUnitsByCourseId(courseId: Long): List<LearningUnit>

    suspend fun getLessonsByUnitId(unitId: Long): List<Lesson>
}
