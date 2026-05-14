package com.julesmeister.orbitandchill.service.qimen

import com.julesmeister.orbitandchill.data.QimenPosition

/**
 * Qimen Interpretations and Analysis Logic
 * Separates interpretation from core calculations
 */
object QimenInterpretations {

    object Translations {
        val trigrams = mapOf(
            "坎" to "Water",
            "坤" to "Earth",
            "震" to "Thunder",
            "巽" to "Wind",
            "中" to "Center",
            "乾" to "Heaven",
            "兑" to "Lake",
            "艮" to "Mountain",
            "离" to "Fire"
        )

        val directions = mapOf(
            "北" to "N",
            "南" to "S",
            "东" to "E",
            "西" to "W",
            "东北" to "NE",
            "西北" to "NW",
            "东南" to "SE",
            "西南" to "SW",
            "中" to "C"
        )

        val stars = mapOf(
            "天辅" to "Advisor",
            "天任" to "Diplomat",
            "天心" to "Heart",
            "天禽" to "Eagle",
            "天英" to "Hero",
            "天蓬" to "Bandit",
            "天芮" to "Grass",
            "天柱" to "Warrior",
            "天冲" to "Chariot"
        )

        val doors = mapOf(
            "休" to "Rest",
            "生" to "Life",
            "伤" to "Harm",
            "杜" to "Block",
            "景" to "Scene",
            "死" to "Death",
            "惊" to "Shock",
            "开" to "Open"
        )

        val gods = mapOf(
            "值符" to "Commander",
            "螣蛇" to "Snake",
            "太阴" to "Yin",
            "六合" to "Union",
            "白虎" to "Tiger",
            "玄武" to "Warrior",
            "九地" to "Earth",
            "九天" to "Heaven"
        )

        fun getTrigram(chinese: String, showChinese: Boolean): String =
            if (showChinese) chinese else (trigrams[chinese] ?: chinese)

        fun getDirection(chinese: String, showChinese: Boolean): String =
            if (showChinese) chinese else (directions[chinese] ?: chinese)

        fun getStar(chinese: String, showChinese: Boolean): String =
            if (showChinese) chinese else (stars[chinese] ?: chinese)

        fun getDoor(chinese: String, showChinese: Boolean): String =
            if (showChinese) chinese else (doors[chinese] ?: chinese)

        fun getGod(chinese: String, showChinese: Boolean): String =
            if (showChinese) chinese else (gods[chinese] ?: chinese)

        val solarTerms = mapOf(
            "小寒" to "Slight Cold", "大寒" to "Great Cold",
            "立春" to "Spring Begins", "雨水" to "Rain Water",
            "惊蛰" to "Awakening Insects", "春分" to "Spring Equinox",
            "清明" to "Clear Bright", "谷雨" to "Grain Rain",
            "立夏" to "Summer Begins", "小满" to "Grain Full",
            "芒种" to "Grain in Ear", "夏至" to "Summer Solstice",
            "小暑" to "Slight Heat", "大暑" to "Great Heat",
            "立秋" to "Autumn Begins", "处暑" to "End of Heat",
            "白露" to "White Dew", "秋分" to "Autumn Equinox",
            "寒露" to "Cold Dew", "霜降" to "Frost Descent",
            "立冬" to "Winter Begins", "小雪" to "Light Snow",
            "大雪" to "Heavy Snow", "冬至" to "Winter Solstice"
        )

        val sanYuanNames = mapOf(
            "上元" to "Upper Cycle",
            "中元" to "Middle Cycle",
            "下元" to "Lower Cycle"
        )

        val dunNames = mapOf(
            "阳遁" to "Yang Dun",
            "阴遁" to "Yin Dun"
        )

        fun getJieqi(chinese: String, showChinese: Boolean): String =
            if (showChinese) chinese else (solarTerms[chinese] ?: chinese)

        fun getSanYuan(chinese: String, showChinese: Boolean): String =
            if (showChinese) chinese else (sanYuanNames[chinese] ?: chinese)

