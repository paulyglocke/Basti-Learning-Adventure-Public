package com.bellfamily.bastischool

import java.util.concurrent.atomic.AtomicReference
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.ui.home.validHomePage
import com.bellfamily.bastischool.learning.grammar.NounSay
import com.bellfamily.bastischool.learning.grammar.NounSayPhase
import com.bellfamily.bastischool.learning.grammar.NounSayState

internal enum class ShellScreen { SCHOOL_TOGETHER, SCHOOL_SPATIAL_COPY, SCHOOL_START_HUB, SCHOOL_START_JOURNEY, SCHOOL_SOUND_PLAY, SCHOOL_DRESSING, SCHOOL_HEAR_ACT, HOME, OPTIONS, WEB, NOUN_NUMBER_LEARN, NOUN_NUMBER_PRACTICE, NOUN_NUMBER_SAY, LENGTH_ORDER, LENGTH_COMPARE, CONSERVATION_CHOOSER, CONSERVATION_GAME, NUMBER_STORIES_CHOOSER, NUMBER_STORIES_GAME, QUANTITY_CHANGE_CHOOSER, QUANTITY_CHANGE_GAME, PATTERN_CHOOSER, PATTERN_GAME, MEMORY_CHOOSER, MEMORY_GAME, VERB_LIBRARY, VERB_QUIZ, VERB_LESSON, BUILD_FIVE, BUILD_TEN, PREPOSITIONS, LETTERS, DAYS_SEASONS, SEASONS_CHOOSER, SEASONS, WILMA_CHOOSER, WILMA, VOCABULARY_CHOOSER, VOCABULARY, TELL_ME, FOLLOW_LEVELS, FOLLOW_INSTRUCTIONS, FOLLOW_TWO, FOLLOW_SCHOOL, FOLLOW_SCHOOL_ACTIONS, FOLLOW_SCHOOL_ACTION_SEQUENCE, FOLLOW_SCHOOL_ACTION_TRIPLE, FOLLOW_CLASSROOM_HELPER_BOARD, COLOURS_CHOOSER, COLOURS_EXPLORE, COLOURS_FIND, COLOURS_MATCH, COLOUR_SORT_FROM_CHOOSER, FOUR_COLOUR_SORT, COLOUR_SORT, RAINBOW_EXPLORE, RAINBOW_ORDER, HABITATS_CHOOSER, OCEAN_EXPLORE, WOODLAND_EXPLORE, UNDERGROUND_EXPLORE, FRESHWATER_EXPLORE, HABITAT_MATCH, ANIMAL_GROUPS, WASH_HANDS, SUBITISING, QUANTITY_MATCH, COMPARE_QUANTITY, NUMBER_ORDER, ADD_TOGETHER, ADD_CHALLENGE, SUBTRACTION, MIXED_ADDITION, MAKE_FIVE, COUNTING_TRAY, CLOCK, CLOCK_MAKE, MONTHS_CHOOSER, MONTHS, MONTHS_FIND, MONTHS_RELATIONS, MONTHS_MISSING, MONTHS_BETWEEN, MONTHS_BETWEEN_WHEEL, MONTHS_BUILD_YEAR_LEVELS, MONTHS_BUILD_YEAR, MONTHS_BUILD_YEAR_FOUR, MONTHS_SEASONS, MONTHS_SEASONS_WHEEL }
internal enum class BackAction { SCHOOL_START_HUB, EXIT, HOME_ROOT, CLOSE_OPTIONS, LEGACY, NOUN_NUMBER_LEARN, VERB_RETURN, CONSERVATION_CHOOSER, NUMBER_STORIES_CHOOSER, QUANTITY_CHANGE_CHOOSER, PATTERN_CHOOSER, MEMORY_CHOOSER, NATIVE_HOME, DAYS_HUB, SEASONS_CHOOSER, WILMA_CHOOSER, VOCABULARY_CHOOSER, COLOURS_CHOOSER, HABITATS_CHOOSER, ANIMALS_CATEGORY, CLOCK_AREA, MONTHS_AREA, FOLLOW_LEVELS }

