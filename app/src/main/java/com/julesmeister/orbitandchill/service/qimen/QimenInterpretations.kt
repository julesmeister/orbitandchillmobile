package com.julesmeister.orbitandchill.service.qimen

import com.julesmeister.orbitandchill.data.QimenPosition

/**
 * Qimen Interpretations and Analysis Logic
 * Separates interpretation from core calculations
 */
object QimenInterpretations {

    // Translation maps for Qimen terms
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
            "腾蛇" to "Snake",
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
    }

    // Star ranking (higher = better)
    private val starRankings = mapOf(
        "天辅" to 9.0f,  // Advisor - most favorable
        "天任" to 8.5f,  // Diplomat - favorable
        "天心" to 8.0f,  // Heart - favorable
        "天禽" to 7.5f,  // Eagle - neutral-favorable
        "天英" to 6.0f,  // Hero - neutral
        "天蓬" to 5.0f,  // Bandit - neutral-risky
        "天芮" to 4.0f,  // Grass - weak
        "天柱" to 3.0f,  // Warrior - challenging
        "天冲" to 2.0f   // Chariot - challenging
    )
    
    // Door ranking (higher = better) - using single char for matching
    private val doorRankings = mapOf(
        "生" to 9.0f,  // Life Door - most auspicious
        "休" to 8.5f,  // Rest Door - auspicious
        "开" to 8.0f,  // Open Door - auspicious
        "景" to 5.0f,  // Scenery Door - neutral
        "杜" to 4.5f,  // Delusion Door - neutral
        "伤" to 3.0f,  // Harm Door - inauspicious
        "惊" to 2.0f,  // Fear Door - inauspicious
        "死" to 1.0f   // Death Door - most inauspicious
    )
    
    // God ranking (higher = better) - using single char for matching
    private val godRankings = mapOf(
        "值符" to 9.0f,   // Commander - most favorable
        "九天" to 8.5f,   // Heaven - favorable
        "九地" to 8.0f,   // Earth - favorable
        "六" to 7.5f,     // Union - favorable
        "太阴" to 6.0f,   // Yin - neutral-favorable
        "腾" to 4.0f,    // Snake - neutral-risky
        "玄" to 3.0f,     // Warrior - challenging
        "白" to 2.0f      // Tiger - challenging
    )
    
    // Direction to palace position mapping
    private val directionToPosition = mapOf(
        "North" to 1,
        "Northeast" to 8,
        "East" to 3,
        "Southeast" to 4,
        "South" to 9,
        "Southwest" to 2,
        "West" to 7,
        "Northwest" to 6,
        "Center" to 5
    )

    fun calculateDirectionEfficacy(pan: List<QimenPosition>): Map<String, Float> {
        if (pan.isEmpty()) {
            // Default efficacy if no pan data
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
        
        for ((direction, position) in directionToPosition) {
            val palace = pan.find { it.position == position }
            if (palace != null) {
                // Get scores for star (full name), door (single char), god (full name)
                val starName = palace.fuShen
                val doorName = palace.ke.firstOrNull()?.toString() ?: "开"
                val godName = palace.tian
                
                val starScore = starRankings[starName] ?: 5.0f
                val doorScore = doorRankings[doorName] ?: 5.0f
                
                // Match god by checking what starts with the first char
                val godScore = when {
                    godName.startsWith("值") -> 9.0f
                    godName.startsWith("九") && godName.length > 1 && godName[1] == '天' -> 8.5f
                    godName.startsWith("九") && godName.length > 1 && godName[1] == '地' -> 8.0f
                    godName.startsWith("六") -> 7.5f
                    godName.startsWith("太") -> 6.0f
                    godName.startsWith("腾") -> 4.0f
                    godName.startsWith("玄") -> 3.0f
                    godName.startsWith("白") -> 2.0f
                    else -> 5.0f
                }
                
                // Weighted average: star 40%, door 40%, god 20%
                val maxScore = 9.0f
                val efficacy = (starScore * 0.4f + doorScore * 0.4f + godScore * 0.2f) / maxScore
                
                efficacyMap[direction] = efficacy.coerceIn(0.1f, 1.0f)
            }
        }
        
        return efficacyMap
    }

    fun getCareerFortune(stem: Char): String {
        return when (stem) {
            '甲', '丙', '戊', '庚', '壬' -> "Excellent - Yang energy favors leadership"
            else -> "Good - Steady progress expected"
        }
    }

    fun getWealthFortune(stem: Char): String {
        return when (stem) {
            '戊', '庚', '壬' -> "Strong wealth potential"
            '甲', '丙' -> "Moderate - focus on investments"
            else -> "Stable but cautious with finances"
        }
    }

    fun getRelationshipFortune(dayStem: Char, hourStem: Char): String {
        val harmony = if (dayStem == hourStem) "highly harmonious" else "moderate"
        return "Relationships are $harmony. Focus on communication."
    }

    fun getHealthFortune(stem: Char): String {
        return when (stem) {
            '甲' -> "Wood energy - Focus on liver and nerves"
            '乙' -> "Wood energy - Focus on liver and muscles"
            '丙' -> "Fire energy - Focus on heart and circulation"
            '丁' -> "Fire energy - Focus on heart and eyes"
            '戊' -> "Earth energy - Focus on digestive system"
            '己' -> "Earth energy - Focus on spleen and stomach"
            '庚' -> "Metal energy - Focus on lungs and colon"
            '辛' -> "Metal energy - Focus on lungs and skin"
            '壬' -> "Water energy - Focus on kidneys and bladder"
            '癸' -> "Water energy - Focus on kidneys and reproductive"
            else -> "Balanced - Maintain general health"
        }
    }

    fun getMainDoorInterpretation(gong: String): String {
        return when (gong) {
            "East" -> "Sheng Men (Life Door) is active - Good for wealth and growth"
            "South" -> "Jing Men (Scenery Door) is active - Good for visibility and reputation"
            "West" -> "Kai Men (Opening Door) is active - Good for career and business"
            "North" -> "Xi Men (Restrictive Door) is active - Focus on inner work"
            else -> "All doors have moderate energy"
        }
    }

    fun getStarInfluenceInterpretation(dayGanzhi: String): String {
        val stem = dayGanzhi.first()
        return when (stem) {
            '甲' -> "Tian Yi star blessing - Excellent for leadership and decisions"
            '乙' -> "Fu Shen blessing - Good for resources and support"
            '丙' -> "Bai Hu influence - Good for action and achievement"
            '丁' -> "Zhu Ma influence - Good for communication and relationships"
            '戊' -> "Tian Qin blessing - Good for finances and stability"
            else -> "Balanced star influences"
        }
    }

    fun getTimingAdvice(dayGanzhi: String, hourGanzhi: String): String {
        val dayStem = dayGanzhi.first()
        return when (dayStem) {
            '甲' -> "Morning hours (5-11am) are most productive for important tasks"
            '乙' -> "Late morning (9am-1pm) brings creative inspiration"
            '丙' -> "Afternoon (1-5pm) is peak energy for action"
            '丁' -> "Evening (5-9pm) brings social opportunities"
            '戊' -> "Morning to midday is best for financial decisions"
            else -> "Any time with focused intention works well"
        }
    }

    fun getAvoidPeriods(): String {
        return "Avoid: 11pm-1am (Yin/Yang transition), new moon periods for major contracts"
    }
}
