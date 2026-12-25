package com.daglang.ui.state

import com.daglang.core.model.exercise.ChoiceQuestion
import com.daglang.core.model.exercise.ExerciseSession
import com.daglang.core.model.exercise.NewWord
import com.daglang.core.model.exercise.SentenceTask

sealed interface LessonUiState {
    data object Loading : LessonUiState

    data object Empty : LessonUiState

    data class Exercise(
        val session: ExerciseSession,
        val selectedOption: String? = null,
        val pickedWords: List<Int> = emptyList(),
        val isSentenceChecked: Boolean = false,
    ) : LessonUiState {
        /** Ответ дан: выбран вариант или проверено предложение. */
        val isAnswered: Boolean get() = isCorrect != null

        /** Предложение можно проверить, когда расставлены все слова. */
        val canCheckSentence: Boolean
            get() {
                val step = session.currentStep
                return step is SentenceTask && pickedWords.size == step.words.size
            }

        /** null, пока на задание не ответили. Знакомство со словом всегда верно. */
        val isCorrect: Boolean?
            get() =
                when (val step = session.currentStep) {
                    is NewWord -> true
                    is ChoiceQuestion -> selectedOption?.let { it == step.correctAnswer }
                    is SentenceTask -> step.isCorrect(pickedWords).takeIf { isSentenceChecked }
                    null -> null
                }
    }

    data class Finished(
        val mistakeCount: Int,
        /** null, если прогресс не удалось сохранить. */
        val earnedXp: Int?,
        val isReview: Boolean,
    ) : LessonUiState

    data class Error(
        val message: String,
    ) : LessonUiState
}
