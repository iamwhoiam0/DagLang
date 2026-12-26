package com.daglang.core.domain.usecase.exercise

import com.daglang.core.model.exercise.ChoiceQuestion
import com.daglang.core.model.exercise.NewWord
import com.daglang.core.model.exercise.SentenceTask
import com.daglang.core.model.learningitem.ContentSource
import com.daglang.core.model.learningitem.ContentStatus
import com.daglang.core.model.learningitem.Example
import com.daglang.core.model.learningitem.ItemType
import com.daglang.core.model.learningitem.LearningItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class CreateLessonStepsUseCaseTest {
    private val useCase = CreateLessonStepsUseCase(CreateChoiceQuestionsUseCase())

    @Test
    fun example_becomesSentenceTaskWithoutPunctuation() {
        val task = sentenceTask("Good morning, everyone!")

        assertEquals(listOf("Good", "morning", "everyone"), task.answer)
        assertNotEquals(task.answer, task.words)
    }

    @Test
    fun wordsPickedInAnswerOrder_areCorrect() {
        val task = sentenceTask("I eat an apple.")
        val picked = task.answer.map { task.words.indexOf(it) }

        assertTrue(task.isCorrect(picked))
    }

    @Test
    fun reviewSteps_haveNoNewWordsAndUsePoolForOptions() {
        val word = item("I see it.")
        val other = word.copy(id = 2, translation = "другое")

        val steps = useCase(listOf(word), Random(0), pool = listOf(word, other), withNewWords = false)

        assertTrue(steps.none { it is NewWord })
        assertEquals(
            2,
            steps
                .filterIsInstance<ChoiceQuestion>()
                .single()
                .options.size,
        )
    }

    private fun sentenceTask(sentence: String): SentenceTask =
        useCase(listOf(item(sentence)), Random(0)).filterIsInstance<SentenceTask>().single()

    private fun item(sentence: String) =
        LearningItem(
            id = 1,
            lessonId = 1,
            type = ItemType.WORD,
            sourceText = "word",
            translation = "слово",
            examples = listOf(Example(sentence, "перевод")),
            grammarInfo = null,
            audioVariants = emptyList(),
            contentSource = ContentSource("test", null),
            status = ContentStatus.PUBLISHED,
            reviewRecords = emptyList(),
        )
}
