package com.bellfamily.bastischool.ui.grammar

import android.app.Application
import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.ImageBitmap
import androidx.lifecycle.AndroidViewModel
import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.audio.android.AndroidSystemSpeechEngine
import com.bellfamily.bastischool.learning.addition.AdditionAudio
import com.bellfamily.bastischool.learning.grammar.NounNumberContent
import com.bellfamily.bastischool.learning.grammar.NounSay
import com.bellfamily.bastischool.learning.grammar.NounSayState
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.progress.AtomicProgressStorage
import com.bellfamily.bastischool.learning.progress.android.*
import com.bellfamily.bastischool.learning.session.*
import java.io.File
import java.util.UUID
import java.util.concurrent.Executors
import com.bellfamily.bastischool.ui.common.BundledArtworkCache

/** Explore is unscored. Practice uses the established durable choice journal and audio adapter. */
class NounNumberViewModel @JvmOverloads constructor(application: Application,
    engineFactory: () -> SpeechEngine = { AndroidSystemSpeechEngine(application) }) : AndroidViewModel(application) {
    var state by mutableStateOf<SessionState?>(null); private set
    var busy by mutableStateOf(false); private set
    var saveFailed by mutableStateOf(false); private set
    var audioFailed by mutableStateOf(false); private set
    var images by mutableStateOf<Map<ContentId, ImageBitmap>>(emptyMap()); private set
    var artworkBusy by mutableStateOf(false); private set
    var artworkFailed by mutableStateOf(false); private set
    private val worker = Executors.newSingleThreadExecutor()
    private val main = Handler(Looper.getMainLooper())
    private val host = NounNumberContent.host(AtomicProgressStorage(File(application.noBackupFilesDir, "noun-number-session"), AndroidAtomicCommit),
        AndroidProgressRepository.create(application))
    private val audio = AdditionAudio(DefaultAudioController(engineFactory, AudioMode.OFF), { audioFailed = it is SpeechResult.Failed })
    private var language = ContentLanguage.ENGLISH
    private var mode = AudioMode.OFF
    private var round = RoundLength.FIVE
    private var visible = false
    private var practice = false
    private var closed = false
    private var epoch = 0L
    private fun boundary() { epoch++; audio.cancel() }
    fun configure(lang: String, audioMode: String, count: Int) {
        val nextLanguage = if(lang == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        val nextMode = when(audioMode) { "all" -> AudioMode.ALL; "questions" -> AudioMode.QUESTIONS; else -> AudioMode.OFF }
        round = if(count == 10) RoundLength.TEN else RoundLength.FIVE
        if(nextLanguage != language || nextMode != mode) { language = nextLanguage; mode = nextMode; epoch++; audio.mode(mode) }
        reconcile()
    }
    fun setVisible(value: Boolean, practising: Boolean = false) {
        val leavingToLearn = value && visible && practice && !practising && !busy && !saveFailed && state?.hintAvailable == true
        if(value != visible || practice != practising) { visible = value; practice = practising; epoch++; audio.visible(value) }
        if(value && images.isEmpty() && !artworkBusy && !artworkFailed) retryArtwork()
        if(leavingToLearn) work { host.state?.let { host.dispatch(SessionAction.Hint(it.task.id)) }; emptyList() }
        reconcile()
    }
    fun retryArtwork() {
        if(artworkBusy || closed) return
        artworkBusy = true
        worker.execute {
            val loaded = NounNumberContent.words.mapNotNull { word ->
                BundledArtworkCache.load(getApplication<Application>().assets, requireNotNull(word.item.artwork), 384)?.let { word.vocabulary to it }
            }.toMap()
            main.post { if(!closed) { images = loaded; artworkBusy = false; artworkFailed = loaded.size != NounNumberContent.words.size } }
        }
    }
    private fun reconcile() {
        if(closed || busy || saveFailed || !visible) return
        val lang = language; val count = round
        if(practice && state == null) work { host.open(SessionId(UUID.randomUUID().toString()), count, System.nanoTime(), lang) }
        else if(state != null && state?.language != lang) work { host.dispatch(SessionAction.Language(lang)) }
    }
    private fun ready() = visible && !busy && !saveFailed && !closed
    fun phrase(group: ContentId) {
        if(!ready() || practice) return
        boundary(); audio.option("noun-number-explore", group, language, NounNumberContent.group(group).text)
    }
    fun introduction() {
        if(!ready() || practice) return
        boundary(); audio.option("noun-number-explore", ContentId("noun_number.introduction"), language, NounNumberContent.introduction)
    }
    fun contrast(vocabulary: ContentId, pluralCount: Int) {
        if(!ready() || practice) return
        boundary(); audio.option("noun-number-explore", vocabulary, language, NounNumberContent.contrast(vocabulary, pluralCount))
    }
    fun example(vocabulary: ContentId) {
        if(!ready() || practice) return
        boundary(); audio.option("noun-number-explore", vocabulary, language, NounNumberContent.word(vocabulary).item.example)
    }
    fun cancel() = boundary()
    fun sayQuestion(say: NounSayState, automatic: Boolean = false) {
        if(!ready() || practice) return
        boundary()
        audio.effects(SessionId("noun-number-say:${say.group.id.value}"), language, listOf(SessionEffect.Narrate(
            NounSay.question, NarrationKind.INSTRUCTION, if(automatic) SpeechTrigger.AUTOMATIC else SpeechTrigger.REPLAY)))
    }
    fun sayModel(say: NounSayState) {
        if(!ready() || practice || !say.revealed) return
        boundary(); audio.option("noun-number-say", say.group.id, language, say.group.text)
    }
    fun action(action: SessionAction) {
        if(!ready() || !practice || state?.language != language) return
        if(action is SessionAction.Answer && images.size != NounNumberContent.words.size) return
        boundary(); work { host.dispatch(action) }
    }
    fun replay() { state?.let { action(SessionAction.Replay(it.task.id)) } }
    fun again() {
        if(!ready() || !practice || state?.phase != SessionPhase.COMPLETED) return
        boundary(); val count = round; val lang = language
        work { host.newRound(SessionId(UUID.randomUUID().toString()), count, System.nanoTime(), lang) }
    }
    fun retrySave() {
        if(busy || closed) return
        boundary(); val count = round; val lang = language
        work { if(host.state == null) host.open(SessionId(UUID.randomUUID().toString()), count, System.nanoTime(), lang) else host.retryWrites(); emptyList() }
    }
    private fun work(operation: () -> List<SessionEffect>) {
        if(busy || closed) return
        busy = true; val token = ++epoch
        worker.execute {
            val result = runCatching(operation); val snapshot = host.state; val failed = result.isFailure || host.failure
            main.post {
                if(!closed) {
                    busy = false; saveFailed = failed
                    if(result.isSuccess) state = snapshot
                    if(!failed && visible && practice && token == epoch && snapshot?.language == language)
                        audio.effects(snapshot.plan.id, language, result.getOrThrow())
                    reconcile()
                }
            }
        }
    }
    override fun onCleared() { closed = true; audio.close(); worker.shutdown(); super.onCleared() }
}
