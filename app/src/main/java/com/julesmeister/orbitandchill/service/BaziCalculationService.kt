package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.bazi.BaziAdvancedInterpretations
import com.julesmeister.orbitandchill.service.bazi.BaziInterpretations
import java.time.LocalDateTime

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

    fun calculateChart(birthDateTime: LocalDateTime, timezone: String = "UTC", currentAge: Int? = null): BaziChart {
        val zoneId = try {
            java.time.ZoneId.of(timezone)
        } catch (e: Exception) {
            java.time.ZoneId.of("UTC")
        }
        val zonedTime = birthDateTime.atZone(zoneId)
        
        val year = zonedTime.year
        val month = zonedTime.monthValue
        val hour = zonedTime.hour

        val yearStem = getYearStem(year)
        val yearBranch = getYearBranch(year)
        val yearPillar = Pillar(yearStem, yearBranch)

        val monthStem = getMonthStem(yearStem, month)
        val monthBranch = getMonthBranch(year, month)
        val monthPillar = Pillar(monthStem, monthBranch)

        val (dayStem, dayBranch) = getDayPillar(zonedTime.toEpochSecond())
        val dayPillar = Pillar(dayStem, dayBranch)

        val hourBranch = getHourBranch(hour)
        val hourStem = getHourStem(dayStem, hourBranch)
        val hourPillar = Pillar(hourStem, hourBranch)

        val dayMaster = dayStem.chinese
        val dayMasterElement = dayStem.element

        val chart = createChartMatrix(yearPillar, monthPillar, dayPillar, hourPillar)
        val summary = generateSummary(dayMaster, dayMasterElement, yearPillar, monthPillar, dayPillar, hourPillar, year, monthPillar.branch, currentAge)

        return BaziChart(yearPillar, monthPillar, dayPillar, hourPillar, dayMaster, dayMasterElement, chart, summary)
    }

    private fun getYearStem(year: Int): Stem {
        val stemIndex = ((year - 4) % 10 + 10) % 10
        return HEAVENLY_STEMS[stemIndex]
    }

    private fun getYearBranch(year: Int): Branch {
        val branchIndex = ((year - 4) % 12 + 12) % 12
        return EARTHLY_BRANCHES[branchIndex]
    }

    private fun getMonthStem(yearStem: Stem, month: Int): Stem {
        val stemIndex = ((yearStem.number * 2 + month) % 10 + 10) % 10
        return HEAVENLY_STEMS[stemIndex]
    }

    private fun getMonthBranch(year: Int, month: Int): Branch {
        val baseMonth = (month - 1) % 12
        return EARTHLY_BRANCHES[(baseMonth + 2) % 12]
    }

    private fun getDayPillar(epochSeconds: Long): Pair<Stem, Branch> {
        val daysSinceJ2000 = ((epochSeconds / 86400) - 10957).toInt()
        val stemIndex = ((daysSinceJ2000 + 9) % 10 + 10) % 10
        val branchIndex = ((daysSinceJ2000 + 1) % 12 + 12) % 12
        return Pair(HEAVENLY_STEMS[stemIndex], EARTHLY_BRANCHES[branchIndex])
    }

    private fun getHourBranch(hour: Int): Branch = when (hour) {
        hour >= 23 || hour < 1 -> Branch.ZI
        hour < 3 -> Branch.CHOU
        hour < 5 -> Branch.YIN
        hour < 7 -> Branch.MAO
        hour < 9 -> Branch.CHEN
        hour < 11 -> Branch.SI
        hour < 13 -> Branch.WU
        hour < 15 -> Branch.WEI
        hour < 17 -> Branch.SHEN
        hour < 19 -> Branch.YOU
        hour < 21 -> Branch.XU
        hour < 23 -> Branch.HAI
        else -> Branch.ZI
    }

    private fun getHourStem(dayStem: Stem, hourBranch: Branch): Stem {
        val dayStemIndex = dayStem.number - 1
        val hourBranchIndex = EARTHLY_BRANCHES.indexOf(hourBranch)
        val stemIndex = (dayStemIndex * 2 + hourBranchIndex) % 10
        return HEAVENLY_STEMS[stemIndex]
    }

    private fun createChartMatrix(yearPillar: Pillar, monthPillar: Pillar, dayPillar: Pillar, hourPillar: Pillar) =
        listOf(listOf(
            PillarCell(yearPillar, PillarPosition.YEAR, yearPillar.branchElement),
            PillarCell(monthPillar, PillarPosition.MONTH, monthPillar.branchElement),
            PillarCell(dayPillar, PillarPosition.DAY, dayPillar.branchElement, isDayMaster = true),
            PillarCell(hourPillar, PillarPosition.HOUR, hourPillar.branchElement)
        ))

    private fun generateSummary(
        dayMaster: String, dayMasterElement: Element,
        yearPillar: Pillar, monthPillar: Pillar, dayPillar: Pillar, hourPillar: Pillar,
        birthYear: Int, monthBranch: Branch, currentAge: Int? = null
    ): BaziSummary {
        val elementCounts = mutableMapOf(
            Element.WOOD to 0, Element.FIRE to 0, Element.EARTH to 0, Element.METAL to 0, Element.WATER to 0
        )
        listOf(yearPillar, monthPillar, dayPillar, hourPillar).forEach { pillar ->
            elementCounts[pillar.stemElement] = elementCounts[pillar.stemElement]!! + 1
            elementCounts[pillar.branchElement] = elementCounts[pillar.branchElement]!! + 1
        }
        val dominant = elementCounts.maxByOrNull { it.value }?.key
        val weak = elementCounts.minByOrNull { it.value }?.key

        val season = when (monthPillar.branch) {
            Branch.YIN, Branch.MAO -> "Spring"
            Branch.CHEN, Branch.SI -> "Late Spring"
            Branch.WU, Branch.WEI -> "Summer"
            Branch.SHEN, Branch.YOU -> "Autumn"
            Branch.XU, Branch.HAI, Branch.ZI, Branch.CHOU -> "Winter"
            else -> "Unknown"
        }

        return BaziSummary(
            dayMaster, dayMasterElement, season, elementCounts, dominant, weak,
            BaziInterpretations.getDayMasterInterpretation(dayMaster, dayMasterElement),
            BaziInterpretations.getElementBalanceInterpretation(elementCounts, dominant, weak),
            BaziInterpretations.getCareerInterpretation(dayMasterElement, dominant, weak),
            BaziInterpretations.getRelationshipsInterpretation(dayMasterElement),
            BaziInterpretations.getHealthInterpretation(dominant, weak),
            BaziInterpretations.getCharacterTraits(yearPillar, monthPillar, dayPillar, hourPillar),
            BaziAdvancedInterpretations.getLuckDirection(monthBranch),
            BaziAdvancedInterpretations.getBestLuckYears(birthYear, monthBranch),
            BaziAdvancedInterpretations.getChallengingYears(birthYear, monthBranch),
            BaziInterpretations.getTalentsGifts(dayPillar, hourPillar),
            BaziInterpretations.getLifePurpose(dayMasterElement, season),
            BaziAdvancedInterpretations.calculateLuckPillars(birthYear, monthPillar, dayPillar),
            BaziAdvancedInterpretations.calculateHiddenStems(yearPillar, monthPillar, dayPillar, hourPillar),
            BaziAdvancedInterpretations.getYearlyForecast(birthYear, dayMasterElement),
            BaziAdvancedInterpretations.getCurrentMonthForecast(monthPillar, dayMasterElement),
            BaziAdvancedInterpretations.getWealthPotential(dayPillar, elementCounts),
            BaziAdvancedInterpretations.getMarriageTiming(monthBranch, dayPillar, hourPillar),
            BaziInterpretations.getPillarWesternMapping(yearPillar, monthPillar, dayPillar, hourPillar),
            BaziInterpretations.getLifeStageGuidance(currentAge ?: 30, dayMasterElement),
            BaziInterpretations.getActionableAdvice(dayMasterElement, dominant, weak)
        )
    }
}