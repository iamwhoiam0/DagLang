package com.daglang.core.domain.repository

import com.daglang.core.model.learningitem.LearningItem

/**
 * Репозиторий для получения учебных элементов,
 * доступных в процессе обучения.
 */
interface LearningItemRepository {

    /**
     * Получает опубликованный учебный элемент по его уникальному идентификатору.
     *
     * @param itemId уникальный идентификатор учебного элемента.
     * @return учебный элемент, если он существует и опубликован, иначе null.
     */
    suspend fun getLearningItemById(itemId: Long): LearningItem?

    /**
     * Получает все опубликованные учебные элементы, относящиеся к уроку.
     *
     * @param lessonId уникальный идентификатор урока.
     * @return список опубликованных учебных элементов. Пустой, если элементы не найдены.
     */
    suspend fun getLearningItemsByLessonId(lessonId: Long): List<LearningItem>
}
