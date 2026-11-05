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
        val yearBranchIndex = ((birthYear - 4) % 12 + 12) % 12
        val yearElement = Branch.entries.getOrNull(yearBranchIndex)?.element ?: Element.EARTH
        
        val outlook = when (yearElement) {
            Element.WOOD -> "This is a growth year. New opportunities, projects, and relationships flourish. Take initiative."
            Element.FIRE -> "This is a year of visibility. Your achievements get recognized. Be in the spotlight."
            Element.EARTH -> "This is a stable year. Focus on foundations, health, and long-term planning."
            Element.METAL -> "This is a year of refinement. Clear out what doesn't serve you. Set boundaries."
            Element.WATER -> "This is a year of wisdom. Focus on inner work, meditation, and strategic planning."
        }
        
        val compatibility = if (yearElement == dayMasterElement) {
            "This year strongly supports your core energy - expect significant progress."
        } else if (generates(dayMasterElement, yearElement)) {
            "This year feeds your energy - favorable for growth and new beginnings."
        } else if (controls(dayMasterElement, yearElement)) {
            "This year may challenge you - stay grounded and focused on priorities."
        } else {
            "This year brings balance - stable but require more effort for results."
        }
        
        return "$outlook $compatibility"
    }

    private fun generates(target: Element, source: Element): Boolean {
        return when (target) {
            Element.WOOD -> source == Element.WATER
            Element.FIRE -> source == Element.WOOD
            Element.EARTH -> source == Element.FIRE
            Element.METAL -> source == Element.EARTH
            Element.WATER -> source == Element.METAL
        }
    }

    private fun controls(target: Element, source: Element): Boolean {
        return when (target) {
            Element.WOOD -> source == Element.METAL
            Element.FIRE -> source == Element.WATER
            Element.EARTH -> source == Element.METAL
            Element.METAL -> source == Element.FIRE
            Element.WATER -> source == Element.EARTH
        }
    }

    fun getCurrentMonthForecast(monthPillar: Pillar, dayMasterElement: Element): String {
        val monthElement = monthPillar.stemElement
        
        val monthlyEnergy = when (monthElement) {
            Element.WOOD -> "This month brings new starts and initiatives. Perfect for launching projects."
            Element.FIRE -> "This month brings energy and enthusiasm. Social activities increase."
            Element.EARTH -> "This month focuses on stability and routine. Focus on health and work."
            Element.METAL -> "This month brings clarity and organization. Time for planning and decisions."
            Element.WATER -> "This month brings reflection and intuition. Good for research and inner work."
        }
        
        return "$monthlyEnergy Avoid: ${getAvoidThisMonth(monthElement)}"
    }

    private fun getAvoidThisMonth(element: Element): String {
        return when (element) {
            Element.WOOD -> "Starting arguments or making enemies"
            Element.FIRE -> "Overspending or reckless decisions"
            Element.EARTH -> "Changing jobs or locations suddenly"
            Element.METAL -> "Rushing important decisions"
            Element.WATER -> "Making major financial commitments"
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
        
        val wealthType = when {
            elementCounts[Element.EARTH]!! > 4 -> "steady accumulation"
            elementCounts[Element.METAL]!! > 4 -> "strategic investing"
            elementCounts[Element.FIRE]!! > 4 -> "opportunity-based"
            elementCounts[Element.WATER]!! > 4 -> "wisdom-based"
            elementCounts[Element.WOOD]!! > 4 -> "entrepreneurship"
            else -> "balanced approach"
        }
        
        return "$wealthBase. Your $wealthType approach works best."
    }

    fun getMarriageTiming(monthBranch: Branch, dayPillar: Pillar, hourPillar: Pillar): String {
        val monthElement = monthBranch.element
        val dayElement = dayPillar.stemElement
        val hourElement = hourPillar.stemElement
        
        val timing = when {
            hourElement == Element.FIRE -> "Marriage likely before age 28"
            hourElement == Element.WATER -> "Marriage more likely after age 30"
            monthElement == dayElement -> "Early marriage likely (age 22-26)"
            monthElement == Element.EARTH && dayElement == Element.METAL -> "Strong marriage potential, stable relationships"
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

    /**
     * Da Yun: each luck pillar steps one position through the stem/branch cycle,
     * starting from the month pillar. Direction follows year-stem polarity
     * (Yang year → forward, Yin year → backward); gender isn't stored, so it isn't factored in.
     */
    fun calculateLuckPillars(yearPillar: Pillar, monthPillar: Pillar, dayPillar: Pillar): List<LuckPillar> {
        val luckPillars = mutableListOf<LuckPillar>()
        val dayNumber = dayPillar.stem.number
        
        val firstLuckAge = if (dayNumber % 2 == 1) 6 else 9
        val direction = if (yearPillar.stem.number % 2 == 1) 1 else -1
        
        val stems = Stem.entries
        val branches = Branch.entries
        val monthStemIndex = stems.indexOf(monthPillar.stem)
        val monthBranchIndex = branches.indexOf(monthPillar.branch)
        
        for (i in 0 until 8) {
            val currentAge = firstLuckAge + (i * 10)
            val step = (i + 1) * direction
            val stem = stems[Math.floorMod(monthStemIndex + step, stems.size)]
            val branch = branches[Math.floorMod(monthBranchIndex + step, branches.size)]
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
            HiddenStem(yearPillar.branch, getHiddenStemForBranch(yearPillar.branch), getHiddenStemElement(yearPillar.branch), "Hidden talent from ${yearPillar.branch.zodiac} energy: ${getHiddenStemTrait(yearPillar.branch)}"),
            HiddenStem(monthPillar.branch, getHiddenStemForBranch(monthPillar.branch), getHiddenStemElement(monthPillar.branch), "Hidden talent from ${monthPillar.branch.zodiac} energy: ${getHiddenStemTrait(monthPillar.branch)}"),
            HiddenStem(dayPillar.branch, getHiddenStemForBranch(dayPillar.branch), getHiddenStemElement(dayPillar.branch), "Hidden talent from ${dayPillar.branch.zodiac} energy: ${getHiddenStemTrait(dayPillar.branch)}"),
            HiddenStem(hourPillar.branch, getHiddenStemForBranch(hourPillar.branch), getHiddenStemElement(hourPillar.branch), "Hidden talent from ${hourPillar.branch.zodiac} energy: ${getHiddenStemTrait(hourPillar.branch)}")
        )
    }

    private fun getHiddenStemForBranch(branch: Branch): Stem = when (branch) {
        Branch.ZI -> Stem.GUI_YIN
        Branch.CHOU -> Stem.XIN_YIN
        Branch.YIN -> Stem.JIA_YANG
        Branch.MAO -> Stem.YI_YIN
        Branch.CHEN -> Stem.YI_YIN
        Branch.SI -> Stem.GENG_YANG
        Branch.WU -> Stem.JI_YIN
        Branch.WEI -> Stem.DING_YIN
        Branch.SHEN -> Stem.REN_YANG
        Branch.YOU -> Stem.XIN_YIN
        Branch.XU -> Stem.DING_YIN
        Branch.HAI -> Stem.JIA_YANG
    }

    private fun getHiddenStemElement(branch: Branch): Element = when (branch) {
        Branch.ZI, Branch.HAI -> Element.WATER
        Branch.CHOU, Branch.CHEN, Branch.WEI, Branch.XU -> Element.EARTH
        Branch.YIN, Branch.MAO -> Element.WOOD
        Branch.SI, Branch.WU -> Element.FIRE
        Branch.SHEN, Branch.YOU -> Element.METAL
    }

    private fun getHiddenStemTrait(branch: Branch): String = when (branch) {
        Branch.ZI -> "Hidden intelligence, diplomatic skills"
        Branch.CHOU -> "Hidden organizational ability, management talent"
        Branch.YIN -> "Hidden leadership potential, strategic thinking"
        Branch.MAO -> "Hidden artistic ability, creative expression"
        Branch.CHEN -> "Hidden authority, commanding presence"
        Branch.SI -> "Hidden communication skills, teaching ability"
        Branch.WU -> "Hidden charisma, performance ability"
        Branch.WEI -> "Hidden nurturing, caregiving ability"
        Branch.SHEN -> "Hidden adaptability, travel opportunities"
        Branch.YOU -> "Hidden refinement, aesthetic sense"
        Branch.XU -> "Hidden loyalty, friendship skills"
        Branch.HAI -> "Hidden spirituality, philosophical thinking"
    }
}