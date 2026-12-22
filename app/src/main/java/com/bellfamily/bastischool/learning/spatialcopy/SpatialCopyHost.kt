package com.bellfamily.bastischool.learning.spatialcopy

import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.learning.progress.*
import com.bellfamily.bastischool.learning.session.*
import java.io.*
import java.security.MessageDigest

/** Write-ahead journal for spatial copying work and pending shared-progress events. */
class SpatialCopyHost(private val disk: ProgressStorage, private val progress: ProgressRepository) {
    var state: SpatialCopy.State? = null; private set
    var failure = false; private set
    private var pending = emptyList<ProgressEvent>()
    private var last: ByteArray? = null
    val hasPending get() = pending.isNotEmpty()

    /** Returns true only when a new round was created; restored rounds open silently. */
    fun open(id: SessionId, round: RoundLength, seed: Long, language: ContentLanguage): Boolean {
        val bytes = disk.access { it.read() }; last = bytes
        if (bytes != null) { load(bytes); flush(); return false }
        val next = SpatialCopy.start(id, round, seed, language)
        save(next, emptyList()); state = next; pending = emptyList(); failure = false
        return true
    }

    fun again(id: SessionId, round: RoundLength, seed: Long, language: ContentLanguage) {
        check(state?.completed == true && state?.acknowledged == true && !failure && !hasPending && id != state?.id)
        val next = SpatialCopy.start(id, round, seed, language, state?.tasks ?: emptyList())
        save(next, emptyList()); state = next; pending = emptyList(); failure = false
    }

    fun dispatch(action: SpatialCopy.Action, expected: SpatialCopy.State? = state) {
        if (failure || hasPending) return
        val before = state ?: return
        if (before != expected) return
        val next = SpatialCopy.reduce(before, action)
        if (next == before) return
        val events = when {
            action == SpatialCopy.Action.Check -> listOf(SpatialCopy.attempt(next))
            next.completed && !before.completed -> listOf(SpatialCopy.completion(next))
            else -> emptyList()
        }
        save(next, events); state = next; pending = events
        if (events.isNotEmpty()) flush()
    }

    fun retryWrites() {
        val bytes = disk.access { it.read() } ?: throw IOException("Missing spatial copying journal")
        load(bytes); last = bytes; flush()
    }

    private fun flush() {
        failure = false
        for (event in pending) if (progress.append(event) !is ProgressWriteResult.Saved) { failure = true; return }
        val current = state ?: return
        val next = if (current.completed) current.copy(acknowledged = true) else current
        try { save(next, emptyList()); state = next; pending = emptyList() }
        catch (_: IOException) { failure = true }
        catch (_: SecurityException) { failure = true }
    }

    private fun save(value: SpatialCopy.State, events: List<ProgressEvent>) {
        val bytes = encode(value, events)
        try {
            disk.access { tx ->
                val actual = tx.read()
                if (!(actual?.contentEquals(last ?: byteArrayOf()) ?: (last == null))) throw IOException("SpatialCopy checkpoint changed")
                tx.replace(bytes)
            }
            last = bytes
        } catch (error: IOException) { failure = true; throw error }
        catch (error: SecurityException) { failure = true; throw error }
    }

    private fun load(bytes: ByteArray) { val decoded = decode(bytes); state = decoded.first; pending = decoded.second }

