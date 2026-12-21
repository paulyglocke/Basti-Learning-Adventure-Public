package com.bellfamily.bastischool.learning.grammar

import com.bellfamily.bastischool.learning.content.BundledContentRepository
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.learning.vocabulary.VocabularyContent
import com.bellfamily.bastischool.learning.progress.*
import java.util.Collections
import java.util.Random

/** Authored count phrases reference the existing vocabulary identity and illustration. */
class NounNumberWord(val vocabulary: ContentId, one: ContentText, two: ContentText, three: ContentText) {
    val phrases: List<ContentText> = Collections.unmodifiableList(listOf(one, two, three))
    val item get() = VocabularyContent.item(vocabulary)
    fun group(count: Int): NounNumberGroup {
        require(count in 1..3)
        val number = listOf("one", "two", "three")[count - 1]
        return NounNumberGroup(ContentId("noun_number.${vocabulary.value}.$number"), vocabulary, count, phrases[count - 1])
    }
}

/** Recognition of authored noun-number phrases; neither reading nor spoken-production assessment. */
object NounNumberContent : ChoiceSessionCurriculum {
    override val activity = ActivityId("activity.language.noun_number")
    override val revision = 3
    val title = ContentText.plain("One and Many", "Einzahl und Mehrzahl")
    val introduction = ContentText.plain(
        "One banana. Two bananas. We use a singular word for one and a plural word for more than one. Tap a picture to listen. You can say the words too.",
        "Eine Banane. Zwei Bananen. Für eins benutzen wir die Einzahl. Für mehrere benutzen wir die Mehrzahl. Tippe auf ein Bild und höre zu. Du kannst die Wörter auch sagen.")
    private fun word(id: String, oneEn: String, oneDe: String, twoEn: String, twoDe: String, threeEn: String, threeDe: String) =
        NounNumberWord(ContentId(id), ContentText.plain(oneEn, oneDe), ContentText.plain(twoEn, twoDe), ContentText.plain(threeEn, threeDe))
    private val starterWords: List<NounNumberWord> = Collections.unmodifiableList(listOf(
        word("food.banana", "one banana", "eine Banane", "two bananas", "zwei Bananen", "three bananas", "drei Bananen"),
        word("food.apple", "one apple", "ein Apfel", "two apples", "zwei Äpfel", "three apples", "drei Äpfel"),
        word("food.orange", "one orange", "eine Orange", "two oranges", "zwei Orangen", "three oranges", "drei Orangen"),
        word("school.book", "one book", "ein Buch", "two books", "zwei Bücher", "three books", "drei Bücher"),
        word("school.pencil", "one pencil", "ein Bleistift", "two pencils", "zwei Bleistifte", "three pencils", "drei Bleistifte"),
        word("school.bag", "one backpack", "ein Rucksack", "two backpacks", "zwei Rucksäcke", "three backpacks", "drei Rucksäcke")
    ))
    private val previousWords: List<NounNumberWord> = Collections.unmodifiableList(listOf(
        word("home.box", "one box", "eine Schachtel", "two boxes", "zwei Schachteln", "three boxes", "drei Schachteln"),
        word("home.brush", "one brush", "eine Bürste", "two brushes", "zwei Bürsten", "three brushes", "drei Bürsten"),
        word("clothing.shoe", "one shoe", "ein Schuh", "two shoes", "zwei Schuhe", "three shoes", "drei Schuhe"),
        word("body.tooth", "one tooth", "ein Zahn", "two teeth", "zwei Zähne", "three teeth", "drei Zähne")
    ))
    val clothingWords: List<NounNumberWord> = Collections.unmodifiableList(listOf(
        word("clothing.sock", "one sock", "eine Socke", "two socks", "zwei Socken", "three socks", "drei Socken"),
        word("clothing.coat", "one coat", "ein Mantel", "two coats", "zwei Mäntel", "three coats", "drei Mäntel"),
        word("clothing.hat", "one hat", "ein Hut", "two hats", "zwei Hüte", "three hats", "drei Hüte"),
        word("clothing.glove", "one glove", "ein Handschuh", "two gloves", "zwei Handschuhe", "three gloves", "drei Handschuhe")
    ))
    private val legacyV1Words: List<NounNumberWord> = Collections.unmodifiableList(listOf(
        word("food.banana", "one banana", "eine Banane", "two bananas", "zwei Bananen", "three bananas", "drei Bananen"),
        word("food.apple", "one apple", "ein Apfel", "two apples", "zwei Äpfel", "three apples", "drei Äpfel"),
        word("food.orange", "one orange", "eine Orange", "two oranges", "zwei Orangen", "three oranges", "drei Orangen"),
        word("school.book", "one book", "ein Buch", "two books", "zwei Bücher", "three books", "drei Bücher"),
        word("school.pencil", "one pencil", "ein Bleistift", "two pencils", "zwei Bleistifte", "three pencils", "drei Bleistifte"),
        word("school.bag", "one backpack", "ein Rucksack", "two backpacks", "zwei Rucksäcke", "three backpacks", "drei Rucksäcke")
    ))
    private val legacyV2Words: List<NounNumberWord> = Collections.unmodifiableList(legacyV1Words + listOf(
        word("home.box", "one box", "eine Schachtel", "two boxes", "zwei Schachteln", "three boxes", "drei Schachteln"),
        word("home.brush", "one brush", "eine Bürste", "two brushes", "zwei Bürsten", "three brushes", "drei Bürsten"),
        word("clothing.shoe", "one shoe", "ein Schuh", "two shoes", "zwei Schuhe", "three shoes", "drei Schuhe"),
        word("body.tooth", "one tooth", "ein Zahn", "two teeth", "zwei Zähne", "three teeth", "drei Zähne")
    ))
    val newWords: List<NounNumberWord> get() = clothingWords
    val words: List<NounNumberWord> = Collections.unmodifiableList(starterWords + previousWords + clothingWords)
    val groups = Collections.unmodifiableList(words.flatMap { w -> (1..3).map(w::group) })
    override val repository = BundledContentRepository(ContentVersion(1, 3), groups, emptyList())
    private val legacyV2Repository = BundledContentRepository(ContentVersion(1, 2),
        legacyV2Words.flatMap { w -> (1..3).map(w::group) }, emptyList())
    private val legacyV1Repository = BundledContentRepository(ContentVersion(1, 1),
        legacyV1Words.flatMap { w -> (1..3).map(w::group) }, emptyList())
    override val completion = ContentText.plain("You practised one and many!", "Du hast Einzahl und Mehrzahl geübt!")
    fun word(id: ContentId) = words.single { it.vocabulary == id }
    fun group(id: ContentId) = repository.find(id) as? NounNumberGroup ?: throw IllegalArgumentException("Unknown noun-number group")
    fun contrast(vocabulary: ContentId, pluralCount: Int): ContentText {
        require(pluralCount in 2..3)
        val w = word(vocabulary)
        return ContentText.plain("${w.group(1).text.speech.en}. ${w.group(pluralCount).text.speech.en}.",
            "${w.group(1).text.speech.de}. ${w.group(pluralCount).text.speech.de}.")
    }
    private fun group(id: ContentId, source: List<NounNumberWord>): NounNumberGroup =
        source.asSequence().flatMap { w -> (1..3).map(w::group).asSequence() }
            .firstOrNull { it.id == id } ?: throw IllegalArgumentException("Unknown noun-number group")
    private fun questionFor(correct: ContentId, choices: List<ContentId>, source: List<NounNumberWord>): ChoiceQuestion {
        val target = group(correct, source)
        val pair = choices.map { group(it, source) }
        require(pair.size == 2 && pair.map { it.vocabulary }.toSet() == setOf(target.vocabulary))
        require(pair.count { it.count == 1 } == 1 && pair.count { it.count > 1 } == 1)
        val targetWord = source.single { it.vocabulary == target.vocabulary }
        val pluralCount = pair.single { it.count > 1 }.count
        val model = ContentText.plain("${targetWord.group(1).text.speech.en}. ${targetWord.group(pluralCount).text.speech.en}.",
            "${targetWord.group(1).text.speech.de}. ${targetWord.group(pluralCount).text.speech.de}.")
        return ChoiceQuestion(TaskDefinitionId("task.language.${correct.value}"),
            SkillId("skill.language.noun_number.${if(target.count == 1) "singular" else "plural"}"),
            LearningContextId("context.language.noun_number.${target.vocabulary.value}"), 1,
            ContentText.plain("Find: ${target.text.speech.en}. Tap the matching picture. You can say the words too.",
                "Hör mal: ${target.text.speech.de}. Tippe auf das passende Bild. Du kannst die Wörter auch sagen."),
            choices, correct,
            ContentText.plain("Yes! ${target.text.speech.en}. ${model.speech.en}", "Ja! ${target.text.speech.de}. ${model.speech.de}"),
            ContentText.plain("Look at both pictures. Listen again, or ask for help. You can try again.",
                "Schau dir beide Bilder an. Höre noch einmal zu oder hole dir Hilfe. Du kannst es noch einmal versuchen."), model)
    }
    fun question(correct: ContentId, choices: List<ContentId>): ChoiceQuestion = questionFor(correct, choices, words)
    override fun generate(id: SessionId, round: RoundLength, seed: Long): GenerationResult {
        val random = Random(seed)
        fun balancedOrder(): List<Boolean> {
            val trueCount = round.count / 2 + if(round.count % 2 == 1 && random.nextBoolean()) 1 else 0
            return MutableList(round.count) { it < trueCount }.also { Collections.shuffle(it, random) }
        }
        val singularTargets = balancedOrder()
        val correctOnLeft = balancedOrder()
        fun <T> shuffled(items: List<T>) = items.toMutableList().also { Collections.shuffle(it, random) }
        // Ten questions meet every noun once. Five include two new and three familiar nouns.
        val establishedWords = starterWords + previousWords
        val roundWords = shuffled(
            if(round == RoundLength.TEN) shuffled(clothingWords) + shuffled(establishedWords).take(6)
            else shuffled(clothingWords).take(2) + shuffled(establishedWords).take(3)
        )
        val tasks = (0 until round.count).map { index ->
            val singular = singularTargets[index]
            val word = roundWords[index]
            val target = word.group(if(singular) 1 else 2 + random.nextInt(2))
            val other = word.group(if(singular) 2 + random.nextInt(2) else 1)
            val choices = if(correctOnLeft[index]) listOf(target.id, other.id) else listOf(other.id, target.id)
            ChoiceTask(TaskInstanceId(id, index + 1), question(target.id, choices))
        }
        val plan = SessionPlan(id, activity, revision, repository.version, SessionPolicy(round), tasks, completion)
        plan.validate(repository)
        return GenerationResult.Generated(plan)
    }
    override fun validate(state: SessionState) {
        val plan = state.plan
        val legacyV1 = plan.activityRevision == 1 && plan.contentVersion == legacyV1Repository.version
        val legacyV2 = plan.activityRevision == 2 && plan.contentVersion == legacyV2Repository.version
        require(plan.activity == activity && (legacyV1 || legacyV2 || plan.activityRevision == revision && plan.contentVersion == repository.version))
        when { legacyV1 -> plan.validate(legacyV1Repository); legacyV2 -> plan.validate(legacyV2Repository); else -> plan.validate(repository) }
        require(plan.completionText == completion && plan.taskCount == plan.policy.round.count && plan.policy.wrongAnswer == WrongAnswerPolicy.RETRY)
        require(plan.tasks.map { it.question.correct }.distinct().size == plan.tasks.size)
        require(plan.tasks.count { group(it.question.correct).count == 1 } in plan.tasks.size / 2..(plan.tasks.size + 1) / 2)
        if(legacyV2) {
            val nouns = plan.tasks.map { group(it.question.correct, legacyV2Words).vocabulary }
            require(nouns.distinct().size == plan.taskCount)
            require(nouns.count { id -> legacyV2Words.drop(6).any { it.vocabulary == id } } == if(plan.taskCount == 10) 4 else 2)
        }
        if(!legacyV1 && !legacyV2) {
            val nouns = plan.tasks.map { group(it.question.correct).vocabulary }
            require(nouns.distinct().size == plan.taskCount)
            require(nouns.count { id -> clothingWords.any { it.vocabulary == id } } == if(plan.taskCount == 10) 4 else 2)
        }
        plan.tasks.forEach { task ->
            val q = task.question
            val source = when { legacyV1 -> legacyV1Words; legacyV2 -> legacyV2Words; else -> words }
            val expected = questionFor(q.correct, q.choices, source)
            require(q.definition == expected.definition && q.skill == expected.skill && q.context == expected.context && q.difficulty == expected.difficulty)
            require(q.instruction == expected.instruction && q.correctFeedback == expected.correctFeedback && q.wrongFeedback == expected.wrongFeedback && q.hint == expected.hint)
            require(q.acceptedAnswers == setOf(q.correct))
        }
    }
    /** Keep published v1/v2 plans frozen; Play again alone starts current revision 3. */
    fun restore(bytes: ByteArray): SessionRestoreResult {
        var result = SessionCheckpoint.restore(bytes, activity, revision, repository)
        if(result == SessionRestoreResult.Rejected(CheckpointRejection.INCOMPATIBLE))
            result = SessionCheckpoint.restore(bytes, activity, 2, legacyV2Repository)
        if(result == SessionRestoreResult.Rejected(CheckpointRejection.INCOMPATIBLE))
            result = SessionCheckpoint.restore(bytes, activity, 1, legacyV1Repository)
        if(result is SessionRestoreResult.Restored) {
            try { validate(result.state) }
            catch (_: IllegalArgumentException) { return SessionRestoreResult.Rejected(CheckpointRejection.MALFORMED) }
            catch (_: NoSuchElementException) { return SessionRestoreResult.Rejected(CheckpointRejection.MALFORMED) }
        }
        return result
    }
    override fun host(journal: ProgressStorage, progress: ProgressRepository) = DurableSessionHost(
        journal, progress, activity, revision, repository, ::generate, ::validate, ::restore)
}
