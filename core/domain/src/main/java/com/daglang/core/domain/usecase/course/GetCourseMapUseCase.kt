package com.daglang.core.domain.usecase.course

import com.daglang.core.domain.repository.CourseContentRepository
import com.daglang.core.model.CourseMap
import com.daglang.core.model.UnitWithLessons
import javax.inject.Inject

/**
 * Собирает карту курса. Возвращает null, если курс не найден.
 */
class GetCourseMapUseCase
    @Inject
    constructor(
        private val repository: CourseContentRepository,
    ) {
        suspend operator fun invoke(courseId: Long): CourseMap? {
            val course = repository.getCourseById(courseId) ?: return null
            val units =
                repository.getUnitsByCourseId(course.id).map { unit ->
                    UnitWithLessons(
                        unit = unit,
                        lessons = repository.getLessonsByUnitId(unit.id),
                    )
                }

            return CourseMap(course = course, units = units)
        }
    }
