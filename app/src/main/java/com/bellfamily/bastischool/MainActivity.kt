package com.bellfamily.bastischool

import com.bellfamily.bastischool.ui.common.LocalLargerSupportText
import com.bellfamily.bastischool.ui.common.SupportTextSetting
import com.bellfamily.bastischool.ui.home.*
import com.bellfamily.bastischool.ui.grammar.NounNumberViewModel
import com.bellfamily.bastischool.ui.grammar.NounNumberScreen
import com.bellfamily.bastischool.ui.grammar.NounSayScreen
import com.bellfamily.bastischool.ui.schoolstart.*
import com.bellfamily.bastischool.ui.spatialcopy.*
import com.bellfamily.bastischool.ui.soundplay.*
import com.bellfamily.bastischool.ui.dressing.*
import com.bellfamily.bastischool.learning.soundplay.GermanSoundPlayContent
import com.bellfamily.bastischool.learning.schoolstart.*
import com.bellfamily.bastischool.learning.grammar.NounSay
import com.bellfamily.bastischool.ui.options.NativeOptions
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.speech.tts.TextToSpeech
import android.speech.tts.Voice
import android.speech.tts.UtteranceProgressListener
import org.json.JSONObject
import android.view.View
import android.webkit.JavascriptInterface
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.ui.platform.LocalDensity
import com.bellfamily.bastischool.ui.common.NativeScreenHeader
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.key
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.WindowCompat
import androidx.lifecycle.ViewModelProvider
import com.bellfamily.bastischool.ui.prepositions.PrepositionsViewModel
import com.bellfamily.bastischool.ui.prepositions.PrepositionsScreen
import com.bellfamily.bastischool.ui.seasons.*
import com.bellfamily.bastischool.ui.wilma.*
import com.bellfamily.bastischool.ui.vocabulary.*
import com.bellfamily.bastischool.ui.letters.*
import com.bellfamily.bastischool.ui.tellme.*
import com.bellfamily.bastischool.ui.followinstructions.*
import com.bellfamily.bastischool.ui.subitising.*
import com.bellfamily.bastischool.ui.clock.*
import com.bellfamily.bastischool.ui.months.*
import com.bellfamily.bastischool.learning.months.MonthsMode
import com.bellfamily.bastischool.ui.quantitymatch.*
import com.bellfamily.bastischool.ui.comparequantity.*
import com.bellfamily.bastischool.ui.numberorder.*
import com.bellfamily.bastischool.ui.addition.*
import com.bellfamily.bastischool.ui.verbs.*
import com.bellfamily.bastischool.ui.bonds.*
import com.bellfamily.bastischool.learning.bonds.BondLevel
import com.bellfamily.bastischool.learning.verbs.VerbContent
import com.bellfamily.bastischool.learning.session.CompletionState
import com.bellfamily.bastischool.ui.counting.CountingTrayScreen
import com.bellfamily.bastischool.ui.counting.CountingTrayViewModel
import com.bellfamily.bastischool.ui.coloursort.*
import com.bellfamily.bastischool.ui.colours.*
import com.bellfamily.bastischool.learning.colours.RainbowOrderAction
import com.bellfamily.bastischool.ui.animalgroups.*
import com.bellfamily.bastischool.ui.habitats.*
import com.bellfamily.bastischool.ui.washhands.*
import androidx.compose.runtime.CompositionLocalProvider
import com.bellfamily.bastischool.ui.common.CelebrationArtViewModel
import com.bellfamily.bastischool.ui.common.LocalCelebrationArt
import com.bellfamily.bastischool.audio.AudioMode
import com.bellfamily.bastischool.audio.CelebrationSound
import com.bellfamily.bastischool.audio.android.AndroidPopSound
import com.bellfamily.bastischool.learning.session.SessionPhase
import com.bellfamily.bastischool.learning.seasons.SeasonsPhase
import com.bellfamily.bastischool.learning.vocabulary.VocabularyPhase
import com.bellfamily.bastischool.learning.wilma.WilmaPhase
import com.bellfamily.bastischool.learning.models.ContentLanguage
import com.bellfamily.bastischool.ui.memory.*
import com.bellfamily.bastischool.ui.patterns.*
import com.bellfamily.bastischool.ui.numberstories.*
import com.bellfamily.bastischool.ui.conservation.*
import com.bellfamily.bastischool.ui.length.*
import com.bellfamily.bastischool.ui.quantitychange.*
import com.bellfamily.bastischool.learning.models.ContentId

private val Sky = Color(0xFF79CEF7)
private val Grass = Color(0xFFA8E66C)
private val Ink = Color(0xFF18324A)
private val Gold = Color(0xFFFFD76A)
private val PaleBlue = Color(0xFFEAF7FC)
private val PaleYellow = Color(0xFFFFF5C8)


internal data class HomeCard(
    val emoji: String,
    val titleEn: String,
    val titleDe: String,
    val descriptionEn: String,
    val descriptionDe: String,
    val mode: String? = null,
    val verbExplorer: Boolean = false,
    val play: Boolean = false
)

private val homeCards = listOf(
    HomeCard("💬", "Tell Me!", "Erzähl mal!", "Talk about an adventure picture.", "Erzähle von einem Abenteuerbild.", mode = "tellme"),
    HomeCard("📚", "Vocabulary Booster", "Wortschatz", "Explore animals, classroom words, food and drink.", "Tiere, Klassenzimmer, Essen und Trinken entdecken.", mode = "vocabulary"),
    HomeCard("🎬", "Learn Verbs", "Verben lernen", "Watch, hear and learn each action.", "Aktionen anschauen, anhören und lernen.", verbExplorer = true),
    HomeCard("🔤", "Animal First Letters", "Tier-Anfangsbuchstaben", "Which animal starts with this letter?", "Welches Tier beginnt mit diesem Buchstaben?", "letters"),
    HomeCard("🔢", "Numbers", "Zahlen", "Count and order numbers up to your level.", "Zahlen zählen und ordnen.", "count"),
    HomeCard("📅", "Days & Seasons", "Tage & Jahreszeiten", "Days of the week and four seasons.", "Wochentage und Jahreszeiten.", "time"),
    HomeCard("🦘", "Animal Actions", "Tier-Aktionen", "Jump, swim, fly and make animal sounds.", "Springen, schwimmen, fliegen und Tiergeräusche.", "verbs"),
    HomeCard("", "How many?", "Wie viele?", "Recognise dot groups from 1 to 5.", "Erkenne Punktgruppen von 1 bis 5.", "subitising"),
    HomeCard("🔗", "Numbers & Groups", "Zahlen & Mengen", "Match numerals and dot groups.", "Ordne Zahlen und Punktgruppen zu.", "quantityMatch"),
    HomeCard("⚖️", "More or Fewer", "Mehr oder weniger", "Compare two groups.", "Vergleiche zwei Gruppen.", "compareQuantity"),
    HomeCard("↔️", "Number Order", "Zahlenfolge", "Before, after and missing numbers.", "Vorher, nachher und fehlende Zahlen.", "numberOrder"),
    HomeCard("◷", "Clock & Time", "Uhr & Zeit", "Move the long hand and explore time.", "Bewege den langen Zeiger und entdecke die Uhrzeit.", "clock"),
    HomeCard("🧩", "Add Together", "Zusammenzählen", "Combine two small groups.", "Verbinde zwei kleine Gruppen.", "addTogether"),
    HomeCard("➕", "Add Bigger Numbers", "Größere Zahlen addieren", "Add groups up to 20.", "Addiere Gruppen bis 20.", "addChallenge"),
    HomeCard("➖", "Take Away", "Wegnehmen", "Take away groups within 5.", "Nimm Mengen bis 5 weg.", "subtraction"),
    HomeCard("🔀", "Mixed Addition", "Gemischte Plusaufgaben", "Mix small sums and bigger addition.", "Mische kleine und größere Plusaufgaben.", "mixedAddition"),
    HomeCard("", "Build 5", "Fünf legen", "Add eggs to complete a group of five.", "Ergänze Eier zu einer Gruppe mit fünf.", "buildFive"),
    HomeCard("", "Build 10", "Zehn legen", "Add eggs to complete a group of ten.", "Ergänze Eier zu einer Gruppe mit zehn.", "buildTen"),
    HomeCard("🖐️", "Make 5", "Fünf ergänzen", "Find the dots that complete a five-frame.", "Finde die Punkte, die das Fünferfeld füllen.", "makeFive"),
    HomeCard("🦖", "Build a Dinosaur Group", "Dinosauriergruppe legen", "Tap dinosaurs into a five-space tray to make a number.", "Lege Dinosaurier ins Fünferfeld, bis die Zahl passt.", "countingTray"),
    HomeCard("➕", "Easy Maths", "Einfache Mathe", "Add and take away within 10.", "Plus und Minus bis 10.", "math"),
    HomeCard("📦", "Prepositions", "Präpositionen", "In, on, under, behind, next to and between.", "In, auf, unter, hinter, neben und zwischen.", "positions"),
    HomeCard("🌟", "Mixed Adventure", "Gemischtes Abenteuer", "A little bit of everything.", "Von allem ein bisschen.", "mixed"),
    HomeCard("🐉", "Dragon Treasure Hunt", "Drachenschatz", "A future adventure game.", "Ein zukünftiges Abenteuerspiel.", play = true),
    HomeCard("🦖", "Dinosaur Rescue", "Dinosaurier-Rettung", "A future adventure game.", "Ein zukünftiges Abenteuerspiel.", play = true),
    HomeCard("", "Memory Pairs", "Paare merken", "Find animal pairs or match numbers and groups.", "Finde Tierpaare oder ordne Zahlen und Mengen zu.", mode = "memoryPairs"),
    HomeCard("🐊", "Crocodile Snap", "Krokodil-Schnapp", "A future reaction game.", "Ein zukünftiges Reaktionsspiel.", play = true),
    HomeCard("🧼", "Wash Hands", "Hände waschen", "Put the steps in order.", "Ordne die Schritte.", mode = "washHands"),
    HomeCard("🌊", "Explore Habitats", "Lebensräume entdecken", "Explore a place and meet its animals.", "Entdecke einen Lebensraum und lerne seine Tiere kennen.", mode = "exploreHabitats"),
    HomeCard("🦉", "Match Animals to Habitats", "Tiere und Lebensräume zuordnen", "Match familiar animals with places we explored.", "Ordne bekannte Tiere den entdeckten Orten zu.", mode = "matchHabitats"),
    HomeCard("🐋", "Animal Groups", "Tiere zuordnen", "Group animals by where they live.", "Ordne Tiere nach ihrem Lebensraum zu.", mode = "animalGroups"),
    HomeCard("🎨", "Colour Sort", "Farben sortieren", "Put matching colours together.", "Sortiere Dinge nach ihrer Farbe.", mode = "colourSort"),
    HomeCard("👂", "Follow the Instructions", "Anweisungen folgen", "Listen, follow steps and practise classroom routines.", "Zuhören, Schritten folgen und Schulabläufe üben.", mode = "follow"),
    HomeCard("", "Pattern Builder", "Muster bauen", "Continue patterns with animals and shapes.", "Setze Muster mit Tieren und Formen fort.", mode = "patternBuilder"),
    HomeCard("", "One More / One Less", "Eins mehr / eins weniger", "Add or take away one animal, then check your group.", "Lege ein Tier dazu oder nimm eins weg und prüfe deine Gruppe.", mode = "quantityChange"),
    HomeCard("", "Number Stories", "Rechengeschichten", "Build the answer to stories by the pond and at a picnic.", "Baue die Antwort zu Geschichten am Teich und beim Picknick.", mode = "numberStories"),
    HomeCard("", "Same Amount", "Gleich viele", "Move pictures and compare how many there are before and now.", "Verschiebe Bilder und vergleiche die Anzahl vorher und jetzt.", mode = "conservation"),
    HomeCard("", "Longer / Shorter", "Länger / kürzer", "Line up two strips and compare their lengths.", "Lege zwei Streifen an eine Linie und vergleiche ihre Längen.", mode = "lengthComparison"),
    HomeCard("", "Order by Length", "Nach Länge ordnen", "Arrange three strips from shortest to longest.", "Ordne drei Streifen von kurz nach lang.", mode = "lengthOrder"),
    HomeCard("", "One and Many", "Einzahl und Mehrzahl", "Hear and practise one banana, two bananas and other everyday words.", "Höre und übe eine Banane, zwei Bananen und andere Alltagswörter.", "nounNumber"),
    HomeCard("", "Getting Ready for School", "Mein Schulstart", "Explore, talk and try things together.", "Entdecken, sprechen und gemeinsam ausprobieren.", "schoolStart")
)

/** Filter only after the historical group boundaries, preserving live entry order. */
internal fun homeCardGroups(): List<List<HomeCard>> = listOf(
    homeCards.take(5), homeCards.slice(5..8), homeCards.drop(9)
).map { group -> group.filterNot { it.play } }

