package com.daglang.core.domain.usecase.course

import com.daglang.core.domain.repository.CourseContentRepository
import com.daglang.core.model.CourseMap
import javax.inject.Inject

/**
 * Карта курса по умолчанию: пока нет выбора языка и курса, берётся первый доступный.
 */
class GetDefaultCourseMapUseCase
    @Inject
    constructor(
        private val repository: CourseContentRepository,
        private val getCourseMap: GetCourseMapUseCase,
    ) {
        suspend operator fun invoke(): CourseMap? {
            val language = repository.getLanguages().firstOrNull()
            val course = language?.let { repository.getCoursesByLanguageId(it.id).firstOrNull() }

            return course?.let { getCourseMap(it.id) }
        }
    }
