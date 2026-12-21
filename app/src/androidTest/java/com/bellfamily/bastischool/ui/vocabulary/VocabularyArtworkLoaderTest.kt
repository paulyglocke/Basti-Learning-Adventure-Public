package com.bellfamily.bastischool.ui.vocabulary

import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.IOException

class VocabularyArtworkLoaderTest {
    @Test fun explicitRetryReopensFailuresAndKeepsSuccessfulBitmaps() {
        val assets=InstrumentationRegistry.getInstrumentation().targetContext.assets
        val failed=VocabularyArtwork.paths.keys.take(2).toSet();var recover=false
        val reads=mutableMapOf<String,Int>()
        val loader=VocabularyArtworkLoader { path ->
            reads[path]=(reads[path]?:0)+1
            if(!recover && path==VocabularyArtwork.paths.getValue(failed.first()))throw IOException("Missing")
            if(!recover && path==VocabularyArtwork.paths.getValue(failed.last()))ByteArrayInputStream(byteArrayOf(1,2,3)) else assets.open(path)
        }
        val before=loader.load();assertTrue(failed.none {it in before})
        assertSame(before,loader.load());val oldReads=reads.toMap()
        recover=true;val after=loader.load(retryFailures=true)
        assertEquals(VocabularyArtwork.paths.keys,after.keys)
        before.forEach {(id,bitmap)->assertSame(bitmap,after[id]);assertEquals(oldReads[VocabularyArtwork.paths[id]],reads[VocabularyArtwork.paths[id]])}
        failed.forEach {assertEquals(oldReads.getValue(VocabularyArtwork.paths.getValue(it))+2,reads[VocabularyArtwork.paths[it]])}
    }
    @Test fun allImagesDecodeOnceAtBoundedSizeAndReuseTheSameCache() {
        val assets = InstrumentationRegistry.getInstrumentation().targetContext.assets
        var reads = 0
        val loader = VocabularyArtworkLoader { reads++; assets.open(it) }
        val images = loader.load()
        assertEquals(VocabularyArtwork.paths.keys, images.keys)
        images.values.forEach { assertTrue(it.width in 1..384 && it.height in 1..384) }
        assertSame(images, loader.load())
        assertEquals(VocabularyArtwork.paths.size * 2, reads)
    }

    @Test fun missingAndCorruptImagesAreIsolatedAndCachedWithoutReplacingThemWithOtherAnimals() {
        val assets = InstrumentationRegistry.getInstrumentation().targetContext.assets
        var reads = 0
        val loader = VocabularyArtworkLoader { path ->
            reads++
            when(path) {
                VocabularyArtwork.paths.values.first() -> throw IOException("Missing")
                VocabularyArtwork.paths.values.last() -> ByteArrayInputStream(byteArrayOf(1, 2, 3))
                else -> assets.open(path)
            }
        }
        val images = loader.load()
        assertEquals(VocabularyArtwork.paths.keys.drop(1).dropLast(1).toSet(), images.keys)
        assertSame(images, loader.load())
        assertEquals((VocabularyArtwork.paths.size - 2) * 2 + 2, reads)
    }
}
