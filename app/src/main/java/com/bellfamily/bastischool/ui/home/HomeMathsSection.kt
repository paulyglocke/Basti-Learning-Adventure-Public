package com.bellfamily.bastischool.ui.home

/** Browse hints only: every existing Maths activity remains available without prerequisites. */
internal enum class HomeMathsSection(
    val en:String, val de:String, val descriptionEn:String, val descriptionDe:String,
    val activityIds:List<String>,
) {
    COUNT("Count and compare", "Zählen und vergleichen",
        "Recognise amounts and put numbers in order.",
        "Erkenne Mengen und bringe Zahlen in die richtige Reihenfolge.",
        listOf("count", "subitising", "quantityMatch", "compareQuantity", "numberOrder")),
    BUILD("Build and change groups", "Mengen legen und verändern",
        "Build groups, find missing parts and explore changes.",
        "Lege Mengen, finde fehlende Teile und entdecke Veränderungen.",
        listOf("countingTray", "buildFive", "buildTen", "makeFive", "quantityChange", "conservation")),
    STORIES("Add and take away", "Dazulegen und wegnehmen",
        "Try picture stories, small sums or larger sums.",
        "Probiere kleine und größere Rechenaufgaben oder eine Bildergeschichte.",
        listOf("numberStories", "addTogether", "subtraction", "math", "addChallenge", "mixedAddition")),
    PATTERNS("Patterns and length", "Muster und Längen",
        "Continue a pattern or compare and order lengths.",
        "Setze ein Muster fort oder vergleiche und ordne Längen.",
        listOf("patternBuilder", "lengthComparison", "lengthOrder"));

    fun label(german:Boolean)=if(german)de else en
    fun description(german:Boolean)=if(german)descriptionDe else descriptionEn
}
