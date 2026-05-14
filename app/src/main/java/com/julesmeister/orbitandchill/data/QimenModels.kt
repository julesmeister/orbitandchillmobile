package com.julesmeister.orbitandchill.data

/**
 * Qimen Dunjia (奇门遁甲) Data Models
 * 
 * A complex Chinese metaphysical system for timing and decision-making
 */
data class QimenChart(
    val gong: String, // Palace (8 main positions)
    val tianPan: String, // Heavenly Plate
    val diPan: String, // Earthly Plate
    val pan: List<QimenPosition>,
    val analysis: QimenAnalysis
)

data class QimenPosition(
    val position: Int, // 1-9
    val gongNameChinese: String, // Palace name in Chinese
    val gongNameEnglish: String, // Palace name in English
    val tianYi: String, // Tian Yi (天乙)
    val fuShen: String, // Fu Shen (值符)
    val ke: String, // Opening (开门)
    val sheng: String, // Life Door (生门)
    val jing: String, // Scenery (景门)
    val si: String, // Rest (死门)
    val du: String, // Dread (杜门)
    val jie: String, // Restriction (劫门)
    val xin: String, // Heart (心门)
    val she: String, // Snake (蛇)
    val tian: String, // Heaven (天)
    val di: String, // Earth (地)
    val feng: String, // Wind (风)
    val bai: String, // Bai (白)
    val yue: String, // Moon (月)
    val ri: String, // Sun (日)
    val shi: String // Time (时)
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
    val efficacy: Float, // 0.0 to 1.0
    val starScore: Float,
    val doorScore: Float,
    val godScore: Float
)

enum class QimenGong(val chinese: String, val displayName: String, val direction: String) {
    TIAN("天", "Tian Palace", "North"),
    DIAN("地", "Di Palace", "Southwest"),
    XUAN("玄", "Xuan Palace", "West"),
    SHE("蛇", "She Palace", "Southeast"),
    ZHONG("中", "Zhong Palace", "Center"),
    BAI("白", "Bai Palace", "Northeast"),
    YUE("月", "Yue Palace", "East"),
    RI("日", "Ri Palace", "South")
}

enum class QimenStar(val chinese: String, val meaning: String) {
    TIAN_YI("天乙", "Lucky Star - Best for negotiations"),
    FU_SHEN("值符", "Commander - Authority and leadership"),
    KE("开门", "Opening - Business and career"),
    SHENG("生门", "Life Door - Wealth and health"),
    JING("景门", "Scenery - Visibility and creativity"),
    SI("死门", "Death - Endings and contracts"),
    DU("杜门", "Block - Hidden things"),
    JIE("劫门", "Danger - Risks to avoid"),
    XIN("心门", "Heart - Strategy and planning")
}