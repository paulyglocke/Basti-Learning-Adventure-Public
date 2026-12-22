package com.bellfamily.bastischool

import android.app.Application
import androidx.lifecycle.ViewModelStore
import androidx.test.platform.app.InstrumentationRegistry
import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.ui.schoolstart.TogetherViewModel
import org.junit.Assert.*
import org.junit.Test

class TogetherOwnerTest {
    private class Engine: SpeechEngine {
        override val readiness = EngineReadiness.READY
        override var onReadinessChanged: ((EngineReadiness) -> Unit)? = null
        val spoken = mutableListOf<EngineSpeechRequest>()
        var pending: ((EngineResult) -> Unit)? = null
        var closed = false
        override fun speak(request: EngineSpeechRequest, result: (EngineResult) -> Unit) { spoken += request; pending = result }
        override fun stop() {}
        override fun close() { closed = true }
    }
    @Test fun hiddenModelsOffRestorationAndLateCallbacksStaySilentWithoutAnyFileWrites() {
        val i = InstrumentationRegistry.getInstrumentation(); val app = i.targetContext.applicationContext as Application
        fun files() = app.noBackupFilesDir.walkTopDown().filter { it.isFile }
            .associate { it.relativeTo(app.noBackupFilesDir).path to it.readBytes().toList() }
        val before = files()
        for (language in ContentLanguage.entries) for (mode in listOf("all", "questions", "off")) {
            val store = ViewModelStore(); val engine = Engine(); var allocations = 0
            i.runOnMainSync {
                val vm = TogetherViewModel(app) { allocations++; engine }; store.put("together", vm)
                try {
                    vm.configure(if (language == ContentLanguage.GERMAN) "de" else "en", mode)
                    for (card in TogetherContent.cards) {
                        val hidden = TogetherState(card.key); vm.show(true, hidden)
                        val initial = engine.spoken.size
                        vm.listen(hidden, language, TogetherAudio.Part.MODEL); assertEquals(initial, engine.spoken.size)
                        vm.listen(hidden, language, TogetherAudio.Part.INVITATION)
                        assertEquals(initial + if (mode == "off") 0 else 1, engine.spoken.size)
                        val shown = hidden.copy(modelRevealed = true); vm.show(true, shown)
                        val count = engine.spoken.size; vm.listen(hidden, language, TogetherAudio.Part.MODEL); assertEquals(count, engine.spoken.size)
                        vm.listen(shown, language, TogetherAudio.Part.MODEL)
                        if (mode != "off") assertEquals(card.model.speech[language], engine.spoken.last().text)
                        val late = engine.pending
                        vm.show(false, null); late?.invoke(EngineResult.Failed(SpeechFailure.ENGINE_UNAVAILABLE)); assertFalse(vm.audioFailed)
                        val stopped = engine.spoken.size; vm.show(true, shown); assertEquals(stopped, engine.spoken.size)
                        vm.configure(if (language == ContentLanguage.GERMAN) "en" else "de", mode)
                        vm.listen(shown, language, TogetherAudio.Part.MODEL); assertEquals(stopped, engine.spoken.size)
                        vm.configure(if (language == ContentLanguage.GERMAN) "de" else "en", mode)
                    }
                    assertEquals(if (mode == "off") 0 else 1, allocations)
                } finally { store.clear() }
                assertEquals(mode != "off", engine.closed)
            }
        }
        assertEquals(before, files())
    }
}
