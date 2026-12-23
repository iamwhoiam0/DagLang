package com.daglang.core.data.android.mapper

import com.daglang.core.data.android.entity.CourseEntity
import com.daglang.core.data.android.entity.LanguageEntity
import com.daglang.core.data.android.entity.LearningUnitEntity
import com.daglang.core.data.android.entity.LessonEntity
import com.daglang.core.model.Course
import com.daglang.core.model.Language
import com.daglang.core.model.LearningUnit
import com.daglang.core.model.Lesson

fun LanguageEntity.toDomain(): Language =
    Language(
        id = id,
        name = name,
        code = code,
        writingInfo = writingInfo,
    )

fun CourseEntity.toDomain(): Course =
    Course(
        id = id,
        languageId = languageId,
        name = name,
        description = description,
        displayOrder = displayOrder,
    )

fun LearningUnitEntity.toDomain(): LearningUnit =
    LearningUnit(
        id = id,
        courseId = courseId,
        name = name,
        description = description,
        displayOrder = displayOrder,
    )

fun LessonEntity.toDomain(): Lesson =
    Lesson(
        id = id,
        unitId = unitId,
        name = name,
        displayOrder = displayOrder,
        estimatedDurationMinutes = estimatedDurationMinutes,
    )
