package com.bellfamily.bastischool.learning.spatialcopy

import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.progress.*
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.learning.shapes.LearningShape
import java.util.Collections
import java.util.Random

/** Row-major, fixed 2×2 boards. Null means an intentionally empty cell. */
data class SpatialCopyTask(val key: String, val target: List<ContentId?>) {
    init {
        require(SpatialCopy.validBoard(target))
        require(target.filterNotNull().size in 2..3)
        require(key == SpatialCopy.boardKey(target))
    }
    val count get() = target.filterNotNull().size
}

data class SpatialCopyWork(
    val board: List<ContentId?> = List(4) { null },
    val attempts: Int = 0,
    val checked: List<ContentId?> = emptyList(),
    // The full model is always visible. Keep this evidence distinct from unaided recall.
    val support: SupportUse = SupportUse(hint = true)
) {
    init {
        require(SpatialCopy.validBoard(board))
        require(attempts in 0..10000)
        require(if (attempts == 0) checked.isEmpty() else SpatialCopy.validBoard(checked))
        require(support.hint)
    }
}

object SpatialCopy {
    const val REVISION = 1
    val version = ContentVersion(1, 1)
    val activity = ActivityId("activity.reasoning.spatial_copy")
    val shapes = LearningShape.entries.map { it.id }
    val title = ContentText.plain("Copy the shapes", "Formen nachlegen")
    val question = ContentText.plain("Make your board look like the model.", "Lege die Formen wie in der Vorlage.")
    val prompt = ContentText.plain(
        "Look at the model. Choose a shape, then tap a space on your board. To move it, choose it again and tap another space. You can remove a selected shape or undo a move. When you are ready, press Check.",
        "Schau dir die Vorlage an. Wähle eine Form und tippe auf ein Feld auf deinem Brett. Zum Verschieben wähle sie erneut und tippe auf ein anderes Feld. Du kannst eine gewählte Form entfernen oder einen Schritt rückgängig machen. Wenn du bereit bist, tippe auf Prüfen.")
    val hint = ContentText.plain(
        "Compare one space at a time: top left, top right, bottom left, bottom right. Leave the same spaces empty. Choose a placed shape to move it. You can change your board and check again.",
        "Vergleiche ein Feld nach dem anderen: oben links, oben rechts, unten links, unten rechts. Lass die gleichen Felder frei. Wähle eine gelegte Form, um sie zu verschieben. Du kannst dein Brett ändern und erneut prüfen.")
    val companion = ContentText.plain(
        "Try together with an adult: use paper shapes or blocks. Make a small two-by-two model with two or three pieces and leave it visible. Copy it beside the model, then talk about where each piece is. Swap roles if you like. This is shared play; the app does not check it.",
        "Probiere es mit einem Erwachsenen: Nutzt Papierformen oder Bausteine. Legt zwei oder drei Teile in ein kleines Raster mit zwei Reihen und zwei Spalten. Lasst die Vorlage sichtbar und legt sie daneben nach. Sprecht darüber, wo die Teile liegen. Tauscht die Rollen, wenn ihr möchtet. Das ist gemeinsames Spielen; die App prüft es nicht.")
    val complete = ContentText.plain("You copied every board!", "Du hast alle Vorlagen nachgelegt!")
    fun feedback(s: State) = if (s.solved) ContentText.plain(
        "Your shapes and empty spaces match the model.", "Deine Formen und freien Felder passen zur Vorlage.") else ContentText.plain(
        "Compare the shapes and the empty spaces with the model. You can move or remove a shape, then check again.",
        "Vergleiche die Formen und die freien Felder mit der Vorlage. Du kannst eine Form verschieben oder entfernen und dann erneut prüfen.")
    fun position(index: Int): ContentText = when (index) {
        0 -> ContentText.plain("Top left", "Oben links")
        1 -> ContentText.plain("Top right", "Oben rechts")
        2 -> ContentText.plain("Bottom left", "Unten links")
        3 -> ContentText.plain("Bottom right", "Unten rechts")
        else -> error("Unknown board position")
    }
    fun shape(id: ContentId) = LearningShape.entries.single { it.id == id }
    fun validBoard(board: List<ContentId?>) = board.size == 4 &&
        board.filterNotNull().let { ids -> ids.distinct().size == ids.size && ids.all { it in shapes } }
    fun boardKey(board: List<ContentId?>) = board.joinToString("_") { it?.value?.substringAfter('.') ?: "empty" }

