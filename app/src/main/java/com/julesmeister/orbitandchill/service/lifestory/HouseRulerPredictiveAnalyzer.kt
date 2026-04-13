package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * House Ruler Predictive Analyzer
 * 
 * Traditional Hellenistic/Medieval house ruler techniques for life prediction.
 * Format: "Ruler of X house in Y house" = one clear personalized prediction
 * 
 * Traditional principles:
 * - Ruler placement determines the "where" of house matters
 * - Ruler condition (dignity + aspects) determines the quality
 * - Each planet has specific significations when acting as ruler
 */
object HouseRulerPredictiveAnalyzer {

    /**
     * Analyze all house rulers for predictive outcomes
     */
    fun analyzeHouseRulers(chartData: NatalChartData, dignityAnalysis: DignityAnalysis): RulerPredictions {
        val dignityMap = dignityAnalysis.planetDignities.associateBy { it.planet }

        // Analyze all 12 houses
        val predictions = (1..12).map { houseNum ->
            analyzeHouseRuler(houseNum, chartData, dignityMap)
        }

        val predictionMap = predictions.associateBy { it.ruledHouse }

        return RulerPredictions(
            thirdHousePrediction = predictionMap[3]!!,
            seventhHousePrediction = predictionMap[7]!!,
            ninthHousePrediction = predictionMap[9]!!,
            eighthHousePrediction = predictionMap[8]!!,
            otherSignificantRulers = predictions.filter { it.ruledHouse !in setOf(3, 7, 8, 9) },
            summaryPrediction = buildPersonalizedSummary(predictions, chartData),
            traditionalAdvice = buildTraditionalAdvice(predictions)
        )
    }

    /**
     * Analyze a single house ruler - traditional format
     * Returns ONE personalized prediction based on ruler planet + placement + condition
     */
    private fun analyzeHouseRuler(
        houseNum: Int,
        chartData: NatalChartData,
        dignityMap: Map<String, PlanetDignity>
    ): HouseRulerPrediction {
        val ruler = getRulerOfHouse(houseNum, chartData)
        val rulerPlanet = chartData.planets.find { it.name.equals(ruler, ignoreCase = true) }
        val placement = getRulerPlacement(rulerPlanet, dignityMap, houseNum)
        val condition = assessRulerCondition(placement, chartData, ruler)

        // Get the core prediction based on ruler + placement
        val corePrediction = generateCorePrediction(houseNum, ruler, placement.house)

        // Modify based on condition (dignity/aspects)
        val personalizedPrediction = personalizeByCondition(corePrediction, condition, ruler, placement, chartData)

        return HouseRulerPrediction(
            ruledHouse = houseNum,
            ruledHouseName = getHouseNameWithSignification(houseNum),
            rulerPlanet = ruler,
            rulerPlacement = placement,
            condition = condition,
            predictions = listOf(personalizedPrediction), // SINGLE prediction, not 3
            timingNotes = generateTimingNote(condition, ruler, houseNum),
            traditionalQuote = getTraditionalQuote(houseNum)
        )
    }

    // Core prediction and personalization functions moved to HouseRulerPredictionsEngine.kt
    // to keep this file under 300 lines

    /**
     * Get ruler of a specific house (traditional rulerships)
     */
    private fun getRulerOfHouse(house: Int, chartData: NatalChartData): String {
        val houseCusp = chartData.houses.find { it.number == house }?.sign
            ?: return getTraditionalRuler(house)

        return when (houseCusp.replaceFirstChar { it.uppercase() }) {
            "Aries" -> "Mars"
            "Taurus" -> "Venus"
            "Gemini" -> "Mercury"
            "Cancer" -> "Moon"
            "Leo" -> "Sun"
            "Virgo" -> "Mercury"
            "Libra" -> "Venus"
            "Scorpio" -> "Mars"
            "Sagittarius" -> "Jupiter"
            "Capricorn" -> "Saturn"
            "Aquarius" -> "Saturn"
            "Pisces" -> "Jupiter"
            else -> getTraditionalRuler(house)
        }
    }

    private fun getTraditionalRuler(house: Int): String = when (house) {
        1 -> "Mars"
        2 -> "Venus"
        3 -> "Mercury"
        4 -> "Moon"
        5 -> "Sun"
        6 -> "Mercury"
        7 -> "Venus"
        8 -> "Mars"
        9 -> "Jupiter"
        10 -> "Saturn"
        11 -> "Saturn"
        12 -> "Jupiter"
        else -> "Unknown"
    }

    /**
     * Get ruler placement details
     */
    private fun getRulerPlacement(
        rulerPlanet: PlanetPosition?,
        dignityMap: Map<String, PlanetDignity>,
        originalHouse: Int
    ): RulerPlacement {
        if (rulerPlanet == null) {
            return RulerPlacement(
                house = originalHouse,
                houseName = "${originalHouse}th House",
                sign = "Unknown",
                dignityScore = 0,
                angularType = AngularType.CADENT
            )
        }

        val angularType = when (rulerPlanet.house) {
            1, 4, 7, 10 -> AngularType.ANGULAR
            2, 5, 8, 11 -> AngularType.SUCCEDENT
            else -> AngularType.CADENT
        }

        val dignity = dignityMap[rulerPlanet.name]

        return RulerPlacement(
            house = rulerPlanet.house,
            houseName = "${rulerPlanet.house}th House",
            sign = rulerPlanet.sign,
            dignityScore = dignity?.totalScore ?: 0,
            angularType = angularType
        )
    }

    /**
     * Assess ruler condition based on placement and dignity
     */
    private fun assessRulerCondition(
        placement: RulerPlacement,
        chartData: NatalChartData,
        rulerName: String
    ): RulerCondition {
        val angularBonus = when (placement.angularType) {
            AngularType.ANGULAR -> 2
            AngularType.SUCCEDENT -> 1
            AngularType.CADENT -> -1
        }

        val totalStrength = placement.dignityScore + angularBonus
        val afflicted = isAfflictedByMalefics(rulerName, chartData)

        return when {
            totalStrength >= 8 && !afflicted -> RulerCondition.VERY_STRONG
            totalStrength >= 4 && !afflicted -> RulerCondition.STRONG
            totalStrength >= 0 -> RulerCondition.MODERATE
            totalStrength >= -3 -> RulerCondition.WEAK
            else -> RulerCondition.AFFLICTED
        }
    }

    /**
     * Check if planet is afflicted by Mars or Saturn
     */
    private fun isAfflictedByMalefics(planetName: String, chartData: NatalChartData): Boolean {
        val maleficAspects = chartData.aspects.filter { aspect ->
            (aspect.planet1.equals(planetName, ignoreCase = true) || 
             aspect.planet2.equals(planetName, ignoreCase = true)) &&
            (aspect.planet1.equals("Mars", ignoreCase = true) || 
             aspect.planet2.equals("Mars", ignoreCase = true) ||
             aspect.planet1.equals("Saturn", ignoreCase = true) || 
             aspect.planet2.equals("Saturn", ignoreCase = true))
        }

        return maleficAspects.any { aspect ->
            aspect.aspect in listOf("conjunction", "square", "opposition")
        }
    }
}
