package com.daglang.core.data.datasource

import com.daglang.core.model.learningitem.LearningItem

/**
 * Источник данных для получения учебных элементов.
 */
interface LearningItemDataSource {

    /**
     * Получает учебный элемент по его идентификатору.
     *
     * @param itemId идентификатор учебного элемента.
     * @return учебный элемент или null, если он не найден.
     */
    suspend fun getLearningItemById(itemId: Long): LearningItem?

    /**
     * Получает учебные элементы определённого урока.
     *
     * @param lessonId идентификатор урока.
     * @return список учебных элементов.
     */
    suspend fun getLearningItemsByLessonId(lessonId: Long): List<LearningItem>
}
