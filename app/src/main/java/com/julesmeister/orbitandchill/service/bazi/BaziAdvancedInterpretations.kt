package com.julesmeister.orbitandchill.service.bazi

import com.julesmeister.orbitandchill.data.*

/**
 * Bazi Advanced Interpretations
 * Contains luck pillars, forecasts, marriage, wealth interpretations
 */
object BaziAdvancedInterpretations {

    fun getLuckDirection(monthBranch: Branch): String {
        return when (monthBranch) {
            Branch.ZI, Branch.CHOU -> "North is your general luck direction. Focus activities there when possible."
            Branch.YIN, Branch.MAO, Branch.CHEN -> "East/Southeast supports your energy. New beginnings favor this direction."
            Branch.SI, Branch.WU, Branch.WEI -> "South/Southwest brings warmth and social success. Network in this direction."
            Branch.SHEN, Branch.YOU, Branch.XU -> "West/Northwest favors closure and consolidation. Finish projects facing west."
            Branch.HAI -> "North brings spiritual growth and introspection. Meditation and planning favor north."
            else -> "Center direction brings balance."
        }
    }

    fun getBestLuckYears(birthYear: Int, monthBranch: Branch): String {
        val favorableCycles = when (monthBranch) {
            Branch.YIN, Branch.MAO -> listOf(1, 3, 5)
            Branch.SI, Branch.WU -> listOf(3, 5, 7)
            Branch.CHEN, Branch.WEI, Branch.XU -> listOf(5, 7, 9)
            Branch.SHEN, Branch.YOU -> listOf(7, 9, 1)
            Branch.ZI, Branch.CHOU, Branch.HAI -> listOf(9, 1, 3)
            else -> listOf(1, 5, 9)
        }
        val currentDecade = (birthYear / 10) * 10
        val nextCycle = favorableCycles.firstOrNull { it > (birthYear % 10) } ?: favorableCycles.first()
        return "Your best luck cycles: ${favorableCycles.joinToString(", ")}. Next major cycle: ${currentDecade + nextCycle}"
    }

    fun getChallengingYears(birthYear: Int, monthBranch: Branch): String {
        val unfavorableCycles = when (monthBranch) {
            Branch.YIN, Branch.MAO -> listOf(7, 9)
            Branch.SI, Branch.WU -> listOf(1, 9)
            Branch.CHEN, Branch.WEI, Branch.XU -> listOf(3, 9)
            Branch.SHEN, Branch.YOU -> listOf(3, 5)
            Branch.ZI, Branch.CHOU, Branch.HAI -> listOf(5, 7)
            else -> listOf(4, 6)
        }
        return "Potentially challenging: Cycles ${unfavorableCycles.joinToString(", ")}. Stay grounded during these periods."
    }

    fun getYearlyForecast(birthYear: Int, dayMasterElement: Element): String {
        val yearBranch = ((birthYear - 4) % 12 + 12) % 12
        val yearElement = Branch.entries.getOrNull(yearBranch)?.element ?: Element.EARTH
        
        val outlook = when (yearElement) {
            Element.WOOD -> "This is a growth year. New opportunities, projects, and relationships flourish. Take initiative."
            Element.FIRE -> "This is a year of visibility. Your achievements get recognized. Be in the spotlight."
            Element.EARTH -> "This is a stable year. Focus on foundations, health, and long-term planning."
            Element.METAL -> "This is a year of refinement. Clear out what doesn't serve you. Set boundaries."
            Element.WATER -> "This is a year of wisdom. Focus on inner work, meditation, and strategic planning."
        }
        
        return outlook
    }

    fun getCurrentMonthForecast(monthPillar: Pillar, dayMasterElement: Element): String {
        val monthElement = monthPillar.stemElement
        
        return when (monthElement) {
            Element.WOOD -> "This month brings new starts and initiatives. Perfect for launching projects."
            Element.FIRE -> "This month brings energy and enthusiasm. Social activities increase."
            Element.EARTH -> "This month focuses on stability and routine. Focus on health and work."
            Element.METAL -> "This month brings clarity and organization. Time for planning and decisions."
            Element.WATER -> "This month brings reflection and intuition. Good for research and inner work."
        }
    }

    fun getWealthPotential(dayPillar: Pillar, elementCounts: Map<Element, Int>): String {
        val dayElement = dayPillar.stemElement
        val wealthBase = when (dayElement) {
            Element.WOOD -> "Medium-High - You attract wealth through leadership and new ventures"
            Element.FIRE -> "High - Your charisma helps attract wealth opportunities"
            Element.EARTH -> "High - You build lasting wealth through stable investments"
            Element.METAL -> "Very High - You have natural talent for accumulating wealth through systems"
            Element.WATER -> "Medium - Wealth comes through wisdom and adaptation"
        }
        
        val maxElement = elementCounts.maxByOrNull { it.value }?.key
        val wealthType = when (maxElement) {
            Element.EARTH -> "steady accumulation"
            Element.METAL -> "strategic investing"
            Element.FIRE -> "opportunity-based"
            Element.WATER -> "wisdom-based"
            Element.WOOD -> "entrepreneurship"
            else -> "balanced approach"
        }
        
        return "$wealthBase. Your $wealthType approach works best."
    }

