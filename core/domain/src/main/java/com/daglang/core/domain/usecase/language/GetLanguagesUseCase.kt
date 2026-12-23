package com.daglang.core.domain.usecase.language

import com.daglang.core.domain.repository.CourseContentRepository
import com.daglang.core.model.Language
import javax.inject.Inject

class GetLanguagesUseCase
    @Inject
    constructor(
        private val repository: CourseContentRepository,
    ) {
        suspend operator fun invoke(): List<Language> = repository.getLanguages()
    }
