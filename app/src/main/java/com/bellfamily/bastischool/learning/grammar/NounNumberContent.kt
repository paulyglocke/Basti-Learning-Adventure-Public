package com.bellfamily.bastischool.learning.grammar

import com.bellfamily.bastischool.learning.content.BundledContentRepository
import com.bellfamily.bastischool.learning.models.*
import com.bellfamily.bastischool.learning.session.*
import com.bellfamily.bastischool.learning.vocabulary.VocabularyContent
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
    override val revision = 1
    val title = ContentText.plain("One and Many", "Einzahl und Mehrzahl")
    val introduction = ContentText.plain(
        "One banana. Two bananas. We use a singular word for one and a plural word for more than one. Tap a picture to listen. You can say the words too.",
        "Eine Banane. Zwei Bananen. Für eins benutzen wir die Einzahl. Für mehrere benutzen wir die Mehrzahl. Tippe auf ein Bild und höre zu. Du kannst die Wörter auch sagen.")
    private fun word(id: String, oneEn: String, oneDe: String, twoEn: String, twoDe: String, threeEn: String, threeDe: String) =
        NounNumberWord(ContentId(id), ContentText.plain(oneEn, oneDe), ContentText.plain(twoEn, twoDe), ContentText.plain(threeEn, threeDe))
    val words: List<NounNumberWord> = Collections.unmodifiableList(listOf(
        word("food.banana", "one banana", "eine Banane", "two bananas", "zwei Bananen", "three bananas", "drei Bananen"),
        word("food.apple", "one apple", "ein Apfel", "two apples", "zwei Äpfel", "three apples", "drei Äpfel"),
        word("food.orange", "one orange", "eine Orange", "two oranges", "zwei Orangen", "three oranges", "drei Orangen"),
        word("school.book", "one book", "ein Buch", "two books", "zwei Bücher", "three books", "drei Bücher"),
        word("school.pencil", "one pencil", "ein Bleistift", "two pencils", "zwei Bleistifte", "three pencils", "drei Bleistifte"),
        word("school.bag", "one backpack", "ein Rucksack", "two backpacks", "zwei Rucksäcke", "three backpacks", "drei Rucksäcke")
    ))
    val groups = Collections.unmodifiableList(words.flatMap { w -> (1..3).map(w::group) })
    override val repository = BundledContentRepository(ContentVersion(1, 1), groups, emptyList())
    override val completion = ContentText.plain("You practised one and many!", "Du hast Einzahl und Mehrzahl geübt!")
    fun word(id: ContentId) = words.single { it.vocabulary == id }
    fun group(id: ContentId) = repository.find(id) as? NounNumberGroup ?: throw IllegalArgumentException("Unknown noun-number group")
    fun contrast(vocabulary: ContentId, pluralCount: Int): ContentText {
        require(pluralCount in 2..3)
        val w = word(vocabulary)
        return ContentText.plain("${w.group(1).text.speech.en}. ${w.group(pluralCount).text.speech.en}.",
            "${w.group(1).text.speech.de}. ${w.group(pluralCount).text.speech.de}.")
    }
    fun question(correct: ContentId, choices: List<ContentId>): ChoiceQuestion {
        val target = group(correct)
        val pair = choices.map(::group)
        require(pair.size == 2 && pair.map { it.vocabulary }.toSet() == setOf(target.vocabulary))
        require(pair.count { it.count == 1 } == 1 && pair.count { it.count > 1 } == 1)
        val model = contrast(target.vocabulary, pair.single { it.count > 1 }.count)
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
    override fun generate(id: SessionId, round: RoundLength, seed: Long): GenerationResult {
        val random = Random(seed)
        fun balancedOrder(): List<Boolean> {
            val trueCount = round.count / 2 + if(round.count % 2 == 1 && random.nextBoolean()) 1 else 0
            return MutableList(round.count) { it < trueCount }.also { Collections.shuffle(it, random) }
        }
        val singularTargets = balancedOrder()
        val correctOnLeft = balancedOrder()
        val used = mutableSetOf<ContentId>()
        val targets = mutableListOf<NounNumberGroup>()
        val tasks = (0 until round.count).map { index ->
            val singular = singularTargets[index]
            val candidates = groups.filter { (it.count == 1) == singular && it.id !in used }.toMutableList()
            Collections.shuffle(candidates, random)
            val target = candidates.firstOrNull { it.vocabulary != targets.lastOrNull()?.vocabulary } ?: candidates.first()
            used += target.id; targets += target
            val other = word(target.vocabulary).group(if(singular) 2 + random.nextInt(2) else 1)
            val choices = if(correctOnLeft[index]) listOf(target.id, other.id) else listOf(other.id, target.id)
            ChoiceTask(TaskInstanceId(id, index + 1), question(target.id, choices))
        }
        val plan = SessionPlan(id, activity, revision, repository.version, SessionPolicy(round), tasks, completion)
        plan.validate(repository)
        return GenerationResult.Generated(plan)
    }
    override fun validate(state: SessionState) {
        val plan = state.plan
        require(plan.activity == activity && plan.activityRevision == revision && plan.contentVersion == repository.version)
        require(plan.completionText == completion && plan.taskCount == plan.policy.round.count && plan.policy.wrongAnswer == WrongAnswerPolicy.RETRY)
        require(plan.tasks.map { it.question.correct }.distinct().size == plan.tasks.size)
        require(plan.tasks.count { group(it.question.correct).count == 1 } in plan.tasks.size / 2..(plan.tasks.size + 1) / 2)
        plan.tasks.forEach { task ->
            val q = task.question; val expected = question(q.correct, q.choices)
            require(q.definition == expected.definition && q.skill == expected.skill && q.context == expected.context && q.difficulty == expected.difficulty)
            require(q.instruction == expected.instruction && q.correctFeedback == expected.correctFeedback && q.wrongFeedback == expected.wrongFeedback && q.hint == expected.hint)
            require(q.acceptedAnswers == setOf(q.correct))
        }
    }
}
