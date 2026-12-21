package com.bellfamily.bastischool.learning.schoolstart

import com.bellfamily.bastischool.learning.models.ContentId
import com.bellfamily.bastischool.learning.vocabulary.VocabularyContent
import org.junit.Assert.*
import org.junit.Test
import java.io.File

class DressingContentTest {
    @Test fun clothingMeaningsReuseCanonicalRecordsAndHaveRealPicturesInBothLanguages() {
        assertEquals(listOf("clothing.sock", "clothing.coat", "clothing.hat", "clothing.glove", "clothing.shoe"),
            DressingContent.words.map { it.value })
        for (id in DressingContent.words) {
            val item = DressingContent.word(id)
            assertTrue(item.text.display.en.isNotBlank())
            assertTrue(item.text.display.de.isNotBlank())
            assertTrue(item.example.speech.en.isNotBlank())
            assertTrue(item.example.speech.de.isNotBlank())
            assertTrue(item.findPrompt.speech.en.isNotBlank())
            assertTrue(item.findPrompt.speech.de.isNotBlank())
            assertTrue(File("src/main/assets", item.artwork!!).length() > 100)
        }
        val shoe = VocabularyContent.item(ContentId("clothing.shoe"))
        assertEquals(VocabularyContent.everyday, shoe.category)
        assertEquals("I put on the shoe.", DressingContent.sentence(shoe.id).speech.en)
        assertEquals("Ich ziehe den Schuh an.", DressingContent.sentence(shoe.id).speech.de)
    }
}
