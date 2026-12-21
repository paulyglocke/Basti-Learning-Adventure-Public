package com.bellfamily.bastischool.ui.schoolstart

import android.app.Application
import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.ImageBitmap
import androidx.lifecycle.AndroidViewModel
import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.audio.android.AndroidSystemSpeechEngine
import com.bellfamily.bastischool.learning.addition.AdditionAudio
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.ui.common.BundledArtworkCache
import java.util.concurrent.Executors

/** Owns media only; the shell owns browsing state. No journal or progress writes. */
class SchoolStartViewModel @JvmOverloads constructor(application: Application,
    engineFactory: () -> SpeechEngine = { AndroidSystemSpeechEngine(application) }) : AndroidViewModel(application) {
    var images by mutableStateOf<Map<ContentId, ImageBitmap>>(emptyMap()); private set
    var artworkBusy by mutableStateOf(false); private set
    var artworkFailed by mutableStateOf(false); private set
    var audioFailed by mutableStateOf(false); private set
    private val worker = Executors.newSingleThreadExecutor()
    private val main = Handler(Looper.getMainLooper())
    private val audio = AdditionAudio(DefaultAudioController(engineFactory, AudioMode.OFF), {audioFailed=it is SpeechResult.Failed})
    private var language = ContentLanguage.ENGLISH
    private var visible = false
    private var closed = false
    private var displayed: SchoolStartState? = null
    private var audioMode = AudioMode.OFF
    fun configure(lang: String, mode: String) {
        val nextLanguage = if(lang=="de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        val nextMode = when(mode) {"all"->AudioMode.ALL; "questions"->AudioMode.QUESTIONS; else->AudioMode.OFF}
        if(language != nextLanguage || audioMode != nextMode) {
            language=nextLanguage; audioMode=nextMode; audio.mode(nextMode)
        }
    }
    fun show(value: Boolean, state: SchoolStartState?) {
        if(value != visible || state != displayed) { visible=value; displayed=state; audio.visible(value) }
        if(value && images.isEmpty() && !artworkBusy && !artworkFailed) retryArtwork()
    }
    fun retryArtwork() {
        if(closed || artworkBusy) return
        artworkBusy=true
        worker.execute {
            val loaded=SchoolStartContent.words.mapNotNull {word ->
                BundledArtworkCache.load(getApplication<Application>().assets, requireNotNull(word.item.artwork), 384)?.let {word.id to it}
            }.toMap()
            main.post {if(!closed) {images=loaded; artworkBusy=false; artworkFailed=loaded.size!=SchoolStartContent.words.size}}
        }
    }
    fun instruction(expected: SchoolStartState, automatic: Boolean = false) {
        // A fresh explicit entry can speak before decoding finishes; never queue a load callback.
        if(!current(expected)) return
        audio.effects(SessionId("school-start:${expected.pack}:${expected.word.value}:${expected.stage.key}"), language,
            listOf(SessionEffect.Narrate(SchoolStartContent.instruction(expected), NarrationKind.INSTRUCTION,
                if(automatic) SpeechTrigger.AUTOMATIC else SpeechTrigger.REPLAY)))
    }
    fun model(expected: SchoolStartState) {
        if(!ready(expected) || expected.stage == SchoolStartStage.TOGETHER ||
            expected.stage == SchoolStartStage.SAY && !expected.revealed) return
        audio.option("school-start:${expected.pack}", expected.word, language, SchoolStartContent.word(expected.word).model)
    }
    private fun current(expected: SchoolStartState) = !closed && visible && displayed == expected
    private fun ready(expected: SchoolStartState) = current(expected) && expected.word in images
    fun cancel() = audio.cancel()
    override fun onCleared() {closed=true; audio.close(); worker.shutdown(); super.onCleared()}
}
