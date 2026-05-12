package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import java.time.LocalDateTime
import java.time.ZonedDateTime
import kotlin.math.floor

/**
 * Bazi (Four Pillars of Destiny) Calculator
 * 
 * Calculates the Four Pillars (Year, Month, Day, Hour) based on
 * birth date and time using Chinese Solar Calendar conversion
 */
object BaziCalculationService {

    private val HEAVENLY_STEMS = listOf(
        Stem.JIA_YANG, Stem.YI_YIN, Stem.BING_YANG, Stem.DING_YIN,
        Stem.WU_YANG, Stem.JI_YIN, Stem.GENG_YANG, Stem.XIN_YIN,
        Stem.REN_YANG, Stem.GUI_YIN
    )

    private val EARTHLY_BRANCHES = listOf(
        Branch.ZI, Branch.CHOU, Branch.YIN, Branch.MAO, Branch.CHEN, Branch.SI,
        Branch.WU, Branch.WEI, Branch.SHEN, Branch.YOU, Branch.XU, Branch.HAI
    )

    /**
     * Calculate Bazi chart from birth date and time
     */
    fun calculateChart(
        birthDateTime: LocalDateTime,
        timezone: String = "UTC"
    ): BaziChart {
        val zonedTime = birthDateTime.atZone(java.time.ZoneId.of(timezone))
        
        val year = zonedTime.year
        val month = zonedTime.monthValue
        val day = zonedTime.dayOfMonth
        val hour = zonedTime.hour

        // Calculate Year Pillar
        val yearStem = getYearStem(year)
        val yearBranch = getYearBranch(year)
        val yearPillar = Pillar(yearStem, yearBranch)

        // Calculate Month Pillar
        val monthStem = getMonthStem(yearStem, month)
        val monthBranch = getMonthBranch(year, month)
        val monthPillar = Pillar(monthStem, monthBranch)

        // Calculate Day Pillar
        val (dayStem, dayBranch) = getDayPillar(zonedTime.toEpochSecond())
        val dayPillar = Pillar(dayStem, dayBranch)

        // Calculate Hour Pillar
        val hourBranch = getHourBranch(hour)
        val hourStem = getHourStem(dayStem, hourBranch)
        val hourPillar = Pillar(hourStem, hourBranch)

        // Determine Day Master (Day stem)
        val dayMaster = dayStem.chinese
        val dayMasterElement = dayStem.element

        // Create chart matrix
        val chart = createChartMatrix(
            yearPillar, monthPillar, dayPillar, hourPillar
        )

        // Generate summary
        val summary = generateSummary(
            dayMaster, dayMasterElement,
            yearPillar, monthPillar, dayPillar, hourPillar
        )

        return BaziChart(
            yearPillar = yearPillar,
            monthPillar = monthPillar,
            dayPillar = dayPillar,
            hourPillar = hourPillar,
            dayMaster = dayMaster,
            dayMasterElement = dayMasterElement,
            chart = chart,
            summary = summary
        )
    }

    private fun getYearStem(year: Int): Stem {
        // Year stem calculation: (year - 4) % 10
        val stemIndex = ((year - 4) % 10 + 10) % 10
        return HEAVENLY_STEMS[stemIndex]
    }

    private fun getYearBranch(year: Int): Branch {
        // Year branch calculation: (year - 4) % 12
        val branchIndex = ((year - 4) % 12 + 12) % 12
        return EARTHLY_BRANCHES[branchIndex]
    }

    private fun getMonthStem(yearStem: Stem, month: Int): Stem {
        // Month stem = (Year stem * 2 + month) % 10
        val stemIndex = ((yearStem.number * 2 + month) % 10 + 10) % 10
        return HEAVENLY_STEMS[stemIndex]
    }

    private fun getMonthBranch(year: Int, month: Int): Branch {
        // Simplified month branch based on solar terms
        val baseMonth = (month - 1) % 12
        return EARTHLY_BRANCHES[(baseMonth + 2) % 12]
    }