class MainActivity : ComponentActivity() {
    private val celebrationSound = CelebrationSound(AndroidPopSound())
    private lateinit var nativeTellMe: TellMeViewModel
    private lateinit var nativeWashHands: WashHandsViewModel
    private lateinit var nativeAnimalGroups: AnimalGroupsViewModel
    private lateinit var nativeOceanExplore: OceanExploreViewModel
    private lateinit var nativeWoodlandExplore: WoodlandExploreViewModel
    private lateinit var nativeUndergroundExplore: UndergroundExploreViewModel
    private lateinit var nativeFreshwaterExplore: FreshwaterExploreViewModel
    private lateinit var nativeHabitatMatching: HabitatMatchingViewModel
    private lateinit var nativeColourSort: ColourSortViewModel
    private lateinit var nativeColours: ColoursViewModel
    private lateinit var nativeColourMatch: MatchColoursViewModel
    private lateinit var nativeFourColourSort: FourColourSortViewModel
    private lateinit var nativeRainbowOrder: RainbowOrderViewModel
    private lateinit var nativeMonths: MonthsViewModel
    private lateinit var nativeClock: ClockViewModel
    private lateinit var nativeSubitising: SubitisingViewModel
    private lateinit var nativeQuantityMatch: QuantityMatchViewModel
    private lateinit var nativeCompareQuantity: CompareQuantityViewModel
    private lateinit var nativeNumberOrder: NumberOrderViewModel
    private lateinit var nativeAddition: AdditionViewModel
    private lateinit var nativeAdditionChallenge: AdditionChallengeViewModel
    private lateinit var nativeSubtraction: SubtractionViewModel
    private lateinit var nativeMixedAddition: MixedAdditionViewModel
    private lateinit var nativeMakeFive: MakeFiveViewModel
    private lateinit var nativeVerbs: VerbsQuizViewModel
    private lateinit var nativeVerbExplorer: VerbExplorerViewModel
    private lateinit var nativeBuildFive: BuildFiveViewModel
    private lateinit var nativeSpatialCopy: SpatialCopyViewModel
    private lateinit var nativeLengthOrder: LengthOrderingViewModel
    private lateinit var nativeLength: LengthComparisonViewModel
    private lateinit var nativeConservation: ConservationViewModel
    private lateinit var nativeNumberStories: NumberStoriesViewModel
    private lateinit var nativeQuantityChange: QuantityChangeViewModel
    private lateinit var nativePatterns: PatternBuilderViewModel
    private lateinit var nativeMemory: MemoryPairsViewModel
    private lateinit var nativeBuildTen: BuildTenViewModel
    private lateinit var nativeCountingTray: CountingTrayViewModel
    private lateinit var nativeFollow: FollowViewModel
    private lateinit var nativeSeasons: SeasonsViewModel
    private lateinit var nativeVocabulary: VocabularyViewModel
    private lateinit var nativeTogether: TogetherViewModel
    private lateinit var nativeSchoolStart: SchoolStartViewModel
    private lateinit var nativeSoundPlay: GermanSoundPlayViewModel
    private lateinit var nativeDressing: DressingViewModel
    private lateinit var nativeHearAct: HearActViewModel
    private lateinit var nativeNounNumber: NounNumberViewModel
    private lateinit var nativeLetters: LettersViewModel
    private lateinit var nativeWilma: WilmaViewModel
    private lateinit var nativePositions: PrepositionsViewModel
    private lateinit var prefs: android.content.SharedPreferences
    private var webView: WebView? = null
    private var tts: TextToSpeech? = null
    private var audioStatus by mutableStateOf("initialising")
    private var foreground = false
    private var utteranceSerial = 0L
    private var navigation by mutableStateOf(ShellNavigation())
    private var checkpoint = LegacyCheckpoint()
    private var restoredSession: String? = null
    private var webReady = false
    private val backGate = LegacyBackGate()
    private val speech = LegacySpeech<Voice>(
        stopEngine = { tts?.stop(); Unit },
        play = { voice, text, id ->
            val engine = tts
            engine != null && engine.setVoice(voice) == TextToSpeech.SUCCESS &&
                engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, id) == TextToSpeech.SUCCESS
        },
        statusChanged = { audioStatus = it }
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        prefs = getSharedPreferences("basti_shell", Context.MODE_PRIVATE)
        nativePositions = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[PrepositionsViewModel::class.java]
        nativeSeasons = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[SeasonsViewModel::class.java]
        nativeVocabulary = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[VocabularyViewModel::class.java]
        nativeNounNumber = ViewModelProvider(this)[NounNumberViewModel::class.java]
        nativeTogether = ViewModelProvider(this)[TogetherViewModel::class.java]
        nativeSchoolStart = ViewModelProvider(this)[SchoolStartViewModel::class.java]
        nativeSoundPlay = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[GermanSoundPlayViewModel::class.java]
        nativeDressing = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[DressingViewModel::class.java]
        nativeHearAct = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[HearActViewModel::class.java]
        nativeLetters = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[LettersViewModel::class.java]
        nativeWilma = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[WilmaViewModel::class.java]
        nativeTellMe = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[TellMeViewModel::class.java]
        nativeColourSort = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[ColourSortViewModel::class.java]
        nativeColours = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[ColoursViewModel::class.java]
        nativeColourMatch = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[MatchColoursViewModel::class.java]
        nativeFourColourSort = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[FourColourSortViewModel::class.java]
        nativeRainbowOrder = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[RainbowOrderViewModel::class.java]
        nativeAnimalGroups = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[AnimalGroupsViewModel::class.java]
        nativeOceanExplore = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[OceanExploreViewModel::class.java]
        nativeWoodlandExplore = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[WoodlandExploreViewModel::class.java]
        nativeUndergroundExplore = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[UndergroundExploreViewModel::class.java]
        nativeFreshwaterExplore = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[FreshwaterExploreViewModel::class.java]
        nativeHabitatMatching = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[HabitatMatchingViewModel::class.java]
        nativeWashHands = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[WashHandsViewModel::class.java]
        nativeMonths = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[MonthsViewModel::class.java]
        nativeClock = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[ClockViewModel::class.java]
        nativeSubitising = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[SubitisingViewModel::class.java]
        nativeQuantityMatch = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[QuantityMatchViewModel::class.java]
        nativeCompareQuantity = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[CompareQuantityViewModel::class.java]
        nativeNumberOrder = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[NumberOrderViewModel::class.java]
        nativeAddition = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[AdditionViewModel::class.java]
        nativeAdditionChallenge = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[AdditionChallengeViewModel::class.java]
        nativeSubtraction = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[SubtractionViewModel::class.java]
        nativeMixedAddition = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[MixedAdditionViewModel::class.java]
        nativeMakeFive = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[MakeFiveViewModel::class.java]
        nativeCountingTray = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[CountingTrayViewModel::class.java]
        nativeFollow = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[FollowViewModel::class.java]
        nativeVerbs = ViewModelProvider(this)[VerbsQuizViewModel::class.java]
        nativeVerbExplorer = ViewModelProvider(this)[VerbExplorerViewModel::class.java]
        nativeBuildFive = ViewModelProvider(this)[BuildFiveViewModel::class.java]
        nativeBuildTen = ViewModelProvider(this)[BuildTenViewModel::class.java]
        nativeMemory = ViewModelProvider(this)[MemoryPairsViewModel::class.java]
        nativeSpatialCopy = ViewModelProvider(this)[SpatialCopyViewModel::class.java]
        nativeLengthOrder = ViewModelProvider(this)[LengthOrderingViewModel::class.java]
        nativeLength = ViewModelProvider(this)[LengthComparisonViewModel::class.java]
        nativeConservation = ViewModelProvider(this)[ConservationViewModel::class.java]
        nativeNumberStories = ViewModelProvider(this)[NumberStoriesViewModel::class.java]
        nativeQuantityChange = ViewModelProvider(this)[QuantityChangeViewModel::class.java]
        nativePatterns = ViewModelProvider(this)[PatternBuilderViewModel::class.java]
        configurePositions()
        restoredSession = savedInstanceState?.getString("legacySession")
        navigation = ShellNavigation.restore(savedInstanceState?.getString("screen"),
            savedInstanceState?.getString("optionsOrigin"), savedInstanceState?.getString("webMode"), restoredSession,
            savedInstanceState?.getString("homePage"), savedInstanceState?.getString("verbId"),
            savedInstanceState?.getString("memoryMode"), savedInstanceState?.getInt("memoryPairs",2) ?: 2, savedInstanceState?.getString("patternLevel"),
            savedInstanceState?.getString("quantityMode"), savedInstanceState?.getInt("quantityLimit",5) ?: 5,
            savedInstanceState?.getString("storyMode"), savedInstanceState?.getInt("storyLimit",5) ?: 5, savedInstanceState?.getInt("conservationLimit",5) ?: 5, savedInstanceState?.getString("nounNumberWord"), savedInstanceState?.getInt("nounNumberCount",2) ?: 2, savedInstanceState?.getString("nounSayPhase"), savedInstanceState?.getBoolean("nounSayRevealed",false) ?: false,
            savedInstanceState?.getInt("schoolStartVersion",0) ?: 0, savedInstanceState?.getString("schoolStartPack"),
            savedInstanceState?.getString("schoolStartWord"), savedInstanceState?.getString("schoolStartStage"), savedInstanceState?.getBoolean("schoolStartRevealed",false) ?: false, savedInstanceState?.getString("soundPlayWord"), savedInstanceState?.getString("dressingWord"), savedInstanceState?.getString("hearActAction"),
            savedInstanceState?.getInt("togetherVersion",0) ?: 0, savedInstanceState?.getString("togetherCard"),
            savedInstanceState?.getString("togetherPhrase"), savedInstanceState?.getBoolean("togetherRevealed",false) ?: false, savedInstanceState?.getBoolean("togetherPaused",false) ?: false)
        if (!navigation.ownsWebSession) restoredSession = null
        checkpoint = LegacyCheckpoint(restoredSession)
        tts = TextToSpeech(this) { status ->
            // Post so the constructor assignment is complete even for an immediate callback.
            window.decorView.post {
                val engine = tts ?: return@post
                engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(id: String) = Unit
                    override fun onDone(id: String) = runOnUiThread { speech.completed(id, true) }
                    @Deprecated("Platform callback")
                    override fun onError(id: String) = runOnUiThread { speech.completed(id, false) }
                    override fun onError(id: String, code: Int) = runOnUiThread { speech.completed(id, false) }
                    override fun onStop(id: String, interrupted: Boolean) = runOnUiThread { speech.completed(id, false) }
                })
                engine.setSpeechRate(0.88f)
                engine.setPitch(1.0f)
                val installed = try { engine.voices.orEmpty().map {
                    LegacySpeech.OfflineVoice(it, it.name, it.locale.language, it.locale.country, it.isNetworkConnectionRequired,
                        !it.features.orEmpty().contains(TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED))
                } } catch (_: RuntimeException) { emptyList() }
                speech.initialise(status == TextToSpeech.SUCCESS, installed)
            }
        }
        val celebrationArt = ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))[CelebrationArtViewModel::class.java]
        setContent { CompositionLocalProvider(LocalCelebrationArt provides celebrationArt.images) { BastiApp() } }
    }

    @Composable
    @OptIn(ExperimentalMaterial3Api::class)
    private fun BastiApp() {
        val screen = navigation.screen
        // Native learning screens that already show a title in their content do not
        // need a second copy in the shell. Completion screens retain the shell title
        // because their content is a summary rather than the active activity heading.
        val contentOwnsTitle = when (screen) {
            ShellScreen.SCHOOL_TOGETHER, ShellScreen.SCHOOL_START_HUB, ShellScreen.SCHOOL_START_JOURNEY, ShellScreen.SCHOOL_SOUND_PLAY, ShellScreen.SCHOOL_DRESSING, ShellScreen.SCHOOL_HEAR_ACT, ShellScreen.NOUN_NUMBER_LEARN, ShellScreen.NOUN_NUMBER_SAY -> true
            ShellScreen.NOUN_NUMBER_PRACTICE -> nativeNounNumber.state?.phase != SessionPhase.COMPLETED
            ShellScreen.SCHOOL_SPATIAL_COPY -> nativeSpatialCopy.state?.completed != true
            ShellScreen.LENGTH_ORDER -> nativeLengthOrder.state?.completed != true
            ShellScreen.LENGTH_COMPARE -> nativeLength.state?.completed != true
            ShellScreen.CONSERVATION_CHOOSER -> true
            ShellScreen.CONSERVATION_GAME -> nativeConservation.state?.completed != true
            ShellScreen.NUMBER_STORIES_CHOOSER -> true
            ShellScreen.QUANTITY_CHANGE_CHOOSER -> true
            ShellScreen.NUMBER_STORIES_GAME -> nativeNumberStories.state?.completed != true
            ShellScreen.QUANTITY_CHANGE_GAME -> nativeQuantityChange.state?.completed != true
            ShellScreen.PATTERN_CHOOSER -> true
            ShellScreen.PATTERN_GAME -> nativePatterns.state?.completed != true
            ShellScreen.MEMORY_CHOOSER -> true
            ShellScreen.MEMORY_GAME -> nativeMemory.state?.completed != true
            ShellScreen.VERB_LIBRARY, ShellScreen.VERB_LESSON -> true
            ShellScreen.VERB_QUIZ -> nativeVerbs.state?.phase != SessionPhase.COMPLETED
            ShellScreen.BUILD_FIVE -> nativeBuildFive.state?.completed != true
            ShellScreen.BUILD_TEN -> nativeBuildTen.state?.completed != true
            ShellScreen.CLOCK, ShellScreen.FOLLOW_LEVELS, ShellScreen.COLOURS_CHOOSER,
            ShellScreen.COLOURS_EXPLORE, ShellScreen.COLOURS_FIND, ShellScreen.COLOURS_MATCH, ShellScreen.FOUR_COLOUR_SORT,
            ShellScreen.RAINBOW_EXPLORE, ShellScreen.RAINBOW_ORDER, ShellScreen.HABITATS_CHOOSER,
            ShellScreen.OCEAN_EXPLORE, ShellScreen.WOODLAND_EXPLORE, ShellScreen.UNDERGROUND_EXPLORE, ShellScreen.FRESHWATER_EXPLORE -> true
            ShellScreen.HABITAT_MATCH -> nativeHabitatMatching.state?.phase != SessionPhase.COMPLETED
            ShellScreen.ADD_TOGETHER -> nativeAddition.state?.phase != SessionPhase.COMPLETED
            ShellScreen.MAKE_FIVE -> nativeMakeFive.state?.phase != SessionPhase.COMPLETED
            ShellScreen.COUNTING_TRAY -> nativeCountingTray.state?.completed != true
            ShellScreen.SUBTRACTION -> nativeSubtraction.state?.phase != SessionPhase.COMPLETED
            ShellScreen.MIXED_ADDITION -> nativeMixedAddition.state?.phase != SessionPhase.COMPLETED
            ShellScreen.COMPARE_QUANTITY -> nativeCompareQuantity.state?.phase != SessionPhase.COMPLETED
            ShellScreen.NUMBER_ORDER -> nativeNumberOrder.state?.phase != SessionPhase.COMPLETED
            ShellScreen.QUANTITY_MATCH -> nativeQuantityMatch.state?.phase != SessionPhase.COMPLETED
            ShellScreen.SUBITISING -> nativeSubitising.state?.phase != SessionPhase.COMPLETED
            ShellScreen.LETTERS -> nativeLetters.state?.phase != SessionPhase.COMPLETED
            ShellScreen.FOLLOW_INSTRUCTIONS -> nativeFollow.state?.phase != SessionPhase.COMPLETED
            ShellScreen.FOLLOW_SCHOOL -> nativeFollow.schoolState?.phase != SessionPhase.COMPLETED
            ShellScreen.FOLLOW_SCHOOL_ACTIONS -> nativeFollow.schoolActionsState?.phase != SessionPhase.COMPLETED
            ShellScreen.FOLLOW_SCHOOL_ACTION_SEQUENCE -> nativeFollow.actionSequenceState?.phase != SessionPhase.COMPLETED
            ShellScreen.FOLLOW_SCHOOL_ACTION_TRIPLE -> nativeFollow.actionTripleState?.phase != SessionPhase.COMPLETED
            ShellScreen.FOLLOW_CLASSROOM_HELPER_BOARD -> nativeFollow.classroomHelperState?.phase != SessionPhase.COMPLETED
            else -> false
        }
        var language by remember { mutableStateOf(prefs.getString("lang", "en") ?: "en") }
        var sound by remember { mutableStateOf(prefs.getBoolean("sound", true)) }
        var audioMode by remember { mutableStateOf(prefs.getString("audioMode", if (sound) "all" else "off") ?: "all") }
        var round by remember { mutableStateOf(prefs.getInt("round", 5)) }
        var largerSupportText by remember { mutableStateOf(prefs.getBoolean("largerSupportText", false)) }
        var numberMax by remember { mutableStateOf(prefs.getInt("numberMax", 10)) }
        val homePresentation = rememberSaveableStateHolder()

        CompositionLocalProvider(LocalLargerSupportText provides largerSupportText) {
        MaterialTheme(colorScheme = BastiColors) {
            BackHandler(enabled = navigation.backAction != BackAction.EXIT) { navigateBack() }
            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    if (screen != ShellScreen.HOME) NativeScreenHeader(
                        title = {
                            if (contentOwnsTitle || screen in setOf(ShellScreen.MONTHS_CHOOSER, ShellScreen.MONTHS,
                                    ShellScreen.SEASONS_CHOOSER, ShellScreen.SEASONS,
                                    ShellScreen.WILMA_CHOOSER, ShellScreen.WILMA,
                                    ShellScreen.VOCABULARY_CHOOSER, ShellScreen.VOCABULARY)) {
                                Spacer(Modifier.width(1.dp))
                            } else Text(
                                when (screen) {
                                    ShellScreen.HOME -> if (language == "de") "Bastis Lernabenteuer" else "Basti's Learning Adventure"
                                    ShellScreen.SCHOOL_START_HUB, ShellScreen.SCHOOL_START_JOURNEY -> SchoolStartContent.title.display[if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH]
                                    ShellScreen.SCHOOL_SOUND_PLAY -> GermanSoundPlayContent.title(if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH)
                                    ShellScreen.SCHOOL_DRESSING -> if(language=="de") "Anziehen und Kleidung" else "Getting dressed"
                                    ShellScreen.SCHOOL_TOGETHER -> TogetherContent.title.display[if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH]
                                    ShellScreen.SCHOOL_HEAR_ACT -> if(language=="de") "Hören und gemeinsam ausprobieren" else "Hear and try together"
                                    ShellScreen.OPTIONS -> if (language == "de") "Optionen" else "Options"
                                    ShellScreen.NOUN_NUMBER_LEARN, ShellScreen.NOUN_NUMBER_PRACTICE, ShellScreen.NOUN_NUMBER_SAY -> if(language == "de") "Einzahl und Mehrzahl" else "One and Many"
                                    ShellScreen.SCHOOL_SPATIAL_COPY -> if(language=="de") "Formen nachlegen" else "Copy the shapes"
                                    ShellScreen.LENGTH_ORDER -> if(language=="de") "Nach Länge ordnen" else "Order by Length"
                                    ShellScreen.LENGTH_COMPARE -> if(language=="de") "Länger / kürzer" else "Longer / Shorter"
                                    ShellScreen.CONSERVATION_CHOOSER, ShellScreen.CONSERVATION_GAME -> if(language=="de") "Gleich viele" else "Same Amount"
                                    ShellScreen.NUMBER_STORIES_CHOOSER, ShellScreen.NUMBER_STORIES_GAME -> if(language=="de") "Rechengeschichten" else "Number Stories"
                                    ShellScreen.QUANTITY_CHANGE_CHOOSER, ShellScreen.QUANTITY_CHANGE_GAME -> if(language=="de") "Eins mehr / eins weniger" else "One More / One Less"
                                    ShellScreen.PATTERN_CHOOSER, ShellScreen.PATTERN_GAME -> if(language=="de") "Muster bauen" else "Pattern Builder"
                                    ShellScreen.MEMORY_CHOOSER, ShellScreen.MEMORY_GAME -> if(language=="de") "Paare merken" else "Memory Pairs"
                                    ShellScreen.VERB_LIBRARY, ShellScreen.VERB_LESSON -> if(language=="de") "Verben entdecken" else "Verb Explorer"
                                    ShellScreen.VERB_QUIZ -> if(language=="de") "Tieraktionen" else "Animal Actions"
                                    ShellScreen.BUILD_FIVE -> if(language=="de") "Fünf legen" else "Build 5"
                                    ShellScreen.BUILD_TEN -> if(language=="de") "Zehn legen" else "Build 10"
                                    ShellScreen.WEB -> if (language == "de") "Lernen" else "Learning"
                                    ShellScreen.PREPOSITIONS -> if (language == "de") "Wo ist es?" else "Where is it?"
                                    ShellScreen.LETTERS -> if (language == "de") "Tier-Anfangsbuchstaben" else "Animal First Letters"
                                    ShellScreen.MONTHS_CHOOSER, ShellScreen.MONTHS, ShellScreen.MONTHS_FIND, ShellScreen.MONTHS_RELATIONS, ShellScreen.MONTHS_MISSING, ShellScreen.MONTHS_BETWEEN, ShellScreen.MONTHS_BETWEEN_WHEEL, ShellScreen.MONTHS_BUILD_YEAR_LEVELS, ShellScreen.MONTHS_BUILD_YEAR, ShellScreen.MONTHS_BUILD_YEAR_FOUR, ShellScreen.MONTHS_SEASONS, ShellScreen.MONTHS_SEASONS_WHEEL -> if (language == "de") "Monate" else "Months"
                                    ShellScreen.DAYS_SEASONS -> if (language == "de") "Tage & Jahreszeiten" else "Days & Seasons"
                                    ShellScreen.VOCABULARY_CHOOSER, ShellScreen.VOCABULARY -> if (language == "de") "Wortschatz" else "Vocabulary Booster"
                                    ShellScreen.WILMA -> if (language == "de") "Wilmas Woche" else "Wilma’s Week"
                                    ShellScreen.WILMA_CHOOSER -> if (language == "de") "Wilmas Woche" else "Wilma’s Week"
                                    ShellScreen.TELL_ME -> if (language == "de") "Erzähl mal!" else "Tell Me!"
                                    ShellScreen.COLOUR_SORT -> if (language == "de") "Farben sortieren" else "Colour Sort"
                                    ShellScreen.COLOURS_CHOOSER -> if (language == "de") "Farben" else "Colours"
                                    ShellScreen.COLOURS_EXPLORE -> if (language == "de") "Farben entdecken" else "Explore Colours"
                                    ShellScreen.COLOURS_FIND -> if (language == "de") "Finde die Farbe" else "Find the Colour"
                                    ShellScreen.COLOUR_SORT_FROM_CHOOSER -> if (language == "de") "Farben sortieren" else "Colour Sort"
                                    ShellScreen.COLOURS_MATCH -> if (language == "de") "Farben zuordnen" else "Match Colours"
                                    ShellScreen.FOUR_COLOUR_SORT -> if (language == "de") "Vier Farben sortieren" else "Four-Colour Sort"
                                    ShellScreen.RAINBOW_EXPLORE -> if (language == "de") "Der Regenbogen" else "The Rainbow"
                                    ShellScreen.RAINBOW_ORDER -> if (language == "de") "Regenbogen ordnen" else "Rainbow Order"
                                    ShellScreen.HABITATS_CHOOSER -> if (language == "de") "Lebensräume entdecken" else "Explore Habitats"
                                    ShellScreen.OCEAN_EXPLORE -> if (language == "de") "Meer" else "Ocean"
                                    ShellScreen.WOODLAND_EXPLORE -> if (language == "de") "Wald" else "Woodland"
                                    ShellScreen.UNDERGROUND_EXPLORE -> if (language == "de") "Unter der Erde" else "Underground"
                                    ShellScreen.FRESHWATER_EXPLORE -> if (language == "de") "Süßwasser" else "Freshwater"
                                    ShellScreen.HABITAT_MATCH -> if (language == "de") "Tiere und Lebensräume zuordnen" else "Match Animals to Habitats"
                                    ShellScreen.ANIMAL_GROUPS -> if (language == "de") "Tiere zuordnen" else "Animal Groups"
                                    ShellScreen.WASH_HANDS -> if (language == "de") "Hände waschen" else "Wash Hands"
                                    ShellScreen.SUBITISING -> if (language == "de") "Wie viele?" else "How many?"
                                    ShellScreen.QUANTITY_MATCH -> if (language == "de") "Zahlen & Mengen" else "Numbers & Groups"
                                    ShellScreen.COMPARE_QUANTITY -> if (language == "de") "Mehr oder weniger" else "More or Fewer"
                                    ShellScreen.NUMBER_ORDER -> if (language == "de") "Zahlenfolge" else "Number Order"
                                    ShellScreen.CLOCK, ShellScreen.CLOCK_MAKE -> if (language == "de") "Uhr & Zeit" else "Clock & Time"
                                    ShellScreen.ADD_TOGETHER -> if (language == "de") "Zusammenzählen" else "Add Together"
                                    ShellScreen.ADD_CHALLENGE -> if (language == "de") "Größere Zahlen addieren" else "Add Bigger Numbers"
                                    ShellScreen.SUBTRACTION -> if (language == "de") "Wegnehmen" else "Take Away"
                                    ShellScreen.MIXED_ADDITION -> if (language == "de") "Gemischte Plusaufgaben" else "Mixed Addition"
                                    ShellScreen.MAKE_FIVE -> if (language == "de") "Fünf ergänzen" else "Make 5"
                                    ShellScreen.COUNTING_TRAY -> if (language == "de") "Dinosaurier-Zählfeld" else "Dinosaur Counting Tray"
                                    ShellScreen.FOLLOW_LEVELS, ShellScreen.FOLLOW_INSTRUCTIONS, ShellScreen.FOLLOW_TWO -> if (language == "de") "Anweisungen folgen" else "Follow the Instructions"
                                    ShellScreen.FOLLOW_SCHOOL -> if (language == "de") "Hilfreiche Worte" else "Useful Words at School"
                                    ShellScreen.FOLLOW_SCHOOL_ACTIONS -> if (language == "de") "Aktionen im Klassenzimmer" else "Classroom Actions"
                                    ShellScreen.FOLLOW_SCHOOL_ACTION_SEQUENCE -> if (language == "de") "Zwei Aktionen der Reihe nach" else "Two Actions in Order"
                                    ShellScreen.FOLLOW_SCHOOL_ACTION_TRIPLE -> if (language == "de") "Drei Aktionen der Reihe nach" else "Three Actions in Order"
                                    ShellScreen.FOLLOW_CLASSROOM_HELPER_BOARD -> if (language == "de") "Klassenzimmer-Hilfe" else "Classroom Helper"
                                    ShellScreen.SEASONS -> if (language == "de") "Jahreszeiten" else "Seasons"
                                    ShellScreen.SEASONS_CHOOSER -> if (language == "de") "Jahreszeiten" else "Seasons"
                                },
                                fontWeight = FontWeight.Black
                            )
                        },
                        navigationIcon = { if (screen != ShellScreen.HOME) OutlinedButton(
                            onClick = { navigateBack() },
                            modifier = Modifier.sizeIn(minWidth = 56.dp, minHeight = 56.dp)
                                .testTag("shell-back")
                                .semantics { contentDescription = if (language == "de") "Zurück" else "Back" },
                            contentPadding = PaddingValues(horizontal = 12.dp)
                        ) { Text("←") } else Unit },
                        actions = {
                            OutlinedButton(onClick = { openOptions() },
                                modifier = Modifier.sizeIn(minWidth = 56.dp, minHeight = 56.dp).testTag("shell-options")) {
                                Text(if (language == "de") "⚙ Optionen" else "⚙ Options")
                            }
                        },
                        background = Gold,
                        reflowTitle = screen == ShellScreen.HOME || screen == ShellScreen.OPTIONS,
                        // Landscape button navigation and cutouts also occupy horizontal space.
                        windowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal)
                    )
                },
            ) { padding ->
                Box(Modifier.fillMaxSize()) {
                    // Keep exactly one WebView alive behind Options. Home ends its lifetime.
                    if (navigation.ownsWebSession) key(navigation.mode) {
                        ExistingLearningSurface(navigation.mode, padding, screen == ShellScreen.WEB)
                    }
                    when (screen) {
                        ShellScreen.HOME -> homePresentation.SaveableStateProvider("home") {
                            HomeBrowseScreen(navigation.homePage, language == "de", ::openHomePage,
                                ::launchHomeActivity, Modifier.padding(padding), navigation.recoveryFailed)
                        }
                        ShellScreen.SCHOOL_SPATIAL_COPY, ShellScreen.LENGTH_ORDER, ShellScreen.LENGTH_COMPARE, ShellScreen.CONSERVATION_CHOOSER, ShellScreen.CONSERVATION_GAME,
                        ShellScreen.NUMBER_STORIES_CHOOSER, ShellScreen.NUMBER_STORIES_GAME,
                        ShellScreen.QUANTITY_CHANGE_CHOOSER, ShellScreen.QUANTITY_CHANGE_GAME,
                        ShellScreen.PATTERN_CHOOSER, ShellScreen.PATTERN_GAME,
                        ShellScreen.MEMORY_CHOOSER, ShellScreen.MEMORY_GAME -> ConstructionActivities(screen,padding,language)
                        ShellScreen.VERB_LIBRARY -> VerbLibraryScreen(if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            {changeRoute(navigation.openVerbLesson(it))},Modifier.padding(padding))
                        ShellScreen.VERB_QUIZ -> VerbQuizScreen(nativeVerbs,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            {changeRoute(navigation.openVerbLesson(it))},{changeRoute(navigation.home())},Modifier.padding(padding),::popCelebration)
                        ShellScreen.VERB_LESSON -> VerbContent.byId[navigation.verbId]?.let { lesson ->
                            VerbLessonScreen(lesson,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,navigation.mode=="verbs",nativeVerbExplorer.audioFailed,
                                {nativeVerbExplorer.listen(lesson,it)},nativeVerbExplorer::interrupt,{changeRoute(navigation.returnFromVerb())},Modifier.padding(padding),{nativeVerbExplorer.entered(lesson)})
                        }
                        ShellScreen.BUILD_FIVE -> NumberBondsScreen(nativeBuildFive,BondLevel.FIVE,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            {changeRoute(navigation.home())},Modifier.padding(padding),::popCelebration)
                        ShellScreen.BUILD_TEN -> NumberBondsScreen(nativeBuildTen,BondLevel.TEN,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            {changeRoute(navigation.home())},Modifier.padding(padding),::popCelebration)
                        ShellScreen.OPTIONS -> NativeOptions(language, audioMode, round, numberMax, padding, audioStatus,
                            largerSupportText = largerSupportText,
                            onLargerSupportText = {
                                largerSupportText = it
                                prefs.edit().putBoolean("largerSupportText", it).apply()
                            },
                            onLanguage = { language = it; saveAndSync(it, audioMode, round, numberMax) },
                            onAudioMode = { audioMode = it; saveAndSync(language, it, round, numberMax) },
                            onRound = { round = it; saveAndSync(language, audioMode, it, numberMax) },
                            onNumberMax = { numberMax = it; saveAndSync(language, audioMode, round, it) },
                            onResetTutorials = {
                                val epoch = prefs.getLong("tutorialResetEpoch", 0) + 1
                                prefs.edit().putLong("tutorialResetEpoch", epoch).apply()
                                nativePositions.resetTutorials()
                                syncSettings()
                            })
                        ShellScreen.LETTERS -> LettersScreen(nativeLetters.state,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeLetters.images, nativeLetters.busy, nativeLetters.saveFailed, nativeLetters.audioFailed,
                            nativeLetters::action, nativeLetters::option, nativeLetters::replay,
                            { celebrationSound.cancel(); nativeLetters.again() }, nativeLetters::retrySave,
                            { changeRoute(navigation.home()) }, Modifier.padding(padding), ::popCelebration)
                        ShellScreen.TELL_ME -> TellMeScreen(nativeTellMe.flow, nativeTellMe.state,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeTellMe.artwork, nativeTellMe.loading, nativeTellMe::start, nativeTellMe::advance,
                            nativeTellMe::help, nativeTellMe::grownUps,
                            { celebrationSound.cancel(); nativeTellMe.again() }, { celebrationSound.cancel(); nativeTellMe.home() },
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.COLOUR_SORT -> ColourSortScreen(nativeColourSort.state,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeColourSort.busy, nativeColourSort.saveFailed, nativeColourSort.audioFailed,
                            nativeColourSort::action, { celebrationSound.cancel(); nativeColourSort.again() }, nativeColourSort::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.COLOURS_CHOOSER -> ColoursActivityChooserScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            ready = !nativeColours.busy && !nativeColours.saveFailed, busy = nativeColours.busy,
                            saveFailed = nativeColours.saveFailed,
                            onExplore = { changeRoute(navigation.openColoursExplore()) },
                            onFind = { changeRoute(navigation.openColoursFind()) },
                            onMatch = { changeRoute(navigation.openColoursMatch()) },
                            onFourSort = { changeRoute(navigation.openFourColourSort()) },
                            onRainbowExplore = { changeRoute(navigation.openRainbowExplore()) },
                            onRainbowOrder = { changeRoute(navigation.openRainbowOrder()) },
                            onSort = { changeRoute(navigation.openColourSortFromChooser()) },
                            onRetry = nativeColours::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding))
                        ShellScreen.COLOURS_EXPLORE -> ExploreColoursScreen(
                            nativeColours.selected,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeColours.busy, nativeColours.saveFailed, nativeColours.audioFailed,
                            nativeColours::select, nativeColours::replay, nativeColours::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding))
                        ShellScreen.COLOURS_FIND -> FindColourScreen(
                            nativeColours.quiz,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeColours.busy, nativeColours.saveFailed, nativeColours.audioFailed,
                            nativeColours::replay, nativeColours::help, nativeColours::action,
                            nativeColours::again, nativeColours::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.COLOURS_MATCH -> MatchColoursScreen(
                            nativeColourMatch.state,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeColourMatch.busy, nativeColourMatch.saveFailed, nativeColourMatch.audioFailed,
                            nativeColourMatch::replay, nativeColourMatch::help, nativeColourMatch::action,
                            { celebrationSound.cancel(); nativeColourMatch.again() }, nativeColourMatch::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.RAINBOW_EXPLORE -> RainbowExploreScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            { raw -> raw.toIntOrNull()?.let(nativeColours::speakRainbow) },
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding))
                        ShellScreen.RAINBOW_ORDER -> RainbowOrderSessionScreen(
                            nativeRainbowOrder.state,
                            nativeRainbowOrder.level,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeRainbowOrder.busy, nativeRainbowOrder.saveFailed,
                            nativeRainbowOrder::activate, nativeRainbowOrder::dispatch,
                            nativeRainbowOrder::again, nativeRainbowOrder::retry,
                            { nativeRainbowOrder.dispatch(RainbowOrderAction.Replay(nativeRainbowOrder.state?.task ?: return@RainbowOrderSessionScreen)) },
                            { nativeRainbowOrder.dispatch(RainbowOrderAction.Help(nativeRainbowOrder.state?.task ?: return@RainbowOrderSessionScreen)) },
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding))
                        ShellScreen.COLOUR_SORT_FROM_CHOOSER -> ColourSortScreen(nativeColourSort.state,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeColourSort.busy, nativeColourSort.saveFailed, nativeColourSort.audioFailed,
                            nativeColourSort::action, { celebrationSound.cancel(); nativeColourSort.again() }, nativeColourSort::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.FOUR_COLOUR_SORT -> FourColourSortScreen(nativeFourColourSort.state,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeFourColourSort.busy, nativeFourColourSort.saveFailed, nativeFourColourSort.audioFailed,
                            nativeFourColourSort::action, { celebrationSound.cancel(); nativeFourColourSort.again() }, nativeFourColourSort::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.ANIMAL_GROUPS -> AnimalGroupsScreen(nativeAnimalGroups.state,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeAnimalGroups.busy, nativeAnimalGroups.saveFailed, nativeAnimalGroups.audioFailed, nativeAnimalGroups.images,
                            nativeAnimalGroups::action, { celebrationSound.cancel(); nativeAnimalGroups.again() }, nativeAnimalGroups::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.HABITAT_MATCH -> HabitatMatchingScreen(
                            nativeHabitatMatching.state,
                            nativeHabitatMatching.habitatImages,
                            nativeHabitatMatching.animalImages,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeHabitatMatching.busy, nativeHabitatMatching.saveFailed, nativeHabitatMatching.audioFailed,
                            nativeHabitatMatching::replay, nativeHabitatMatching::help, nativeHabitatMatching::action,
                            { celebrationSound.cancel(); nativeHabitatMatching.again() }, nativeHabitatMatching::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.HABITATS_CHOOSER -> HabitatExploreChooserScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeOceanExplore.image, nativeOceanExplore.artworkFailed,
                            nativeWoodlandExplore.image, nativeWoodlandExplore.artworkFailed,
                            nativeUndergroundExplore.scene, nativeUndergroundExplore.artworkFailed,
                            nativeFreshwaterExplore.scene, nativeFreshwaterExplore.artworkFailed,
                            onOcean = { changeRoute(navigation.openOceanExplore()) },
                            onWoodland = { changeRoute(navigation.openWoodlandExplore()) },
                            onUnderground = { changeRoute(navigation.openUndergroundExplore()) },
                            onFreshwater = { changeRoute(navigation.openFreshwaterExplore()) },
                            onAnimals = { changeRoute(navigation.browseHome(navigation.homePage)) },
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding))
                        ShellScreen.OCEAN_EXPLORE -> OceanExploreScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeOceanExplore.image, nativeOceanExplore.artworkFailed,
                            nativeOceanExplore.selectedDolphin, nativeOceanExplore.audioFailed,
                            nativeOceanExplore::selectDolphin, nativeOceanExplore::replay,
                            onHabitats = { changeRoute(navigation.openHabitatsChooser(navigation.homePage)) },
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding))
                        ShellScreen.WOODLAND_EXPLORE -> WoodlandExploreScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeWoodlandExplore.image, nativeWoodlandExplore.artworkFailed,
                            nativeWoodlandExplore.selection.selectedAnimal, nativeWoodlandExplore.audioFailed,
                            nativeWoodlandExplore::select, nativeWoodlandExplore::replay,
                            onHabitats = { changeRoute(navigation.openHabitatsChooser(navigation.homePage)) },
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding))
                        ShellScreen.UNDERGROUND_EXPLORE -> UndergroundExploreScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeUndergroundExplore.scene, nativeUndergroundExplore.animalImages,
                            nativeUndergroundExplore.artworkFailed,
                            nativeUndergroundExplore.selection.selectedAnimal,
                            nativeUndergroundExplore.audioFailed,
                            nativeUndergroundExplore::select, nativeUndergroundExplore::replay,
                            onHabitats = { changeRoute(navigation.openHabitatsChooser(navigation.homePage)) },
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding))
                        ShellScreen.FRESHWATER_EXPLORE -> FreshwaterExploreScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeFreshwaterExplore.scene, nativeFreshwaterExplore.animalImages,
                            nativeFreshwaterExplore.artworkFailed,
                            nativeFreshwaterExplore.selection.selectedAnimal,
                            nativeFreshwaterExplore.audioFailed,
                            nativeFreshwaterExplore::select, nativeFreshwaterExplore::replay,
                            onHabitats = { changeRoute(navigation.openHabitatsChooser(navigation.homePage)) },
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding))
                        ShellScreen.WASH_HANDS -> WashHandsScreen(nativeWashHands.state,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeWashHands.busy, nativeWashHands.saveFailed, nativeWashHands.audioFailed,
                            nativeWashHands::action, nativeWashHands::listen, { celebrationSound.cancel(); nativeWashHands.again() }, nativeWashHands::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.MONTHS_CHOOSER -> MonthsActivityChooserScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            onExplore = { changeRoute(navigation.openMonths()) },
                            onFind = { changeRoute(navigation.openMonthsFind()) },
                            onRelations = { changeRoute(navigation.openMonthsRelations()) },
                            onMissing = { changeRoute(navigation.openMonthsMissing()) },
                            onBetween = { changeRoute(navigation.openMonthsBetween()) },
                            onBuildYear = { changeRoute(navigation.openMonthsBuildYear()) },
                            onSeasonsMatch = { changeRoute(navigation.openMonthsSeasons()) },
                            onSeasonsWheel = { changeRoute(navigation.openMonthsSeasonsWheel()) },
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding))
                        ShellScreen.WILMA_CHOOSER -> WilmaActivityChooserScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeWilma.images,
                            ready = nativeWilma.selection != null && !nativeWilma.busy && !nativeWilma.saveFailed && !nativeWilma.imageFailed,
                            busy = nativeWilma.busy,
                            saveFailed = nativeWilma.saveFailed,
                            imageFailed = nativeWilma.imageFailed,
                            onChoose = { phase ->
                                nativeWilma.phase(phase) {
                                    if (navigation.screen == ShellScreen.WILMA_CHOOSER)
                                        changeRoute(navigation.openWilmaActivity())
                                }
                            },
                            onRetry = nativeWilma::retry,
                            onHome = { changeRoute(navigation.home()) },
                            modifier = Modifier.padding(padding))
                        ShellScreen.MONTHS -> MonthsScreen(nativeMonths.selection,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeMonths.saveFailed, nativeMonths.audioFailed, nativeMonths::select, nativeMonths::listen,
                            nativeMonths::retry, { changeRoute(navigation.home()) }, Modifier.padding(padding))
                        ShellScreen.MONTHS_BETWEEN_WHEEL -> MonthsScreen(nativeMonths.selection,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeMonths.saveFailed, nativeMonths.audioFailed, nativeMonths::select, nativeMonths::listen,
                            nativeMonths::retry, { changeRoute(navigation.home()) }, Modifier.padding(padding),
                            onReturnToQuestion = { changeRoute(navigation.openMonthsBetween()) })
                        ShellScreen.MONTHS_FIND, ShellScreen.MONTHS_RELATIONS, ShellScreen.MONTHS_MISSING, ShellScreen.MONTHS_BETWEEN -> MonthsQuizScreen(monthsMode(navigation.screen),
                            nativeMonths.quiz, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeMonths.quizBusy, nativeMonths.quizFailed, nativeMonths.audioFailed,
                            nativeMonths::action, { celebrationSound.cancel(); nativeMonths.replay() }, nativeMonths::option,
                            { celebrationSound.cancel(); nativeMonths.again() }, nativeMonths::retryQuiz,
                            { nativeMonths.learn { changeRoute(if (navigation.screen == ShellScreen.MONTHS_BETWEEN)
                                navigation.openMonthsBetweenWheel() else navigation.openMonths()) } },
                            { changeRoute(navigation.home()) }, Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.MONTHS_BUILD_YEAR_LEVELS -> MonthsBuildYearLevelsScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            { changeRoute(navigation.openMonthsBuildYearThree()) },
                            { changeRoute(navigation.openMonthsBuildYearFour()) },
                            { changeRoute(navigation.home()) }, Modifier.padding(padding))
                        ShellScreen.MONTHS_BUILD_YEAR -> MonthsBuildYearScreen(nativeMonths.buildYear,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeMonths.buildBusy, nativeMonths.buildYearFailed, nativeMonths.audioFailed,
                            nativeMonths::buildAction, nativeMonths::buildOption,
                            { celebrationSound.cancel(); nativeMonths.buildReplay() },
                            { celebrationSound.cancel(); nativeMonths.buildAgain() }, nativeMonths::retryBuildYear,
                            { changeRoute(navigation.home()) }, Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.MONTHS_BUILD_YEAR_FOUR -> MonthsBuildYearFourScreen(nativeMonths.buildYearFour,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeMonths.buildYearFourBusy, nativeMonths.buildYearFourFailed, nativeMonths.audioFailed,
                            nativeMonths::buildYearFourAction, nativeMonths::buildYearFourOption,
                            { celebrationSound.cancel(); nativeMonths.buildYearFourReplay() },
                            { celebrationSound.cancel(); nativeMonths.buildYearFourAgain() }, nativeMonths::retryBuildYearFour,
                            { changeRoute(navigation.home()) }, Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.MONTHS_SEASONS -> MonthsSeasonsMatchScreen(nativeMonths.quiz, nativeMonths.seasonArtwork,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeMonths.quizBusy, nativeMonths.quizFailed, nativeMonths.artworkFailed, nativeMonths.audioFailed,
                            nativeMonths::action, { celebrationSound.cancel(); nativeMonths.replay() },
                            { celebrationSound.cancel(); nativeMonths.again() }, nativeMonths::retryQuiz,
                            { changeRoute(navigation.home()) }, Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.MONTHS_SEASONS_WHEEL -> MonthsSeasonWheelScreen(nativeMonths.wheel,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeMonths.wheelFailed, nativeMonths.audioFailed, nativeMonths::wheelRotate,
                            nativeMonths::wheelMode, nativeMonths::wheelMonth, nativeMonths::wheelCheck,
                            nativeMonths::wheelReplay, nativeMonths::wheelHint, nativeMonths::wheelShowAlignment, nativeMonths::wheelAgain,
                            nativeMonths::wheelRetry, { changeRoute(navigation.openMonthsChooser()) }, Modifier.padding(padding),
                            onChangeWeather = nativeMonths::wheelChangeWeather,
                            onWeatherListen = nativeMonths::wheelWeatherListen,
                            onToggleWeather = nativeMonths::wheelToggleWeather)
                        ShellScreen.CLOCK -> ClockScreen(nativeClock.state, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeClock.saveFailed, nativeClock.audioFailed, nativeClock::move, nativeClock::settle,
                            nativeClock::interrupt, nativeClock::adjust, nativeClock::listen, nativeClock::retrySave,
                            { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPractice = { changeRoute(navigation.openClockPractice()) })
                        ShellScreen.CLOCK_MAKE -> ClockPracticeScreen(nativeClock.practice, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeClock.practiceBusy, nativeClock.practiceFailed, nativeClock.audioFailed,
                            nativeClock::practiceMove, nativeClock::interrupt, nativeClock::practiceAdjust, nativeClock::practiceCheck,
                            nativeClock::practiceNext, nativeClock::practiceReplay, nativeClock::practiceAgain, nativeClock::practiceRetrySave,
                            { changeRoute(navigation.openClock()) }, { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.SUBITISING -> SubitisingScreen(nativeSubitising.state, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeSubitising.busy, nativeSubitising.saveFailed, nativeSubitising.audioFailed,
                            nativeSubitising::action, nativeSubitising::replay, nativeSubitising::again, nativeSubitising::retrySave,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.QUANTITY_MATCH -> QuantityMatchScreen(nativeQuantityMatch.state, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeQuantityMatch.busy, nativeQuantityMatch.saveFailed, nativeQuantityMatch.audioFailed,
                            nativeQuantityMatch::action, nativeQuantityMatch::replay, nativeQuantityMatch::again, nativeQuantityMatch::retrySave,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.COMPARE_QUANTITY -> CompareQuantityScreen(nativeCompareQuantity.state, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeCompareQuantity.busy, nativeCompareQuantity.saveFailed, nativeCompareQuantity.audioFailed,
                            nativeCompareQuantity::action, nativeCompareQuantity::replay, { celebrationSound.cancel(); nativeCompareQuantity.again() }, nativeCompareQuantity::retrySave,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.NUMBER_ORDER -> NumberOrderScreen(nativeNumberOrder.state, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeNumberOrder.busy, nativeNumberOrder.saveFailed, nativeNumberOrder.audioFailed,
                            nativeNumberOrder::action, nativeNumberOrder::replay, { celebrationSound.cancel(); nativeNumberOrder.again() }, nativeNumberOrder::retrySave,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.ADD_TOGETHER -> AdditionScreen(nativeAddition.state, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeAddition.busy, nativeAddition.saveFailed, nativeAddition.audioFailed,
                            nativeAddition::action, nativeAddition::replay, { celebrationSound.cancel(); nativeAddition.again() }, nativeAddition::retrySave,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.ADD_CHALLENGE -> AdditionScreen(nativeAdditionChallenge.state, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeAdditionChallenge.busy, nativeAdditionChallenge.saveFailed, nativeAdditionChallenge.audioFailed,
                            nativeAdditionChallenge::action, nativeAdditionChallenge::replay, { celebrationSound.cancel(); nativeAdditionChallenge.again() }, nativeAdditionChallenge::retrySave,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration,
                            curriculum = com.bellfamily.bastischool.learning.addition.AdditionChallengeContent)
                        ShellScreen.SUBTRACTION -> SubtractionScreen(nativeSubtraction.state, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeSubtraction.busy, nativeSubtraction.saveFailed, nativeSubtraction.audioFailed,
                            nativeSubtraction::action, nativeSubtraction::replay, { celebrationSound.cancel(); nativeSubtraction.again() }, nativeSubtraction::retrySave,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.MIXED_ADDITION -> AdditionScreen(nativeMixedAddition.state, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeMixedAddition.busy, nativeMixedAddition.saveFailed, nativeMixedAddition.audioFailed,
                            nativeMixedAddition::action, nativeMixedAddition::replay, { celebrationSound.cancel(); nativeMixedAddition.again() }, nativeMixedAddition::retrySave,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration,
                            curriculum = com.bellfamily.bastischool.learning.addition.MixedAdditionContent)
                        ShellScreen.MAKE_FIVE -> MakeFiveScreen(nativeMakeFive.state, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeMakeFive.busy, nativeMakeFive.saveFailed, nativeMakeFive.audioFailed,
                            nativeMakeFive::action, nativeMakeFive::replay, { celebrationSound.cancel(); nativeMakeFive.again() }, nativeMakeFive::retrySave,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.COUNTING_TRAY -> CountingTrayScreen(nativeCountingTray.state,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeCountingTray.busy, nativeCountingTray.saveFailed, nativeCountingTray.audioFailed,
                            nativeCountingTray::toggle, nativeCountingTray::check, nativeCountingTray::next,
                            nativeCountingTray::replay, nativeCountingTray::help, { celebrationSound.cancel(); nativeCountingTray.again() },
                            nativeCountingTray::retrySave, { nativeCountingTray.home(); changeRoute(navigation.home()) },
                            modifier = Modifier.padding(padding), onPop = ::popCelebration)
                        ShellScreen.FOLLOW_LEVELS, ShellScreen.FOLLOW_INSTRUCTIONS, ShellScreen.FOLLOW_TWO,
                        ShellScreen.FOLLOW_SCHOOL, ShellScreen.FOLLOW_SCHOOL_ACTIONS, ShellScreen.FOLLOW_SCHOOL_ACTION_SEQUENCE,
                        ShellScreen.FOLLOW_SCHOOL_ACTION_TRIPLE, ShellScreen.FOLLOW_CLASSROOM_HELPER_BOARD -> FollowRoute(
                            navigation.screen, navigation, nativeFollow, language, Modifier.padding(padding),
                            ::changeRoute, { celebrationSound.cancel() }, ::popCelebration)
                        ShellScreen.WEB -> Unit
                        ShellScreen.DAYS_SEASONS -> DaysSeasonsHub(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            onSeasons = { changeRoute(navigation.openSeasons()) },
                            onWilma = { changeRoute(navigation.openWilma()) },
                            onMonths = { changeRoute(navigation.openMonthsChooser()) },
                            onLegacy = { checkpoint = LegacyCheckpoint(); restoredSession = null; changeRoute(navigation.openActivity("time")) },
                            modifier = Modifier.padding(padding))
                        ShellScreen.SEASONS_CHOOSER -> SeasonsActivityChooserScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            ready = nativeSeasons.selection != null && !nativeSeasons.busy && !nativeSeasons.saveFailed,
                            busy = nativeSeasons.busy,
                            saveFailed = nativeSeasons.saveFailed,
                            onExplore = {
                                nativeSeasons.phase(com.bellfamily.bastischool.learning.seasons.SeasonsPhase.EXPLORE) {
                                    if (navigation.screen == ShellScreen.SEASONS_CHOOSER)
                                        changeRoute(navigation.openSeasonsActivity())
                                }
                            },
                            onChoosePhase = { phase ->
                                nativeSeasons.phase(phase) {
                                    if (navigation.screen == ShellScreen.SEASONS_CHOOSER)
                                        changeRoute(navigation.openSeasonsActivity())
                                }
                            },
                            onRetry = nativeSeasons::retry,
                            onHome = { changeRoute(navigation.home()) },
                            modifier = Modifier.padding(padding))
                        ShellScreen.VOCABULARY -> VocabularyScreen(nativeVocabulary.selection, nativeVocabulary.quiz,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeVocabulary.busy, nativeVocabulary.saveFailed, nativeVocabulary.audioFailed,
                            nativeVocabulary::select, { celebrationSound.cancel(); nativeVocabulary.phase(it) }, { celebrationSound.cancel(); nativeVocabulary.replay() }, nativeVocabulary::example,
                            nativeVocabulary::action, nativeVocabulary::option, { celebrationSound.cancel(); nativeVocabulary.again() }, nativeVocabulary::retry,
                            onHome = { changeRoute(navigation.home()) },
                            onChooseActivity = { changeRoute(navigation.openVocabulary()) },
                            modifier = Modifier.padding(padding), onPop = ::popCelebration,
                            images = nativeVocabulary.images, artworkBusy = nativeVocabulary.artworkBusy,
                            onRetryArtwork = nativeVocabulary::retryArtwork)
                        ShellScreen.NOUN_NUMBER_LEARN, ShellScreen.NOUN_NUMBER_PRACTICE -> NounNumberActivity(padding,language)
                        ShellScreen.NOUN_NUMBER_SAY -> NounSayActivity(padding,language)
                        ShellScreen.SCHOOL_START_HUB, ShellScreen.SCHOOL_START_JOURNEY -> SchoolStartActivity(padding,language)
                        ShellScreen.SCHOOL_SOUND_PLAY -> GermanSoundPlayActivity(padding,language,audioMode)
                        ShellScreen.SCHOOL_DRESSING -> DressingActivity(padding,language,audioMode)
                        ShellScreen.SCHOOL_TOGETHER -> TogetherActivity(padding,language,audioMode)
                        ShellScreen.SCHOOL_HEAR_ACT -> HearActActivity(padding,language,audioMode)
                        ShellScreen.VOCABULARY_CHOOSER -> VocabularyActivityChooserScreen(
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeVocabulary.images,
                            ready = nativeVocabulary.selection != null && !nativeVocabulary.busy && !nativeVocabulary.saveFailed,
                            busy = nativeVocabulary.busy,
                            saveFailed = nativeVocabulary.saveFailed,
                            onChoose = { phase ->
                                celebrationSound.cancel()
                                nativeVocabulary.phase(phase)
                                changeRoute(navigation.openVocabularyActivity())
                            },
                            category = nativeVocabulary.selection?.category ?: ContentId("category.animals"),
                            onCategory = nativeVocabulary::category,
                            onRetry = nativeVocabulary::retry,
                            onHome = { changeRoute(navigation.home()) },
                            modifier = Modifier.padding(padding))
                        ShellScreen.WILMA -> WilmaScreen(nativeWilma.selection, nativeWilma.quiz, nativeWilma.ordering,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeWilma.images, nativeWilma.busy, nativeWilma.saveFailed, nativeWilma.imageFailed, nativeWilma.audioFailed,
                            nativeWilma::select, { celebrationSound.cancel(); nativeWilma.replay() }, nativeWilma::option,
                            nativeWilma::action, nativeWilma::orderAction, { celebrationSound.cancel(); nativeWilma.again() }, nativeWilma::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration,
                            onBilingualDay = nativeWilma::bilingualDay,
                            onChooseActivity = { nativeWilma.suspendSpeech(); changeRoute(navigation.openWilmaChooser()) })
                        ShellScreen.SEASONS -> SeasonsScreen(nativeSeasons.selection, nativeSeasons.state,
                            if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativeSeasons.artwork, nativeSeasons.busy, nativeSeasons.saveFailed, nativeSeasons.imageFailed, nativeSeasons.audioFailed,
                            nativeSeasons::select, { celebrationSound.cancel(); nativeSeasons.phase(it) }, { celebrationSound.cancel(); nativeSeasons.replay() }, nativeSeasons::action,
                            nativeSeasons::option, { celebrationSound.cancel(); nativeSeasons.again() }, nativeSeasons::retry,
                            onHome = { changeRoute(navigation.home()) }, modifier = Modifier.padding(padding), onPop = ::popCelebration,
                            ordering = nativeSeasons.ordering, orderArtwork = nativeSeasons.orderArtwork, onOrder = nativeSeasons::orderAction,
                            matching = nativeSeasons.matching, onMatch = nativeSeasons::matchAction,
                            combined = nativeSeasons.combined, onCombined = nativeSeasons::combinedAction)
                        ShellScreen.PREPOSITIONS -> PrepositionsScreen(
                            nativePositions.state, if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                            nativePositions.busy, nativePositions.saveFailed, nativePositions.audioFailed,
                            { celebrationSound.cancel(); nativePositions.action(it) }, nativePositions::option, nativePositions::retrySave,
                            { celebrationSound.cancel(); nativePositions.again() }, nativePositions::introduction,
                            onHome = { changeRoute(navigation.home()) },
                            onLegacy = {
                                checkpoint = LegacyCheckpoint(); restoredSession = null
                                changeRoute(navigation.openActivity("positions"))
                            }, modifier = Modifier.padding(padding), onPop = ::popCelebration, artwork = nativePositions.artwork,
                            spokenOption = nativePositions.spokenOption)
                    }
                }
            }
        }
        }
    }

    // Keep construction-game composition below the JVM method-size limit as the catalogue grows.
    @Composable
    private fun ConstructionActivities(screen: ShellScreen, padding: PaddingValues, language: String) {
        when(screen) {
            ShellScreen.SCHOOL_SPATIAL_COPY -> SpatialCopyScreen(nativeSpatialCopy,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.openSchoolStart())},{changeRoute(navigation.home())},Modifier.padding(padding),::popCelebration,{celebrationSound.cancel()})
            ShellScreen.LENGTH_ORDER -> LengthOrderingScreen(nativeLengthOrder,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.home())},Modifier.padding(padding),::popCelebration,{celebrationSound.cancel()})
            ShellScreen.LENGTH_COMPARE -> LengthComparisonScreen(nativeLength,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.home())},Modifier.padding(padding),::popCelebration,{celebrationSound.cancel()})
            ShellScreen.CONSERVATION_CHOOSER -> ConservationChooser(if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.openConservation(it))},Modifier.padding(padding))
            ShellScreen.CONSERVATION_GAME -> ConservationScreen(nativeConservation,navigation.conservationConfig,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.openConservationChooser())},{changeRoute(navigation.home())},Modifier.padding(padding),::popCelebration,{celebrationSound.cancel()})
            ShellScreen.NUMBER_STORIES_CHOOSER -> NumberStoriesChooser(if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.openNumberStories(it))},Modifier.padding(padding))
            ShellScreen.NUMBER_STORIES_GAME -> NumberStoriesScreen(nativeNumberStories,navigation.storyConfig,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.openNumberStoriesChooser())},{changeRoute(navigation.home())},Modifier.padding(padding),::popCelebration,{celebrationSound.cancel()})
            ShellScreen.QUANTITY_CHANGE_CHOOSER -> QuantityChangeChooser(if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.openQuantityChange(it))},Modifier.padding(padding))
            ShellScreen.QUANTITY_CHANGE_GAME -> QuantityChangeScreen(nativeQuantityChange,navigation.quantityConfig,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.openQuantityChangeChooser())},{changeRoute(navigation.home())},Modifier.padding(padding),::popCelebration,{celebrationSound.cancel()})
            ShellScreen.PATTERN_CHOOSER -> PatternChooser(if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.openPatternBuilder(it))},Modifier.padding(padding))
            ShellScreen.PATTERN_GAME -> PatternBuilderScreen(nativePatterns,navigation.patternConfig,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.openPatternChooser())},{changeRoute(navigation.home())},Modifier.padding(padding),::popCelebration,{celebrationSound.cancel()})
            ShellScreen.MEMORY_CHOOSER -> MemoryPairsChooser(if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.openMemory(it))},Modifier.padding(padding))
            ShellScreen.MEMORY_GAME -> MemoryPairsScreen(nativeMemory,navigation.memoryConfig,if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
                {changeRoute(navigation.openMemoryChooser())},{changeRoute(navigation.home())},Modifier.padding(padding),::popCelebration,{celebrationSound.cancel()})
            else -> error("Not a construction destination: $screen")
        }
    }

    @Composable
    private fun TogetherActivity(padding: PaddingValues, language: String, audioMode: String) {
        val displayed = navigation.together
        val lang = if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        TogetherScreen(displayed,lang,audioMode!="off",nativeTogether.audioFailed,
            onAction={ action ->
                val next=navigation.updateTogether(displayed,action)
                if(next!=navigation) changeRoute(next)
            }, onListen={ nativeTogether.listen(displayed,lang,it) },
            onHub={changeRoute(navigation.openSchoolStart())},modifier=Modifier.padding(padding))
    }

    private val monthScreens = setOf(ShellScreen.MONTHS, ShellScreen.MONTHS_FIND, ShellScreen.MONTHS_RELATIONS, ShellScreen.MONTHS_MISSING, ShellScreen.MONTHS_BETWEEN, ShellScreen.MONTHS_BETWEEN_WHEEL, ShellScreen.MONTHS_BUILD_YEAR_LEVELS, ShellScreen.MONTHS_BUILD_YEAR, ShellScreen.MONTHS_BUILD_YEAR_FOUR, ShellScreen.MONTHS_SEASONS, ShellScreen.MONTHS_SEASONS_WHEEL)
    private fun monthsMode(screen: ShellScreen) = when(screen) {
        ShellScreen.MONTHS_FIND -> MonthsMode.FIND
        ShellScreen.MONTHS_RELATIONS -> MonthsMode.RELATIONS
        ShellScreen.MONTHS_MISSING -> MonthsMode.MISSING
        ShellScreen.MONTHS_BETWEEN -> MonthsMode.BETWEEN
        ShellScreen.MONTHS_BETWEEN_WHEEL -> MonthsMode.EXPLORE
        ShellScreen.MONTHS_BUILD_YEAR_LEVELS -> MonthsMode.BUILD_YEAR_LEVELS
        ShellScreen.MONTHS_BUILD_YEAR -> MonthsMode.BUILD_YEAR
        ShellScreen.MONTHS_BUILD_YEAR_FOUR -> MonthsMode.BUILD_YEAR_FOUR
        ShellScreen.MONTHS_SEASONS -> MonthsMode.SEASONS_MATCH
        ShellScreen.MONTHS_SEASONS_WHEEL -> MonthsMode.SEASONS_WHEEL
        else -> MonthsMode.EXPLORE
    }

    @Composable
    private fun SchoolStartActivity(padding: PaddingValues, language: String) {
        val lang=if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        if(navigation.screen==ShellScreen.SCHOOL_START_HUB) {
            SchoolStartHubScreen(lang, onBag={changeRoute(navigation.openSchoolBag()); nativeSchoolStart.instruction(navigation.schoolStart, automatic=true)},
                onHome={changeRoute(navigation.home())}, onSoundPlay={changeRoute(navigation.openSchoolSoundPlay())},
                onDressing={changeRoute(navigation.openSchoolDressing())},
                onHearAct={changeRoute(navigation.openSchoolHearAct())},
                onSpatialCopy={changeRoute(navigation.openSchoolSpatialCopy())},
                onTogether={changeRoute(navigation.openSchoolTogether())}, modifier=Modifier.padding(padding))
        } else {
            val displayed=navigation.schoolStart
            SchoolStartJourneyScreen(displayed,lang,nativeSchoolStart.images,nativeSchoolStart.artworkBusy,nativeSchoolStart.artworkFailed,nativeSchoolStart.audioFailed,
                onAction={action ->
                    val next=navigation.updateSchoolStart(displayed,action)
                    if(next!=navigation) {
                        changeRoute(next)
                        if(action is SchoolStartFlow.Action.Word || action is SchoolStartFlow.Action.Stage || action==SchoolStartFlow.Action.Next)
                            nativeSchoolStart.instruction(next.schoolStart, automatic=true)
                    }
                }, onInstruction={nativeSchoolStart.instruction(displayed)}, onModel={nativeSchoolStart.model(displayed)},
                onRetry=nativeSchoolStart::retryArtwork, onHub={changeRoute(navigation.openSchoolStart())}, modifier=Modifier.padding(padding))
        }
    }


    @Composable
    private fun GermanSoundPlayActivity(padding: PaddingValues, language: String, audioMode: String) {
        val selected = ContentId(navigation.soundPlayWord)
        val lang = if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        nativeSoundPlay.configure(audioMode)
        nativeSoundPlay.show(foreground && navigation.screen == ShellScreen.SCHOOL_SOUND_PLAY, selected)
        GermanSoundPlayScreen(selected, lang, audioMode != "off", nativeSoundPlay.audioFailed,
            onSelect = { id -> changeRoute(navigation.selectSchoolSoundWord(id.value)) },
            onListen = nativeSoundPlay::listen, onHub = { changeRoute(navigation.openSchoolStart()) },
            modifier = Modifier.padding(padding))
    }

    @Composable
    private fun DressingActivity(padding: PaddingValues, language: String, audioMode: String) {
        val selected = ContentId(navigation.dressingWord)
        val lang = if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        nativeDressing.configure(audioMode)
        nativeDressing.show(foreground && navigation.screen == ShellScreen.SCHOOL_DRESSING, selected)
        DressingScreen(selected, lang, audioMode != "off", nativeDressing.audioFailed,
            onSelect = { id -> changeRoute(navigation.selectSchoolDressingWord(id.value)) },
            onListen = { id -> nativeDressing.listen(id, lang) },
            onHub = { changeRoute(navigation.openSchoolStart()) }, modifier = Modifier.padding(padding))
    }

    @Composable
    private fun HearActActivity(padding: PaddingValues, language: String, audioMode: String) {
        val selected = ContentId(navigation.hearActAction)
        val lang = if (language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH
        nativeHearAct.configure(audioMode)
        nativeHearAct.show(foreground && navigation.screen == ShellScreen.SCHOOL_HEAR_ACT, selected)
        HearActScreen(selected, lang, audioMode != "off", nativeHearAct.audioFailed,
            onSelect = { id -> changeRoute(navigation.selectHearActAction(id.value)) },
            onListen = { id -> nativeHearAct.listen(id, lang) },
            onHub = { changeRoute(navigation.openSchoolStart()) }, modifier = Modifier.padding(padding))
    }

    @Composable
    private fun NounNumberActivity(padding: PaddingValues, language: String) {
        NounNumberScreen(
            state = nativeNounNumber.state, language = if(language == "de") ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
            practice = navigation.screen == ShellScreen.NOUN_NUMBER_PRACTICE,
            vocabulary = ContentId(navigation.nounNumberWord), pluralCount = navigation.nounNumberCount,
            busy = nativeNounNumber.busy, saveFailed = nativeNounNumber.saveFailed, audioFailed = nativeNounNumber.audioFailed,
            onWord = { word -> changeRoute(navigation.copy(nounNumberWord=word.value)); nativeNounNumber.phrase(com.bellfamily.bastischool.learning.grammar.NounNumberContent.word(word).group(1).id) },
            onCount = { count -> changeRoute(navigation.copy(nounNumberCount=count)); nativeNounNumber.phrase(com.bellfamily.bastischool.learning.grammar.NounNumberContent.word(ContentId(navigation.nounNumberWord)).group(count).id) },
            onPhrase = nativeNounNumber::phrase,
            onContrast = { nativeNounNumber.contrast(ContentId(navigation.nounNumberWord), navigation.nounNumberCount) },
            onExample = { nativeNounNumber.example(ContentId(navigation.nounNumberWord)) },
            onIntroduction = nativeNounNumber::introduction,
            onPractice = { changeRoute(navigation.copy(screen=ShellScreen.NOUN_NUMBER_PRACTICE)) },
            onLearn = { changeRoute(navigation.copy(screen=ShellScreen.NOUN_NUMBER_LEARN)) },
            onAction = nativeNounNumber::action, onReplay = { celebrationSound.cancel(); nativeNounNumber.replay() },
            onAgain = { celebrationSound.cancel(); nativeNounNumber.again() }, onRetry = nativeNounNumber::retrySave,
            onHome = { changeRoute(navigation.home()) }, images = nativeNounNumber.images,
            artworkFailed = nativeNounNumber.artworkFailed, artworkBusy = nativeNounNumber.artworkBusy,
            onRetryArtwork = nativeNounNumber::retryArtwork, modifier = Modifier.padding(padding), onPop = ::popCelebration,
            onSay = {
                changeRoute(navigation.openNounSay())
                nativeNounNumber.sayQuestion(navigation.nounSayState, automatic=true)
            })
    }

    @Composable
    private fun NounSayActivity(padding: PaddingValues, language: String) {
        val displayed = navigation.nounSayState
        NounSayScreen(displayed, if(language=="de")ContentLanguage.GERMAN else ContentLanguage.ENGLISH,
            nativeNounNumber.images, nativeNounNumber.busy, nativeNounNumber.saveFailed, nativeNounNumber.audioFailed,
            nativeNounNumber.artworkFailed, nativeNounNumber.artworkBusy,
            onAction = { action ->
                val next = navigation.updateNounSay(displayed, action)
                if(next != navigation) {
                    changeRoute(next)
                    if(action is NounSay.Action.Word || action is NounSay.Action.Count || action == NounSay.Action.Next)
                        nativeNounNumber.sayQuestion(next.nounSayState, automatic=true)
                }
            },
            onQuestion = {
                if(navigation.screen == ShellScreen.NOUN_NUMBER_SAY && navigation.nounSayState == displayed)
                    nativeNounNumber.sayQuestion(displayed)
            },
            onModel = {
                if(navigation.screen == ShellScreen.NOUN_NUMBER_SAY && navigation.nounSayState == displayed)
                    nativeNounNumber.sayModel(displayed)
            }, onRetry = nativeNounNumber::retrySave, onRetryArtwork = nativeNounNumber::retryArtwork,
            onLearn = { changeRoute(navigation.copy(screen=ShellScreen.NOUN_NUMBER_LEARN)) },
            onHome = { changeRoute(navigation.home()) }, modifier=Modifier.padding(padding))
    }

    private fun popCelebration(completion: String) {
        if(!foreground) return
        val unavailable = when(navigation.screen) {
            ShellScreen.TELL_ME -> nativeTellMe.state.celebrationId == null
            ShellScreen.PREPOSITIONS -> nativePositions.busy || nativePositions.saveFailed
            ShellScreen.NOUN_NUMBER_PRACTICE -> nativeNounNumber.busy || nativeNounNumber.saveFailed
            ShellScreen.LETTERS -> nativeLetters.busy || nativeLetters.saveFailed
            ShellScreen.SEASONS -> nativeSeasons.busy || nativeSeasons.saveFailed
            ShellScreen.WILMA -> nativeWilma.busy || nativeWilma.saveFailed
            ShellScreen.VOCABULARY -> nativeVocabulary.busy || nativeVocabulary.saveFailed
            ShellScreen.COLOUR_SORT -> nativeColourSort.busy || nativeColourSort.saveFailed
            ShellScreen.COLOURS_FIND -> nativeColours.busy || nativeColours.saveFailed
            ShellScreen.COLOURS_MATCH -> nativeColourMatch.busy || nativeColourMatch.saveFailed
            ShellScreen.COLOUR_SORT_FROM_CHOOSER -> nativeColourSort.busy || nativeColourSort.saveFailed
            ShellScreen.FOUR_COLOUR_SORT -> nativeFourColourSort.busy || nativeFourColourSort.saveFailed
            ShellScreen.ANIMAL_GROUPS -> nativeAnimalGroups.busy || nativeAnimalGroups.saveFailed
            ShellScreen.HABITAT_MATCH -> nativeHabitatMatching.busy || nativeHabitatMatching.saveFailed
            ShellScreen.WASH_HANDS -> nativeWashHands.busy || nativeWashHands.saveFailed
            ShellScreen.MONTHS_FIND, ShellScreen.MONTHS_RELATIONS, ShellScreen.MONTHS_MISSING, ShellScreen.MONTHS_BETWEEN -> nativeMonths.quizBusy || nativeMonths.quizFailed
            ShellScreen.MONTHS_SEASONS -> nativeMonths.quizBusy || nativeMonths.quizFailed || nativeMonths.artworkFailed
            ShellScreen.MONTHS_BUILD_YEAR -> nativeMonths.buildBusy || nativeMonths.buildYearFailed
            ShellScreen.MONTHS_BUILD_YEAR_FOUR -> nativeMonths.buildYearFourBusy || nativeMonths.buildYearFourFailed
            ShellScreen.CLOCK_MAKE -> nativeClock.practiceBusy || nativeClock.practiceFailed
            ShellScreen.SUBITISING -> nativeSubitising.busy || nativeSubitising.saveFailed
            ShellScreen.QUANTITY_MATCH -> nativeQuantityMatch.busy || nativeQuantityMatch.saveFailed
            ShellScreen.COMPARE_QUANTITY -> nativeCompareQuantity.busy || nativeCompareQuantity.saveFailed
            ShellScreen.NUMBER_ORDER -> nativeNumberOrder.busy || nativeNumberOrder.saveFailed
            ShellScreen.ADD_TOGETHER -> nativeAddition.busy || nativeAddition.saveFailed
            ShellScreen.ADD_CHALLENGE -> nativeAdditionChallenge.busy || nativeAdditionChallenge.saveFailed
            ShellScreen.SUBTRACTION -> nativeSubtraction.busy || nativeSubtraction.saveFailed
            ShellScreen.MIXED_ADDITION -> nativeMixedAddition.busy || nativeMixedAddition.saveFailed
            ShellScreen.MAKE_FIVE -> nativeMakeFive.busy || nativeMakeFive.saveFailed
            ShellScreen.VERB_QUIZ -> nativeVerbs.busy || nativeVerbs.saveFailed
            ShellScreen.BUILD_FIVE -> nativeBuildFive.busy || nativeBuildFive.saveFailed
            ShellScreen.BUILD_TEN -> nativeBuildTen.busy || nativeBuildTen.saveFailed
            ShellScreen.SCHOOL_SPATIAL_COPY -> nativeSpatialCopy.busy || nativeSpatialCopy.saveFailed
            ShellScreen.LENGTH_ORDER -> nativeLengthOrder.busy || nativeLengthOrder.saveFailed
            ShellScreen.LENGTH_COMPARE -> nativeLength.busy || nativeLength.saveFailed
            ShellScreen.CONSERVATION_GAME -> nativeConservation.busy || nativeConservation.saveFailed
            ShellScreen.NUMBER_STORIES_GAME -> nativeNumberStories.busy || nativeNumberStories.saveFailed
            ShellScreen.QUANTITY_CHANGE_GAME -> nativeQuantityChange.busy || nativeQuantityChange.saveFailed
            ShellScreen.PATTERN_GAME -> nativePatterns.busy || nativePatterns.saveFailed
            ShellScreen.MEMORY_GAME -> nativeMemory.busy || nativeMemory.saveFailed
            ShellScreen.COUNTING_TRAY -> nativeCountingTray.busy || nativeCountingTray.saveFailed
            ShellScreen.FOLLOW_INSTRUCTIONS, ShellScreen.FOLLOW_TWO, ShellScreen.FOLLOW_SCHOOL, ShellScreen.FOLLOW_SCHOOL_ACTIONS,
            ShellScreen.FOLLOW_SCHOOL_ACTION_SEQUENCE -> nativeFollow.busy || nativeFollow.saveFailed
            ShellScreen.FOLLOW_SCHOOL_ACTION_TRIPLE -> nativeFollow.busy || nativeFollow.saveFailed
            ShellScreen.FOLLOW_CLASSROOM_HELPER_BOARD -> nativeFollow.busy || nativeFollow.saveFailed
            else -> true
        }
        if(unavailable) return
        val current = when(navigation.screen) {
            ShellScreen.TELL_ME -> nativeTellMe.state.celebrationId
            ShellScreen.PREPOSITIONS -> nativePositions.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.NOUN_NUMBER_PRACTICE -> nativeNounNumber.state?.takeIf { it.phase == SessionPhase.COMPLETED }?.plan?.id?.value
            ShellScreen.LETTERS -> nativeLetters.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.SEASONS -> if(nativeSeasons.selection?.phase == SeasonsPhase.ORDER) nativeSeasons.ordering?.takeIf {it.completed}?.id?.value
                else if(nativeSeasons.selection?.phase == SeasonsPhase.MATCH) nativeSeasons.matching?.takeIf {it.completed}?.id?.value
                else if(nativeSeasons.selection?.phase?.isQuiz == true) nativeSeasons.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value else null
            ShellScreen.VOCABULARY -> if(nativeVocabulary.selection?.phase != VocabularyPhase.EXPLORE) nativeVocabulary.quiz?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value else null
            ShellScreen.COLOUR_SORT -> nativeColourSort.state?.takeIf {it.completed && it.acknowledged}?.id?.value
            ShellScreen.COLOURS_FIND -> nativeColours.quiz?.takeIf {it.phase == SessionPhase.COMPLETED && it.completion == com.bellfamily.bastischool.learning.session.CompletionState.ACKNOWLEDGED}?.plan?.id?.value
            ShellScreen.COLOUR_SORT_FROM_CHOOSER -> nativeColourSort.state?.takeIf {it.completed && it.acknowledged}?.id?.value
            ShellScreen.FOUR_COLOUR_SORT -> nativeFourColourSort.state?.takeIf {it.completed && it.acknowledged}?.id?.value
            ShellScreen.COLOURS_MATCH -> nativeColourMatch.state?.takeIf {it.phase == SessionPhase.COMPLETED && it.completion == com.bellfamily.bastischool.learning.session.CompletionState.ACKNOWLEDGED}?.plan?.id?.value
            ShellScreen.ANIMAL_GROUPS -> nativeAnimalGroups.state?.takeIf {it.completed && it.acknowledged}?.id?.value
            ShellScreen.HABITAT_MATCH -> nativeHabitatMatching.state?.takeIf {it.phase == SessionPhase.COMPLETED && it.completion == com.bellfamily.bastischool.learning.session.CompletionState.ACKNOWLEDGED}?.plan?.id?.value
            ShellScreen.WASH_HANDS -> nativeWashHands.state?.takeIf {it.completed && it.acknowledged}?.id?.value
            ShellScreen.MONTHS_FIND, ShellScreen.MONTHS_RELATIONS, ShellScreen.MONTHS_MISSING, ShellScreen.MONTHS_BETWEEN -> nativeMonths.quiz?.takeIf { it.phase == SessionPhase.COMPLETED }?.plan?.id?.value
            ShellScreen.MONTHS_BUILD_YEAR -> nativeMonths.buildYear?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.MONTHS_BUILD_YEAR_FOUR -> nativeMonths.buildYearFour?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.MONTHS_SEASONS -> nativeMonths.quiz?.takeIf { it.phase == SessionPhase.COMPLETED }?.plan?.id?.value
            ShellScreen.CLOCK_MAKE -> nativeClock.practice?.takeIf { it.completed }?.id?.value
            ShellScreen.SUBITISING -> nativeSubitising.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.QUANTITY_MATCH -> nativeQuantityMatch.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.COMPARE_QUANTITY -> nativeCompareQuantity.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.NUMBER_ORDER -> nativeNumberOrder.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.ADD_TOGETHER -> nativeAddition.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.ADD_CHALLENGE -> nativeAdditionChallenge.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.SUBTRACTION -> nativeSubtraction.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.MIXED_ADDITION -> nativeMixedAddition.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.MAKE_FIVE -> nativeMakeFive.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.VERB_QUIZ -> nativeVerbs.state?.takeIf { it.phase == SessionPhase.COMPLETED && it.completion == CompletionState.ACKNOWLEDGED }?.plan?.id?.value
            ShellScreen.BUILD_FIVE -> nativeBuildFive.state?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.BUILD_TEN -> nativeBuildTen.state?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.SCHOOL_SPATIAL_COPY -> nativeSpatialCopy.state?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.LENGTH_ORDER -> nativeLengthOrder.state?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.LENGTH_COMPARE -> nativeLength.state?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.CONSERVATION_GAME -> nativeConservation.state?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.NUMBER_STORIES_GAME -> nativeNumberStories.state?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.QUANTITY_CHANGE_GAME -> nativeQuantityChange.state?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.PATTERN_GAME -> nativePatterns.state?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.MEMORY_GAME -> nativeMemory.state?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.COUNTING_TRAY -> nativeCountingTray.state?.takeIf { it.completed && it.acknowledged }?.id?.value
            ShellScreen.FOLLOW_INSTRUCTIONS -> nativeFollow.state?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.FOLLOW_TWO -> nativeFollow.twoState?.takeIf {it.completed && it.acknowledged}?.id?.value
            ShellScreen.FOLLOW_SCHOOL -> nativeFollow.schoolState?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.FOLLOW_SCHOOL_ACTIONS -> nativeFollow.schoolActionsState?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.FOLLOW_SCHOOL_ACTION_SEQUENCE -> nativeFollow.actionSequenceState?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.FOLLOW_SCHOOL_ACTION_TRIPLE -> nativeFollow.actionTripleState?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.FOLLOW_CLASSROOM_HELPER_BOARD -> nativeFollow.classroomHelperState?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
            ShellScreen.WILMA -> when(nativeWilma.selection?.phase) {
                WilmaPhase.ORDER -> nativeWilma.ordering?.takeIf {it.completed}?.id?.value
                WilmaPhase.FIND, WilmaPhase.RELATIONS, WilmaPhase.TODAY -> nativeWilma.quiz?.takeIf {it.phase == SessionPhase.COMPLETED}?.plan?.id?.value
                else -> null
            }
            else -> null
        }
        val mode = when(prefs.getString("audioMode", if(prefs.getBoolean("sound", true)) "all" else "off")) {"all" -> AudioMode.ALL; "questions" -> AudioMode.QUESTIONS; else -> AudioMode.OFF}
        celebrationSound.activate(mode, current)
        if(current == completion) celebrationSound.pop(completion)
    }

    private fun changeRoute(route: ShellNavigation) {
        if (route == navigation) return
        celebrationSound.cancel()
        cancelAudio()
        backGate.invalidate()
        if (route.screen == ShellScreen.HOME && (navigation.screen == ShellScreen.TELL_ME ||
                navigation.screen == ShellScreen.OPTIONS && navigation.optionsOrigin == ShellScreen.TELL_ME)) nativeTellMe.home()
        if(route.screen==ShellScreen.VERB_LESSON && navigation.screen in setOf(ShellScreen.VERB_LIBRARY,ShellScreen.VERB_QUIZ))
            route.verbId?.let(nativeVerbExplorer::prepareLesson)
        navigation = route
        nativePositions.setVisible(foreground && route.screen == ShellScreen.PREPOSITIONS)
        nativeLetters.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeLetters.setVisible(foreground && route.screen == ShellScreen.LETTERS)
        syncNounNumber(route)
        syncSchoolStart(route)
        syncSoundPlay(route)
        syncDressing(route)
        syncHearAct(route)
        syncTogether(route)
        nativeSeasons.setVisible(foreground && route.screen in setOf(ShellScreen.SEASONS, ShellScreen.SEASONS_CHOOSER))
        nativeVocabulary.setVisible(foreground && route.screen in setOf(ShellScreen.VOCABULARY, ShellScreen.VOCABULARY_CHOOSER))
        nativeColourSort.setVisible(foreground && route.screen in setOf(ShellScreen.COLOUR_SORT, ShellScreen.COLOUR_SORT_FROM_CHOOSER))
        nativeColours.setVisible(foreground && route.screen in setOf(ShellScreen.COLOURS_CHOOSER, ShellScreen.COLOURS_EXPLORE, ShellScreen.COLOURS_FIND, ShellScreen.RAINBOW_EXPLORE),
            route.screen == ShellScreen.COLOURS_FIND)
        nativeRainbowOrder.setVisible(foreground && route.screen == ShellScreen.RAINBOW_ORDER)
        nativeColourMatch.setVisible(foreground && route.screen == ShellScreen.COLOURS_MATCH)
        nativeFourColourSort.setVisible(foreground && route.screen == ShellScreen.FOUR_COLOUR_SORT)
        nativeAnimalGroups.setVisible(foreground && route.screen == ShellScreen.ANIMAL_GROUPS)
        nativeOceanExplore.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeOceanExplore.setVisible(foreground && route.screen in setOf(ShellScreen.HABITATS_CHOOSER, ShellScreen.OCEAN_EXPLORE))
        nativeWoodlandExplore.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeWoodlandExplore.setVisible(foreground && route.screen in setOf(ShellScreen.HABITATS_CHOOSER, ShellScreen.WOODLAND_EXPLORE))
        nativeUndergroundExplore.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeUndergroundExplore.setVisible(foreground && route.screen in setOf(ShellScreen.HABITATS_CHOOSER, ShellScreen.UNDERGROUND_EXPLORE))
        nativeFreshwaterExplore.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeHabitatMatching.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeFreshwaterExplore.setVisible(foreground && route.screen in setOf(ShellScreen.HABITATS_CHOOSER, ShellScreen.FRESHWATER_EXPLORE))
        nativeHabitatMatching.setVisible(foreground && route.screen == ShellScreen.HABITAT_MATCH)
        nativeWashHands.setVisible(foreground && route.screen == ShellScreen.WASH_HANDS)
        nativeMonths.setVisible(foreground && route.screen in monthScreens, monthsMode(route.screen))
        nativeClock.setVisible(foreground && route.screen in listOf(ShellScreen.CLOCK, ShellScreen.CLOCK_MAKE), route.screen == ShellScreen.CLOCK_MAKE)
        nativeSubitising.setVisible(foreground && route.screen == ShellScreen.SUBITISING)
        nativeQuantityMatch.setVisible(foreground && route.screen == ShellScreen.QUANTITY_MATCH)
        nativeCompareQuantity.setVisible(foreground && route.screen == ShellScreen.COMPARE_QUANTITY)
        nativeNumberOrder.setVisible(foreground && route.screen == ShellScreen.NUMBER_ORDER)
        nativeVerbs.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeVerbs.setVisible(foreground && route.screen == ShellScreen.VERB_QUIZ)
        nativeBuildFive.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeBuildFive.setVisible(foreground && route.screen == ShellScreen.BUILD_FIVE)
        nativeBuildTen.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeBuildTen.setVisible(foreground && route.screen == ShellScreen.BUILD_TEN)
        nativeAddition.setVisible(foreground && route.screen == ShellScreen.ADD_TOGETHER)
        nativeAdditionChallenge.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeAdditionChallenge.setVisible(foreground && route.screen == ShellScreen.ADD_CHALLENGE)
        nativeSubtraction.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all", prefs.getInt("round", 5))
        nativeSubtraction.setVisible(foreground && route.screen == ShellScreen.SUBTRACTION)
        nativeMixedAddition.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all", prefs.getInt("round", 5))
        nativeMixedAddition.setVisible(foreground && route.screen == ShellScreen.MIXED_ADDITION)
        nativeMakeFive.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all", prefs.getInt("round", 5))
        nativeMakeFive.setVisible(foreground && route.screen == ShellScreen.MAKE_FIVE)
        nativeFollow.setVisible(foreground && route.screen in setOf(ShellScreen.FOLLOW_LEVELS, ShellScreen.FOLLOW_INSTRUCTIONS, ShellScreen.FOLLOW_TWO, ShellScreen.FOLLOW_SCHOOL, ShellScreen.FOLLOW_SCHOOL_ACTIONS, ShellScreen.FOLLOW_SCHOOL_ACTION_SEQUENCE, ShellScreen.FOLLOW_SCHOOL_ACTION_TRIPLE, ShellScreen.FOLLOW_CLASSROOM_HELPER_BOARD),
            when (route.screen) { ShellScreen.FOLLOW_INSTRUCTIONS -> FollowLevel.ONE; ShellScreen.FOLLOW_TWO -> FollowLevel.TWO; ShellScreen.FOLLOW_SCHOOL -> FollowLevel.SCHOOL_SKILLS; ShellScreen.FOLLOW_SCHOOL_ACTIONS -> FollowLevel.SCHOOL_ACTIONS; ShellScreen.FOLLOW_SCHOOL_ACTION_SEQUENCE -> FollowLevel.SCHOOL_ACTION_SEQUENCE; ShellScreen.FOLLOW_SCHOOL_ACTION_TRIPLE -> FollowLevel.SCHOOL_ACTION_TRIPLE; ShellScreen.FOLLOW_CLASSROOM_HELPER_BOARD -> FollowLevel.SCHOOL_CLASSROOM_HELPER; else -> null })
        nativeWilma.setVisible(foreground && route.screen in setOf(ShellScreen.WILMA_CHOOSER, ShellScreen.WILMA))
        updateWebActivity()
    }

    private fun openOptions() {
        // Let the in-flight web Back settle before accepting another destination.
        if (!backGate.isPending) changeRoute(navigation.openOptions())
    }

    private fun launchHomeActivity(card: HomeCard) {
        checkpoint = LegacyCheckpoint(); restoredSession = null
        val destination = when (card.homeId()) {
            "exploreHabitats" -> navigation.openHabitatsChooser(navigation.homePage)
            "matchHabitats" -> navigation.openHabitatMatching(navigation.homePage)
            else -> card.homeDestination()
        }
        changeRoute(destination)
    }

    private fun openHomePage(page: String) {
        if (page == "settings") { openOptions(); return }
        val category = HomeCategory.entries.firstOrNull { page == "category:${it.name}" }
        // A single activity needs no chooser. This follows catalogue size, not a new activity identity.
        if (category?.activityIds?.size == 1) launchHomeActivity(homeActivity(category.activityIds.single()))
        else changeRoute(navigation.browseHome(page))
    }

    private fun navigateBack() {
        when (navigation.backAction) {
            BackAction.MONTHS_AREA -> {
                if (navigation.screen == ShellScreen.MONTHS_BETWEEN_WHEEL) changeRoute(navigation.openMonthsBetween())
                else if (navigation.screen == ShellScreen.MONTHS || navigation.screen == ShellScreen.MONTHS_SEASONS_WHEEL)
                    changeRoute(navigation.openMonthsChooser())
                else if (navigation.screen == ShellScreen.MONTHS_BUILD_YEAR || navigation.screen == ShellScreen.MONTHS_BUILD_YEAR_FOUR)
                    changeRoute(navigation.openMonthsBuildYear())
                else if (navigation.screen == ShellScreen.MONTHS_BUILD_YEAR_LEVELS) changeRoute(navigation.openMonthsChooser())
                else if (nativeMonths.quizFailed || nativeMonths.quiz == null) changeRoute(navigation.openMonthsChooser())
                else nativeMonths.learn { changeRoute(navigation.openMonthsChooser()) }
            }
            BackAction.CLOCK_AREA -> changeRoute(navigation.openClock())
            BackAction.FOLLOW_LEVELS -> changeRoute(navigation.openFollowInstructions())
            BackAction.DAYS_HUB -> changeRoute(navigation.openDaysSeasons())
            BackAction.SEASONS_CHOOSER -> changeRoute(navigation.openSeasons())
            BackAction.WILMA_CHOOSER -> { nativeWilma.suspendSpeech(); changeRoute(navigation.openWilmaChooser()) }
            BackAction.SCHOOL_START_HUB -> changeRoute(navigation.openSchoolStart())
            BackAction.NOUN_NUMBER_LEARN -> changeRoute(navigation.copy(screen=ShellScreen.NOUN_NUMBER_LEARN))
            BackAction.VOCABULARY_CHOOSER -> changeRoute(navigation.openVocabulary())
            BackAction.COLOURS_CHOOSER -> changeRoute(navigation.openColoursChooser())
            BackAction.HABITATS_CHOOSER -> changeRoute(navigation.openHabitatsChooser(navigation.homePage))
            BackAction.ANIMALS_CATEGORY -> changeRoute(navigation.browseHome(navigation.homePage))
            BackAction.NATIVE_HOME -> changeRoute(navigation.home())
            BackAction.HOME_ROOT -> changeRoute(navigation.home())
            BackAction.EXIT -> Unit // BackHandler is disabled; Android owns exit.
            BackAction.CLOSE_OPTIONS -> {
                syncSettings()
                changeRoute(navigation.closeOptions())
            }
            BackAction.CONSERVATION_CHOOSER -> changeRoute(navigation.openConservationChooser())
            BackAction.NUMBER_STORIES_CHOOSER -> changeRoute(navigation.openNumberStoriesChooser())
            BackAction.QUANTITY_CHANGE_CHOOSER -> changeRoute(navigation.openQuantityChangeChooser())
            BackAction.PATTERN_CHOOSER -> changeRoute(navigation.openPatternChooser())
            BackAction.MEMORY_CHOOSER -> changeRoute(navigation.openMemoryChooser())
            BackAction.VERB_RETURN -> changeRoute(navigation.returnFromVerb())
            BackAction.LEGACY -> {
                val owner = webView
                if (owner == null || !webReady) { changeRoute(navigation.home()); return }
                val ticket = backGate.begin() ?: return
                cancelAudio()
                owner.evaluateJavascript("navigateBack()") { handled ->
                    if (owner !== webView || !backGate.finish(ticket)) return@evaluateJavascript
                    if (handled != "true") changeRoute(navigation.home())
                }
            }
        }
    }

    private fun saveAndSync(language: String, audioMode: String, round: Int, numberMax: Int) {
        cancelAudio()
        prefs.edit().putString("lang", language).putString("audioMode", audioMode)
            .putBoolean("sound", audioMode != "off").putInt("round", round).putInt("numberMax", numberMax).apply()
        configurePositions()
        syncSettings()
    }

    private fun syncNounNumber(route: ShellNavigation = navigation) {
        nativeNounNumber.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if(prefs.getBoolean("sound", true)) "all" else "off") ?: "all", prefs.getInt("round", 5))
        nativeNounNumber.setVisible(foreground && route.screen in setOf(ShellScreen.NOUN_NUMBER_LEARN, ShellScreen.NOUN_NUMBER_PRACTICE, ShellScreen.NOUN_NUMBER_SAY),
            route.screen == ShellScreen.NOUN_NUMBER_PRACTICE)
    }

    private fun syncDressing(route: ShellNavigation = navigation) {
        nativeDressing.configure(prefs.getString("audioMode", if(prefs.getBoolean("sound",true))"all"else"off") ?: "all")
        nativeDressing.show(foreground && route.screen == ShellScreen.SCHOOL_DRESSING,
            if(route.screen == ShellScreen.SCHOOL_DRESSING) ContentId(route.dressingWord) else null)
    }

    private fun syncTogether(route: ShellNavigation = navigation) {
        nativeTogether.configure(prefs.getString("lang","en") ?: "en",
            prefs.getString("audioMode",if(prefs.getBoolean("sound",true))"all"else"off") ?: "all")
        nativeTogether.show(foreground && route.screen == ShellScreen.SCHOOL_TOGETHER,
            route.together.takeIf { route.screen == ShellScreen.SCHOOL_TOGETHER })
    }

    private fun syncHearAct(route: ShellNavigation = navigation) {
        nativeHearAct.configure(prefs.getString("audioMode", if(prefs.getBoolean("sound",true))"all"else"off") ?: "all")
        nativeHearAct.show(foreground && route.screen == ShellScreen.SCHOOL_HEAR_ACT,
            if(route.screen == ShellScreen.SCHOOL_HEAR_ACT) ContentId(route.hearActAction) else null)
    }

    private fun syncSoundPlay(route: ShellNavigation = navigation) {
        nativeSoundPlay.configure(prefs.getString("audioMode", if(prefs.getBoolean("sound",true))"all"else"off") ?: "all")
        nativeSoundPlay.show(foreground && route.screen == ShellScreen.SCHOOL_SOUND_PLAY,
            if(route.screen == ShellScreen.SCHOOL_SOUND_PLAY) ContentId(route.soundPlayWord) else null)
    }

    private fun syncSchoolStart(route: ShellNavigation = navigation) {
        nativeSchoolStart.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if(prefs.getBoolean("sound",true))"all"else"off") ?: "all")
        nativeSchoolStart.show(foreground && route.screen in setOf(ShellScreen.SCHOOL_START_HUB, ShellScreen.SCHOOL_START_JOURNEY),
            route.schoolStart.takeIf {route.screen==ShellScreen.SCHOOL_START_JOURNEY})
    }

    private fun configurePositions() {
        syncNounNumber()
        syncSchoolStart()
        syncTogether()
        celebrationSound.cancel()
        nativePositions.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeLetters.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeSeasons.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeVocabulary.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeWilma.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeColourSort.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeColours.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeRainbowOrder.configure(prefs.getString("lang", "en") ?: "en")
        nativeRainbowOrder.configureAudio(prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeColourMatch.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "off", prefs.getInt("round", 5))
        nativeFourColourSort.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "off")
        nativeAnimalGroups.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeOceanExplore.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeWoodlandExplore.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeUndergroundExplore.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeFreshwaterExplore.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeHabitatMatching.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeWashHands.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeMonths.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all", prefs.getInt("round", 5))
        nativeClock.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all")
        nativeSubitising.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeQuantityMatch.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeCompareQuantity.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeNumberOrder.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeAddition.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeAdditionChallenge.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeSubtraction.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeMixedAddition.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeMakeFive.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeFollow.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
    }

    private fun settingsJson(): String = JSONObject().apply {
        put("lang", prefs.getString("lang", "en"))
        put("audioMode", prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off"))
        put("round", prefs.getInt("round", 5)); put("numberMax", prefs.getInt("numberMax", 10))
        put("tutorialResetEpoch", prefs.getLong("tutorialResetEpoch", 0))
    }.toString()

    private fun syncSettings() {
        if (webReady) webView?.evaluateJavascript("applyShellSettings(${settingsJson()})", null)
    }

    private fun updateWebActivity() {
        if (foreground) nativeFollow.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeFollow.setVisible(foreground && navigation.screen in setOf(
            ShellScreen.FOLLOW_LEVELS, ShellScreen.FOLLOW_INSTRUCTIONS, ShellScreen.FOLLOW_TWO, ShellScreen.FOLLOW_SCHOOL, ShellScreen.FOLLOW_SCHOOL_ACTIONS, ShellScreen.FOLLOW_SCHOOL_ACTION_SEQUENCE, ShellScreen.FOLLOW_SCHOOL_ACTION_TRIPLE, ShellScreen.FOLLOW_CLASSROOM_HELPER_BOARD),
            when (navigation.screen) {
                ShellScreen.FOLLOW_INSTRUCTIONS -> FollowLevel.ONE
                ShellScreen.FOLLOW_TWO -> FollowLevel.TWO
                ShellScreen.FOLLOW_SCHOOL -> FollowLevel.SCHOOL_SKILLS
                ShellScreen.FOLLOW_SCHOOL_ACTIONS -> FollowLevel.SCHOOL_ACTIONS
                ShellScreen.FOLLOW_SCHOOL_ACTION_SEQUENCE -> FollowLevel.SCHOOL_ACTION_SEQUENCE
                ShellScreen.FOLLOW_SCHOOL_ACTION_TRIPLE -> FollowLevel.SCHOOL_ACTION_TRIPLE
                ShellScreen.FOLLOW_CLASSROOM_HELPER_BOARD -> FollowLevel.SCHOOL_CLASSROOM_HELPER
                else -> null
            })
        val nativeAudioMode=shellAudioMode(prefs.getString("audioMode",null),prefs.getBoolean("sound",true))
        nativeSpatialCopy.configure(prefs.getString("lang","en")?:"en",nativeAudioMode,prefs.getInt("round",5))
        nativeSpatialCopy.setVisible(foreground && navigation.screen==ShellScreen.SCHOOL_SPATIAL_COPY)
        nativeLengthOrder.configure(prefs.getString("lang","en")?:"en",nativeAudioMode,prefs.getInt("round",5))
        nativeLengthOrder.setVisible(foreground && navigation.screen==ShellScreen.LENGTH_ORDER)
        nativeLength.configure(prefs.getString("lang","en")?:"en",nativeAudioMode,prefs.getInt("round",5))
        nativeLength.setVisible(foreground && navigation.screen==ShellScreen.LENGTH_COMPARE)
        nativeConservation.configure(prefs.getString("lang","en")?:"en",nativeAudioMode,prefs.getInt("round",5))
        nativeConservation.setVisible(foreground && navigation.screen==ShellScreen.CONSERVATION_GAME,
            if(navigation.screen==ShellScreen.CONSERVATION_GAME)navigation.conservationConfig else null)
        nativeNumberStories.configure(prefs.getString("lang","en")?:"en",nativeAudioMode,prefs.getInt("round",5))
        nativeNumberStories.setVisible(foreground && navigation.screen==ShellScreen.NUMBER_STORIES_GAME,
            if(navigation.screen==ShellScreen.NUMBER_STORIES_GAME)navigation.storyConfig else null)
        nativeQuantityChange.configure(prefs.getString("lang","en")?:"en",nativeAudioMode,prefs.getInt("round",5))
        nativeQuantityChange.setVisible(foreground && navigation.screen==ShellScreen.QUANTITY_CHANGE_GAME,
            if(navigation.screen==ShellScreen.QUANTITY_CHANGE_GAME)navigation.quantityConfig else null)
        nativePatterns.configure(prefs.getString("lang","en")?:"en",nativeAudioMode,prefs.getInt("round",5))
        nativePatterns.setVisible(foreground && navigation.screen==ShellScreen.PATTERN_GAME,
            if(navigation.screen==ShellScreen.PATTERN_GAME)navigation.patternConfig else null)
        nativeMemory.configure(prefs.getString("lang","en")?:"en",nativeAudioMode)
        nativeMemory.setVisible(foreground && navigation.screen==ShellScreen.MEMORY_GAME,
            if(navigation.screen==ShellScreen.MEMORY_GAME)navigation.memoryConfig else null)
        nativeVerbs.configure(prefs.getString("lang","en")?:"en",nativeAudioMode,prefs.getInt("round",5))
        nativeVerbs.setVisible(foreground && navigation.screen==ShellScreen.VERB_QUIZ)
        nativeVerbExplorer.configure(prefs.getString("lang","en")?:"en",nativeAudioMode)
        nativeVerbExplorer.setVisible(foreground && navigation.screen==ShellScreen.VERB_LESSON)
        nativeBuildFive.configure(prefs.getString("lang","en")?:"en",nativeAudioMode,prefs.getInt("round",5))
        nativeBuildFive.setVisible(foreground && navigation.screen==ShellScreen.BUILD_FIVE)
        nativeBuildTen.configure(prefs.getString("lang","en")?:"en",nativeAudioMode,prefs.getInt("round",5))
        nativeBuildTen.setVisible(foreground && navigation.screen==ShellScreen.BUILD_TEN)
        nativeCountingTray.configure(prefs.getString("lang", "en") ?: "en",
            prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all",
            prefs.getInt("round", 5))
        nativeCountingTray.setVisible(foreground && navigation.screen == ShellScreen.COUNTING_TRAY)
        val active = this@MainActivity.foreground && navigation.screen == ShellScreen.WEB
        webView?.let {
            if (active) it.onResume()
            if (webReady) it.evaluateJavascript("setShellActive($active)", null)
            if (!active) it.onPause()
        }
    }

    @Composable
    private fun ExistingLearningSurface(mode: String, padding: PaddingValues, visible: Boolean) {
        DisposableEffect(mode) { onDispose { disposeWebView() } }
        AndroidView(
            modifier = Modifier.fillMaxSize().padding(padding).background(Color.White),
            factory = { context -> createWebView(context, mode).also { webView = it } },
            update = { it.visibility = if (visible) View.VISIBLE else View.INVISIBLE }
        )
    }

    private fun disposeWebView() {
        speech.stop()
        val old = webView
        webView = null; webReady = false; backGate.invalidate()
        old?.let { it.removeJavascriptInterface("Android"); it.stopLoading(); it.destroy() }
    }

    private fun createWebView(context: Context, mode: String): WebView {
        return WebView(context).apply {
            setBackgroundColor(Color.White.value.toInt())
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.allowFileAccess = true
            settings.allowContentAccess = false
            settings.blockNetworkLoads = true
            settings.builtInZoomControls = false
            settings.displayZoomControls = false
            settings.mediaPlaybackRequiresUserGesture = false
            settings.textZoom = 100
            val mailbox = checkpoint
            val restore = restoredSession
            restoredSession = null
            webViewClient = object : WebViewClient() {
                private var booted = false
                override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest) = true
                override fun onPageFinished(view: WebView, url: String) {
                    if (view !== webView || booted) return
                    booted = true
                    val active = this@MainActivity.foreground && navigation.screen == ShellScreen.WEB
                    val snapshot = restore?.let { JSONObject.quote(it) } ?: "null"
                    val config = settingsJson()
                    view.evaluateJavascript("bootLegacy(${JSONObject.quote(mode)},$config,$snapshot,$active)") { success ->
                        if (view !== webView) return@evaluateJavascript
                        if (success != "true") changeRoute(navigation.home(failed = true))
                        else { webReady = true; if (config != settingsJson()) syncSettings(); updateWebActivity() }
                    }
                }
            }
            addJavascriptInterface(AppBridge(context, this, mailbox), "Android")
            loadUrl("file:///android_asset/index.html")
        }
    }

    private inner class AppBridge(private val context: Context, private val owner: WebView, private val mailbox: LegacyCheckpoint) {
        @JavascriptInterface fun reducedMotion(): Boolean = android.provider.Settings.Global.getFloat(
            context.contentResolver, android.provider.Settings.Global.ANIMATOR_DURATION_SCALE, 1f) == 0f
        @JavascriptInterface fun saveSession(json: String) { mailbox.publish(json) }
        @JavascriptInterface fun onWebHome() = runOnUiThread {
            if (webView === owner && navigation.screen == ShellScreen.WEB) changeRoute(navigation.home())
        }
        @JavascriptInterface fun speak(text: String, language: String, requestId: String) = runOnUiThread {
            if (webView !== owner || navigation.screen != ShellScreen.WEB || !foreground || prefs.getString("audioMode", "all") == "off") return@runOnUiThread
            val id = (++utteranceSerial).toString()
            speech.request(text, language, id) { success ->
                if (webView === owner) owner.evaluateJavascript("speechResult(${JSONObject.quote(requestId)},$success)", null)
            }
        }
        @JavascriptInterface fun stopSpeaking() = runOnUiThread { if (webView === owner) speech.stop() }
        @JavascriptInterface fun vibrate() {
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator ?: return
            if (!vibrator.hasVibrator()) return
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(45, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION") vibrator.vibrate(45)
            }
        }
    }

    private fun cancelAudio() {
        nativeNounNumber.cancel()
        nativeSchoolStart.cancel()
        nativeSoundPlay.cancel()
        nativeDressing.cancel()
        nativeHearAct.cancel()
        nativeTogether.cancel()
        speech.stop()
        webView?.evaluateJavascript("suspendAudio()", null)
    }
    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("togetherVersion", TogetherFlow.VERSION)
        outState.putString("togetherCard", navigation.together.card)
        outState.putString("togetherPhrase", navigation.together.phrase.value)
        outState.putBoolean("togetherRevealed", navigation.together.modelRevealed)
        outState.putBoolean("togetherPaused", navigation.together.paused)
        outState.putInt("schoolStartVersion", SchoolStartFlow.VERSION)
        outState.putString("soundPlayWord", navigation.soundPlayWord)
        outState.putString("dressingWord", navigation.dressingWord)
        outState.putString("hearActAction", navigation.hearActAction)
        outState.putString("schoolStartPack", navigation.schoolStart.pack)
        outState.putString("schoolStartWord", navigation.schoolStart.word.value)
        outState.putString("schoolStartStage", navigation.schoolStart.stage.key)
        outState.putBoolean("schoolStartRevealed", navigation.schoolStart.revealed)
        outState.putString("nounSayPhase", navigation.nounSayPhase.key)
        outState.putBoolean("nounSayRevealed", navigation.nounSayRevealed)
        outState.putString("nounNumberWord", navigation.nounNumberWord)
        outState.putInt("nounNumberCount", navigation.nounNumberCount)
        outState.putString("screen", navigation.screen.name)
        outState.putString("optionsOrigin", navigation.optionsOrigin.name)
        outState.putString("webMode", navigation.mode)
        outState.putString("homePage", navigation.homePage)
        outState.putString("verbId", navigation.verbId)
        outState.putString("memoryMode", navigation.memoryMode)
        outState.putInt("memoryPairs", navigation.memoryPairs)
        outState.putString("patternLevel", navigation.patternLevel)
        outState.putString("storyMode", navigation.storyMode)
        outState.putString("quantityMode", navigation.quantityMode)
        outState.putInt("conservationLimit", navigation.conservationLimit)
        outState.putInt("storyLimit", navigation.storyLimit)
        outState.putInt("quantityLimit", navigation.quantityLimit)
        if (navigation.ownsWebSession) outState.putString("legacySession", checkpoint.read())
        super.onSaveInstanceState(outState)
    }
    override fun onPause() { celebrationSound.cancel(); foreground = false; nativeSchoolStart.show(false,null); nativeSoundPlay.show(false,null); nativeDressing.show(false,null); nativeHearAct.show(false,null); nativeTogether.show(false,null); nativeNounNumber.setVisible(false); nativePositions.setVisible(false); nativeLetters.setVisible(false); nativeSeasons.setVisible(false); nativeWilma.setVisible(false); nativeVocabulary.setVisible(false); nativeMonths.setVisible(false); nativeClock.setVisible(false); nativeSubitising.setVisible(false); nativeQuantityMatch.setVisible(false); nativeCompareQuantity.setVisible(false); nativeNumberOrder.setVisible(false); nativeAddition.setVisible(false); nativeAdditionChallenge.setVisible(false); nativeSubtraction.setVisible(false); nativeMixedAddition.setVisible(false); nativeMakeFive.setVisible(false); nativeFollow.setVisible(false); nativeColours.setVisible(false, false); nativeRainbowOrder.setVisible(false); nativeColourMatch.setVisible(false); nativeFourColourSort.setVisible(false); nativeColourSort.setVisible(false); nativeAnimalGroups.setVisible(false); nativeOceanExplore.setVisible(false); nativeWoodlandExplore.setVisible(false); nativeUndergroundExplore.setVisible(false); nativeFreshwaterExplore.setVisible(false); nativeHabitatMatching.setVisible(false); nativeWashHands.setVisible(false); cancelAudio(); updateWebActivity(); super.onPause() }
    override fun onResume() { super.onResume(); foreground = true; syncNounNumber(); syncSchoolStart(); syncSoundPlay(); syncDressing(); syncHearAct(); syncTogether(); nativePositions.setVisible(navigation.screen == ShellScreen.PREPOSITIONS); nativeLetters.setVisible(navigation.screen == ShellScreen.LETTERS); nativeSeasons.setVisible(navigation.screen in setOf(ShellScreen.SEASONS, ShellScreen.SEASONS_CHOOSER)); nativeWilma.setVisible(navigation.screen in setOf(ShellScreen.WILMA_CHOOSER, ShellScreen.WILMA)); nativeVocabulary.setVisible(navigation.screen in setOf(ShellScreen.VOCABULARY, ShellScreen.VOCABULARY_CHOOSER)); nativeMonths.setVisible(navigation.screen in monthScreens, monthsMode(navigation.screen)); nativeClock.setVisible(navigation.screen in listOf(ShellScreen.CLOCK, ShellScreen.CLOCK_MAKE), navigation.screen == ShellScreen.CLOCK_MAKE); nativeSubitising.setVisible(navigation.screen == ShellScreen.SUBITISING); nativeQuantityMatch.setVisible(navigation.screen == ShellScreen.QUANTITY_MATCH); nativeCompareQuantity.setVisible(navigation.screen == ShellScreen.COMPARE_QUANTITY); nativeNumberOrder.setVisible(navigation.screen == ShellScreen.NUMBER_ORDER); nativeAddition.setVisible(navigation.screen == ShellScreen.ADD_TOGETHER); nativeAdditionChallenge.configure(prefs.getString("lang", "en") ?: "en", prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all", prefs.getInt("round", 5)); nativeAdditionChallenge.setVisible(navigation.screen == ShellScreen.ADD_CHALLENGE); nativeSubtraction.configure(prefs.getString("lang", "en") ?: "en", prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all", prefs.getInt("round", 5)); nativeSubtraction.setVisible(navigation.screen == ShellScreen.SUBTRACTION); nativeMixedAddition.configure(prefs.getString("lang", "en") ?: "en", prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all", prefs.getInt("round", 5)); nativeMixedAddition.setVisible(navigation.screen == ShellScreen.MIXED_ADDITION); nativeMakeFive.configure(prefs.getString("lang", "en") ?: "en", prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all", prefs.getInt("round", 5)); nativeMakeFive.setVisible(navigation.screen == ShellScreen.MAKE_FIVE); nativeFollow.setVisible(navigation.screen in setOf(ShellScreen.FOLLOW_LEVELS, ShellScreen.FOLLOW_INSTRUCTIONS, ShellScreen.FOLLOW_TWO), when (navigation.screen) { ShellScreen.FOLLOW_INSTRUCTIONS -> FollowLevel.ONE; ShellScreen.FOLLOW_TWO -> FollowLevel.TWO; else -> null }); nativeColours.setVisible(navigation.screen in setOf(ShellScreen.COLOURS_CHOOSER, ShellScreen.COLOURS_EXPLORE, ShellScreen.COLOURS_FIND, ShellScreen.RAINBOW_EXPLORE), navigation.screen == ShellScreen.COLOURS_FIND); nativeRainbowOrder.setVisible(navigation.screen == ShellScreen.RAINBOW_ORDER); nativeColourMatch.setVisible(navigation.screen == ShellScreen.COLOURS_MATCH); nativeFourColourSort.setVisible(navigation.screen == ShellScreen.FOUR_COLOUR_SORT); nativeColourSort.setVisible(navigation.screen in setOf(ShellScreen.COLOUR_SORT, ShellScreen.COLOUR_SORT_FROM_CHOOSER)); nativeAnimalGroups.setVisible(navigation.screen == ShellScreen.ANIMAL_GROUPS); nativeOceanExplore.configure(prefs.getString("lang", "en") ?: "en", prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all"); nativeOceanExplore.setVisible(navigation.screen in setOf(ShellScreen.HABITATS_CHOOSER, ShellScreen.OCEAN_EXPLORE)); nativeWoodlandExplore.configure(prefs.getString("lang", "en") ?: "en", prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all"); nativeWoodlandExplore.setVisible(navigation.screen in setOf(ShellScreen.HABITATS_CHOOSER, ShellScreen.WOODLAND_EXPLORE)); nativeUndergroundExplore.configure(prefs.getString("lang", "en") ?: "en", prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all"); nativeUndergroundExplore.setVisible(navigation.screen in setOf(ShellScreen.HABITATS_CHOOSER, ShellScreen.UNDERGROUND_EXPLORE)); nativeFreshwaterExplore.configure(prefs.getString("lang", "en") ?: "en", prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all"); nativeFreshwaterExplore.setVisible(navigation.screen in setOf(ShellScreen.HABITATS_CHOOSER, ShellScreen.FRESHWATER_EXPLORE)); nativeHabitatMatching.configure(prefs.getString("lang", "en") ?: "en", prefs.getString("audioMode", if (prefs.getBoolean("sound", true)) "all" else "off") ?: "all", prefs.getInt("round", 5)); nativeHabitatMatching.setVisible(navigation.screen == ShellScreen.HABITAT_MATCH); nativeWashHands.setVisible(navigation.screen == ShellScreen.WASH_HANDS); updateWebActivity() }
    override fun onDestroy() { celebrationSound.close(); disposeWebView(); tts?.shutdown(); tts = null; super.onDestroy() }
}

private val BastiColors = androidx.compose.material3.lightColorScheme(primary = Color(0xFF2E7D5B), secondary = Color(0xFFE59D28), background = Color(0xFFF9FCFE), surface = Color.White, onSurface = Ink)
