package com.daglang.core.model.exercise

import com.daglang.core.model.learningitem.Example

/** Шаг урока: знакомство со словом или задание. */
sealed interface LessonStep {
    val itemId: Long
}

data class NewWord(
    override val itemId: Long,
    val word: String,
    val translation: String,
    val example: Example?,
) : LessonStep
