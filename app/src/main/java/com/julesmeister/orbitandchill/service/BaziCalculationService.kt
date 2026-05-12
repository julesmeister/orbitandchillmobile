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
            yearPillar, monthPillar, dayPillar, hourPillar,
            year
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
        hourPillar: Pillar,
        birthYear: Int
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

        // Add local variables for use in interpretations
        val monthBranch = monthPillar.branch

        return BaziSummary(
            dayMaster = dayMaster,
            dayMasterElement = dayMasterElement,
            season = season,
            elementBalance = elementCounts,
            dominantElement = dominant,
            weakElement = weak,
            dayMasterInterpretation = getDayMasterInterpretation(dayMaster, dayMasterElement),
            elementBalanceInterpretation = getElementBalanceInterpretation(elementCounts, dominant, weak),
            careerInterpretation = getCareerInterpretation(dayMasterElement, dominant, weak),
            relationshipsInterpretation = getRelationshipsInterpretation(dayMasterElement),
            healthInterpretation = getHealthInterpretation(dominant, weak),
            characterTraits = getCharacterTraits(yearPillar, monthPillar, dayPillar, hourPillar),
            luckDirection = getLuckDirection(monthBranch),
            bestLuckYears = getBestLuckYears(birthYear, monthBranch),
            challengingYears = getChallengingYears(birthYear, monthBranch),
            talentsGifts = getTalentsGifts(dayPillar, hourPillar),
            lifePurpose = getLifePurpose(dayMasterElement, season),
            luckPillars = calculateLuckPillars(birthYear, monthPillar, dayPillar),
            hiddenStems = calculateHiddenStems(yearPillar, monthPillar, dayPillar, hourPillar),
            yearlyForecast = getYearlyForecast(birthYear, dayMasterElement),
            currentMonthForecast = getCurrentMonthForecast(monthPillar, dayMasterElement),
            wealthPotential = getWealthPotential(dayPillar, elementCounts),
            marriageTiming = getMarriageTiming(monthBranch, dayPillar, hourPillar)
        )
    }

    private fun getDayMasterInterpretation(dayMaster: String, element: Element): String {
        return when (element) {
            Element.WOOD -> "As a Wood Day Master ($dayMaster), you are growth-oriented, ambitious, and creative. You have strong leadership potential and thrive when pursuing new ventures. Your nature is to expand and develop - seek roles where you can initiate and lead projects."
            Element.FIRE -> "As a Fire Day Master ($dayMaster), you are enthusiastic, charismatic, and expressive. You naturally attract attention and inspire others. Your warm energy makes you excellent at public-facing roles, teaching, and anything requiring passion and motivation."
            Element.EARTH -> "As an Earth Day Master ($dayMaster), you are stable, reliable, and nurturing. You provide solid ground for others and excel at building lasting structures. Your practical nature makes you excellent at management, planning, and creating stability."
            Element.METAL -> "As a Metal Day Master ($dayMaster), you are decisive, structured, and goal-oriented. You have a natural talent for organizing and refining systems. Your precision and fairness make you excellent at leadership, law, and strategic planning."
            Element.WATER -> "As a Water Day Master ($dayMaster), you are adaptable, intuitive, and wise. You flow with circumstances while maintaining inner clarity. Your ability to navigate complex situations makes you excellent at diplomacy, counseling, and strategic thinking."
        }
    }

    private fun getElementBalanceInterpretation(
        elementCounts: Map<Element, Int>,
        dominant: Element?,
        weak: Element?
    ): String {
        if (dominant == null || weak == null) return "Your elements are relatively balanced."
        
        val total = elementCounts.values.sum()
        val dominantCount = elementCounts[dominant] ?: 0
        val weakCount = elementCounts[weak] ?: 0
        val dominantPercent = (dominantCount * 100) / total
        val weakPercent = (weakCount * 100) / total
        
        return when {
            dominantPercent > 40 -> "Your ${dominant.name.lowercase()} energy is very strong ($dominantPercent%). ${
                when (dominant) {
                    Element.WOOD -> "You're a natural leader and initiator. Watch for impatience."
                    Element.FIRE -> "You shine brightly and inspire others. Guard against burnout."
                    Element.EARTH -> "You create stability and structure. Watch for rigidity."
                    Element.METAL -> "You bring order and justice. Watch for being too critical."
                    Element.WATER -> "You're wise and adaptable. Watch for becoming too passive."
                }
            }"
            weakPercent > 30 -> "Your ${weak.name.lowercase()} energy is notably weak ($weakPercent%). ${
                when (weak) {
                    Element.WOOD -> "Consider developing more flexibility and patience."
                    Element.FIRE -> "Work on expressing your emotions and enthusiasm."
                    Element.EARTH -> "Focus on building stability in your life."
                    Element.METAL -> "Work on decision-making and setting boundaries."
                    Element.WATER -> "Develop your intuition and emotional awareness."
                }
            }"
            else -> "Your elements are relatively balanced. You have the flexibility to adapt to different situations without extreme tendencies in any direction."
        }
    }

    private fun getCareerInterpretation(element: Element, dominant: Element?, weak: Element?): String {
        val careerBase = when (element) {
            Element.WOOD -> "Leadership roles, entrepreneurship, creative industries, green businesses, development projects"
            Element.FIRE -> "Entertainment, hospitality, teaching, public speaking, anything with public visibility"
            Element.EARTH -> "Management, real estate, agriculture, construction, finance, admin roles"
            Element.METAL -> "Law, engineering, surgery, finance, military, government, quality control"
            Element.WATER -> "Counseling, research, diplomacy, trading, logistics, anything involving fluids"
        }
        
        val advice = when (dominant) {
            Element.WOOD -> " Use your natural leadership to advance. Start new projects rather than maintaining existing ones."
            Element.FIRE -> " Your charisma will help - focus on roles where you can shine publicly."
            Element.EARTH -> " Build long-term career stability. You excel when creating lasting structures."
            Element.METAL -> " Seek positions with clear structure and advancement potential."
            Element.WATER -> " Follow your intuition - it will guide you to the right career path."
            else -> " Focus on developing your natural talents."
        }
        
        return "Strong careers: $careerBase. $advice"
    }

    private fun getRelationshipsInterpretation(element: Element): String {
        return when (element) {
            Element.WOOD -> "You need a partner who respects your independence and growth. You can be competitive in relationships - work on compromise. Your direct communication style serves you well."
            Element.FIRE -> "You bring warmth and passion to relationships. You thrive with partners who appreciate your expressiveness. Guard against being too demanding or jealous."
            Element.EARTH -> "You seek stability and loyalty in relationships. You naturally nurture and support your partner. Be careful not to become too controlling or possessive."
            Element.METAL -> "You value honesty and fairness in relationships. You set clear boundaries and expect the same. Your analytical nature helps you see relationship patterns clearly."
            Element.WATER -> "You adapt to your partner's needs while maintaining your own center. Your emotional intelligence is a strength. Guard against being too flexible or wavering."
        }
    }

    private fun getHealthInterpretation(dominant: Element?, weak: Element?): String {
        val strongOrgans = when (dominant) {
            Element.WOOD -> "Liver and tendons - Your wood energy supports these areas."
            Element.FIRE -> "Heart and small intestine - Your fire energy strengthens circulation."
            Element.EARTH -> "Spleen and stomach - Your earth energy supports digestion."
            Element.METAL -> "Lungs and large intestine - Your metal energy strengthens respiration."
            Element.WATER -> "Kidneys and bladder - Your water energy supports filtration."
            else -> "General good health."
        }
        
        val weakAreas = when (weak) {
            Element.WOOD -> "Pay attention to liver health - avoid excess alcohol and fatty foods."
            Element.FIRE -> "Watch your heart health - manage stress and avoid overheating."
            Element.EARTH -> "Support your digestion - eat regular meals and avoid overwork."
            Element.METAL -> "Protect your lungs - avoid smoke and pollutants."
            Element.WATER -> "Support kidney function - stay hydrated and avoid excess salt."
            else -> "Maintain general healthy habits."
        }
        
        return "$strongOrgans $weakAreas"
    }

    private fun getCharacterTraits(
        yearPillar: Pillar,
        monthPillar: Pillar,
        dayPillar: Pillar,
        hourPillar: Pillar
    ): String {
        val yearTraits = when (yearPillar.branch) {
            Branch.ZI -> "Adapts quickly, opportunistic, innovative"
            Branch.CHOU -> "Reliable, practical, patient, detail-oriented"
            Branch.YIN -> "Confident, ambitious, risk-taking, leadership"
            Branch.MAO -> "Gentle, artistic, detail-focused, aesthetic"
            Branch.CHEN -> "Confident, ambitious, dramatic, authoritative"
            Branch.SI -> "Intelligent, elegant, critical, perfectionist"
            Branch.WU -> "Extroverted, enthusiastic, competitive, bold"
            Branch.WEI -> "Creative, nurturing, tradition-loving, protective"
            Branch.SHEN -> "Analytical, versatile, witty, eloquent"
            Branch.YOU -> "Perfectionist, detail-oriented, artistic, critical"
            Branch.XU -> "Reliable, honest, humorous, community-minded"
            Branch.HAI -> "Adaptable, intuitive, charitable, dreamy"
        }
        
        val hourTraits = when (hourPillar.branch) {
            Branch.ZI -> "Quick-witted, adaptable, works independently"
            Branch.CHOU -> "Persistent, conservative, prefers routine"
            Branch.YIN -> "Pioneering spirit, quick decisions, leadership"
            Branch.MAO -> "Artistic, gentle, prefers peaceful environments"
            Branch.CHEN -> "Ambitious, seeks recognition, dramatic"
            Branch.SI -> "Detail-oriented, analytical, critical mind"
            Branch.WU -> "Enthusiastic, enjoys attention, competitive"
            Branch.WEI -> "Nurturing, family-oriented, traditional"
            Branch.SHEN -> "Curious, communicative, enjoys travel"
            Branch.YOU -> "Detail-focused, artistic, self-critical"
            Branch.XU -> "Loyal, enjoys helping others, humorous"
            Branch.HAI -> "Compassionate, imaginative, spiritually inclined"
        }
        
        return "Year Branch (foundation): $yearTraits. Hour Branch (expression): $hourTraits."
    }

    private fun getLuckDirection(monthBranch: Branch): String {
        return when (monthBranch) {
            Branch.ZI, Branch.CHOU -> "North is your general luck direction. Focus activities there when possible."
            Branch.YIN, Branch.MAO, Branch.CHEN -> "East/Southeast supports your energy. New beginnings favor this direction."
            Branch.SI, Branch.WU, Branch.WEI -> "South/Southwest brings warmth and social success. Network in this direction."
            Branch.SHEN, Branch.YOU, Branch.XU -> "West/Northwest favors closure and consolidation. Finish projects facing west."
            Branch.HAI -> "North brings spiritual growth and introspection. Meditation and planning favor north."
            else -> "Center direction brings balance."
        }
    }

    private fun getBestLuckYears(year: Int, monthBranch: Branch): String {
        val baseCycle = year % 10
        val favorableCycles = when (monthBranch) {
            Branch.YIN, Branch.MAO -> listOf(1, 3, 5) // Wood cycles
            Branch.SI, Branch.WU -> listOf(3, 5, 7) // Fire cycles
            Branch.CHEN, Branch.WEI, Branch.XU -> listOf(5, 7, 9) // Earth cycles
            Branch.SHEN, Branch.YOU -> listOf(7, 9, 1) // Metal cycles
            Branch.ZI, Branch.CHOU, Branch.HAI -> listOf(9, 1, 3) // Water cycles
            else -> listOf(1, 5, 9) // Default
        }
        val currentDecade = (year / 10) * 10
        val nextCycle = favorableCycles.firstOrNull { it > (year % 10) } ?: favorableCycles.first()
        return "Your best luck cycles: ${favorableCycles.joinToString(", ")}. Next major cycle: ${currentDecade + nextCycle}"
    }

    private fun getChallengingYears(year: Int, monthBranch: Branch): String {
        val unfavorableCycles = when (monthBranch) {
            Branch.YIN, Branch.MAO -> listOf(7, 9) // Metal (conflict with Wood)
            Branch.SI, Branch.WU -> listOf(1, 9) // Water/Metal challenges
            Branch.CHEN, Branch.WEI, Branch.XU -> listOf(3, 9) // Fire/Metal challenges
            Branch.SHEN, Branch.YOU -> listOf(3, 5) // Fire/Earth challenges
            Branch.ZI, Branch.CHOU, Branch.HAI -> listOf(5, 7) // Earth/Metal challenges
            else -> listOf(4, 6)
        }
        return "Potentially challenging: Cycles ${unfavorableCycles.joinToString(", ")}. Stay grounded during these periods."
    }

    private fun getTalentsGifts(dayPillar: Pillar, hourPillar: Pillar): String {
        val dayElement = dayPillar.stemElement
        val hourElement = hourPillar.stemElement
        
        val talents = mutableListOf<String>()
        
        // Day master talents
        talents.add(
            when (dayElement) {
                Element.WOOD -> "Natural leadership, entrepreneurship, creative vision, growth mindset"
                Element.FIRE -> "Charisma, communication, performance, teaching, motivation"
                Element.EARTH -> "Stability, management, nurturing, building, planning"
                Element.METAL -> "Organization, justice, precision, engineering, structure"
                Element.WATER -> "Wisdom, intuition, adaptation, counseling, research"
            }
        )
        
        // Hour pillar talents (hidden strengths)
        talents.add(
            when (hourElement) {
                Element.WOOD -> "Quick learner, enjoys starting new projects, flexible thinking"
                Element.FIRE -> "Expressive, inspiring others, enjoys being center of attention"
                Element.EARTH -> "Reliable, practical problem-solving, creates lasting results"
                Element.METAL -> "Strategic planning, attention to quality, fair decision-making"
                Element.WATER -> "Emotional intelligence, intuitive understanding, creative solutions"
            }
        )
        
        return "Day Pillar (core): ${talents[0]}. Hour Pillar (hidden): ${talents[1]}."
    }

    private fun getLifePurpose(dayMasterElement: Element, season: String): String {
        return when (dayMasterElement) {
            Element.WOOD -> "Your purpose involves growth, leadership, and creating new paths. You are here to help others expand their potential and bring new ideas into the world. Consider mentoring, entrepreneurship, or any role that involves starting things."
            Element.FIRE -> "Your purpose is to illuminate, inspire, and bring warmth to others. You shine to show others the way. Consider teaching, performing, leadership, or any role that puts you in the spotlight helping others find their light."
            Element.EARTH -> "Your purpose centers on stability, nurturing, and building lasting foundations. You are here to create security for yourself and others. Consider building businesses, caring for family, agriculture, or roles that provide stability."
            Element.METAL -> "Your purpose involves bringing order, justice, and clarity. You refine and improve systems. Consider law, engineering, medicine, management, or any role that requires precision and fairness."
            Element.WATER -> "Your purpose is to bring wisdom, flow, and adaptation. You help others navigate change. Consider counseling, research, diplomacy, spiritual teaching, or any role involving guidance through transitions."
        }
    }

    private fun calculateLuckPillars(birthYear: Int, monthPillar: Pillar, dayPillar: Pillar): List<LuckPillar> {
        val luckPillars = mutableListOf<LuckPillar>()
        val dayNumber = dayPillar.stem.number
        
        // First luck pillar starts based on gender and day stem
        val firstLuckAge = when {
            dayNumber % 2 == 1 -> 6 // Yang stems start earlier
            else -> 9 // Yin stems start later
        }
        
        // Generate 8 luck pillars (10-year periods)
        val stemCycle = listOf(dayPillar.stem, monthPillar.stem)
        var currentAge = firstLuckAge
        
        for (i in 0 until 8) {
            val stem = stemCycle[i % 2]
            val branchIndex = ((birthYear + currentAge - 1900) % 12 + 12) % 12
            val branch = EARTHLY_BRANCHES[branchIndex]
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
            currentAge += 10
        }
        
        return luckPillars
    }

    private fun calculateHiddenStems(
        yearPillar: Pillar,
        monthPillar: Pillar,
        dayPillar: Pillar,
        hourPillar: Pillar
    ): List<HiddenStem> {
        return listOf(
            HiddenStem(
                branch = yearPillar.branch.chinese,
                hiddenStem = getHiddenStemForBranch(yearPillar.branch),
                element = getHiddenStemElement(yearPillar.branch),
                trait = "Hidden talent from ${yearPillar.branch.zodiac} energy: ${getHiddenStemTrait(yearPillar.branch)}"
            ),
            HiddenStem(
                branch = monthPillar.branch.chinese,
                hiddenStem = getHiddenStemForBranch(monthPillar.branch),
                element = getHiddenStemElement(monthPillar.branch),
                trait = "Hidden talent from ${monthPillar.branch.zodiac} energy: ${getHiddenStemTrait(monthPillar.branch)}"
            ),
            HiddenStem(
                branch = dayPillar.branch.chinese,
                hiddenStem = getHiddenStemForBranch(dayPillar.branch),
                element = getHiddenStemElement(dayPillar.branch),
                trait = "Hidden talent from ${dayPillar.branch.zodiac} energy: ${getHiddenStemTrait(dayPillar.branch)}"
            ),
            HiddenStem(
                branch = hourPillar.branch.chinese,
                hiddenStem = getHiddenStemForBranch(hourPillar.branch),
                element = getHiddenStemElement(hourPillar.branch),
                trait = "Hidden talent from ${hourPillar.branch.zodiac} energy: ${getHiddenStemTrait(hourPillar.branch)}"
            )
        )
    }

    private fun getHiddenStemForBranch(branch: Branch): String {
        return when (branch) {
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
    }

    private fun getHiddenStemElement(branch: Branch): Element {
        return when (branch) {
            Branch.ZI, Branch.HAI -> Element.WATER
            Branch.CHOU, Branch.CHEN, Branch.WEI, Branch.XU -> Element.EARTH
            Branch.YIN, Branch.MAO -> Element.WOOD
            Branch.SI, Branch.WU -> Element.FIRE
            Branch.SHEN, Branch.YOU -> Element.METAL
        }
    }

    private fun getHiddenStemTrait(branch: Branch): String {
        return when (branch) {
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

    private fun getYearlyForecast(year: Int, dayMasterElement: Element): String {
        val yearBranch = ((year - 4) % 12 + 12) % 12
        val yearElement = EARTHLY_BRANCHES[yearBranch].element
        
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

    private fun getCurrentMonthForecast(monthPillar: Pillar, dayMasterElement: Element): String {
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

    private fun getWealthPotential(dayPillar: Pillar, elementCounts: Map<Element, Int>): String {
        val dayElement = dayPillar.stemElement
        val wealthBase = when (dayElement) {
            Element.WOOD -> "Medium-High - You attract wealth through leadership and new ventures"
            Element.FIRE -> "High - Your charisma helps attract wealth opportunities"
            Element.EARTH -> "High - You build lasting wealth through stable investments"
            Element.METAL -> "Very High - You have natural talent for accumulating wealth through systems"
            Element.WATER -> "Medium - Wealth comes through wisdom and adaptation"
        }
        
        val wealthElement = when {
            elementCounts[Element.EARTH]!! > 4 -> "Earth"
            elementCounts[Element.METAL]!! > 4 -> "Metal"
            elementCounts[Element.FIRE]!! > 4 -> "Fire"
            elementCounts[Element.WATER]!! > 4 -> "Water"
            elementCounts[Element.WOOD]!! > 4 -> "Wood"
            else -> "Balanced"
        }
        
        return "$wealthBase. Your ${if (wealthElement == "Balanced") "balanced" else "$wealthElement-influenced"} chart affects wealth accumulation."
    }

    private fun getMarriageTiming(monthBranch: Branch, dayPillar: Pillar, hourPillar: Pillar): String {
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
        
        val partner = when (dayElement) {
            Element.WOOD -> "Seek partner with strong wood or fire energy"
            Element.FIRE -> "Compatible with earth or metal partners"
            Element.EARTH -> "Best with water or fire partners"
            Element.METAL -> "Harmonizes with water or earth partners"
            Element.WATER -> "Works well with metal or wood partners"
        }
        
        return "$timing. $partner"
    }
}