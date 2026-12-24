package com.daglang.core.data.content

import kotlinx.serialization.json.Json

/** Читает content.json и проверяет то, что иначе сломалось бы только на устройстве. */
object ContentParser {
    fun parse(text: String): ContentPack {
        // Неизвестные поля считаются ошибкой, чтобы опечатка в названии не прошла незаметно.
        val pack = Json.decodeFromString<ContentPack>(text)
        validate(pack)
        return pack
    }

    private fun validate(pack: ContentPack) {
        val courses = pack.languages.flatMap { it.courses }
        val units = courses.flatMap { it.units }
        val lessons = units.flatMap { it.lessons }
        val items = lessons.flatMap { it.items }

        requireUniqueIds("language", pack.languages.map { it.id })
        requireUniqueIds("course", courses.map { it.id })
        requireUniqueIds("unit", units.map { it.id })
        requireUniqueIds("lesson", lessons.map { it.id })
        requireUniqueIds("item", items.map { it.id })

        items.forEach { item ->
            require(item.text.isNotBlank() && item.translation.isNotBlank()) {
                "Item ${item.id}: text and translation must not be blank"
            }
        }
    }

    private fun requireUniqueIds(
        kind: String,
        ids: List<Long>,
    ) {
        val duplicates = ids.groupBy { it }.filterValues { it.size > 1 }.keys

        require(duplicates.isEmpty()) { "Duplicate $kind id: $duplicates" }
    }
}
