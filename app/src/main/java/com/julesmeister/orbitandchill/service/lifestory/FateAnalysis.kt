package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * Fate and Fortune Analysis
 * Chart sect (day/night) and fate vs fortune house analysis
 */

// ═════════════════════════════════════════════════════════════════════════════
// CHART SECT ANALYZER
// ═════════════════════════════════════════════════════════════════════════════

object ChartSectAnalyzer {

    fun analyzeChartSect(chartData: NatalChartData): ChartSectInfo {
        val sun = chartData.planets.find { it.name.lowercase() == "sun" }
        val isDayChart = sun?.let { it.house in 7..12 } ?: true

        val sectLight = if (isDayChart) "Sun" else "Moon"

        val (mostPositive, mostChallenging) = if (isDayChart) {
            "Jupiter" to "Mars"
        } else {
            "Venus" to "Saturn"
        }

        val interpretation = if (isDayChart) {
            "Day Chart: The Sun is above the horizon. Jupiter becomes your greatest ally — " +
            "wherever Jupiter is placed, you find natural luck and growth. Mars is your challenge — " +
            "it shows where you may act impulsively or face conflicts."
        } else {
            "Night Chart: The Sun is below the horizon. Venus becomes your greatest ally — " +
            "wherever Venus is placed, you find harmony and attraction. Saturn is your challenge — " +
            "it shows where you face restrictions or need to build slowly."
        }

        return ChartSectInfo(
            isDayChart = isDayChart,
            mostPositivePlanet = mostPositive,
            mostChallengingPlanet = mostChallenging,
            sectLight = sectLight,
            interpretation = interpretation
        )
    }
}

// ═════════════════════════════════════════════════════════════════════════════
// FATE FORTUNE ANALYZER
// ═════════════════════════════════════════════════════════════════════════════

object FateFortuneAnalyzer {

    fun analyzeFateFortuneHouses(chartData: NatalChartData, sectInfo: ChartSectInfo): FateFortuneAnalysis {
        val fortunateHouses = listOf(1, 5, 11, 10)
        val challengingHouses = listOf(6, 8, 12)
        val neutralHouses = (1..12).filter { it !in fortunateHouses && it !in challengingHouses }

        val fortuneHouseInfo = fortunateHouses.map { house ->
            val planetsInHouse = chartData.planets.filter { it.house == house }.map { it.name }
            FortuneHouseInfo(
                house = house,
                houseName = HouseRulerAnalyzer.getFullHouseName(house),
                planets = planetsInHouse,
                fortuneType = getFortuneType(house),
                blessingDescription = getFortuneDescription(house, planetsInHouse)
            )
        }.filter { it.planets.isNotEmpty() }

        val fateHouseInfo = challengingHouses.map { house ->
            val planetsInHouse = chartData.planets.filter { it.house == house }.map { it.name }
            FateHouseInfo(
                house = house,
                houseName = HouseRulerAnalyzer.getFullHouseName(house),
                planets = planetsInHouse,
                challengeType = getChallengeType(house),
                growthDescription = getGrowthDescription(house, planetsInHouse)
            )
        }.filter { it.planets.isNotEmpty() }

        val fortunePattern = buildFortunePattern(fortuneHouseInfo, fateHouseInfo, sectInfo)
        val fateAdvice = buildFateAdvice(fortuneHouseInfo, fateHouseInfo)

        return FateFortuneAnalysis(
            fortunateHouses = fortuneHouseInfo,
            challengingHouses = fateHouseInfo,
            neutralHouses = neutralHouses,
            overallFortunePattern = fortunePattern,
            fateAdvice = fateAdvice
        )
    }

    private fun getFortuneType(house: Int): String {
        return when (house) {
            1 -> "Vitality & Self-Direction"
            5 -> "Joy & Creative Expression"
            11 -> "Support & Community"
            10 -> "Achievement & Recognition"
            else -> "Fortune"
        }
    }

    private fun getFortuneDescription(house: Int, planets: List<String>): String {
        val planetStr = if (planets.isEmpty()) "Planetary" else planets.joinToString(" and ")
        return when (house) {
            1 -> "$planetStr energy supports your vitality and self-expression — this is where you naturally shine."
            5 -> "$planetStr brings joy, creativity, and pleasure to your life — fortunate in romance and self-expression."
            11 -> "$planetStr connects you to helpful people, friends who support you, and community success."
            10 -> "$planetStr contributes to career success, reputation, and public achievement."
            else -> "$planetStr brings favorable outcomes to this area of life."
        }
    }

    private fun getChallengeType(house: Int): String {
        return when (house) {
            6 -> "Daily Struggles & Service"
            8 -> "Transformation & Shared Resources"
            12 -> "Hidden Matters & Isolation"
            else -> "Challenge"
        }
    }

    private fun getGrowthDescription(house: Int, planets: List<String>): String {
        val planetStr = if (planets.isEmpty()) "This area" else planets.joinToString(" and ")
        return when (house) {
            6 -> "$planetStr here teaches patience through daily routines, health matters, or service to others — growth comes through dedication."
            8 -> "$planetStr brings deep transformation through crises, shared resources, or psychological depth — you emerge stronger."
            12 -> "$planetStr works in hidden ways, requiring solitude and introspection — spiritual growth comes through retreat and surrender."
            else -> "$planetStr here presents growth opportunities through facing challenges."
        }
    }

    private fun buildFortunePattern(
        fortuneHouses: List<FortuneHouseInfo>,
        fateHouses: List<FateHouseInfo>,
        sectInfo: ChartSectInfo
    ): String {
        val hasFortuneConcentration = fortuneHouses.sumOf { it.planets.size } >= 3
        val hasFateConcentration = fateHouses.sumOf { it.planets.size } >= 3

        return when {
            hasFortuneConcentration && !hasFateConcentration ->
                "Your chart shows a strong fortunate pattern — life areas of self-expression, joy, and community support are emphasized. Obstacles tend to resolve in your favor."
            !hasFortuneConcentration && hasFateConcentration ->
                "Your chart indicates significant growth opportunities through challenges. The difficult houses are activated, suggesting your life story involves overcoming obstacles that ultimately forge strength and wisdom."
            hasFortuneConcentration && hasFateConcentration ->
                "Your life balances fortunate opportunities with significant challenges. You experience both the 'good fortune' houses and the 'fate' houses intensely — a rich but complex life story."
            else ->
                "Your planetary distribution is relatively balanced between fortunate and challenging areas — a mix of blessings and growth opportunities."
        }
    }

    private fun buildFateAdvice(fortuneHouses: List<FortuneHouseInfo>, fateHouses: List<FateHouseInfo>): String {
        val fortunateAreas = fortuneHouses.joinToString(", ") { it.houseName.split(" ").first() }
        val challengingAreas = fateHouses.joinToString(", ") { it.houseName.split(" ").first() }

        return buildString {
            if (fortunateAreas.isNotEmpty()) {
                append("Lean into your fortunate houses ($fortunateAreas) — these are your natural areas of ease and blessing. ")
            }
            if (challengingAreas.isNotEmpty()) {
                append("The challenging houses ($challengingAreas) are where you develop resilience and depth. Face these areas with patience — they ultimately become sources of wisdom and strength.")
            }
        }
    }
}
