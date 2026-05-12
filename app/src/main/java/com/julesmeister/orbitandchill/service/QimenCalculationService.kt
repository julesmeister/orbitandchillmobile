package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*

/**
 * Qimen Dunjia Calculator
 * 
 * Calculates Qimen chart based on birth date and time
 * Uses the Xuan Kong Fei Xing (Flying Star) system
 */
object QimenCalculationService {

    private val YIN_YANG_STEMS = listOf("甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸")
    private val BRANCHES = listOf("子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥")
    private val GANGS = listOf("甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸")
    private val ZHIS = listOf("子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥")

    /**
     * Calculate Qimen chart from birth date and time
     */
    fun calculateChart(
        birthDateTime: java.time.LocalDateTime,
        timezone: String = "UTC"
    ): QimenChart {
        val zonedTime = birthDateTime.atZone(java.time.ZoneId.of(timezone))
        
        val year = zonedTime.year
        val month = zonedTime.monthValue
        val day = zonedTime.dayOfMonth
        val hour = zonedTime.hour

        // Calculate basic Qimen parameters
        val yearGanzhi = getYearGanzhi(year)
        val monthGanzhi = getMonthGanzhi(year, month)
        val dayGanzhi = getDayGanzhi(zonedTime.toEpochSecond())
        val hourGanzhi = getHourGanzhi(zonedTime.toEpochSecond(), hour)

        // Determine the palace (Gong) and Pan
        val gong = determineGong(monthGanzhi, dayGanzhi)
        
        // Create the Qimen Pan (9x9 grid)
        val pan = createQimenPan(gong, yearGanzhi, monthGanzhi, dayGanzhi, hourGanzhi)

        // Generate analysis
        val analysis = generateAnalysis(gong, dayGanzhi, hourGanzhi)

        return QimenChart(
            gong = gong,
            tianPan = yearGanzhi.substring(0, 1),
            diPan = dayGanzhi.substring(0, 1),
            pan = pan,
            analysis = analysis
        )
    }

    private fun getYearGanzhi(year: Int): String {
        val stemIndex = (year - 4) % 10
        val branchIndex = (year - 4) % 12
        return "${GANGS[stemIndex]}${ZHIS[branchIndex]}"
    }

    private fun getMonthGanzhi(year: Int, month: Int): String {
        val stemIndex = ((year - 4) * 2 + month) % 10
        val branchIndex = (month + 1) % 12
        return "${GANGS[stemIndex]}${ZHIS[branchIndex]}"
    }

    private fun getDayGanzhi(epochSeconds: Long): String {
        val days = ((epochSeconds / 86400) - 10957).toInt()
        val stemIndex = ((days + 8) % 10 + 10) % 10
        val branchIndex = ((days) % 12 + 12) % 12
        return "${GANGS[stemIndex]}${ZHIS[branchIndex]}"
    }

    private fun getHourGanzhi(epochSeconds: Long, hour: Int): String {
        val hourGanzhi = when (hour) {
            in 23..24, in 0..1 -> 0  // 子
            in 1..3 -> 1   // 丑
            in 3..5 -> 2   // 寅
            in 5..7 -> 3   // 卯
            in 7..9 -> 4   // 辰
            in 9..11 -> 5  // 巳
            in 11..13 -> 6 // 午
            in 13..15 -> 7 // 未
            in 15..17 -> 8 // 申
            in 17..19 -> 9 // 酉
            in 19..21 -> 10 // 戌
            in 21..23 -> 11 // 亥
            else -> 0
        }
        
        val days = ((epochSeconds / 86400) - 10957).toInt()
        val dayStem = ((days + 8) % 10 + 10) % 10
        
        // Calculate hour stem
        val hourStem = (dayStem * 2 + hourGanzhi) % 10
        
        return "${GANGS[hourStem]}${ZHIS[hourGanzhi]}"
    }

    private fun determineGong(monthGanzhi: String, dayGanzhi: String): String {
        // Determine the main palace based on month and day
        val monthBranch = monthGanzhi.last().toString()
        val dayBranch = dayGanzhi.last().toString()
        
        return when (monthBranch) {
            "寅", "卯", "辰" -> "East"
            "巳", "午", "未" -> "South"
            "申", "酉", "戌" -> "West"
            "亥", "子", "丑" -> "North"
            else -> "Center"
        }
    }

    private fun createQimenPan(
        gong: String,
        yearGanzhi: String,
        monthGanzhi: String,
        dayGanzhi: String,
        hourGanzhi: String
    ): List<QimenPosition> {
        val positions = mutableListOf<QimenPosition>()
        
        // Generate simplified 9-position Qimen chart
        val gongs = listOf("Tian (天)", "Di (地)", "Xuan (玄)", "She (蛇)", 
                          "Zhong (中)", "Bai (白)", "Yue (月)", "Ri (日)", "Shi (时)")
        
        for (i in 1..9) {
            positions.add(
                QimenPosition(
                    position = i,
                    gongName = gongs.getOrElse(i - 1) { "Unknown" },
                    tianYi = getTianYi(i, dayGanzhi),
                    fuShen = getFuShen(i, yearGanzhi),
                    ke = getDoor(i, "开"),
                    sheng = getDoor(i, "生"),
                    jing = getDoor(i, "景"),
                    si = getDoor(i, "死"),
                    du = getDoor(i, "杜"),
                    jie = getDoor(i, "惊"),
                    xin = getDoor(i, "休"),
                    she = getStar("蛇", i),
                    tian = getStar("天", i),
                    di = getStar("地", i),
                    feng = getStar("风", i),
                    bai = getStar("白", i),
                    yue = getStar("月", i),
                    ri = getStar("日", i),
                    shi = getStar("时", i)
                )
            )
        }
        
        return positions
    }

