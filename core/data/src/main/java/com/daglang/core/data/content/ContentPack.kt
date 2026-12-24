package com.daglang.core.data.content

import com.daglang.core.model.learningitem.ContentStatus
import com.daglang.core.model.learningitem.ItemType
import kotlinx.serialization.Serializable

/** Структура файла content.json. Порядок элементов в массивах задаёт порядок на экране. */
@Serializable
data class ContentPack(
    val languages: List<LanguageContent>,
)

@Serializable
data class LanguageContent(
    val id: Long,
    val name: String,
    val code: String,
    val writingInfo: String,
    val courses: List<CourseContent>,
)

@Serializable
data class CourseContent(
    val id: Long,
    val name: String,
    val description: String = "",
    val units: List<UnitContent>,
)

@Serializable
data class UnitContent(
    val id: Long,
    val name: String,
    val description: String = "",
    val lessons: List<LessonContent>,
)

@Serializable
data class LessonContent(
    val id: Long,
    val name: String,
    val durationMinutes: Int,
    val items: List<ItemContent>,
)

@Serializable
data class ItemContent(
    val id: Long,
    val type: ItemType,
    val text: String,
    val translation: String,
    val status: ContentStatus,
    val source: String = "Test data",
    val example: ExampleContent? = null,
)

@Serializable
data class ExampleContent(
    val text: String,
    val translation: String,
)
