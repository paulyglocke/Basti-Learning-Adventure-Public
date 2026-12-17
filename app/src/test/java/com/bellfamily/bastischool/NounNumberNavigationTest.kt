package com.bellfamily.bastischool

import com.bellfamily.bastischool.learning.grammar.NounNumberContent
import com.bellfamily.bastischool.ui.home.*
import org.junit.Assert.*
import org.junit.Test

class NounNumberNavigationTest {
    @Test fun wordsEntryOptionsAndExploreSelectionRestoreExactly() {
        val entry = homeActivity("nounNumber").homeDestination()
        assertEquals(HomeCategory.WORDS, homeCategory("nounNumber"))
        assertEquals(ShellScreen.NOUN_NUMBER_LEARN, entry.screen)
        assertEquals(BackAction.NATIVE_HOME, entry.backAction)
        for(word in NounNumberContent.words) for(count in 2..3) for(screen in listOf(ShellScreen.NOUN_NUMBER_LEARN, ShellScreen.NOUN_NUMBER_PRACTICE)) {
            val route = entry.copy(screen=screen, nounNumberWord=word.vocabulary.value, nounNumberCount=count)
            assertEquals(route, route.openOptions().closeOptions())
            for(r in listOf(route, route.openOptions())) assertEquals(r,
                ShellNavigation.restore(r.screen.name, r.optionsOrigin.name, r.mode, null, nounNumberWord=r.nounNumberWord, nounNumberCount=r.nounNumberCount))
        }
        assertEquals(BackAction.NOUN_NUMBER_LEARN, entry.copy(screen=ShellScreen.NOUN_NUMBER_PRACTICE).backAction)
    }
    @Test fun invalidNounsAndCountsRecoverHomeWithoutInventingAGroup() {
        for(word in listOf(null, "food.water", "animal.dinosaur", "", "x".repeat(500)))
            assertTrue(ShellNavigation.restore("NOUN_NUMBER_LEARN", "HOME", "verbs", null, nounNumberWord=word).recoveryFailed)
        for(count in listOf(-1, 0, 1, 4, 100)) assertTrue(ShellNavigation.restore("OPTIONS", "NOUN_NUMBER_PRACTICE", "verbs", null,
            nounNumberWord="food.banana", nounNumberCount=count).recoveryFailed)
    }
}
