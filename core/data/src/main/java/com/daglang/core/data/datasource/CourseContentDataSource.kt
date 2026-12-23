package com.daglang.core.data.datasource

import com.daglang.core.model.Course
import com.daglang.core.model.Language
import com.daglang.core.model.LearningUnit
import com.daglang.core.model.Lesson

/**
 * Источник учебной иерархии. Списки возвращаются в порядке отображения.
 */
interface CourseContentDataSource {
    suspend fun getLanguages(): List<Language>

    suspend fun getCoursesByLanguageId(languageId: Long): List<Course>

    suspend fun getCourseById(courseId: Long): Course?

    suspend fun getUnitsByCourseId(courseId: Long): List<LearningUnit>

    suspend fun getLessonsByUnitId(unitId: Long): List<Lesson>
}
