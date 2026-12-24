package com.daglang.core.model.exercise

/** Собрать предложение из слов. [words] перемешаны, [answer] задаёт верный порядок. */
data class SentenceTask(
    override val itemId: Long,
    val prompt: String,
    val words: List<String>,
    val answer: List<String>,
) : LessonStep {
    /** Сравниваются сами слова, поэтому одинаковые слова взаимозаменяемы. */
    fun isCorrect(pickedIndices: List<Int>): Boolean = pickedIndices.map { words[it] } == answer
}
