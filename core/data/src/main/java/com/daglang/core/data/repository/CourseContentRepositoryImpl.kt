package com.daglang.core.data.repository

import com.daglang.core.data.datasource.CourseContentDataSource
import com.daglang.core.domain.repository.CourseContentRepository
import com.daglang.core.model.Course
import com.daglang.core.model.Language
import com.daglang.core.model.LearningUnit
import com.daglang.core.model.Lesson
import javax.inject.Inject

class CourseContentRepositoryImpl
    @Inject
    constructor(
        private val dataSource: CourseContentDataSource,
    ) : CourseContentRepository {
        override suspend fun getLanguages(): List<Language> = dataSource.getLanguages()

        override suspend fun getCoursesByLanguageId(languageId: Long): List<Course> =
            dataSource.getCoursesByLanguageId(languageId)

        override suspend fun getCourseById(courseId: Long): Course? = dataSource.getCourseById(courseId)

        override suspend fun getUnitsByCourseId(courseId: Long): List<LearningUnit> =
            dataSource.getUnitsByCourseId(courseId)

        override suspend fun getLessonsByUnitId(unitId: Long): List<Lesson> = dataSource.getLessonsByUnitId(unitId)
    }
