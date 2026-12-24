package com.daglang.core.data.content

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class ContentParserTest {
    @Test
    fun validContent_isParsed() {
        val pack = ContentParser.parse(content(secondItemId = 2))

        val lesson =
            pack.languages
                .single()
                .courses
                .single()
                .units
                .single()
                .lessons
                .single()
        assertEquals(listOf("a", "b"), lesson.items.map { it.text })
    }

    @Test
    fun duplicateItemId_isRejected() {
        assertThrows(IllegalArgumentException::class.java) {
            ContentParser.parse(content(secondItemId = 1))
        }
    }

    private fun content(secondItemId: Int) =
        """
        {"languages": [{"id": 1, "name": "L", "code": "l", "writingInfo": "w", "courses": [
          {"id": 1, "name": "C", "units": [{"id": 1, "name": "U", "lessons": [
            {"id": 1, "name": "Lesson", "durationMinutes": 5, "items": [
              {"id": 1, "type": "WORD", "text": "a", "translation": "а", "status": "PUBLISHED"},
              {"id": $secondItemId, "type": "WORD", "text": "b", "translation": "б", "status": "DRAFT"}
            ]}
          ]}]}
        ]}]}
        """.trimIndent()
}