        fun getDunName(chinese: String, showChinese: Boolean): String =
            if (showChinese) chinese else (dunNames[chinese] ?: chinese)

        val heavenlyStems = mapOf(
            "甲" to "Jia (Wood)", "乙" to "Yi (Wood)",
            "丙" to "Bing (Fire)", "丁" to "Ding (Fire)",
            "戊" to "Wu (Earth)", "己" to "Ji (Earth)",
            "庚" to "Geng (Metal)", "辛" to "Xin (Metal)",
            "壬" to "Ren (Water)", "癸" to "Gui (Water)"
        )

        val earthlyBranches = mapOf(
            "子" to "Zi (Rat)", "丑" to "Chou (Ox)",
            "寅" to "Yin (Tiger)", "卯" to "Mao (Rabbit)",
            "辰" to "Chen (Dragon)", "巳" to "Si (Snake)",
            "午" to "Wu (Horse)", "未" to "Wei (Goat)",
            "申" to "Shen (Monkey)", "酉" to "You (Rooster)",
            "戌" to "Xu (Dog)", "亥" to "Hai (Pig)"
        )

        fun getStem(chinese: String, showChinese: Boolean): String =
            if (showChinese) chinese else (heavenlyStems[chinese] ?: chinese)

        fun getBranch(chinese: String, showChinese: Boolean): String =
            if (showChinese) chinese else (earthlyBranches[chinese] ?: chinese)
    }

    private val starRankings = mapOf(
        "天辅" to 9.0f,
        "天任" to 8.5f,
        "天心" to 8.0f,
        "天禽" to 7.5f,
        "天英" to 6.0f,
        "天蓬" to 5.0f,
        "天芮" to 4.0f,
        "天柱" to 3.0f,
        "天冲" to 2.0f
    )

    private val doorRankings = mapOf(
        "生" to 9.0f,
        "休" to 8.5f,
        "开" to 8.0f,
        "景" to 5.0f,
        "杜" to 4.5f,
        "伤" to 3.0f,
        "惊" to 2.0f,
        "死" to 1.0f
    )

    private val godRankings = mapOf(
        "值符" to 9.0f,
        "九天" to 8.5f,
        "九地" to 8.0f,
        "六合" to 7.5f,
        "太阴" to 6.0f,
        "螣蛇" to 4.0f,
        "玄武" to 3.0f,
        "白虎" to 2.0f
    )

    private val positionToDirection = mapOf(
        1 to "North",
        2 to "Southwest",
        3 to "East",
        4 to "Southeast",
        5 to "Center",
        6 to "Northwest",
        7 to "West",
        8 to "Northeast",
        9 to "South"
    )

    fun calculateDirectionEfficacy(pan: List<QimenPosition>): Map<String, Float> {
        if (pan.isEmpty()) {
            return mapOf(
                "North" to 0.95f,
                "East" to 0.75f,
                "Southeast" to 0.55f,
                "South" to 0.35f,
                "Southwest" to 0.65f,
                "West" to 0.45f,
                "Northeast" to 0.85f,
                "Northwest" to 0.25f
            )
        }

        val efficacyMap = mutableMapOf<String, Float>()

        for ((position, direction) in positionToDirection) {
            val palace = pan.find { it.position == position }
            if (palace != null) {
                val starScore = starRankings[palace.star] ?: 5.0f
                val doorScore = doorRankings[palace.door] ?: 5.0f
                val godScore = godRankings[palace.god] ?: 5.0f

                val maxScore = 9.0f
                val efficacy = (starScore * 0.4f + doorScore * 0.4f + godScore * 0.2f) / maxScore

                efficacyMap[direction] = efficacy.coerceIn(0.1f, 1.0f)
            }
        }

        return efficacyMap
    }

    fun getCareerFortune(stem: Char): String {
        return when (stem) {
            '甲', '丙', '戊', '庚', '壬' -> "Excellent - Yang energy favors leadership and decisive action"
            else -> "Good - Steady progress expected, focus on collaboration"
        }
    }

