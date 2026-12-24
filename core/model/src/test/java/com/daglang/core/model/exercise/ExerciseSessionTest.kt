package com.daglang.core.model.exercise

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ExerciseSessionTest {
    private val first = question(id = 1)
    private val second = question(id = 2)
    private val session = ExerciseSession(queue = listOf(first, second))

    @Test
    fun correctAnswer_movesToNextQuestion() {
        val result = session.next(isCorrect = true)

        assertEquals(second, result.currentQuestion)
        assertEquals(1, result.completedCount)
        assertEquals(0, result.mistakeCount)
    }

    @Test
    fun wrongAnswer_repeatsQuestionLater() {
        val result = session.next(isCorrect = false)

        assertEquals(listOf(second, first), result.queue)
        assertEquals(0, result.completedCount)
        assertEquals(1, result.mistakeCount)
    }

    @Test
    fun allCorrect_finishesSession() {
        val result = session.next(isCorrect = true).next(isCorrect = true)

        assertNull(result.currentQuestion)
        assertEquals(2, result.completedCount)
    }

    private fun question(id: Long) =
        ChoiceQuestion(itemId = id, prompt = "p$id", options = listOf("a", "b"), correctAnswer = "a")
}
