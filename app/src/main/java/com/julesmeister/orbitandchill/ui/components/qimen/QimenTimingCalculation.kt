package com.julesmeister.orbitandchill.ui.components.qimen

import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.data.QimenPosition
import com.julesmeister.orbitandchill.service.QimenCalculationService

internal data class TimingInfo(
    val window: String,
    val quality: String,
    val advice: String,
    val bestActivities: List<String>
)

internal data class FormationDetail(
    val name: String,
    val palaceName: String,
    val description: String,
    val isFavorable: Boolean,
    val personalNote: String?
)

internal fun calculateTimingForDateTime(dateTime: java.time.LocalDateTime, timezone: String, natalChart: QimenChart): TimingInfo {
    val transitChart = QimenCalculationService.calculateChart(dateTime, timezone)
    val transitPan = transitChart.pan

    val natalPan = natalChart.pan

    val dayStem = natalChart.dayGanzhi[0].toString()
    val natalDayMasterPalace = natalPan.find { it.earthStem == dayStem || it.heavenStem == dayStem }
    val natalDayMasterPos = natalDayMasterPalace?.position ?: 5

    val transitDayMasterPalace = transitPan.find { it.position == natalDayMasterPos }
    val transitDoorOnDayMaster = transitDayMasterPalace?.door ?: ""
    val transitStarOnDayMaster = transitDayMasterPalace?.star ?: ""
    val transitGodOnDayMaster = transitDayMasterPalace?.god ?: ""

    val dayMasterTransitScore = when (transitDoorOnDayMaster) {
        "生", "开" -> 0.95f
        "休" -> 0.75f
        "景" -> 0.6f
        "杜" -> 0.45f
        "伤" -> 0.3f
        "惊", "死" -> 0.2f
        else -> 0.5f
    } + when (transitStarOnDayMaster) {
        "天辅" -> 0.15f
        "天任", "天心" -> 0.1f
        "天禽" -> 0.05f
        "天蓬", "天芮", "天柱" -> -0.1f
        else -> 0f
    }

    val natalHeavenStem = natalPan.find { it.position == natalDayMasterPos }?.heavenStem ?: ""
    val transitHeavenStem = transitDayMasterPalace?.heavenStem ?: ""
    val stemResonance = if (natalHeavenStem == transitHeavenStem && natalHeavenStem.isNotEmpty()) {
        0.85f
    } else {
        val natalIdx = listOf("戊", "己", "庚", "辛", "壬", "癸", "丁", "丙", "乙").indexOf(natalHeavenStem)
        val transitIdx = listOf("戊", "己", "庚", "辛", "壬", "癸", "丁", "丙", "乙").indexOf(transitHeavenStem)
        if (natalIdx >= 0 && transitIdx >= 0) {
            val diff = kotlin.math.abs(natalIdx - transitIdx)
            when {
                diff == 0 -> 0.9f
                diff <= 2 -> 0.6f
                diff <= 4 -> 0.4f
                else -> 0.2f
            }
        } else 0.5f
    }

    val natalStarOnDayMaster = natalDayMasterPalace?.star ?: ""
    val natalDoorOnDayMaster = natalDayMasterPalace?.door ?: ""
    val natalGodOnDayMaster = natalDayMasterPalace?.god ?: ""

    val favorableStarOverlap = transitStarOnDayMaster == natalStarOnDayMaster && natalStarOnDayMaster.isNotEmpty()
    val favorableGodOverlap = transitGodOnDayMaster == natalGodOnDayMaster && natalGodOnDayMaster.isNotEmpty()

    val natalFavorability = when (natalDoorOnDayMaster) {
        "开", "生" -> 0.8f
        "休" -> 0.65f
        else -> 0.5f
    }

    val transitCenterPalace = transitPan.find { it.position == 5 }
    val transitCenterStar = transitCenterPalace?.star ?: ""
    val transitCenterGod = transitCenterPalace?.god ?: ""

    val centerPalaceQuality = when {
        transitCenterStar == "天辅" || transitCenterStar == "天任" -> 0.9f
        transitCenterStar == "天心" -> 0.75f
        transitCenterGod == "值符" || transitCenterGod == "九天" -> 0.8f
        transitCenterStar == "天蓬" || transitCenterGod == "白虎" -> 0.3f
        else -> 0.5f
    }

    val hour = dateTime.hour
    val hourQuality = when (hour) {
        in 5..7, in 11..13, in 17..19 -> 0.85f
        in 3..5, in 9..11, in 15..17, in 21..23 -> 0.7f
        else -> 0.5f
    }

    val overallScore = (
        dayMasterTransitScore.coerceIn(0.1f, 1f) * 0.35f +
        stemResonance * 0.2f +
        natalFavorability * 0.1f +
        centerPalaceQuality * 0.15f +
        hourQuality * 0.2f +
        (if (favorableStarOverlap) 0.1f else 0f) +
        (if (favorableGodOverlap) 0.05f else 0f)
    ).coerceIn(0f, 1f)

    val (quality, advice, activities) = when {
        overallScore >= 0.85f -> Triple(
            "Excellent",
            "Peak personal energy - transit aligns strongly with your natal ${natalChart.dayGanzhi} day master. Favorable for major moves.",
            listOf("Launch major projects", "Sign important agreements", "Make bold decisions", "Strategic networking")
        )
        overallScore >= 0.7f -> Triple(
            "Good",
            "Supportive transit energy for your ${natalChart.dayGanzhi} day master. Good for growth and steady progress.",
            listOf("Build partnerships", "Advance ongoing projects", "Invest in development", "Expand scope")
        )
        overallScore >= 0.5f -> Triple(
            "Moderate",
            "Mixed transit energy around your ${natalChart.dayGanzhi} day master. Focus on routine and preparation.",
            listOf("Complete pending work", "Maintain routines", "Review and refine goals", "Prepare for future windows")
        )
        else -> Triple(
            "Poor",
            "Challenging transit for your ${natalChart.dayGanzhi} day master. Rest, reflect, and avoid new commitments.",
            listOf("Rest and recharge", "Inner reflection", "Review past lessons", "Plan for better timing")
        )
    }

    val windowName = when {
        favorableStarOverlap && favorableGodOverlap -> "${transitStarOnDayMaster}重合 ${transitStarOnDayMaster} Return"
        favorableStarOverlap -> "${transitStarOnDayMaster}回归 ${transitStarOnDayMaster} Return"
        transitDoorOnDayMaster == "生" -> "生门 Personal Growth Window"
        transitDoorOnDayMaster == "开" -> "开门 Personal Opportunity Window"
        transitDoorOnDayMaster in listOf("惊", "死") -> "${transitDoorOnDayMaster}门 Challenging Door"
        transitCenterGod == "值符" -> "值符时 Value God Hour"
        transitCenterGod == "九天" -> "九天时 Heaven Nine Hour"
        transitCenterGod == "九地" -> "九地时 Earth Nine Hour"
        hour in 5..7 -> "卯时 Dawn Window"
        hour in 11..13 -> "午时 Noon Window"
        hour in 17..19 -> "酉时 Sunset Window"
        else -> "平常时段 Normal Period"
    }

    return TimingInfo(windowName, quality, advice, activities)
}

