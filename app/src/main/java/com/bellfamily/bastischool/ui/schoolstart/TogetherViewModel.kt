package com.bellfamily.bastischool.ui.schoolstart

import android.app.Application
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel
import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.audio.android.AndroidSystemSpeechEngine
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.schoolstart.*

/** Media ownership only. Browsing lives in the shell's saved task; no progress API. */
class TogetherViewModel @JvmOverloads constructor(application: Application,
    engineFactory: () -> SpeechEngine = { AndroidSystemSpeechEngine(application) }) : AndroidViewModel(application) {
    var audioFailed by mutableStateOf(false); private set
    private val audio = TogetherAudio(DefaultAudioController(engineFactory, AudioMode.OFF)) { audioFailed = it }
    fun configure(lang: String, mode: String) = audio.configure(
        if (lang == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
        when (mode) { "all" -> AudioMode.ALL; "questions" -> AudioMode.QUESTIONS; else -> AudioMode.OFF })
    fun show(visible: Boolean, state: TogetherState?) = audio.show(visible, state)
    fun listen(expected: TogetherState, language: ContentLanguage, part: TogetherAudio.Part) = audio.listen(expected, language, part)
    fun cancel() = audio.cancel()
    override fun onCleared() { audio.close(); super.onCleared() }
}
