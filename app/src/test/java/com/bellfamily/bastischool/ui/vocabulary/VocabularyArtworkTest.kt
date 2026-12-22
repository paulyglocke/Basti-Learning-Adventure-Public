package com.bellfamily.bastischool.ui.vocabulary

import com.bellfamily.bastischool.learning.models.ContentId
import com.bellfamily.bastischool.learning.vocabulary.VocabularyContent
import org.junit.Assert.*
import org.junit.Test
import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder

class VocabularyArtworkTest {
    @Test fun allSixSemanticItemsResolveToDistinctCanonicalPngs() {
        val animals = VocabularyArtwork.paths.filterKeys { it.value.startsWith("animal.") }
        assertEquals(VocabularyContent.items.map { it.id }.toSet(), animals.keys)
        assertEquals(6, animals.values.toSet().size)
        animals.forEach { (id, path) ->
            assertEquals("Animals/canonical/${id.value.substringAfter('.')}.png", path)
            val bytes = File("src/main/assets", path).readBytes()
            assertArrayEquals(byteArrayOf(-119,80,78,71,13,10,26,10), bytes.copyOfRange(0,8))
            assertEquals("IHDR", String(bytes.copyOfRange(12,16), Charsets.US_ASCII))
            assertTrue(ByteBuffer.wrap(bytes,16,4).int > 0 && ByteBuffer.wrap(bytes,20,4).int > 0)
            assertEquals(6, bytes[25].toInt()) // RGBA; Android decode is tested on the emulator.
        }
        assertNull(VocabularyArtwork.paths[ContentId("animal.unknown")])
    }

    @Test fun everyRegisteredWordHasDistinctBundledArtwork() {
        assertEquals(VocabularyArtwork.paths.size, VocabularyArtwork.paths.values.toSet().size)
        VocabularyArtwork.paths.forEach { (id, path) ->
            assertEquals(id, VocabularyContent.item(id).id)
            val bytes = File("src/main/assets", path).readBytes()
            assertTrue("Empty artwork: $path", bytes.size > 24)
            if (path.endsWith(".png")) {
                assertArrayEquals(byteArrayOf(-119,80,78,71,13,10,26,10), bytes.copyOfRange(0,8))
                assertTrue(ByteBuffer.wrap(bytes,16,4).int > 0 && ByteBuffer.wrap(bytes,20,4).int > 0)
            } else if (path.endsWith(".webp")) {
                assertEquals("RIFF", String(bytes.copyOfRange(0, 4), Charsets.US_ASCII))
                assertEquals("WEBP", String(bytes.copyOfRange(8, 12), Charsets.US_ASCII))
                assertEquals(bytes.size - 8, ByteBuffer.wrap(bytes, 4, 4).order(ByteOrder.LITTLE_ENDIAN).int)
                assertTrue(String(bytes.copyOfRange(12, 16), Charsets.US_ASCII) in setOf("VP8 ", "VP8L", "VP8X"))
            } else {
                assertTrue("Unsupported artwork: $path", path.endsWith(".jpg"))
                assertArrayEquals(byteArrayOf(-1,-40), bytes.copyOfRange(0,2))
                assertArrayEquals(byteArrayOf(-1,-39), bytes.takeLast(2).toByteArray())
            }
        }
    }

    @Test fun existingCelebrationConsumersAgreeOnTheSameCanonicalAssets() {
        com.bellfamily.bastischool.ui.common.CelebrationState.artwork.forEach { (id, path) ->
            assertEquals(path, VocabularyArtwork.paths[id])
        }
    }
}