data class WeekDayScore(
    val dayLabel: String,
    val dateLabel: String,
    val dateTime: java.time.LocalDateTime,
    val score: Float,
    val hourScores: List<Float>
)

data class WeekHeatmap(
    val weekDays: List<WeekDayScore>,
    val hoursOfDay: List<String>
)

internal fun generateWeeklyHeatmap(weekStart: java.time.LocalDateTime, natalChart: QimenChart, timezone: String): WeekHeatmap {
    val dayLabels = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    val hoursOfDay = (0..23).map { h -> String.format("%02d:00", h) }

    val dayStem = natalChart.dayGanzhi[0].toString()
    val natalPan = natalChart.pan
    val natalDayMasterPalace = natalPan.find { it.earthStem == dayStem || it.heavenStem == dayStem }
    val natalDayMasterPos = natalDayMasterPalace?.position ?: 5
    val natalStarOnDayMaster = natalDayMasterPalace?.star ?: ""
    val natalGodOnDayMaster = natalDayMasterPalace?.god ?: ""

    val weekStartMonday = weekStart.with(java.time.temporal.TemporalAdjusters.previousOrSame(java.time.DayOfWeek.MONDAY))
    val dateFormatter = java.time.format.DateTimeFormatter.ofPattern("MMM d")

    val weekDays = (0..6).map { dayOffset ->
        val day = weekStartMonday.plusDays(dayOffset.toLong())
        val dayLabel = dayLabels[dayOffset]
        val dateLabel = day.format(dateFormatter)

        val midDayChart = QimenCalculationService.calculateChart(day.withHour(12), timezone)
        val midDayPalace = midDayChart.pan.find { it.position == natalDayMasterPos }
        val dayScore = scoreFromPalace(midDayPalace, natalStarOnDayMaster, natalGodOnDayMaster)

        val hourScores = (0..23).map { hour ->
            val hourChart = QimenCalculationService.calculateChart(day.withHour(hour), timezone)
            val hourPalace = hourChart.pan.find { it.position == natalDayMasterPos }
            scoreFromPalace(hourPalace, natalStarOnDayMaster, natalGodOnDayMaster)
        }

        WeekDayScore(dayLabel, dateLabel, day.withHour(12), dayScore, hourScores)
    }

    return WeekHeatmap(weekDays, hoursOfDay)
}

