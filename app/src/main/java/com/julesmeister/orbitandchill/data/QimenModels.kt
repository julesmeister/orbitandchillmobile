package com.julesmeister.orbitandchill.data

/**
 * Qimen Dunjia (奇门遁甲) Data Models
 *
 * A complex Chinese metaphysical system for timing and decision-making
 * Uses the traditional 九宫 (Nine Palaces) system with proper Luoshu numbering
 */

data class QimenChart(
    val juNumber: Int, // 局数 (1-9)
    val isYangDun: Boolean, // 阳遁/阴遁
    val jieqi: String, // Current solar term
    val sanYuan: String, // 三元 (上元/中元/下元)
    val yearGanzhi: String,
    val monthGanzhi: String,
    val dayGanzhi: String,
    val hourGanzhi: String,
    val zhiFuStar: String, // 值符星
    val zhiShiDoor: String, // 值使门
    val pan: List<QimenPosition>,
    val analysis: QimenAnalysis,
    /** 空亡: the two hour-xun void branches and the palaces they fall in. */
    val voidBranches: List<String> = emptyList(),
    val voidPalaces: Set<Int> = emptySet(),
    /** 马星 (驿马): the hour's horse branch and its palace; 0 when unknown. */
    val horseBranch: String = "",
    val horsePalace: Int = 0
)

data class QimenPosition(
    val position: Int, // 1-9 (Luoshu number)
    val gongName: String, // Palace name (坎, 坤, 震, 巽, 中, 乾, 兑, 艮, 离)
    val star: String, // 九星 (天蓬, 天任, 天冲, 天辅, 天英, 天芮, 天柱, 天心, 天禽)
    val door: String, // 八门 (休, 生, 伤, 杜, 景, 死, 惊, 开)
    val god: String, // 八神 (值符, 螣蛇, 太阴, 六合, 白虎, 玄武, 九地, 九天)
    val earthStem: String, // 地盘干 (戊, 己, 庚, 辛, 壬, 癸, 丁, 丙, 乙)
    val heavenStem: String // 天盘干
)

data class QimenAnalysis(
    val overallFortune: String,
    val careerFortune: String,
    val wealthFortune: String,
    val relationshipFortune: String,
    val healthFortune: String,
    val bestDirections: List<String>,
    val directionEfficacy: Map<String, Float>, // direction -> efficacy (0-1)
    val favorableActivities: List<String>,
    val unfavorableActivities: List<String>,
    val mainDoor: String,
    val starInfluence: String,
    val timingAdvice: String,
    val avoidPeriods: String
)

data class DirectionEfficacy(
    val direction: String,
    val efficacy: Float,
    val starScore: Float,
    val doorScore: Float,
    val godScore: Float
)

/**
 * Nine Palaces (九宫) with Luoshu numbers, trigrams, and directions
 * Layout:
 *   4(SE) 9(S) 2(SW)
 *   3(E)  5(C) 7(W)
 *   8(NE) 1(N) 6(NW)
 */
enum class QimenGong(
    val luoshuNumber: Int,
    val trigram: String,
    val trigramMeaning: String,
    val direction: String,
    val directionChinese: String
) {
    KAN(1, "坎", "Water", "North", "北"),
    KUN(2, "坤", "Earth", "Southwest", "西南"),
    ZHEN(3, "震", "Thunder", "East", "东"),
    XUN(4, "巽", "Wind", "Southeast", "东南"),
    ZHONG(5, "中", "Center", "Center", "中"),
    QIAN(6, "乾", "Heaven", "Northwest", "西北"),
    DUI(7, "兑", "Lake", "West", "西"),
    GEN(8, "艮", "Mountain", "Northeast", "东北"),
    LI(9, "离", "Fire", "South", "南")
}

/**
 * Nine Stars (九星) with their original palace positions and auspiciousness
 */
enum class QimenStar(
    val chinese: String,
    val originalPalace: Int,
    val meaning: String,
    val auspiciousness: Float
) {
    TIAN_PENG("天蓬", 1, "Bandit - Bold, adventurous", 5.0f),
    TIAN_REN("天任", 8, "Diplomat - Reliable, steady", 8.5f),
    TIAN_CHONG("天冲", 3, "Chariot - Impulsive, dynamic", 2.0f),
    TIAN_FU("天辅", 4, "Advisor - Scholarly, helpful", 9.0f),
    TIAN_YING("天英", 9, "Hero - Brilliant, visible", 6.0f),
    TIAN_RUI("天芮", 2, "Grass - Illness, weakness", 4.0f),
    TIAN_ZHU("天柱", 7, "Warrior - Strong, destructive", 3.0f),
    TIAN_XIN("天心", 6, "Heart - Healing, strategic", 8.0f),
    TIAN_QIN("天禽", 5, "Eagle - Central, balanced", 7.5f)
}

/**
 * Eight Doors (八门) with their original palace positions and auspiciousness
 */
enum class QimenDoor(
    val chinese: String,
    val originalPalace: Int,
    val meaning: String,
    val auspiciousness: Float
) {
    XIU("休", 1, "Rest - Peaceful, recuperation", 8.5f),
    SHENG("生", 8, "Life - Growth, wealth, health", 9.0f),
    SHANG("伤", 3, "Harm - Injury, conflict", 3.0f),
    DU("杜", 4, "Block - Obstruction, hidden", 4.5f),
    JING_SCENERY("景", 9, "Scenery - Visibility, fame", 5.0f),
    SI("死", 2, "Death - Endings, stagnation", 1.0f),
    JING_FEAR("惊", 7, "Shock - Fear, surprise", 2.0f),
    KAI("开", 6, "Open - Opportunity, career", 8.0f)
}
