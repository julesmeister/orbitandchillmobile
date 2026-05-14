package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.qimen.QimenInterpretations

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

        val yearGanzhi = getYearGanzhi(year)
        val monthGanzhi = getMonthGanzhi(year, month)
        val dayGanzhi = getDayGanzhi(zonedTime.toEpochSecond())
        val hourGanzhi = getHourGanzhi(zonedTime.toEpochSecond(), hour)

        val gong = determineGong(monthGanzhi, dayGanzhi)
        
        val dayStem = dayGanzhi.first()
        val hourBranchIndex = getHourBranchIndex(hour)
        val juNumber = calculateJuNumber(dayStem, hourBranchIndex, month)
        val isYangDun = isYangDun(month)
        
        val pan = createQimenPan(gong, yearGanzhi, monthGanzhi, dayGanzhi, hourGanzhi, juNumber, isYangDun)

        val analysis = generateAnalysis(gong, dayGanzhi, hourGanzhi, pan)

        return QimenChart(
            gong = gong,
            tianPan = yearGanzhi.substring(0, 1),
            diPan = dayGanzhi.substring(0, 1),
            pan = pan,
            analysis = analysis
        )
    }

    private fun getHourBranchIndex(hour: Int): Int = when (hour) {
        in 23..24, in 0..1 -> 0
        in 1..3 -> 1
        in 3..5 -> 2
        in 5..7 -> 3
        in 7..9 -> 4
        in 9..11 -> 5
        in 11..13 -> 6
        in 13..15 -> 7
        in 15..17 -> 8
        in 17..19 -> 9
        in 19..21 -> 10
        in 21..23 -> 11
        else -> 0
    }

    private fun calculateJuNumber(dayStem: Char, hourBranchIndex: Int, month: Int): Int {
        val dayStemIndex = when (dayStem) {
            '甲' -> 0; '乙' -> 1; '丙' -> 2; '丁' -> 3; '戊' -> 4
            '己' -> 5; '庚' -> 6; '辛' -> 7; '壬' -> 8; '癸' -> 9
            else -> 0
        }
        val baseJu = (dayStemIndex + hourBranchIndex) % 9 + 1
        return baseJu.coerceIn(1, 9)
    }

    private fun isYangDun(month: Int): Boolean = month in 1..6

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
        hourGanzhi: String,
        juNumber: Int,
        isYangDun: Boolean
    ): List<QimenPosition> {
        val positions = mutableListOf<QimenPosition>()
        
        val gongsChinese = listOf("天", "地", "玄", "蛇", "中", "白", "月", "日", "时")
        val gongsEnglish = listOf("Heaven", "Earth", "Mystery", "Snake", "Center", "White", "Moon", "Sun", "Time")
        
        val stars = listOf("天冲", "天辅", "天禽", "天心", "天蓬", "天任", "天柱", "天英", "天芮")
        val doors = listOf("休", "生", "伤", "杜", "景", "死", "惊", "开", "休")
        val gods = listOf("值符", "腾蛇", "太阴", "六合", "白虎", "玄武", "九地", "九天", "值符")
        
        val rotationOffset = if (isYangDun) juNumber - 1 else 9 - juNumber
        
        for (i in 1..9) {
            val starIndex = (rotationOffset + i - 1) % 9
            val doorIndex = (rotationOffset + i - 1) % 9
            val godIndex = (rotationOffset + i - 1) % 9
            
            positions.add(
                QimenPosition(
                    position = i,
                    gongNameChinese = gongsChinese.getOrElse(i - 1) { "未知" },
                    gongNameEnglish = gongsEnglish.getOrElse(i - 1) { "Unknown" },
                    tianYi = getTianYi(i, dayGanzhi),
                    fuShen = stars.getOrElse(starIndex) { "天辅" },
                    ke = doors.getOrElse((doorIndex + 0) % 9) { "开" },
                    sheng = doors.getOrElse((doorIndex + 1) % 9) { "生" },
                    jing = doors.getOrElse((doorIndex + 2) % 9) { "景" },
                    si = doors.getOrElse((doorIndex + 3) % 9) { "死" },
                    du = doors.getOrElse((doorIndex + 4) % 9) { "杜" },
                    jie = doors.getOrElse((doorIndex + 5) % 9) { "惊" },
                    xin = doors.getOrElse((doorIndex + 6) % 9) { "休" },
                    she = gods.getOrElse((godIndex + 0) % 9) { "值符" },
                    tian = gods.getOrElse((godIndex + 1) % 9) { "腾蛇" },
                    di = gods.getOrElse((godIndex + 2) % 9) { "太阴" },
                    feng = gods.getOrElse((godIndex + 3) % 9) { "六合" },
                    bai = gods.getOrElse((godIndex + 4) % 9) { "白虎" },
                    yue = gods.getOrElse((godIndex + 5) % 9) { "玄武" },
                    ri = gods.getOrElse((godIndex + 6) % 9) { "九地" },
                    shi = gods.getOrElse((godIndex + 7) % 9) { "九天" }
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

    private fun generateAnalysis(
        gong: String,
        dayGanzhi: String,
        hourGanzhi: String,
        pan: List<QimenPosition> = emptyList()
    ): QimenAnalysis {
        val dayStem = dayGanzhi.first()
        val hourStem = hourGanzhi.first()
        
        // Calculate fortune based on day and hour stems
        val careerFortune = QimenInterpretations.getCareerFortune(dayStem)
        val wealthFortune = QimenInterpretations.getWealthFortune(dayStem)
        val relationshipFortune = QimenInterpretations.getRelationshipFortune(dayStem, hourStem)
        val healthFortune = QimenInterpretations.getHealthFortune(dayStem)
        
        // Calculate proper direction efficacy based on stars, doors, gods
        val directionEfficacy = QimenInterpretations.calculateDirectionEfficacy(pan)
        val bestDirections = directionEfficacy.entries
            .sortedByDescending { it.value }
            .map { it.key }
            .take(4)
        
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
            directionEfficacy = directionEfficacy,
            favorableActivities = favorableActivities,
            unfavorableActivities = unfavorableActivities,
            mainDoor = QimenInterpretations.getMainDoorInterpretation(gong),
            starInfluence = QimenInterpretations.getStarInfluenceInterpretation(dayGanzhi),
            timingAdvice = QimenInterpretations.getTimingAdvice(dayGanzhi, hourGanzhi),
            avoidPeriods = QimenInterpretations.getAvoidPeriods()
        )
    }
}