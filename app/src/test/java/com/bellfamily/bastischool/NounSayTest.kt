package com.bellfamily.bastischool

import com.bellfamily.bastischool.learning.grammar.*
import com.bellfamily.bastischool.learning.models.*
import org.junit.Assert.*
import org.junit.Test

class NounSayTest {
    @Test fun eachEverydayWordGoesFromOneToManyWithAnOptionalHiddenModel() {
        for(word in NounNumberContent.words) for(count in 2..3) {
            val first = NounSayState(word.vocabulary, count)
            assertEquals(1, first.group.count); assertFalse(first.revealed)
            assertEquals(word.group(1).id, first.group.id)
            val shown = NounSay.reduce(first, NounSay.Action.Reveal)
            assertTrue(shown.revealed); assertEquals(first, NounSay.reduce(shown, NounSay.Action.Hide))
            val many = NounSay.reduce(first, NounSay.Action.Next)
            assertEquals(NounSayPhase.MANY, many.phase); assertEquals(word.group(count).id, many.group.id); assertFalse(many.revealed)
            assertEquals(many, NounSay.reduce(shown, NounSay.Action.Next))
            val next = NounSay.reduce(NounSay.reduce(many, NounSay.Action.Reveal), NounSay.Action.Next)
            assertEquals(NounSayPhase.ONE, next.phase); assertFalse(next.revealed); assertNotEquals(word.vocabulary, next.vocabulary)
            assertEquals(count, next.pluralCount)
        }
    }
    @Test fun wordAndGroupChangesResetTheModelAndInvalidTargetsAreRejected() {
        val shown = NounSayState(ContentId("school.book"), 2, NounSayPhase.MANY, true)
        assertEquals(NounSayState(ContentId("food.apple"), 2), NounSay.reduce(shown, NounSay.Action.Word(ContentId("food.apple"))))
        assertEquals(NounSayState(ContentId("school.book"), 3), NounSay.reduce(shown, NounSay.Action.Count(3)))
        assertThrows(IllegalArgumentException::class.java) { NounSayState(ContentId("food.water")) }
        assertThrows(IllegalArgumentException::class.java) { NounSayState(pluralCount=1) }
        assertThrows(IllegalArgumentException::class.java) { NounSayState(pluralCount=4) }
    }
    @Test fun unrevealedSemanticsProvideVisualFactsWithoutTheTargetPhrase() {
        for(word in NounNumberContent.words) for(count in 2..3) for(phase in NounSayPhase.entries) {
            val s = NounSayState(word.vocabulary, count, phase)
            for(language in ContentLanguage.entries) {
                val description = s.pictureDescription.display[language]
                assertTrue(description.contains(s.group.count.toString()))
                assertTrue(description.contains(word.item.text.display[language]))
                assertFalse(description.lowercase().contains(s.group.text.display[language].lowercase()))
                assertFalse(NounSay.question.speech[language].contains(s.group.text.speech[language]))
            }
        }
    }
    @Test fun shellRestoresPhaseAndRevealInOptionsWithoutChangingOtherSavedModes() {
        for(word in NounNumberContent.words) for(count in 2..3) for(phase in NounSayPhase.entries) for(revealed in listOf(false,true)) {
            val say = ShellNavigation().openNounNumber().copy(nounNumberWord=word.vocabulary.value, nounNumberCount=count)
                .openNounSay().copy(nounSayPhase=phase, nounSayRevealed=revealed)
            assertEquals(BackAction.NOUN_NUMBER_LEARN, say.backAction)
            assertEquals(say, say.openOptions().closeOptions())
            for(route in listOf(say,say.openOptions())) assertEquals(route, ShellNavigation.restore(route.screen.name,
                route.optionsOrigin.name, route.mode, null, nounNumberWord=route.nounNumberWord, nounNumberCount=route.nounNumberCount,
                nounSayPhase=route.nounSayPhase.key, nounSayRevealed=route.nounSayRevealed))
        }
        assertEquals(ShellNavigation(),ShellNavigation.restore("HOME",null,null,null))
        for(phase in listOf(null,"", "other", "x".repeat(500))) assertTrue(ShellNavigation.restore("OPTIONS","NOUN_NUMBER_SAY","verbs",null,
            nounNumberWord="food.banana",nounSayPhase=phase,nounSayRevealed=true).recoveryFailed)
    }
    @Test fun staleOrRepeatedButtonsCannotAdvanceOrRevealAnotherPicture() {
        val route = ShellNavigation().openNounSay(); val first = route.nounSayState
        val next = route.updateNounSay(first,NounSay.Action.Next)
        assertEquals(NounSayPhase.MANY,next.nounSayState.phase)
        assertEquals(next,next.updateNounSay(first,NounSay.Action.Next))
        assertEquals(next,next.updateNounSay(first,NounSay.Action.Reveal))
        assertEquals(route.openOptions(),route.openOptions().updateNounSay(first,NounSay.Action.Next))
        val shown = route.updateNounSay(first,NounSay.Action.Reveal)
        assertEquals(shown,shown.updateNounSay(first,NounSay.Action.Reveal))
    }
}
