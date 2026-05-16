package com.julesmeister.orbitandchill.data

import androidx.compose.ui.graphics.Color

/**
 * Bazi (Four Pillars of Destiny) Data Models
 * 
 * The Four Pillars: Year, Month, Day, Hour
 * Each pillar has a Stem (Heavenly Stem) and Branch (Earthly Branch)
 */
data class BaziChart(
    val yearPillar: Pillar,
    val monthPillar: Pillar,
    val dayPillar: Pillar,
    val hourPillar: Pillar,
    val dayMaster: String,
    val dayMasterElement: Element,
    val chart: List<List<PillarCell>>,
    val summary: BaziSummary
)

data class Pillar(
    val stem: Stem,
    val branch: Branch
) {
    val stemElement: Element get() = stem.element
    val branchElement: Element get() = branch.element
    val displayName: String get() = "${stem.chinese}${branch.chinese}"
    val displayEnglish: String get() = "${stem.englishName} ${branch.zodiac}"
}

data class PillarCell(
    val pillar: Pillar,
    val position: String, // "Year", "Month", "Day", "Hour"
    val element: Element,
    val isDayMaster: Boolean = false
)

enum class Stem(val chinese: String, val englishName: String, val element: Element, val number: Int) {
    JIA_YANG("甲", "Yang Wood", Element.WOOD, 1),
    YI_YIN("乙", "Yin Wood", Element.WOOD, 2),
    BING_YANG("丙", "Yang Fire", Element.FIRE, 3),
    DING_YIN("丁", "Yin Fire", Element.FIRE, 4),
    WU_YANG("戊", "Yang Earth", Element.EARTH, 5),
    JI_YIN("己", "Yin Earth", Element.EARTH, 6),
    GENG_YANG("庚", "Yang Metal", Element.METAL, 7),
    XIN_YIN("辛", "Yin Metal", Element.METAL, 8),
    REN_YANG("壬", "Yang Water", Element.WATER, 9),
    GUI_YIN("癸", "Yin Water", Element.WATER, 10)
}

enum class Branch(val chinese: String, val element: Element, val zodiac: String) {
    ZI("子", Element.WATER, "Rat"),
    CHOU("丑", Element.EARTH, "Ox"),
    YIN("寅", Element.WOOD, "Tiger"),
    MAO("卯", Element.WOOD, "Rabbit"),
    CHEN("辰", Element.EARTH, "Dragon"),
    SI("巳", Element.FIRE, "Snake"),
    WU("午", Element.FIRE, "Horse"),
    WEI("未", Element.EARTH, "Goat"),
    SHEN("申", Element.METAL, "Monkey"),
    YOU("酉", Element.METAL, "Rooster"),
    XU("戌", Element.EARTH, "Dog"),
    HAI("亥", Element.WATER, "Pig")
}

enum class Element(val chinese: String, val englishName: String, val color: Color, val isYang: Boolean?) {
    WOOD("木", "Wood", Color(0xFF8B4513), true),
    FIRE("火", "Fire", Color(0xFFFF4500), true),
    EARTH("土", "Earth", Color(0xFFDAA520), null),
    METAL("金", "Metal", Color(0xFFC0C0C0), true),
    WATER("水", "Water", Color(0xFF4169E1), true)
}

data class BaziSummary(
    val dayMaster: String,
    val dayMasterElement: Element,
    val season: String,
    val elementBalance: Map<Element, Int>,
    val dominantElement: Element?,
    val weakElement: Element?,
    val dayMasterInterpretation: String,
    val elementBalanceInterpretation: String,
    val careerInterpretation: String,
    val relationshipsInterpretation: String,
    val healthInterpretation: String,
    val characterTraits: String,
    val luckDirection: String,
    val bestLuckYears: String,
    val challengingYears: String,
    val talentsGifts: String,
    val lifePurpose: String,
    val luckPillars: List<LuckPillar>,
    val hiddenStems: List<HiddenStem>,
    val yearlyForecast: String,
    val currentMonthForecast: String,
    val wealthPotential: String,
    val marriageTiming: String,
    val pillarWesternMapping: String,
    val lifeStageGuidance: String,
    val actionableAdvice: ActionableAdvice
)

data class ActionableAdvice(
    val strength: String,
    val avoidItems: List<String>,
    val develop: String
)

data class LuckPillar(
    val ageStart: Int,
    val pillar: Pillar,
    val interpretation: String
)

data class HiddenStem(
    val branch: String,
    val hiddenStem: String,
    val element: Element,
    val trait: String
)

object BaziColors {
    val WOOD = Color(0xFF8B4513)
    val FIRE = Color(0xFFFF4500)
    val EARTH = Color(0xFFDAA520)
    val METAL = Color(0xFFC0C0C0)
    val WATER = Color(0xFF4169E1)

    fun getElementColor(element: Element): Color = element.color
}