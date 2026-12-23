package com.daglang.core.model

/**
 * Карта курса: разделы и их уроки в порядке прохождения.
 */
data class CourseMap(
    val course: Course,
    val units: List<UnitWithLessons>,
)

data class UnitWithLessons(
    val unit: LearningUnit,
    val lessons: List<Lesson>,
)