/** Options is an overlay on one destination, never another entry in a growing stack. */
internal data class ShellNavigation(
    val screen: ShellScreen = ShellScreen.HOME,
    val optionsOrigin: ShellScreen = ShellScreen.HOME,
    val mode: String = "verbs",
    val recoveryFailed: Boolean = false,
    val homePage: String = "home",
    val verbId: String? = null,
    val memoryMode: String = "animals",
    val memoryPairs: Int = 2,
    val patternLevel: String = "ab",
    val quantityMode: String = "more",
    val quantityLimit: Int = 5,
    val storyMode: String = "add",
    val storyLimit: Int = 5,
    val conservationLimit: Int = 5,
    val nounNumberWord: String = "food.banana",
    val nounNumberCount: Int = 2,
    val nounSayPhase: NounSayPhase = NounSayPhase.ONE,
    val nounSayRevealed: Boolean = false,
    val schoolStart: SchoolStartState = SchoolStartState(),
    val soundPlayWord: String = "school.book",
    val dressingWord: String = "clothing.sock",
    val hearActAction: String = "school_action.book_desk",
    val together: TogetherState = TogetherState()
) {
    val backAction: BackAction get() = when (screen) {
        ShellScreen.SCHOOL_START_HUB -> BackAction.NATIVE_HOME
        ShellScreen.SCHOOL_TOGETHER, ShellScreen.SCHOOL_SPATIAL_COPY, ShellScreen.SCHOOL_START_JOURNEY, ShellScreen.SCHOOL_SOUND_PLAY, ShellScreen.SCHOOL_DRESSING, ShellScreen.SCHOOL_HEAR_ACT -> BackAction.SCHOOL_START_HUB
        ShellScreen.HOME -> if (homePage == "home") BackAction.EXIT else BackAction.HOME_ROOT
        ShellScreen.OPTIONS -> BackAction.CLOSE_OPTIONS
        ShellScreen.WEB -> BackAction.LEGACY
        ShellScreen.NOUN_NUMBER_LEARN -> BackAction.NATIVE_HOME
        ShellScreen.NOUN_NUMBER_PRACTICE, ShellScreen.NOUN_NUMBER_SAY -> BackAction.NOUN_NUMBER_LEARN
        ShellScreen.LENGTH_ORDER -> BackAction.NATIVE_HOME
        ShellScreen.LENGTH_COMPARE -> BackAction.NATIVE_HOME
        ShellScreen.CONSERVATION_GAME -> BackAction.CONSERVATION_CHOOSER
        ShellScreen.CONSERVATION_CHOOSER -> BackAction.NATIVE_HOME
        ShellScreen.NUMBER_STORIES_GAME -> BackAction.NUMBER_STORIES_CHOOSER
        ShellScreen.NUMBER_STORIES_CHOOSER -> BackAction.NATIVE_HOME
        ShellScreen.QUANTITY_CHANGE_GAME -> BackAction.QUANTITY_CHANGE_CHOOSER
        ShellScreen.QUANTITY_CHANGE_CHOOSER -> BackAction.NATIVE_HOME
        ShellScreen.PATTERN_GAME -> BackAction.PATTERN_CHOOSER
        ShellScreen.PATTERN_CHOOSER -> BackAction.NATIVE_HOME
        ShellScreen.MEMORY_GAME -> BackAction.MEMORY_CHOOSER
        ShellScreen.MEMORY_CHOOSER -> BackAction.NATIVE_HOME
        ShellScreen.VERB_LESSON -> BackAction.VERB_RETURN
        ShellScreen.VERB_LIBRARY, ShellScreen.VERB_QUIZ, ShellScreen.BUILD_FIVE, ShellScreen.BUILD_TEN -> BackAction.NATIVE_HOME
        ShellScreen.MONTHS, ShellScreen.MONTHS_FIND, ShellScreen.MONTHS_RELATIONS, ShellScreen.MONTHS_MISSING, ShellScreen.MONTHS_BETWEEN, ShellScreen.MONTHS_BETWEEN_WHEEL, ShellScreen.MONTHS_BUILD_YEAR_LEVELS, ShellScreen.MONTHS_BUILD_YEAR, ShellScreen.MONTHS_BUILD_YEAR_FOUR, ShellScreen.MONTHS_SEASONS, ShellScreen.MONTHS_SEASONS_WHEEL -> BackAction.MONTHS_AREA
        ShellScreen.CLOCK_MAKE -> BackAction.CLOCK_AREA
        ShellScreen.FOLLOW_INSTRUCTIONS, ShellScreen.FOLLOW_TWO, ShellScreen.FOLLOW_SCHOOL, ShellScreen.FOLLOW_SCHOOL_ACTIONS, ShellScreen.FOLLOW_SCHOOL_ACTION_SEQUENCE, ShellScreen.FOLLOW_SCHOOL_ACTION_TRIPLE, ShellScreen.FOLLOW_CLASSROOM_HELPER_BOARD -> BackAction.FOLLOW_LEVELS
        ShellScreen.NUMBER_ORDER -> BackAction.NATIVE_HOME
        ShellScreen.ADD_TOGETHER, ShellScreen.ADD_CHALLENGE, ShellScreen.SUBTRACTION, ShellScreen.MIXED_ADDITION, ShellScreen.MAKE_FIVE, ShellScreen.COUNTING_TRAY, ShellScreen.CLOCK -> BackAction.NATIVE_HOME
        ShellScreen.COMPARE_QUANTITY -> BackAction.NATIVE_HOME
        ShellScreen.VOCABULARY -> BackAction.VOCABULARY_CHOOSER
        ShellScreen.COLOURS_EXPLORE, ShellScreen.COLOURS_FIND, ShellScreen.COLOURS_MATCH, ShellScreen.COLOUR_SORT_FROM_CHOOSER, ShellScreen.FOUR_COLOUR_SORT, ShellScreen.RAINBOW_EXPLORE, ShellScreen.RAINBOW_ORDER -> BackAction.COLOURS_CHOOSER
        ShellScreen.OCEAN_EXPLORE, ShellScreen.WOODLAND_EXPLORE, ShellScreen.UNDERGROUND_EXPLORE, ShellScreen.FRESHWATER_EXPLORE -> BackAction.HABITATS_CHOOSER
        ShellScreen.HABITATS_CHOOSER -> BackAction.ANIMALS_CATEGORY
        ShellScreen.HABITAT_MATCH -> BackAction.ANIMALS_CATEGORY
        ShellScreen.PREPOSITIONS, ShellScreen.LETTERS, ShellScreen.DAYS_SEASONS, ShellScreen.VOCABULARY_CHOOSER, ShellScreen.TELL_ME, ShellScreen.FOLLOW_LEVELS, ShellScreen.COLOUR_SORT, ShellScreen.ANIMAL_GROUPS, ShellScreen.WASH_HANDS, ShellScreen.SUBITISING, ShellScreen.QUANTITY_MATCH -> BackAction.NATIVE_HOME
        ShellScreen.SEASONS -> BackAction.SEASONS_CHOOSER
        ShellScreen.WILMA -> BackAction.WILMA_CHOOSER
        ShellScreen.COLOURS_CHOOSER -> BackAction.NATIVE_HOME
        ShellScreen.SEASONS_CHOOSER, ShellScreen.WILMA_CHOOSER, ShellScreen.MONTHS_CHOOSER -> BackAction.DAYS_HUB
    }
    val ownsWebSession: Boolean get() = screen == ShellScreen.WEB ||
        (screen == ShellScreen.OPTIONS && optionsOrigin == ShellScreen.WEB)
    fun openOptions() = if (screen == ShellScreen.OPTIONS) this else copy(screen = ShellScreen.OPTIONS, optionsOrigin = screen)
    fun closeOptions() = if (screen == ShellScreen.OPTIONS) copy(screen = optionsOrigin, optionsOrigin = ShellScreen.HOME) else this
    fun openDaysSeasons() = ShellNavigation(ShellScreen.DAYS_SEASONS)
    fun openLengthOrdering() = ShellNavigation(ShellScreen.LENGTH_ORDER)
    fun openLengthComparison() = ShellNavigation(ShellScreen.LENGTH_COMPARE)
    fun openConservationChooser() = ShellNavigation(ShellScreen.CONSERVATION_CHOOSER)
    fun openConservation(range:com.bellfamily.bastischool.learning.conservation.ConservationRange) = ShellNavigation(ShellScreen.CONSERVATION_GAME,conservationLimit=range.limit)
    val conservationConfig get() = com.bellfamily.bastischool.learning.conservation.ConservationRange.entries.single{it.limit==conservationLimit}
    fun openNumberStoriesChooser() = ShellNavigation(ShellScreen.NUMBER_STORIES_CHOOSER)
    fun openNumberStories(config: com.bellfamily.bastischool.learning.numberstories.StoryConfig) = ShellNavigation(
        ShellScreen.NUMBER_STORIES_GAME,storyMode=config.mode.key,storyLimit=config.range.limit)
    val storyConfig get() = com.bellfamily.bastischool.learning.numberstories.StoryConfig(
        com.bellfamily.bastischool.learning.numberstories.StoryMode.entries.single { it.key==storyMode },
        com.bellfamily.bastischool.learning.numberstories.StoryRange.entries.single { it.limit==storyLimit })
    fun openQuantityChangeChooser() = ShellNavigation(ShellScreen.QUANTITY_CHANGE_CHOOSER)
    fun openQuantityChange(config: com.bellfamily.bastischool.learning.quantitychange.ChangeConfig) = ShellNavigation(
        ShellScreen.QUANTITY_CHANGE_GAME,quantityMode=config.mode.key,quantityLimit=config.range.limit)
    val quantityConfig get() = com.bellfamily.bastischool.learning.quantitychange.ChangeConfig(
        com.bellfamily.bastischool.learning.quantitychange.ChangeMode.entries.single { it.key==quantityMode },
        com.bellfamily.bastischool.learning.quantitychange.ChangeRange.entries.single { it.limit==quantityLimit })
    fun openPatternChooser() = ShellNavigation(ShellScreen.PATTERN_CHOOSER)
    fun openPatternBuilder(level: com.bellfamily.bastischool.learning.patterns.PatternLevel) = ShellNavigation(ShellScreen.PATTERN_GAME,patternLevel=level.key)
    val patternConfig get() = com.bellfamily.bastischool.learning.patterns.PatternLevel.entries.single { it.key==patternLevel }
    fun openMemoryChooser() = ShellNavigation(ShellScreen.MEMORY_CHOOSER)
    fun openMemory(config: com.bellfamily.bastischool.learning.memory.MemoryConfig) = ShellNavigation(
        ShellScreen.MEMORY_GAME, memoryMode=config.mode.key, memoryPairs=config.pairs)
    val memoryConfig get() = com.bellfamily.bastischool.learning.memory.MemoryConfig(
        com.bellfamily.bastischool.learning.memory.MemoryMode.entries.single { it.key==memoryMode },memoryPairs)
    fun openTellMe() = ShellNavigation(ShellScreen.TELL_ME)
    fun openWashHands() = ShellNavigation(ShellScreen.WASH_HANDS)
    fun openAnimalGroups() = ShellNavigation(ShellScreen.ANIMAL_GROUPS)
    fun openHabitatMatching(returnPage: String = "category:ANIMALS") = ShellNavigation(
        screen = ShellScreen.HABITAT_MATCH,
        homePage = returnPage.takeIf(::validHomePage) ?: "category:ANIMALS")
    fun openHabitatsChooser(returnPage: String = "category:ANIMALS") = ShellNavigation(
        screen = ShellScreen.HABITATS_CHOOSER,
        homePage = returnPage.takeIf(::validHomePage) ?: "category:ANIMALS")
    fun openOceanExplore() = copy(screen = ShellScreen.OCEAN_EXPLORE, optionsOrigin = ShellScreen.HOME)
    fun openWoodlandExplore() = copy(screen = ShellScreen.WOODLAND_EXPLORE, optionsOrigin = ShellScreen.HOME)
    fun openUndergroundExplore() = copy(screen = ShellScreen.UNDERGROUND_EXPLORE, optionsOrigin = ShellScreen.HOME)
    fun openFreshwaterExplore() = copy(screen = ShellScreen.FRESHWATER_EXPLORE, optionsOrigin = ShellScreen.HOME)
    fun openColourSort() = ShellNavigation(ShellScreen.COLOUR_SORT)
    fun openColoursChooser() = ShellNavigation(ShellScreen.COLOURS_CHOOSER)
    fun openColoursExplore() = ShellNavigation(ShellScreen.COLOURS_EXPLORE)
    fun openColoursFind() = ShellNavigation(ShellScreen.COLOURS_FIND)
    fun openColoursMatch() = ShellNavigation(ShellScreen.COLOURS_MATCH)
    /** Separate shell route preserves the pre-chooser COLOUR_SORT restoration contract. */
    fun openColourSortFromChooser() = ShellNavigation(ShellScreen.COLOUR_SORT_FROM_CHOOSER)
    fun openFourColourSort() = ShellNavigation(ShellScreen.FOUR_COLOUR_SORT)
    fun openRainbowExplore() = ShellNavigation(ShellScreen.RAINBOW_EXPLORE)
    fun openRainbowOrder() = ShellNavigation(ShellScreen.RAINBOW_ORDER)
    fun openSubitising() = ShellNavigation(ShellScreen.SUBITISING)
    fun openQuantityMatch() = ShellNavigation(ShellScreen.QUANTITY_MATCH)
    fun openCompareQuantity() = ShellNavigation(ShellScreen.COMPARE_QUANTITY)
    fun openNumberOrder() = ShellNavigation(ShellScreen.NUMBER_ORDER)
    fun openClockPractice() = ShellNavigation(ShellScreen.CLOCK_MAKE)
    fun openClock() = ShellNavigation(ShellScreen.CLOCK)
    fun openAddTogether() = ShellNavigation(ShellScreen.ADD_TOGETHER)
    fun openAdditionChallenge() = ShellNavigation(ShellScreen.ADD_CHALLENGE)
    fun openSubtraction() = ShellNavigation(ShellScreen.SUBTRACTION)
    fun openMixedAddition() = ShellNavigation(ShellScreen.MIXED_ADDITION)
    fun openMakeFive() = ShellNavigation(ShellScreen.MAKE_FIVE)
    fun openVerbLibrary() = ShellNavigation(ShellScreen.VERB_LIBRARY, mode="verbExplorer")
    fun openVerbQuiz() = ShellNavigation(ShellScreen.VERB_QUIZ, mode="verbs")
    fun openVerbLesson(id:String):ShellNavigation {
        require(com.bellfamily.bastischool.learning.verbs.VerbContent.byId.containsKey(id))
        return copy(screen=ShellScreen.VERB_LESSON, optionsOrigin=ShellScreen.HOME, verbId=id)
    }
    fun returnFromVerb() = copy(screen=if(mode=="verbs")ShellScreen.VERB_QUIZ else ShellScreen.VERB_LIBRARY, verbId=null)
    fun openBuildFive() = ShellNavigation(ShellScreen.BUILD_FIVE)
    fun openBuildTen() = ShellNavigation(ShellScreen.BUILD_TEN)
    fun openCountingTray() = ShellNavigation(ShellScreen.COUNTING_TRAY)
    fun openFollowInstructions() = ShellNavigation(ShellScreen.FOLLOW_LEVELS)
    fun openFollowOne() = ShellNavigation(ShellScreen.FOLLOW_INSTRUCTIONS)
    fun openFollowTwo() = ShellNavigation(ShellScreen.FOLLOW_TWO)
    fun openFollowSchoolSkills() = ShellNavigation(ShellScreen.FOLLOW_SCHOOL)
    fun openFollowSchoolActions() = ShellNavigation(ShellScreen.FOLLOW_SCHOOL_ACTIONS)
    fun openFollowSchoolActionSequence() = ShellNavigation(ShellScreen.FOLLOW_SCHOOL_ACTION_SEQUENCE)
    fun openFollowSchoolActionTriple() = ShellNavigation(ShellScreen.FOLLOW_SCHOOL_ACTION_TRIPLE)
    fun openClassroomHelperBoard() = ShellNavigation(ShellScreen.FOLLOW_CLASSROOM_HELPER_BOARD)
    fun openVocabulary() = ShellNavigation(ShellScreen.VOCABULARY_CHOOSER)
    fun openVocabularyActivity() = ShellNavigation(ShellScreen.VOCABULARY)
    fun openMonthsFind() = ShellNavigation(ShellScreen.MONTHS_FIND)
    fun openMonthsMissing() = ShellNavigation(ShellScreen.MONTHS_MISSING)
    fun openMonthsBetween() = ShellNavigation(ShellScreen.MONTHS_BETWEEN)
    fun openMonthsBetweenWheel() = ShellNavigation(ShellScreen.MONTHS_BETWEEN_WHEEL)
    fun openMonthsRelations() = ShellNavigation(ShellScreen.MONTHS_RELATIONS)
    fun openMonthsBuildYear() = ShellNavigation(ShellScreen.MONTHS_BUILD_YEAR_LEVELS)
    fun openMonthsBuildYearThree() = ShellNavigation(ShellScreen.MONTHS_BUILD_YEAR)
    fun openMonthsBuildYearFour() = ShellNavigation(ShellScreen.MONTHS_BUILD_YEAR_FOUR)
    fun openMonthsSeasons() = ShellNavigation(ShellScreen.MONTHS_SEASONS)
    fun openMonthsSeasonsWheel() = ShellNavigation(ShellScreen.MONTHS_SEASONS_WHEEL)
    fun openMonths() = ShellNavigation(ShellScreen.MONTHS)
    fun openMonthsChooser() = ShellNavigation(ShellScreen.MONTHS_CHOOSER)
    fun openWilma() = ShellNavigation(ShellScreen.WILMA_CHOOSER)
    fun openWilmaChooser() = ShellNavigation(ShellScreen.WILMA_CHOOSER)
    fun openWilmaActivity() = ShellNavigation(ShellScreen.WILMA)
    fun openSeasons() = ShellNavigation(ShellScreen.SEASONS_CHOOSER)
    fun openSeasonsActivity() = ShellNavigation(ShellScreen.SEASONS)
    fun openPrepositions() = ShellNavigation(ShellScreen.PREPOSITIONS, mode = "positions")
    fun openSchoolStart() = ShellNavigation(ShellScreen.SCHOOL_START_HUB)
    fun openSchoolBag() = ShellNavigation(ShellScreen.SCHOOL_START_JOURNEY)
    fun openSchoolSoundPlay() = ShellNavigation(ShellScreen.SCHOOL_SOUND_PLAY)
    fun openSchoolDressing() = ShellNavigation(ShellScreen.SCHOOL_DRESSING)
    fun openSchoolTogether() = ShellNavigation(ShellScreen.SCHOOL_TOGETHER)
    fun updateTogether(expected: TogetherState, action: TogetherFlow.Action): ShellNavigation =
        if(screen != ShellScreen.SCHOOL_TOGETHER || together != expected) this else copy(together=TogetherFlow.reduce(expected, action))
    fun openSchoolSpatialCopy() = ShellNavigation(ShellScreen.SCHOOL_SPATIAL_COPY)
    fun openSchoolHearAct() = ShellNavigation(ShellScreen.SCHOOL_HEAR_ACT)
    fun selectHearActAction(id: String) = if (screen == ShellScreen.SCHOOL_HEAR_ACT && com.bellfamily.bastischool.learning.schoolstart.HearActContent.ids.any { it.value == id }) copy(hearActAction = id) else this
    fun selectSchoolDressingWord(id: String) = if (screen == ShellScreen.SCHOOL_DRESSING &&
        com.bellfamily.bastischool.learning.schoolstart.DressingContent.words.any { it.value == id }) copy(dressingWord = id) else this
    fun selectSchoolSoundWord(id: String) = if (screen == ShellScreen.SCHOOL_SOUND_PLAY &&
        com.bellfamily.bastischool.learning.soundplay.GermanSoundPlayContent.words.any { it.vocabularyId.value == id }) copy(soundPlayWord = id) else this
    fun updateSchoolStart(expected: SchoolStartState, action: SchoolStartFlow.Action): ShellNavigation {
        if(screen != ShellScreen.SCHOOL_START_JOURNEY || schoolStart != expected) return this
        return copy(schoolStart=SchoolStartFlow.reduce(expected, action))
    }
    fun openNounNumber() = ShellNavigation(ShellScreen.NOUN_NUMBER_LEARN)
    val nounSayState get() = NounSayState(com.bellfamily.bastischool.learning.models.ContentId(nounNumberWord), nounNumberCount, nounSayPhase, nounSayRevealed)
    fun openNounSay() = copy(screen=ShellScreen.NOUN_NUMBER_SAY, optionsOrigin=ShellScreen.HOME, nounSayPhase=NounSayPhase.ONE, nounSayRevealed=false)
    fun updateNounSay(expected: NounSayState, action: NounSay.Action): ShellNavigation {
        if(screen != ShellScreen.NOUN_NUMBER_SAY || nounSayState != expected) return this
        val next = NounSay.reduce(expected, action)
        return copy(nounNumberWord=next.vocabulary.value, nounNumberCount=next.pluralCount, nounSayPhase=next.phase, nounSayRevealed=next.revealed)
    }
    fun openLetters() = ShellNavigation(ShellScreen.LETTERS)
    fun openActivity(mode: String) = ShellNavigation(ShellScreen.WEB, mode = mode)
    fun home(failed: Boolean = false) = ShellNavigation(recoveryFailed = failed)
    fun browseHome(page: String): ShellNavigation {
        require(validHomePage(page))
        return ShellNavigation(homePage = page, recoveryFailed = recoveryFailed)
    }

    companion object {
        val modes = setOf("verbs", "count", "math", "positions", "letters", "time", "mixed", "verbExplorer")
        fun restore(screen: String?, origin: String?, mode: String?, session: String?, homePage: String? = null, verbId: String? = null, memoryMode: String? = null, memoryPairs: Int = 2, patternLevel: String? = null, quantityMode: String? = null, quantityLimit: Int = 5, storyMode: String? = null, storyLimit: Int = 5, conservationLimit: Int = 5, nounNumberWord: String? = null, nounNumberCount: Int = 2, nounSayPhase: String? = null, nounSayRevealed: Boolean = false, schoolStartVersion: Int = 0, schoolStartPack: String? = null, schoolStartWord: String? = null, schoolStartStage: String? = null, schoolStartRevealed: Boolean = false, soundPlayWord: String? = null, dressingWord: String? = null, hearActAction: String? = null, togetherVersion: Int = 0, togetherCard: String? = null, togetherPhrase: String? = null, togetherRevealed: Boolean = false, togetherPaused: Boolean = false): ShellNavigation {
            if (screen == null) return ShellNavigation()
            val destination = ShellScreen.entries.firstOrNull { it.name == screen }
                ?: return ShellNavigation(recoveryFailed = true)
            val parent = ShellScreen.entries.firstOrNull { it.name == origin && it != ShellScreen.OPTIONS }
                ?: ShellScreen.HOME
            val browsing = destination == ShellScreen.HOME || destination == ShellScreen.OPTIONS && parent == ShellScreen.HOME
            val habitatRoute = destination in setOf(ShellScreen.HABITATS_CHOOSER, ShellScreen.OCEAN_EXPLORE, ShellScreen.WOODLAND_EXPLORE, ShellScreen.UNDERGROUND_EXPLORE, ShellScreen.FRESHWATER_EXPLORE, ShellScreen.HABITAT_MATCH) ||
                destination == ShellScreen.OPTIONS && parent in setOf(ShellScreen.HABITATS_CHOOSER, ShellScreen.OCEAN_EXPLORE, ShellScreen.WOODLAND_EXPLORE, ShellScreen.UNDERGROUND_EXPLORE, ShellScreen.FRESHWATER_EXPLORE, ShellScreen.HABITAT_MATCH)
            if ((destination==ShellScreen.VERB_LESSON || destination==ShellScreen.OPTIONS&&parent==ShellScreen.VERB_LESSON) &&
                !com.bellfamily.bastischool.learning.verbs.VerbContent.byId.containsKey(verbId)) return ShellNavigation(recoveryFailed=true)
            val memoryRoute = destination == ShellScreen.MEMORY_GAME || destination == ShellScreen.OPTIONS && parent == ShellScreen.MEMORY_GAME
            if(memoryRoute && (memoryMode !in setOf("animals","numbers") || memoryPairs !in 2..4)) return ShellNavigation(recoveryFailed=true)
            val conservationRoute = destination==ShellScreen.CONSERVATION_GAME || destination==ShellScreen.OPTIONS && parent==ShellScreen.CONSERVATION_GAME
            if(conservationRoute && conservationLimit !in setOf(5,10)) return ShellNavigation(recoveryFailed=true)
            val storyRoute = destination==ShellScreen.NUMBER_STORIES_GAME || destination==ShellScreen.OPTIONS && parent==ShellScreen.NUMBER_STORIES_GAME
            if(storyRoute && (storyMode !in setOf("add","take_away") || storyLimit !in setOf(5,10))) return ShellNavigation(recoveryFailed=true)
            val quantityRoute = destination==ShellScreen.QUANTITY_CHANGE_GAME || destination==ShellScreen.OPTIONS && parent==ShellScreen.QUANTITY_CHANGE_GAME
            if(quantityRoute && (quantityMode !in setOf("more","less") || quantityLimit !in setOf(5,10))) return ShellNavigation(recoveryFailed=true)
            val patternRoute = destination==ShellScreen.PATTERN_GAME || destination==ShellScreen.OPTIONS && parent==ShellScreen.PATTERN_GAME
            if(patternRoute && patternLevel !in setOf("ab","aab","abc")) return ShellNavigation(recoveryFailed=true)
            val nounNumberRoute = destination in setOf(ShellScreen.NOUN_NUMBER_LEARN, ShellScreen.NOUN_NUMBER_PRACTICE, ShellScreen.NOUN_NUMBER_SAY) ||
                destination == ShellScreen.OPTIONS && parent in setOf(ShellScreen.NOUN_NUMBER_LEARN, ShellScreen.NOUN_NUMBER_PRACTICE, ShellScreen.NOUN_NUMBER_SAY)
            if(nounNumberRoute && (com.bellfamily.bastischool.learning.grammar.NounNumberContent.words.none { it.vocabulary.value == nounNumberWord } || nounNumberCount !in 2..3))
                return ShellNavigation(recoveryFailed=true)
            val sayRoute = destination == ShellScreen.NOUN_NUMBER_SAY || destination == ShellScreen.OPTIONS && parent == ShellScreen.NOUN_NUMBER_SAY
            if(sayRoute && NounSayPhase.entries.none { it.key == nounSayPhase }) return ShellNavigation(recoveryFailed=true)
            val soundPlayRoute = destination == ShellScreen.SCHOOL_SOUND_PLAY || destination == ShellScreen.OPTIONS && parent == ShellScreen.SCHOOL_SOUND_PLAY
            val soundWord = soundPlayWord ?: "school.book"
            if (soundPlayRoute && com.bellfamily.bastischool.learning.soundplay.GermanSoundPlayContent.words.none { it.vocabularyId.value == soundWord }) return ShellNavigation(recoveryFailed=true)
            val dressingRoute = destination == ShellScreen.SCHOOL_DRESSING || destination == ShellScreen.OPTIONS && parent == ShellScreen.SCHOOL_DRESSING
            val selectedDressingWord = dressingWord ?: "clothing.sock"
            if (dressingRoute && com.bellfamily.bastischool.learning.schoolstart.DressingContent.words.none { it.value == selectedDressingWord }) return ShellNavigation(recoveryFailed=true)
            val hearActRoute = destination == ShellScreen.SCHOOL_HEAR_ACT || destination == ShellScreen.OPTIONS && parent == ShellScreen.SCHOOL_HEAR_ACT
            val selectedHearAct = hearActAction ?: "school_action.book_desk"
            if (hearActRoute && com.bellfamily.bastischool.learning.schoolstart.HearActContent.ids.none { it.value == selectedHearAct }) return ShellNavigation(recoveryFailed=true)
            val schoolJourney = destination == ShellScreen.SCHOOL_START_JOURNEY || destination == ShellScreen.OPTIONS && parent == ShellScreen.SCHOOL_START_JOURNEY
            val school = if(schoolJourney) SchoolStartFlow.restore(schoolStartVersion,schoolStartPack,schoolStartWord,schoolStartStage,schoolStartRevealed)
                ?: return ShellNavigation(recoveryFailed=true) else SchoolStartState()
            val togetherRoute = destination == ShellScreen.SCHOOL_TOGETHER || destination == ShellScreen.OPTIONS && parent == ShellScreen.SCHOOL_TOGETHER
            val together = if(togetherRoute) TogetherFlow.restore(togetherVersion,togetherCard,togetherPhrase,togetherRevealed,togetherPaused)
                ?: return ShellNavigation(recoveryFailed=true) else TogetherState()
            val route = ShellNavigation(destination, parent, mode ?: "verbs", together=together, verbId=verbId, schoolStart=school, soundPlayWord=if(soundPlayRoute)soundWord else "school.book", dressingWord=if(dressingRoute)selectedDressingWord else "clothing.sock", hearActAction=if(hearActRoute)selectedHearAct else "school_action.book_desk",
                nounSayPhase=if(sayRoute)NounSayPhase.entries.single { it.key == nounSayPhase }else NounSayPhase.ONE,
                nounSayRevealed=sayRoute && nounSayRevealed,
                nounNumberWord=if(nounNumberRoute)requireNotNull(nounNumberWord)else "food.banana", nounNumberCount=if(nounNumberRoute)nounNumberCount else 2,
                conservationLimit=if(conservationRoute)conservationLimit else 5,
                storyMode=if(storyRoute)requireNotNull(storyMode)else "add",storyLimit=if(storyRoute)storyLimit else 5,
                quantityMode=if(quantityRoute)requireNotNull(quantityMode)else "more",quantityLimit=if(quantityRoute)quantityLimit else 5,
                patternLevel=if(patternRoute)requireNotNull(patternLevel)else "ab",
                memoryMode=if(memoryRoute)requireNotNull(memoryMode)else "animals",memoryPairs=if(memoryRoute)memoryPairs else 2,
                homePage = homePage?.takeIf { (browsing || habitatRoute) && validHomePage(it) }
                    ?: if (habitatRoute) "category:ANIMALS" else "home")
            if (route.ownsWebSession && (mode !in modes || !LegacyCheckpoint.accepts(session))) return ShellNavigation(recoveryFailed = true)
            return route
        }
    }
}

/** The JS bridge publishes synchronously. Android can save the latest complete
 * checkpoint without waiting for evaluateJavascript during onSaveInstanceState.
 * Each WebView owns a separate mailbox; a disposed view cannot overwrite its successor. */
internal class LegacyCheckpoint(initial: String? = null) {
    private val latest = AtomicReference(initial?.takeIf { accepts(it) })
    fun publish(value: String) { latest.set(value.takeIf { accepts(it) }) }
    fun read(): String? = latest.get()
    companion object {
        const val MAX_CHARS = 100_000
        fun accepts(value: String?) = value != null && value.isNotBlank() && value.length <= MAX_CHARS
    }
}

/** Coalesce Back while JavaScript responds; navigation invalidates its callback. */
internal class LegacyBackGate {
    private var revision = 0L
    private var pending = false
    val isPending: Boolean get() = pending
    fun begin(): Long? { if (pending) return null; pending = true; return revision }
    fun finish(ticket: Long): Boolean {
        if (ticket != revision || !pending) return false
        pending = false; return true
    }
    fun invalidate() { revision++; pending = false }
}
