package com.daglang.core.data.android.datasource

import com.daglang.core.data.android.dao.CourseContentDao
import com.daglang.core.data.android.mapper.toDomain
import com.daglang.core.data.datasource.CourseContentDataSource
import com.daglang.core.model.Course
import com.daglang.core.model.Language
import com.daglang.core.model.LearningUnit
import com.daglang.core.model.Lesson
import javax.inject.Inject

/**
 * Учебная иерархия, хранящаяся в Room.
 */
class RoomCourseContentDataSource
    @Inject
    constructor(
        private val dao: CourseContentDao,
    ) : CourseContentDataSource {
        override suspend fun getLanguages(): List<Language> = dao.getLanguages().map { it.toDomain() }

        override suspend fun getCoursesByLanguageId(languageId: Long): List<Course> =
            dao.getCoursesByLanguageId(languageId).map { it.toDomain() }

        override suspend fun getCourseById(courseId: Long): Course? = dao.getCourseById(courseId)?.toDomain()

        override suspend fun getUnitsByCourseId(courseId: Long): List<LearningUnit> {
            val units = dao.getUnitsByCourseId(courseId)
            return units.map { it.toDomain() }
        }

        override suspend fun getLessonsByUnitId(unitId: Long): List<Lesson> {
            val lessons = dao.getLessonsByUnitId(unitId)
            return lessons.map { it.toDomain() }
        }
    }
