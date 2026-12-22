package com.bellfamily.bastischool.ui.spatialcopy

import android.app.Application
import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel
import com.bellfamily.bastischool.audio.*
import com.bellfamily.bastischool.audio.android.AndroidSystemSpeechEngine
import com.bellfamily.bastischool.learning.spatialcopy.*
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.progress.AtomicProgressStorage
import com.bellfamily.bastischool.learning.progress.android.AndroidAtomicCommit
import com.bellfamily.bastischool.learning.progress.android.AndroidProgressRepository
import com.bellfamily.bastischool.learning.session.SessionId
import com.bellfamily.bastischool.learning.session.RoundLength
import java.io.File
import java.util.UUID
import java.util.concurrent.Executors

class SpatialCopyViewModel @JvmOverloads constructor(application: Application,
    engineFactory: () -> SpeechEngine = { AndroidSystemSpeechEngine(application) }) : AndroidViewModel(application) {
    var state by mutableStateOf<SpatialCopy.State?>(null); private set
    var busy by mutableStateOf(false); private set
    var saveFailed by mutableStateOf(false); private set
    var audioFailed by mutableStateOf(false); private set
    private val main=Handler(Looper.getMainLooper())
    private val worker=Executors.newSingleThreadExecutor()
    private var host: SpatialCopyHost?=null // Worker confined.
    private val audio=SpatialCopyAudio(DefaultAudioController(engineFactory,AudioMode.OFF)) { audioFailed=it }
    private var language=ContentLanguage.ENGLISH
    private var mode=AudioMode.OFF
    private var round=RoundLength.FIVE
    private var visible=false
    private var closed=false
    private var speechEpoch=0L

    fun configure(lang: String, audioMode: String, count:Int) {
        round=if(count==10)RoundLength.TEN else RoundLength.FIVE
        val nextLanguage=if(lang=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        val nextMode=when(audioMode){"all"->AudioMode.ALL;"questions"->AudioMode.QUESTIONS;else->AudioMode.OFF}
        if(nextMode!=mode){mode=nextMode; speechEpoch++; audio.mode(mode)}
        if(nextLanguage!=language){language=nextLanguage; interrupt(); reconcile()}
    }
    fun setVisible(value: Boolean) {
        if(value!=visible){visible=value;speechEpoch++;audio.visible(value)}
        if(value)reconcile()
    }
    private fun reconcile() {
        if(closed||busy)return
        if(state==null&&visible) {
            val lang=language;val length=round
            work(speech={opened,_->if(opened)SpatialCopy.prompt else null}) { it.open(newId(),length,System.nanoTime(),lang) }
        } else if(state?.language!=language&&state!=null) {
            val lang=language;work { it.dispatch(SpatialCopy.Action.Language(lang)) }
        }
    }
    /** The rendered state travels with each gesture; obsolete callbacks cannot edit a later board. */
    fun action(expected: SpatialCopy.State, action: SpatialCopy.Action) {
        if (!ready() || state != expected) return
        val next = SpatialCopy.reduce(expected, action)
        val manual = action == SpatialCopy.Action.Replay || action == SpatialCopy.Action.Help || action == SpatialCopy.Action.Companion
        if (next == expected && !manual) return
        interrupt()
        val content: ((Boolean, SpatialCopy.State) -> ContentText?)? = when (action) {
            SpatialCopy.Action.Check -> { _, after -> SpatialCopy.feedback(after) }
            SpatialCopy.Action.Next -> { _, after -> if (after.completed) SpatialCopy.complete else SpatialCopy.prompt }
            SpatialCopy.Action.Replay -> { _, after -> SpatialCopyAudio.current(after) }
            SpatialCopy.Action.Help -> { _, _ -> SpatialCopy.hint }
            SpatialCopy.Action.Companion -> { _, after -> if (after.companionShown) SpatialCopy.companion else null }
            else -> null
        }
        val kind = when (action) {
            SpatialCopy.Action.Check -> SpeechKind.FEEDBACK
            SpatialCopy.Action.Help, SpatialCopy.Action.Companion -> SpeechKind.EXPLANATION
            else -> SpeechKind.QUESTION
        }
        work(speech = content, manual = manual, kind = kind) { it.dispatch(action, expected) }
    }
    fun replay() { state?.let { action(it, SpatialCopy.Action.Replay) } }
    fun again() {
        if(!ready()||state?.completed!=true)return
        interrupt();val lang=language;val length=round
        work(speech={_,after->SpatialCopy.prompt}) { it.again(newId(),length,System.nanoTime(),lang) }
    }
    fun retrySave() {
        if(busy)return
        interrupt();val lang=language;val length=round
        work { if(it.state==null)it.open(newId(),length,System.nanoTime(),lang)else it.retryWrites() }
    }
    private fun ready()=visible&&!busy&&!saveFailed&&state!=null&&state?.language==language
    private fun interrupt(){speechEpoch++;audio.cancel()}
    private fun newId()=SessionId(UUID.randomUUID().toString())
    private fun <T> work(speech: ((Boolean,SpatialCopy.State)->ContentText?)?=null,manual: Boolean=false,kind:SpeechKind=SpeechKind.QUESTION,operation:(SpatialCopyHost)->T) {
        if(closed||busy)return
        busy=true;val audioToken=speechEpoch
        worker.execute {
            val owner=host ?: SpatialCopyHost(
                AtomicProgressStorage(File(getApplication<Application>().noBackupFilesDir,"spatial-copy-session"),AndroidAtomicCommit),
                AndroidProgressRepository.create(getApplication())).also { host=it }
            val result=runCatching { operation(owner) };val next=owner.state;val failed=result.isFailure||owner.failure
            main.post {
                if(!closed) {
                    busy=false
                    state=next;saveFailed=failed
                        if(!failed&&next!=null&&next.language==language&&visible&&audioToken==speechEpoch) {
                            speech?.invoke(result.getOrNull() as? Boolean?:false,next)?.let {
                                audio.speak(next,it,if(next.completed)SpeechKind.COMPLETION else kind,manual)
                            }
                        }
                    if(!saveFailed)reconcile()
                }
            }
        }
    }
    override fun onCleared(){closed=true;audio.close();worker.shutdown();super.onCleared()}
}
