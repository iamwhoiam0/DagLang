package com.daglang.core.domain.usecase.course

import com.daglang.core.domain.repository.CourseContentRepository
import com.daglang.core.model.Course
import javax.inject.Inject

class GetCoursesByLanguageIdUseCase
    @Inject
    constructor(
        private val repository: CourseContentRepository,
    ) {
        suspend operator fun invoke(languageId: Long): List<Course> = repository.getCoursesByLanguageId(languageId)
    }
