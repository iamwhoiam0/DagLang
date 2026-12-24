package com.daglang.core.model.exercise

/**
 * Прохождение упражнений урока. Вопрос с ошибкой возвращается в конец очереди.
 */
data class ExerciseSession(
    val queue: List<ChoiceQuestion>,
    val totalCount: Int = queue.size,
    val mistakeCount: Int = 0,
) {
    val currentQuestion: ChoiceQuestion? get() = queue.firstOrNull()

    val completedCount: Int get() = totalCount - queue.size

    fun next(isCorrect: Boolean): ExerciseSession {
        val question = queue.firstOrNull() ?: return this
        val rest = queue.drop(1)

        return if (isCorrect) {
            copy(queue = rest)
        } else {
            copy(queue = rest + question, mistakeCount = mistakeCount + 1)
        }
    }
}
