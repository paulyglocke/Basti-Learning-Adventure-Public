package com.bellfamily.bastischool.ui.soundplay

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.audio.android.AndroidSystemSpeechEngine
import com.bellfamily.bastischool.learning.addition.AdditionAudio
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.soundplay.GermanSoundPlayContent
import com.bellfamily.bastischool.learning.soundplay.GermanSoundWord

/** Speech is always requested in German; shell display language cannot alter the target voice. */
class GermanSoundPlayViewModel(application: Application) : AndroidViewModel(application) {
    var audioFailed by mutableStateOf(false); private set
    private val audio = AdditionAudio(
        DefaultAudioController({ AndroidSystemSpeechEngine(application) }, AudioMode.OFF),
        status = { audioFailed = it is SpeechResult.Failed }
    )
    private var visible = false
    private var selected: ContentId? = null
    private var configuredMode = AudioMode.OFF

    fun configure(mode: String) {
        val next = when (mode) { "all" -> AudioMode.ALL; "questions" -> AudioMode.QUESTIONS; else -> AudioMode.OFF }
        if (configuredMode != next) {
            configuredMode = next
            audio.mode(next)
        }
    }
    fun show(value: Boolean, wordId: ContentId?) {
        if (visible != value || selected != wordId) {
            visible = value
            selected = wordId
            audio.visible(value)
        }
    }
    fun listen(expected: ContentId) {
        if (!visible || selected != expected) return
        val word: GermanSoundWord = GermanSoundPlayContent.word(expected)
        audio.option("german-sound-play", expected, ContentLanguage.GERMAN,
            ContentText.plain(word.german, word.german))
    }
    fun cancel() = audio.cancel()
    override fun onCleared() { audio.close(); super.onCleared() }
}