    private fun getDayPillar(epochSeconds: Long): Pair<Stem, Branch> {
        // Calculate Julian Day Number (JDN) and convert to stem/branch
        // Using simplified formula for day stem/branch
        
        // Days since J2000.0 (Jan 1, 2000 12:00 TT)
        val daysSinceJ2000 = ((epochSeconds / 86400) - 10957).toInt()
        
        // Day stem: (days + 9) % 10
        val stemIndex = ((daysSinceJ2000 + 9) % 10 + 10) % 10
        
        // Day branch: (days + 1) % 12
        val branchIndex = ((daysSinceJ2000 + 1) % 12 + 12) % 12
        
        return Pair(HEAVENLY_STEMS[stemIndex], EARTHLY_BRANCHES[branchIndex])
    }

    private fun getHourBranch(hour: Int): Branch {
        // 2-hour branches, starting from 子 (23:00-01:00)
        return when (hour) {
            in 23..24, in 0..1 -> Branch.ZI
            in 1..3 -> Branch.CHOU
            in 3..5 -> Branch.YIN
            in 5..7 -> Branch.MAO
            in 7..9 -> Branch.CHEN
            in 9..11 -> Branch.SI
            in 11..13 -> Branch.WU
            in 13..15 -> Branch.WEI
            in 15..17 -> Branch.SHEN
            in 17..19 -> Branch.YOU
            in 19..21 -> Branch.XU
            in 21..23 -> Branch.HAI
            else -> Branch.ZI
        }
    }

    private fun getHourStem(dayStem: Stem, hourBranch: Branch): Stem {
        // Hour stem calculation using day stem and hour branch
        val dayStemIndex = dayStem.number - 1
        val hourBranchIndex = EARTHLY_BRANCHES.indexOf(hourBranch)
        val stemIndex = (dayStemIndex * 2 + hourBranchIndex) % 10
        return HEAVENLY_STEMS[stemIndex]
    }

    private fun createChartMatrix(
        yearPillar: Pillar,
        monthPillar: Pillar,
        dayPillar: Pillar,
        hourPillar: Pillar
    ): List<List<PillarCell>> {
        return listOf(
            listOf(
                PillarCell(yearPillar, "Year", yearPillar.branchElement),
                PillarCell(monthPillar, "Month", monthPillar.branchElement),
                PillarCell(dayPillar, "Day", dayPillar.branchElement, isDayMaster = true),
                PillarCell(hourPillar, "Hour", hourPillar.branchElement)
            )
        )
    }

    private fun generateSummary(
        dayMaster: String,
        dayMasterElement: Element,
        yearPillar: Pillar,
        monthPillar: Pillar,
        dayPillar: Pillar,
        hourPillar: Pillar
    ): BaziSummary {
        // Count element distribution
        val elementCounts = mutableMapOf(
            Element.WOOD to 0,
            Element.FIRE to 0,
            Element.EARTH to 0,
            Element.METAL to 0,
            Element.WATER to 0
        )

        listOf(yearPillar, monthPillar, dayPillar, hourPillar).forEach { pillar ->
            elementCounts[pillar.stemElement] = elementCounts[pillar.stemElement]!! + 1
            elementCounts[pillar.branchElement] = elementCounts[pillar.branchElement]!! + 1
        }

        val dominant = elementCounts.maxByOrNull { it.value }?.key
        val weak = elementCounts.minByOrNull { it.value }?.key

        // Determine season based on month branch
        val season = when (monthPillar.branch) {
            Branch.YIN, Branch.MAO -> "Spring"
            Branch.CHEN, Branch.SI -> "Late Spring"
            Branch.WU, Branch.WEI -> "Summer"
            Branch.SHEN, Branch.YOU -> "Autumn"
            Branch.XU, Branch.HAI -> "Winter"
            Branch.ZI, Branch.CHOU -> "Winter"
            else -> "Unknown"
        }

        return BaziSummary(
            dayMaster = dayMaster,
            dayMasterElement = dayMasterElement,
            season = season,
            elementBalance = elementCounts,
            dominantElement = dominant,
            weakElement = weak
        )
    }
}