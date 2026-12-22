package com.bellfamily.bastischool.learning.schoolstart

import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.learning.models.*

/** Manual listening only; revealing a model and returning from a break are silent. */
class TogetherAudio(private val controller: AudioController, private val failed: (Boolean) -> Unit = {}) {
    enum class Part { INVITATION, MODEL, PHRASE }
    private val owner = SpeechOwner("native-school-together")
    private var displayed: TogetherState? = null
    private var language = ContentLanguage.ENGLISH
    private var visible = false
    private var mode = AudioMode.OFF
    private var epoch = 0L
    fun configure(lang: ContentLanguage, next: AudioMode) {
        if (language != lang || mode != next) { language = lang; mode = next; controller.setMode(next); cancel() }
    }
    fun show(value: Boolean, state: TogetherState?) {
        if (visible != value || displayed != state) { visible = value; displayed = state; cancel() }
    }
    fun listen(expected: TogetherState, expectedLanguage: ContentLanguage, part: Part) {
        if (!visible || displayed != expected || language != expectedLanguage) return
        val text = when (part) {
            Part.INVITATION -> if (expected.paused) TogetherContent.pause else TogetherContent.card(expected.card).invitation
            Part.MODEL -> if (expected.paused || !expected.modelRevealed) return else TogetherContent.card(expected.card).model
            Part.PHRASE -> if (expected.paused) return else TogetherContent.phrase(expected.phrase).text
        }
        cancel(); val ticket = epoch
        val context = controller.openContext(owner, SpeechSessionId("school-together:${expected.card}:${part.name}"), language)
        controller.speak(SpeechRequest.fromContent(context, text, SpeechKind.EXPLANATION, SpeechTrigger.MANUAL)) {
            if (visible && ticket == epoch) failed(it.result is SpeechResult.Failed)
        }
    }
    fun cancel() { epoch++; controller.cancelOwner(owner); failed(false) }
    fun close() { visible = false; displayed = null; cancel(); controller.close() }
}