    fun getMarriageTiming(monthBranch: Branch, dayPillar: Pillar, hourPillar: Pillar): String {
        val hourElement = hourPillar.stemElement
        
        val timing = when {
            hourElement == Element.FIRE -> "Marriage likely before age 28"
            hourElement == Element.WATER -> "Marriage more likely after age 30"
            monthBranch.element == dayPillar.stemElement -> "Early marriage likely (age 22-26)"
            else -> "Marriage timing varies based on personal development"
        }
        
        val partner = when (dayPillar.stemElement) {
            Element.WOOD -> "Seek partner with strong wood or fire energy"
            Element.FIRE -> "Compatible with earth or metal partners"
            Element.EARTH -> "Best with water or fire partners"
            Element.METAL -> "Harmonizes with water or earth partners"
            Element.WATER -> "Works well with metal or wood partners"
        }
        
        return "$timing. $partner"
    }

    fun calculateLuckPillars(birthYear: Int, monthPillar: Pillar, dayPillar: Pillar): List<LuckPillar> {
        val luckPillars = mutableListOf<LuckPillar>()
        val dayNumber = dayPillar.stem.number
        
        val firstLuckAge = if (dayNumber % 2 == 1) 6 else 9
        
        val stemCycle = listOf(dayPillar.stem, monthPillar.stem)
        val branchCycle = Branch.entries
        
        for (i in 0 until 8) {
            val currentAge = firstLuckAge + (i * 10)
            val stem = stemCycle[i % 2]
            val branchIndex = ((birthYear + currentAge - 1900) % 12 + 12) % 12
            val branch = branchCycle.getOrElse(branchIndex) { Branch.ZI }
            val pillar = Pillar(stem, branch)
            
            val interpretation = when (i) {
                0 -> "Foundation years - Setting up life patterns. Focus on education and early career building."
                1 -> "Building years - Establishing yourself. Career development and relationships take priority."
                2 -> "Growth years - Peak energy period. Major achievements possible if you work hard."
                3 -> "Expansion years - Good for business, investments, and expanding influence."
                4 -> "Mid-life transition - Reassess direction. Could bring significant changes."
                5 -> "Stabilization years - Consolidating achievements. Focus on family and legacy."
                6 -> "Reflection years - Wisdom accumulation. Good for teaching and mentorship."
                7 -> "Final phase - Life review. Focus on spiritual growth and fulfillment."
                else -> "Life closure phase - Prepare for next cycle."
            }
            
            luckPillars.add(LuckPillar(currentAge, pillar, interpretation))
        }
        
        return luckPillars
    }

    fun calculateHiddenStems(
        yearPillar: Pillar,
        monthPillar: Pillar,
        dayPillar: Pillar,
        hourPillar: Pillar
    ): List<HiddenStem> {
        return listOf(
            HiddenStem(yearPillar.branch.chinese, getHiddenStemForBranch(yearPillar.branch), getHiddenStemElement(yearPillar.branch), "Hidden talent: ${getHiddenStemTrait(yearPillar.branch)}"),
            HiddenStem(monthPillar.branch.chinese, getHiddenStemForBranch(monthPillar.branch), getHiddenStemElement(monthPillar.branch), "Hidden talent: ${getHiddenStemTrait(monthPillar.branch)}"),
            HiddenStem(dayPillar.branch.chinese, getHiddenStemForBranch(dayPillar.branch), getHiddenStemElement(dayPillar.branch), "Hidden talent: ${getHiddenStemTrait(dayPillar.branch)}"),
            HiddenStem(hourPillar.branch.chinese, getHiddenStemForBranch(hourPillar.branch), getHiddenStemElement(hourPillar.branch), "Hidden talent: ${getHiddenStemTrait(hourPillar.branch)}")
        )
    }

    private fun getHiddenStemForBranch(branch: Branch): String = when (branch) {
        Branch.ZI -> "癸"
        Branch.CHOU -> "辛"
        Branch.YIN -> "甲"
        Branch.MAO -> "乙"
        Branch.CHEN -> "乙"
        Branch.SI -> "庚"
        Branch.WU -> "己"
        Branch.WEI -> "丁"
        Branch.SHEN -> "壬"
        Branch.YOU -> "辛"
        Branch.XU -> "丁"
        Branch.HAI -> "甲"
    }

    private fun getHiddenStemElement(branch: Branch): Element = when (branch) {
        Branch.ZI, Branch.HAI -> Element.WATER
        Branch.CHOU, Branch.CHEN, Branch.WEI, Branch.XU -> Element.EARTH
        Branch.YIN, Branch.MAO -> Element.WOOD
        Branch.SI, Branch.WU -> Element.FIRE
        Branch.SHEN, Branch.YOU -> Element.METAL
    }

    private fun getHiddenStemTrait(branch: Branch): String = when (branch) {
        Branch.ZI -> "Diplomatic skills"
        Branch.CHOU -> "Management talent"
        Branch.YIN -> "Strategic thinking"
        Branch.MAO -> "Artistic ability"
        Branch.CHEN -> "Commanding presence"
        Branch.SI -> "Teaching ability"
        Branch.WU -> "Performance ability"
        Branch.WEI -> "Nurturing ability"
        Branch.SHEN -> "Adaptability"
        Branch.YOU -> "Refinement"
        Branch.XU -> "Friendship skills"
        Branch.HAI -> "Philosophical thinking"
    }
}