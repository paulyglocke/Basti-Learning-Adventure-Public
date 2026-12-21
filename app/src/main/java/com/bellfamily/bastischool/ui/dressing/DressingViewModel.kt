package com.bellfamily.bastischool.ui.dressing

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.audio.android.AndroidSystemSpeechEngine
import com.bellfamily.bastischool.learning.addition.AdditionAudio
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.DressingContent

/** Manual sentence playback only. Trying the clothing is adult-led and never scored. */
class DressingViewModel(application: Application) : AndroidViewModel(application) {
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
    fun show(value: Boolean, word: ContentId?) {
        if (visible != value || selected != word) {
            visible = value
            selected = word
            audio.visible(value)
        }
    }
    fun listen(expected: ContentId, language: ContentLanguage) {
        if (!visible || selected != expected) return
        audio.option("school-dressing", expected, language, DressingContent.sentence(expected))
    }
    fun cancel() = audio.cancel()
    override fun onCleared() { audio.close(); super.onCleared() }
}
