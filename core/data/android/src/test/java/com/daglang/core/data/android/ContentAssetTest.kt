package com.daglang.core.data.android

import com.daglang.core.data.content.ContentParser
import org.junit.Test
import java.io.File

/** Ловит ошибки в content.json до запуска на устройстве. */
class ContentAssetTest {
    @Test
    fun contentFile_isValid() {
        ContentParser.parse(File("src/main/assets/content.json").readText())
    }
}
