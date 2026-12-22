package com.bellfamily.bastischool

import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.learning.schoolskills.SchoolSkillsContent
import org.junit.Assert.*
import org.junit.Test
import java.io.File

class TogetherTest {
    @Test fun fiveBoundedCardsReuseCanonicalArtWordsAndAllFiveHelpfulPhrases() {
        assertEquals(listOf("move", "dress", "pack", "tidy", "turns"), TogetherContent.cards.map { it.key })
        assertEquals(SchoolSkillsContent.phrases.map { it.id }.toSet(), TogetherContent.cards.map { it.phrase }.toSet())
        assertSame(SchoolSkillsContent.phrases, TogetherContent.phrases)
        TogetherContent.cards.forEach { card ->
            assertTrue(File("src/main/assets", card.artwork).isFile)
            assertSame(SchoolSkillsContent.phrase(card.phrase), TogetherContent.phrase(card.phrase))
            for (lang in ContentLanguage.entries) for (text in listOf(card.title, card.pictureLabel, card.invitation, card.model)) {
                assertTrue(text.display[lang].isNotBlank()); assertTrue(text.speech[lang].isNotBlank())
            }
        }
        assertEquals(SchoolStartContent.word(ContentId("school.book")).together, TogetherContent.card("pack").invitation)
        assertEquals(DressingContent.sentence(ContentId("clothing.sock")), TogetherContent.card("dress").model)
    }
    @Test fun breakAndReturnKeepExactCardPhraseAndModelAndDoNotRequireFinishingOrSpeaking() {
        for (card in TogetherContent.cards) for (phrase in TogetherContent.phrases) {
            val s = TogetherState(card.key, phrase.id, modelRevealed = true)
            val paused = TogetherFlow.reduce(s, TogetherFlow.Action.Pause)
            assertTrue(paused.paused)
            assertEquals(s, TogetherFlow.reduce(paused, TogetherFlow.Action.Resume))
            for (action in listOf(TogetherFlow.Action.Reveal, TogetherFlow.Action.Hide, TogetherFlow.Action.Next,
                TogetherFlow.Action.Phrase(TogetherContent.phrases.first().id), TogetherFlow.Action.Card("move"), TogetherFlow.Action.Pause))
                assertSame(paused, TogetherFlow.reduce(paused, action))
        }
    }
    @Test fun changingIdeasResetsOnlyTheNewIdeasModelAndDefaultPhraseWhileNextIsOptionalAndCyclic() {
        var s = TogetherState()
        val keys = mutableListOf<String>()
        repeat(5) { keys += s.card; s = TogetherFlow.reduce(s, TogetherFlow.Action.Next) }
        assertEquals(TogetherContent.cards.map { it.key }, keys); assertEquals(TogetherState(), s)
        val shown = TogetherState(modelRevealed = true)
        assertSame(shown, TogetherFlow.reduce(shown, TogetherFlow.Action.Card("move")))
        val next = TogetherFlow.reduce(shown, TogetherFlow.Action.Card("dress"))
        assertFalse(next.modelRevealed); assertEquals(TogetherContent.card("dress").phrase, next.phrase)
        assertSame(shown, TogetherFlow.reduce(shown, TogetherFlow.Action.Card("unknown")))
        assertSame(shown, TogetherFlow.reduce(shown, TogetherFlow.Action.Phrase(ContentId("school_phrase.unknown"))))
    }
    @Test fun everySavedCombinationRestoresInTheActivityAndOptionsAndInvalidNewDataFailsSafely() {
        for (card in TogetherContent.cards) for (phrase in TogetherContent.phrases) for (revealed in listOf(false, true)) for (paused in listOf(false, true)) {
            val state = TogetherState(card.key, phrase.id, revealed, paused)
            val route = ShellNavigation().openSchoolTogether().copy(together = state)
            assertEquals(BackAction.SCHOOL_START_HUB, route.backAction); assertFalse(route.ownsWebSession)
            for (r in listOf(route, route.openOptions())) assertEquals(r, ShellNavigation.restore(r.screen.name, r.optionsOrigin.name, r.mode, null,
                togetherVersion = 1, togetherCard = card.key, togetherPhrase = phrase.id.value, togetherRevealed = revealed, togetherPaused = paused))
            assertEquals(route, route.openOptions().closeOptions())
        }
        assertNull(TogetherFlow.restore(2, "move", "school_phrase.help", false, false))
        assertNull(TogetherFlow.restore(1, "future", "school_phrase.help", false, false))
        assertNull(TogetherFlow.restore(1, "move", "future.phrase", false, false))
        assertEquals(ShellNavigation(recoveryFailed = true), ShellNavigation.restore("SCHOOL_TOGETHER", null, null, null))
        assertEquals(ShellNavigation(), ShellNavigation.restore(null, null, null, null))
        assertEquals(ShellNavigation().openSchoolStart(), ShellNavigation.restore("SCHOOL_START_HUB", null, null, null))
    }
    @Test fun staleOrRepeatedActionsCannotRevealAnotherCardOrAdvanceFromOptions() {
        val route = ShellNavigation().openSchoolTogether(); val old = route.together
        val next = route.updateTogether(old, TogetherFlow.Action.Next)
        assertEquals(next, next.updateTogether(old, TogetherFlow.Action.Next))
        assertEquals(next, next.updateTogether(old, TogetherFlow.Action.Reveal))
        assertEquals(next.openOptions(), next.openOptions().updateTogether(next.together, TogetherFlow.Action.Reveal))
        val paused = next.updateTogether(next.together, TogetherFlow.Action.Pause)
        assertEquals(paused, paused.updateTogether(next.together, TogetherFlow.Action.Resume))
    }
    @Test fun audioIsManualHiddenModelsNeverSpeakAndOffNeverAllocatesAnEngine() {
        for (mode in AudioMode.entries) for (lang in ContentLanguage.entries) {
            val engine = FakeSpeechEngine(); var allocations = 0
            val audio = TogetherAudio(DefaultAudioController({ allocations++; engine }, mode))
            audio.configure(lang, mode)
            for (card in TogetherContent.cards) {
                val hidden = TogetherState(card.key); audio.show(true, hidden)
                val before = engine.spoken.size
                audio.listen(hidden, lang, TogetherAudio.Part.MODEL); assertEquals(before, engine.spoken.size)
                audio.listen(hidden, lang, TogetherAudio.Part.INVITATION)
                audio.listen(hidden, lang, TogetherAudio.Part.PHRASE)
                assertEquals(before + if (mode == AudioMode.OFF) 0 else 2, engine.spoken.size)
                val shown = hidden.copy(modelRevealed = true); audio.show(true, shown)
                val n = engine.spoken.size; audio.listen(hidden, lang, TogetherAudio.Part.MODEL); assertEquals(n, engine.spoken.size)
                audio.listen(shown, lang, TogetherAudio.Part.MODEL)
                if (mode != AudioMode.OFF) {
                    assertEquals(card.model.speech[lang], engine.spoken.last().text)
                    assertEquals(lang, engine.spoken.last().context.language)
                }
                val paused = shown.copy(paused = true); audio.show(true, paused)
                val count = engine.spoken.size
                audio.listen(paused, lang, TogetherAudio.Part.MODEL); audio.listen(paused, lang, TogetherAudio.Part.PHRASE)
                assertEquals(count, engine.spoken.size)
                audio.listen(paused, lang, TogetherAudio.Part.INVITATION)
                if (mode != AudioMode.OFF) assertEquals(TogetherContent.pause.speech[lang], engine.spoken.last().text)
                audio.show(false, null); val stopped = engine.spoken.size
                audio.listen(paused, lang, TogetherAudio.Part.INVITATION); assertEquals(stopped, engine.spoken.size)
                audio.show(true, paused); assertEquals(stopped, engine.spoken.size)
            }
            assertEquals(if (mode == AudioMode.OFF) 0 else 1, allocations); audio.close()
        }
    }
    @Test fun changedLanguageVisibilityAndLateSpeechResultsCannotLeakAcrossCards() {
        val engine = FakeSpeechEngine(); var failed = false
        val audio = TogetherAudio(DefaultAudioController(engine, AudioMode.ALL)) { failed = it }
        val s = TogetherState(); audio.configure(ContentLanguage.ENGLISH, AudioMode.ALL); audio.show(true, s)
        audio.listen(s, ContentLanguage.ENGLISH, TogetherAudio.Part.INVITATION)
        val old = engine.spoken.single().id
        audio.show(true, TogetherState("dress"))
        engine.emit(old, EngineResult.Failed(SpeechFailure.ENGINE_UNAVAILABLE)); assertFalse(failed)
        audio.configure(ContentLanguage.GERMAN, AudioMode.ALL); audio.show(true, s)
        val count = engine.spoken.size; audio.listen(s, ContentLanguage.ENGLISH, TogetherAudio.Part.INVITATION)
        assertEquals(count, engine.spoken.size)
        audio.listen(s, ContentLanguage.GERMAN, TogetherAudio.Part.INVITATION)
        assertEquals(TogetherContent.card("move").invitation.speech.de, engine.spoken.last().text)
        engine.emit(engine.spoken.last().id, EngineResult.Failed(SpeechFailure.ENGINE_UNAVAILABLE)); assertTrue(failed)
        audio.show(false, null); assertFalse(failed); audio.close()
    }
}