private fun scoreFromPalace(
    palace: com.julesmeister.orbitandchill.data.QimenPosition?,
    natalStarOnDayMaster: String,
    natalGodOnDayMaster: String
): Float {
    val door = palace?.door ?: ""
    val star = palace?.star ?: ""
    val god = palace?.god ?: ""

    val doorScore = when (door) {
        "生" -> 0.95f; "开" -> 0.9f; "休" -> 0.7f
        "景" -> 0.55f; "杜" -> 0.45f; "伤" -> 0.3f
        "惊", "死" -> 0.2f; else -> 0.5f
    }
    val starScore = when (star) {
        "天辅" -> 0.95f; "天任" -> 0.85f; "天心" -> 0.8f
        "天禽" -> 0.7f; "天英" -> 0.6f; "天蓬" -> 0.35f
        "天芮" -> 0.3f; "天柱" -> 0.25f; "天冲" -> 0.2f; else -> 0.5f
    }
    val starOverlap = if (star == natalStarOnDayMaster && natalStarOnDayMaster.isNotEmpty()) 0.15f else 0f
    val godOverlap = if (god == natalGodOnDayMaster && natalGodOnDayMaster.isNotEmpty()) 0.1f else 0f

    return (doorScore * 0.5f + starScore * 0.35f + starOverlap + godOverlap).coerceIn(0f, 1f)
}

