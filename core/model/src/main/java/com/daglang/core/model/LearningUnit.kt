package com.daglang.core.model

data class LearningUnit(
    val id: Long,
    val courseId: Long,
    val name: String,
    val description: String,
    val displayOrder: Int,
)