    private fun getTianYi(position: Int, dayGanzhi: String): String {
        val stem = dayGanzhi.first().toString()
        val tianYiMap = mapOf(
            "甲" to "坎", "乙" to "坤", "丙" to "震", "丁" to "巽",
            "戊" to "乾", "己" to "兑", "庚" to "艮", "辛" to "离",
            "壬" to "震", "癸" to "坤"
        )
        return tianYiMap[stem] ?: "中"
    }

    private fun getFuShen(position: Int, yearGanzhi: String): String {
        val stem = yearGanzhi.first().toString()
        return stem
    }

    private fun getDoor(position: Int, base: String): String {
        val doorMap = mapOf(
            1 to "休", 2 to "生", 3 to "伤", 4 to "杜",
            5 to "景", 6 to "死", 7 to "惊", 8 to "开", 9 to "休"
        )
        return when (base) {
            "开" -> doorMap[position] ?: "开"
            "生" -> doorMap[(position + 1) % 9 + 1] ?: "生"
            "景" -> doorMap[(position + 4) % 9 + 1] ?: "景"
            "死" -> doorMap[(position + 5) % 9 + 1] ?: "死"
            "杜" -> doorMap[(position + 2) % 9 + 1] ?: "杜"
            "惊" -> doorMap[(position + 6) % 9 + 1] ?: "惊"
            else -> base
        }
    }

    private fun getStar(type: String, position: Int): String {
        val stars = listOf("天", "地", "玄", "蛇", "阴", "白", "合", "阴", "阴")
        return stars.getOrElse(position - 1) { "阴" }
    }

    private fun generateAnalysis(
        gong: String,
        dayGanzhi: String,
        hourGanzhi: String
    ): QimenAnalysis {
        val dayStem = dayGanzhi.first()
        val hourStem = hourGanzhi.first()
        
        // Calculate fortune based on day and hour stems
        val careerFortune = calculateCareerFortune(dayStem)
        val wealthFortune = calculateWealthFortune(dayStem)
        val relationshipFortune = calculateRelationshipFortune(dayStem, hourStem)
        val healthFortune = calculateHealthFortune(dayStem)
        
        // Determine favorable directions
        val bestDirections = listOf("North", "East", "Southeast", "South")
        
        // Determine favorable activities
        val favorableActivities = listOf(
            "Start new projects",
            "Business negotiations",
            "Investment decisions",
            "Career advancement"
        )
        
        val unfavorableActivities = listOf(
            "Legal contracts",
            "Major purchases",
            "Travel decisions"
        )
        
        return QimenAnalysis(
            overallFortune = "Balanced - Focus on career and relationships",
            careerFortune = careerFortune,
            wealthFortune = wealthFortune,
            relationshipFortune = relationshipFortune,
            healthFortune = healthFortune,
            bestDirections = bestDirections,
            favorableActivities = favorableActivities,
            unfavorableActivities = unfavorableActivities,
            mainDoor = getMainDoor(gong),
            starInfluence = getStarInfluence(dayGanzhi),
            timingAdvice = getTimingAdvice(dayGanzhi, hourGanzhi),
            avoidPeriods = getAvoidPeriods()
        )
    }

    private fun calculateCareerFortune(stem: Char): String {
        return when (stem) {
            '甲', '丙', '戊', '庚', '壬' -> "Excellent - Yang energy favors leadership"
            else -> "Good - Steady progress expected"
        }
    }

    private fun calculateWealthFortune(stem: Char): String {
        return when (stem) {
            '戊', '庚', '壬' -> "Strong wealth potential"
            '甲', '丙' -> "Moderate - focus on investments"
            else -> "Stable but cautious with finances"
        }
    }

    private fun calculateRelationshipFortune(dayStem: Char, hourStem: Char): String {
        val harmony = if (dayStem == hourStem) "highly harmonious" else "moderate"
        return "Relationships are $harmony. Focus on communication."
    }

    private fun calculateHealthFortune(stem: Char): String {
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

    private fun getMainDoor(gong: String): String {
        return when (gong) {
            "East" -> "Sheng Men (Life Door) is active - Good for wealth and growth"
            "South" -> "Jing Men (Scenery Door) is active - Good for visibility and reputation"
            "West" -> "Kai Men (Opening Door) is active - Good for career and business"
            "North" -> "Xi Men (Restrictive Door) is active - Focus on inner work"
            else -> "All doors have moderate energy"
        }
    }

    private fun getStarInfluence(dayGanzhi: String): String {
        val stem = dayGanzhi.first()
        return when (stem) {
            '甲', '甲' -> "Tian Yi star blessing - Excellent for leadership and decisions"
            '乙', '乙' -> "Fu Shen blessing - Good for resources and support"
            '丙', '丙' -> "Bai Hu influence - Good for action and achievement"
            '丁', '丁' -> "Zhu Ma influence - Good for communication and relationships"
            '戊', '戊' -> "Tian Qin blessing - Good for finances and stability"
            else -> "Balanced star influences"
        }
    }

    private fun getTimingAdvice(dayGanzhi: String, hourGanzhi: String): String {
        val dayStem = dayGanzhi.first()
        return when (dayStem) {
            '甲', '甲' -> "Morning hours (5-11am) are most productive for important tasks"
            '乙', '乙' -> "Late morning (9am-1pm) brings creative inspiration"
            '丙', '丙' -> "Afternoon (1-5pm) is peak energy for action"
            '丁', '丁' -> "Evening (5-9pm) brings social opportunities"
            '戊', '戊' -> "Morning to midday is best for financial decisions"
            else -> "Any time with focused intention works well"
        }
    }

    private fun getAvoidPeriods(): String {
        return "Avoid: 11pm-1am (Yin/Yang transition), new moon periods for major contracts"
    }
}