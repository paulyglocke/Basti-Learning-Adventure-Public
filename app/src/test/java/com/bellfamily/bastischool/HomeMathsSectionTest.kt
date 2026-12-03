package com.bellfamily.bastischool

import com.bellfamily.bastischool.ui.home.*
import org.junit.Assert.*
import org.junit.Test

class HomeMathsSectionTest {
    @Test fun sectionsPartitionEveryExistingMathsEntryWithoutNewRoutes() {
        val expected=listOf(
            listOf("count","subitising","quantityMatch","compareQuantity","numberOrder"),
            listOf("countingTray","buildFive","buildTen","makeFive","quantityChange","conservation"),
            listOf("numberStories","addTogether","subtraction","math","addChallenge","mixedAddition"),
            listOf("patternBuilder","lengthComparison","lengthOrder"))
        assertEquals(expected,HomeMathsSection.entries.map{it.activityIds})
        val ids=HomeMathsSection.entries.flatMap{it.activityIds}
        assertEquals(20,ids.size)
        assertEquals(20,ids.distinct().size)
        assertEquals(HomeCategory.MATHS.activityIds.toSet(),ids.toSet())
        ids.forEach { id ->
            assertEquals(HomeCategory.MATHS,homeCategory(id))
        }
        assertEquals(setOf("count","math"),ids.filter{homeActivity(it).homeDestination().screen==ShellScreen.WEB}.toSet())
        assertTrue(validHomePage("category:MATHS"))
        assertFalse(validHomePage("maths:BUILD"))
    }
}
