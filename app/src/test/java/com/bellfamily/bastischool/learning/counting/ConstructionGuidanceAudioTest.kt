package com.bellfamily.bastischool.learning.counting

import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.learning.bonds.*
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.session.*
import org.junit.Assert.*
import org.junit.Test

class ConstructionGuidanceAudioTest {
    @Test fun trayInstructionAndExampleUseRequestedLanguagePolicyAndCancellation() {
        for (language in ContentLanguage.entries) for (mode in AudioMode.entries) {
            val engine = FakeSpeechEngine()
            val audio = CountingTrayAudio(DefaultAudioController(engine, mode))
            val state = CountingTray.start(SessionId("guidance"), RoundLength.FIVE, 1, language)
            audio.visible(true)
            audio.speak(state, SpeechKind.QUESTION)
            audio.speak(state, SpeechKind.QUESTION, true)
            audio.speak(state, SpeechKind.EXPLANATION, true)
            if (mode == AudioMode.OFF) assertTrue(engine.spoken.isEmpty()) else {
                assertEquals(3, engine.spoken.size)
                assertEquals(CountingTray.instruction(state.target).speech[language], engine.spoken[0].text)
                assertEquals(engine.spoken[0].text, engine.spoken[1].text)
                assertEquals(CountingTray.example.speech[language], engine.spoken[2].text)
                assertTrue(engine.spoken.all { it.context.language == language })
                audio.visible(false)
                assertTrue(engine.cancelled.contains(engine.spoken.last().id))
            }
            audio.visible(false)
            val count = engine.spoken.size
            audio.speak(state, SpeechKind.EXPLANATION, true)
            assertEquals(count, engine.spoken.size)
            assertEquals(0, state.placedMask)
            assertEquals(0, state.current.attempts)
            var next = state
            repeat(state.target) { next = CountingTray.reduce(next, CountingTray.Action.Toggle(it)) }
            next = CountingTray.reduce(CountingTray.reduce(next, CountingTray.Action.Check), CountingTray.Action.Next)
            audio.visible(true)
            audio.speak(next, SpeechKind.QUESTION)
            if (mode != AudioMode.OFF) assertEquals(CountingTray.prompt(next.target).speech[language], engine.spoken.last().text)
            audio.speak(next, SpeechKind.QUESTION, true)
            if (mode != AudioMode.OFF) assertEquals(CountingTray.instruction(next.target).speech[language], engine.spoken.last().text)
            audio.close()
        }
    }

    @Test fun bothEggExamplesMatchTheirQuantitiesAndReplayKeepsCurrentTask() {
        for (level in BondLevel.entries) for (language in ContentLanguage.entries) for (mode in AudioMode.entries) {
            val engine = FakeSpeechEngine()
            val audio = NumberBondsAudio(DefaultAudioController(engine, mode))
            val state = NumberBonds.start(SessionId("egg-guidance"), level, RoundLength.FIVE, 1, language)
            audio.visible(true)
            audio.speak(state, SpeechKind.QUESTION)
            audio.speak(state, SpeechKind.EXPLANATION, true)
            audio.speak(state, SpeechKind.QUESTION, true)
            if (mode == AudioMode.OFF) assertTrue(engine.spoken.isEmpty()) else {
                assertEquals(NumberBonds.instruction(state.shown, level).speech[language], engine.spoken[0].text)
                assertEquals(NumberBonds.example(level).speech[language], engine.spoken[1].text)
                assertEquals(engine.spoken[0].text, engine.spoken[2].text)
                audio.visible(false)
                assertTrue(engine.cancelled.contains(engine.spoken.last().id))
            }
            assertTrue(NumberBonds.exampleStart(level) in 1 until level.total)
            assertEquals(0, state.addedCount)
            assertEquals(0, state.current.attempts)
            var next = state
            for (slot in state.shown until level.total) next = NumberBonds.reduce(next, NumberBonds.Action.Toggle(slot))
            next = NumberBonds.reduce(NumberBonds.reduce(next, NumberBonds.Action.Check), NumberBonds.Action.Next)
            audio.visible(true)
            audio.speak(next, SpeechKind.QUESTION)
            if (mode != AudioMode.OFF) assertEquals(NumberBonds.prompt(next.shown, level).speech[language], engine.spoken.last().text)
            audio.speak(next, SpeechKind.QUESTION, true)
            if (mode != AudioMode.OFF) assertEquals(NumberBonds.instruction(next.shown, level).speech[language], engine.spoken.last().text)
            audio.close()
        }
    }
}