internal fun calculateGeJuFormations(chart: QimenChart): List<Triple<String, String, Boolean>> {
    val pan = chart.pan
    if (pan.isEmpty()) return emptyList()

    val dayStem = chart.dayGanzhi[0].toString()
    val dayMasterPalace = pan.find { it.earthStem == dayStem || it.heavenStem == dayStem }
    val dayMasterPos = dayMasterPalace?.position ?: 5

    val formations = mutableListOf<FormationDetail>()

    val fuYinPositions = mutableListOf<QimenPosition>()

    val gongNames = mapOf(
        1 to "坎 North", 2 to "坤 SW", 3 to "震 East", 4 to "巽 SE",
        5 to "中 Center", 6 to "乾 NW", 7 to "兑 West", 8 to "艮 NE", 9 to "离 South"
    )

    pan.forEach { pos ->
        val gongLabel = gongNames[pos.position] ?: "${pos.gongName}宫"

        val isDayMasterPalace = pos.position == dayMasterPos

        val personalPrefix = if (isDayMasterPalace) "Affects your day master (${dayStem}) palace — " else ""

        if (pos.earthStem == pos.heavenStem && pos.position != 5) {
            fuYinPositions.add(pos)
            val impact = if (isDayMasterPalace) "Strongly affects your ${dayStem} day master — period of introspection and repetition." else "Energy stagnation in ${gongLabel}."
            formations.add(FormationDetail("伏吟 Fu Yin", gongLabel, "$personalPrefix$impact", false, if (isDayMasterPalace) "Expect delays; avoid new starts in this area." else null))
        }

        val tianPanStarOrigin = mapOf(
            "天蓬" to 1, "天任" to 8, "天冲" to 3, "天辅" to 4,
            "天英" to 9, "天芮" to 2, "天柱" to 7, "天心" to 6, "天禽" to 5
        )[pos.star]
        if (pos.star == "天禽" && pos.position == 2) {
            // Normal bird fall, skip
        } else if (tianPanStarOrigin != null && tianPanStarOrigin != pos.position && pos.position != 5) {
            if (pos.earthStem != pos.heavenStem) {
                val oppositeMap = mapOf(1 to 9, 9 to 1, 3 to 7, 7 to 3, 2 to 8, 8 to 2, 4 to 6, 6 to 4)
                if (oppositeMap[tianPanStarOrigin] == pos.position) {
                    val impact = if (isDayMasterPalace) "Activates your ${dayStem} day master — turbulent changes, act with caution." else "Disruptive reversal in ${gongLabel}."
                    formations.add(FormationDetail("反吟 Fan Yin", gongLabel, "$personalPrefix$impact", false, if (isDayMasterPalace) "Changes are coming — stay flexible, don't force outcomes." else null))
                }
            }
        }

        if (pos.god == "六合") {
            val impact = if (isDayMasterPalace) "Harmony blesses your ${dayStem} day master — excellent for partnerships." else "Cooperative energy in ${gongLabel}."
            formations.add(FormationDetail("六合 Harmony", gongLabel, "$personalPrefix$impact", true, if (isDayMasterPalace) "Ideal for collaborations, contracts, and relationships." else null))
        }

        if (pos.god == "九天" && pos.earthStem == dayStem) {
            formations.add(FormationDetail("九天 Day Master", gongLabel, "$personalPrefix Heaven's blessing directly on your ${dayStem} day master — peak visibility and ambition.", true, "Exceptional for launches, announcements, and public moves."))
        } else if (pos.god == "九天") {
            formations.add(FormationDetail("九天 Heaven", gongLabel, "$personalPrefix Ambitious, upward energy in ${gongLabel}.", true, null))
        }

        if (pos.god == "九地") {
            val impact = if (isDayMasterPalace) "Stability grounds your ${dayStem} day master — good foundation-building." else "Stable, grounding energy in ${gongLabel}."
            formations.add(FormationDetail("九地 Earth", gongLabel, "$personalPrefix$impact", true, if (isDayMasterPalace) "Good for long-term investments and foundation work." else null))
        }

        if (pos.god == "白虎") {
            val impact = if (isDayMasterPalace) "White Tiger challenges your ${dayStem} day master — power struggles, avoid conflicts." else "Power and authority in ${gongLabel}, but potential for conflict."
            formations.add(FormationDetail("白虎 Xing Sun", gongLabel, "$personalPrefix$impact", false, if (isDayMasterPalace) "Avoid confrontations and legal disputes." else null))
        }

        if (pos.god == "螣蛇") {
            val impact = if (isDayMasterPalace) "Deception swirls around your ${dayStem} day master — hidden matters, proceed carefully." else "Hidden, winding energy in ${gongLabel} — caution needed."
            formations.add(FormationDetail("螣蛇 Transformation", gongLabel, "$personalPrefix$impact", false, if (isDayMasterPalace) "Trust your instincts, verify information." else null))
        }

        if (pos.god == "太阴") {
            val impact = if (isDayMasterPalace) "Secret assistance for your ${dayStem} day master — hidden support,贵人 blessings." else "Subtle, supportive energy in ${gongLabel}."
            formations.add(FormationDetail("太阴 Secret Aid", gongLabel, "$personalPrefix$impact", true, null))
        }

        if (pos.star == "天辅" && isDayMasterPalace) {
            formations.add(FormationDetail("天辅 Day Master", gongLabel, "${personalPrefix}Advisor Star protects your ${dayStem} day master — wisdom and scholarly fortune.", true, "Excellent for exams, applications, and learning."))
        }

        when (pos.door) {
            "生" -> {
                val impact = if (isDayMasterPalace) "Life Door opens for your ${dayStem} day master — growth and prosperity." else "Generative energy in ${gongLabel}."
                formations.add(FormationDetail("生门 Life Door", gongLabel, "$personalPrefix$impact", true, if (isDayMasterPalace) "Great for finances, health, and new beginnings." else null))
            }
            "开" -> {
                val impact = if (isDayMasterPalace) "Open Door reveals opportunities for your ${dayStem} day master." else "Opportunity and career energy in ${gongLabel}."
                formations.add(FormationDetail("开门 Open Door", gongLabel, "$personalPrefix$impact", true, if (isDayMasterPalace) "Best for career moves, interviews, and travel." else null))
            }
        }

        if (pos.door == "死" && isDayMasterPalace) {
            formations.add(FormationDetail("死门 Day Master", gongLabel, "${personalPrefix}Death Door on your ${dayStem} day master — endings and blockages.", false, "Avoid major decisions; focus on releasing what no longer serves you."))
        }

        if (pos.door == "惊" && isDayMasterPalace) {
            formations.add(FormationDetail("惊门 Day Master", gongLabel, "${personalPrefix}Shock Door on your ${dayStem} day master — unexpected turbulence.", false, "Stay calm, avoid reactive decisions."))
        }
    }

    val fuYinOnDayMaster = fuYinPositions.any { it.position == dayMasterPos }
    if (fuYinOnDayMaster) {
        formations.add(FormationDetail("伏吟日干 Day Master Fu Yin", gongNames[dayMasterPos] ?: "", "Heavenly stem repeats over your ${dayStem} day master — things feel stuck, but it's a turning point.", false, "Don't force progress; wait for clarity."))
    }

    return formations
        .distinctBy { it.name }
        .sortedByDescending { !it.isFavorable }
        .take(6)
        .map { Triple(it.name, if (it.personalNote != null) "${it.description} ${it.personalNote}" else it.description, it.isFavorable) }
}