    // Authored arrangements; these exact semantic boards are frozen into each journal.
    private val layouts = listOf(
        "cs..", "c.s.", "c..t", ".sc.", ".c.t", "..st", "t.c.", ".ts.",
        "cst.", "cs.t", "c.st", ".cst", "sct.", "s.tc", "t.cs", ".tsc")
    val bank = layouts.map { layout ->
        val target = layout.map { when (it) { 'c' -> shapes[0]; 's' -> shapes[1]; 't' -> shapes[2]; else -> null } }
        SpatialCopyTask(boardKey(target), target)
    }
    fun generate(round: RoundLength, seed: Long, previous: List<SpatialCopyTask> = emptyList()): List<SpatialCopyTask> {
        val random = Random(seed)
        val pools = (2..3).associateWith { count -> bank.filter { it.count == count }.toMutableList().also { Collections.shuffle(it, random) } }
        val firstCount = if (random.nextBoolean()) 2 else 3
        val used = mutableSetOf<String>()
        return (0 until round.count).map { index ->
            val count = if (index % 2 == 0) firstCount else 5 - firstCount
            pools.getValue(count).first { it.key !in used && (index != 0 || it !in listOfNotNull(previous.firstOrNull(), previous.lastOrNull())) }
                .also { used += it.key }
        }
    }