    companion object {
        private const val MAGIC = 0x53504331
        private const val MAX_CHECKPOINT_BYTES = 32_000

        internal fun encode(state: SpatialCopy.State, events: List<ProgressEvent>): ByteArray {
            require(events.size <= 1)
            val buffer = ByteArrayOutputStream()
            DataOutputStream(buffer).use { out ->
                out.writeInt(MAGIC); out.writeInt(SpatialCopy.REVISION)
                out.writeInt(SpatialCopy.version.schema); out.writeInt(SpatialCopy.version.revision)
                out.writeUTF(state.id.value); out.writeUTF(state.round.name); out.writeUTF(state.language.name)
                out.writeInt(state.index); out.writeBoolean(state.completed); out.writeBoolean(state.acknowledged)
                fun board(values: List<com.bellfamily.bastischool.learning.models.ContentId?>) {
                    out.writeInt(values.size); values.forEach { out.writeInt(if (it == null) -1 else SpatialCopy.shapes.indexOf(it)) }
                }
                state.tasks.forEach { out.writeUTF(it.key); board(it.target) }
                out.writeInt(state.selected?.let { SpatialCopy.shapes.indexOf(it) } ?: -1)
                out.writeBoolean(state.helpShown); out.writeBoolean(state.companionShown)
                out.writeInt(state.undo.size); state.undo.forEach(::board)
                state.work.forEach { work ->
                    board(work.board); out.writeInt(work.attempts); board(work.checked)
                    out.writeInt(work.support.replays); out.writeBoolean(work.support.hint); out.writeBoolean(work.support.parentHelp)
                }
                val bytes = ProgressCodec.encode(events.mapIndexed { index, event -> StoredProgressEvent(index + 1L, 0, event) })
                out.writeInt(bytes.size); out.write(bytes)
            }
            val payload = buffer.toByteArray()
            return payload + digest(payload)
        }

        internal fun decode(bytes: ByteArray): Pair<SpatialCopy.State, List<ProgressEvent>> {
            require(bytes.size in 100..MAX_CHECKPOINT_BYTES)
            val payload = bytes.copyOfRange(0, bytes.size - 32)
            require(MessageDigest.isEqual(bytes.takeLast(32).toByteArray(), digest(payload)))
            return DataInputStream(ByteArrayInputStream(payload)).use { input ->
                require(input.readInt() == MAGIC && input.readInt() == SpatialCopy.REVISION)
                require(input.readInt() == SpatialCopy.version.schema && input.readInt() == SpatialCopy.version.revision)
                val id = SessionId(input.readUTF()); val round = RoundLength.valueOf(input.readUTF())
                val language = ContentLanguage.valueOf(input.readUTF()); val index = input.readInt()
                val completed = input.bool(); val acknowledged = input.bool()
                fun board() = List(input.readInt().also { require(it in 0..4) }) {
                    val shape = input.readInt().also { require(it in -1..2) }
                    if (shape == -1) null else SpatialCopy.shapes[shape]
                }
                val tasks = List(round.count) { SpatialCopyTask(input.readUTF(), board()) }
                val selection = input.readInt().also { require(it in -1..2) }
                val selected = if (selection == -1) null else SpatialCopy.shapes[selection]
                val helpShown = input.bool(); val companionShown = input.bool()
                val undo = List(input.readInt().also { require(it in 0..100) }) { board() }
                val work = List(round.count) {
                    val placed = board(); val attempts = input.readInt(); val checked = board()
                    val support = SupportUse(input.readInt(), input.bool(), input.bool())
                    SpatialCopyWork(placed, attempts, checked, support)
                }
                val state = SpatialCopy.State(id, tasks, round, language, index, work, selected, undo,
                    helpShown, companionShown, completed, acknowledged)
                val length = input.readInt().also { require(it in 1..20_000) }
                val events = ProgressCodec.decode(ByteArray(length).also { input.readFully(it) }).map { it.event }
                require(input.available() == 0 && events.size <= 1)
                events.forEach { event -> when (event) {
                    is AttemptEvent -> require(!state.completed && event == SpatialCopy.attempt(state))
                    is CompletionEvent -> require(state.completed && !state.acknowledged && event == SpatialCopy.completion(state))
                } }
                require((state.completed && !state.acknowledged) == events.any { it is CompletionEvent })
                state to events
            }
        }

        private fun digest(bytes: ByteArray) = MessageDigest.getInstance("SHA-256").digest(bytes)
        private fun DataInputStream.bool() = readUnsignedByte().also { require(it in 0..1) } == 1
    }
}
