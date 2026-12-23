package com.daglang.core.model

data class Course(
    val id: Long,
    val languageId: Long,
    val name: String,
    val description: String,
    val displayOrder: Int,
)
