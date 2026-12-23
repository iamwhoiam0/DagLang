package com.daglang.core.model

import org.junit.Assert.assertEquals
import org.junit.Test

class LanguageTest {
    @Test
    fun createLanguage_shouldPreserveProvidedValues() {
        val language =
            Language(
                id = 1L,
                name = "Lak",
                code = "lbe",
                writingInfo = "Cyrillic",
            )

        assertEquals(1L, language.id)
        assertEquals("Lak", language.name)
        assertEquals("lbe", language.code)
        assertEquals("Cyrillic", language.writingInfo)
    }
}
