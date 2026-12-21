package com.bellfamily.bastischool.ui.schoolstart

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.audio.android.AndroidSystemSpeechEngine
import com.bellfamily.bastischool.learning.addition.AdditionAudio
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.HearActContent

/** Manual replay only. This companion never observes or records physical actions. */
class HearActViewModel(application: Application) : AndroidViewModel(application) {
    var audioFailed by mutableStateOf(false); private set
    private val audio = AdditionAudio(
        DefaultAudioController({ AndroidSystemSpeechEngine(application) }, AudioMode.OFF),
        status = { audioFailed = it is SpeechResult.Failed }
    )
    private var mode = AudioMode.OFF
    private var visible = false
    private var selected: ContentId? = null

    fun configure(value: String) {
        val next = when (value) { "all" -> AudioMode.ALL; "questions" -> AudioMode.QUESTIONS; else -> AudioMode.OFF }
        if (next != mode) { mode = next; audio.mode(next) }
    }
    fun show(value: Boolean, id: ContentId?) {
        if (visible != value || selected != id) {
            visible = value
            selected = id
            audio.visible(value)
        }
    }
    fun listen(expected: ContentId, language: ContentLanguage) {
        if (!visible || selected != expected) return
        audio.option("hear-act-direction", expected, language, HearActContent.companion(expected).action.instruction)
    }
    fun cancel() = audio.cancel()
    override fun onCleared() { audio.close(); super.onCleared() }
}