    data class State(
        val id: SessionId, val tasks: List<SpatialCopyTask>, val round: RoundLength, val language: ContentLanguage,
        val index: Int = 0, val work: List<SpatialCopyWork> = List(tasks.size) { SpatialCopyWork() },
        val selected: ContentId? = null, val undo: List<List<ContentId?>> = emptyList(),
        val helpShown: Boolean = false, val companionShown: Boolean = false,
        val completed: Boolean = false, val acknowledged: Boolean = false
    ) {
        val task get() = tasks[index]
        val current get() = work[index]
        val solved get() = current.attempts > 0 && current.checked == task.target
        val needsCorrection get() = current.attempts > 0 && !solved && current.board == current.checked
        val canCheck get() = !completed && !solved && !needsCorrection && current.attempts < 10000 && current.board.filterNotNull().size >= task.count
        init {
            require(tasks.size == round.count && index in tasks.indices && work.size == tasks.size)
            require(tasks.distinctBy { it.key }.size == tasks.size && tasks.all { it in bank })
            require(tasks.zipWithNext().all { (a, b) -> a.count != b.count })
            require(selected == null || selected in shapes)
            work.forEachIndexed { i, w ->
                if (w.attempts > 0) require(w.checked.filterNotNull().size >= tasks[i].count)
                val done = w.attempts > 0 && w.checked == tasks[i].target
                if (done) require(w.board == tasks[i].target)
                if (i < index) require(done)
                if (i > index) require(w == SpatialCopyWork())
            }
            require(!completed || index == tasks.lastIndex && solved)
            require(!acknowledged || completed)
            require(undo.size <= 100 && undo.all(::validBoard))
            require((undo + listOf(current.board)).zipWithNext().all { (a, b) -> a != b })
        }
    }
    fun start(id: SessionId, round: RoundLength, seed: Long, language: ContentLanguage, previous: List<SpatialCopyTask> = emptyList()) =
        State(id, generate(round, seed, previous), round, language)
    sealed interface Action {
        data class Select(val shape: ContentId): Action
        data class Cell(val position: Int): Action
        data object Remove: Action
        data object Undo: Action
        data object Check: Action
        data object Next: Action
        data object Help: Action
        data object Companion: Action
        data object Replay: Action
        data class Language(val language: ContentLanguage): Action
    }
    fun reduce(s: State, a: Action): State {
        if (a is Action.Language) return if (s.language == a.language) s else s.copy(language = a.language)
        if (s.completed) return s
        if (a == Action.Next) return if (!s.solved) s else if (s.index == s.tasks.lastIndex) s.copy(completed = true)
            else s.copy(index = s.index + 1, selected = null, undo = emptyList(), helpShown = false, companionShown = false)
        if (a == Action.Companion) return s.copy(companionShown = !s.companionShown)
        if (a == Action.Help) return if (s.helpShown) s else s.copy(helpShown = true)
        if (s.solved) return s
        fun update(w: SpatialCopyWork, selected: ContentId? = s.selected, history: List<List<ContentId?>> = s.undo) =
            s.copy(work = s.work.mapIndexed { i, old -> if (i == s.index) w else old }, selected = selected, undo = history)
        fun edit(board: List<ContentId?>) = if (board == s.current.board) s else
            update(s.current.copy(board = board), history = (s.undo + listOf(s.current.board)).takeLast(100))
        return when (a) {
            is Action.Select -> if (a.shape !in shapes || s.selected == a.shape) s else s.copy(selected = a.shape)
            is Action.Cell -> {
                if (a.position !in 0..3) return s
                val selected = s.selected
                if (selected == null) return s.current.board[a.position]?.let { s.copy(selected = it) } ?: s
                val board = s.current.board.toMutableList()
                val old = board.indexOf(selected)
                if (old == a.position) return s
                // Move into an empty cell, swap placed shapes, or return a replaced shape to the tray.
                if (old >= 0) board[old] = board[a.position]
                board[a.position] = selected
                edit(board.toList())
            }
            Action.Remove -> if (s.selected == null || s.selected !in s.current.board) s else
                edit(s.current.board.map { if (it == s.selected) null else it })
            Action.Undo -> if (s.undo.isEmpty()) s else update(s.current.copy(board = s.undo.last()), history = s.undo.dropLast(1))
            Action.Check -> if (!s.canCheck) s else update(s.current.copy(attempts = s.current.attempts + 1, checked = s.current.board))
            Action.Replay -> update(s.current.copy(support = s.current.support.copy(replays = (s.current.support.replays + 1).coerceAtMost(10000))))
            else -> s
        }
    }
    private fun origin(s: State) = ProgressOrigin(s.id, activity, REVISION, version)
    private fun evidence(s: State, i: Int) = TaskEvidence(TaskInstanceId(s.id, i + 1),
        TaskDefinitionId("task.reasoning.spatial_copy.${s.tasks[i].key}"), SkillId("skill.reasoning.spatial.copy_2x2"),
        LearningContextId("context.spatial_copy.shapes"), if (s.tasks[i].count == 2) 1 else 2)
    private fun answer(board: List<ContentId?>) = ContentId("spatial_copy.answer.${boardKey(board)}")
    fun attempt(s: State): AttemptEvent {
        require(s.current.attempts > 0)
        return AttemptEvent(origin(s), evidence(s, s.index), AttemptId(TaskInstanceId(s.id, s.index + 1), s.current.attempts),
            s.language, answer(s.current.checked), if (s.solved) AttemptOutcome.CORRECT else AttemptOutcome.INCORRECT, s.current.support)
    }
    fun completion(s: State): CompletionEvent {
        require(s.completed)
        return CompletionEvent(origin(s), s.work.mapIndexed { i, w -> CompletedTask(evidence(s, i), answer(w.checked),
            AttemptOutcome.CORRECT, w.attempts, w.attempts - 1, w.support) })
    }
}
