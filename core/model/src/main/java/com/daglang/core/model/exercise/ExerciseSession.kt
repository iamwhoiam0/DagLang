package com.daglang.core.model.exercise

/**
 * Прохождение шагов урока. Задание с ошибкой возвращается в конец очереди.
 */
data class ExerciseSession(
    val queue: List<LessonStep>,
    val totalCount: Int = queue.size,
    val mistakeCount: Int = 0,
) {
    val currentStep: LessonStep? get() = queue.firstOrNull()

    val completedCount: Int get() = totalCount - queue.size

    fun next(isCorrect: Boolean): ExerciseSession {
        val step = queue.firstOrNull() ?: return this
        val rest = queue.drop(1)

        return if (isCorrect) {
            copy(queue = rest)
        } else {
            copy(queue = rest + step, mistakeCount = mistakeCount + 1)
        }
    }
}