    fun getWealthFortune(stem: Char): String {
        return when (stem) {
            '戊', '庚', '壬' -> "Strong wealth potential - favorable for investments"
            '甲', '丙' -> "Moderate - focus on long-term growth over quick gains"
            else -> "Stable but cautious - review finances before major decisions"
        }
    }

    fun getRelationshipFortune(dayStem: Char, hourStem: Char): String {
        val harmony = if (dayStem == hourStem) "highly harmonious" else "moderate"
        return "Relationships are $harmony. Focus on open communication and mutual understanding."
    }

    fun getHealthFortune(stem: Char): String {
        return when (stem) {
            '甲' -> "Wood energy - Focus on liver and nervous system health"
            '乙' -> "Wood energy - Focus on liver and muscle flexibility"
            '丙' -> "Fire energy - Focus on heart and circulation"
            '丁' -> "Fire energy - Focus on heart and eye health"
            '戊' -> "Earth energy - Focus on digestive system"
            '己' -> "Earth energy - Focus on spleen and stomach"
            '庚' -> "Metal energy - Focus on lungs and colon"
            '辛' -> "Metal energy - Focus on lungs and skin health"
            '壬' -> "Water energy - Focus on kidneys and bladder"
            '癸' -> "Water energy - Focus on kidneys and reproductive system"
            else -> "Balanced - Maintain general health practices"
        }
    }

    fun getMainDoorInterpretation(jieqi: String): String {
        return when (jieqi) {
            "立春", "雨水", "惊蛰" -> "Spring energy - 生门 (Life Door) is strong for new beginnings"
            "春分", "清明", "谷雨" -> "Growth season - 开门 (Open Door) favors expansion"
            "立夏", "小满", "芒种" -> "Summer peak - 景门 (Scenery Door) brings visibility"
            "夏至", "小暑", "大暑" -> "Heat season - 休门 (Rest Door) advises moderation"
            "立秋", "处暑", "白露" -> "Harvest time - 开门 (Open Door) for business deals"
            "秋分", "寒露", "霜降" -> "Autumn decline - 杜门 (Block Door) suggests caution"
            "立冬", "小雪", "大雪" -> "Winter storage - 休门 (Rest Door) for inner work"
            "冬至", "小寒", "大寒" -> "Yang returns - 生门 (Life Door) for planning ahead"
            else -> "Balanced door energy - assess individual palace conditions"
        }
    }

    fun getStarInfluenceInterpretation(dayGanzhi: String): String {
        val stem = dayGanzhi[0]
        return when (stem) {
            '甲' -> "天乙 star blessing - Excellent for leadership and important decisions"
            '乙' -> "天辅 star support - Good for learning and seeking guidance"
            '丙' -> "天英 star influence - Good for visibility and creative expression"
            '丁' -> "天心 star blessing - Good for healing and strategic planning"
            '戊' -> "天禽 star blessing - Good for finances and stability"
            '己' -> "天芮 star influence - Pay attention to health and details"
            '庚' -> "天柱 star influence - Strong energy, use for decisive action"
            '辛' -> "天心 star blessing - Good for precision and refinement"
            '壬' -> "天蓬 star influence - Bold energy, good for冒险 but stay cautious"
            '癸' -> "天任 star blessing - Reliable support, steady progress favored"
            else -> "Balanced star influences - assess full chart for guidance"
        }
    }

    fun getTimingAdvice(dayGanzhi: String, hourGanzhi: String): String {
        val dayStem = dayGanzhi[0]
        return when (dayStem) {
            '甲' -> "Morning hours (5-11am) are most productive for important tasks"
            '乙' -> "Late morning (9am-1pm) brings creative inspiration"
            '丙' -> "Afternoon (1-5pm) is peak energy for action and decisions"
            '丁' -> "Evening (5-9pm) brings social opportunities and networking"
            '戊' -> "Morning to midday is best for financial and business decisions"
            else -> "Any time with focused intention works well - check door positions"
        }
    }

    fun getAvoidPeriods(): String {
        return "Avoid: 11pm-1am (Yin/Yang transition), new moon periods for major contracts, and directions with 死门 or 白虎 active"
    }
}
