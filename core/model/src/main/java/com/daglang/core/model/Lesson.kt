package com.daglang.core.model

data class Lesson(
    val id: Long,
    val unitId: Long,
    val name: String,
    val displayOrder: Int,
    val estimatedDurationMinutes: Int,
)
