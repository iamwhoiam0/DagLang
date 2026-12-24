package com.daglang.core.model.exercise

data class ChoiceQuestion(
    val itemId: Long,
    val prompt: String,
    val options: List<String>,
    val correctAnswer: String,
)
