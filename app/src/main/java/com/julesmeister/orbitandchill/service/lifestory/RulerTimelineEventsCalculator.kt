package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.Person
import java.time.LocalDate
import java.time.Period

/**
 * Ruler Timeline Events Calculator
 * 
 * Converts house ruler placements into timeline events based on:
 * - Planet return cycles (when the ruler returns to its birth position)
 * - Activation ages derived from traditional techniques
 * 
 * Traditional principle: Ruler activations occur through:
 * 1. The ruler's own return cycle
 * 2. Major transits (Saturn, Jupiter) to the ruler
 * 3. Profection years (ruling the year)
 */
object RulerTimelineEventsCalculator {

    fun calculateRulerTimelineEvents(
        predictions: HouseRulerPredictions,
        person: Person
    ): List<RulerTimelineEvent> {
        val birthDate = person.birthDateTime.toLocalDate()
        val today = LocalDate.now()
        val currentAge = Period.between(birthDate, today).years

        val events = mutableListOf<RulerTimelineEvent>()

        // Add events for each house ruler prediction
        predictions.otherSignificantRulers.forEach { prediction ->
            events.addAll(createRulerEvents(prediction, currentAge))
        }
        
        // Also add events for the key houses (3,7,8,9)
        events.addAll(createRulerEvents(predictions.thirdHousePrediction, currentAge))
        events.addAll(createRulerEvents(predictions.seventhHousePrediction, currentAge))
        events.addAll(createRulerEvents(predictions.eighthHousePrediction, currentAge))
        events.addAll(createRulerEvents(predictions.ninthHousePrediction, currentAge))

        // Sort by age and remove duplicates
        return events
            .sortedBy { it.age }
            .distinctBy { it.age to it.title }
    }

    private fun createRulerEvents(
        prediction: HouseRulerPredictionInfo,
        currentAge: Int
    ): List<RulerTimelineEvent> {
        val events = mutableListOf<RulerTimelineEvent>()
        val rulerPlanet = prediction.rulerPlanet
        val ruledHouse = prediction.ruledHouse
        val placementHouse = prediction.rulerPlacement.house

        // Calculate return cycles for the ruler planet
        val returnAges = when (rulerPlanet) {
            "Sun" -> listOf(19, 38, 57, 76) // Solar return every year, major points at 19yr (metonic)
            "Moon" -> listOf(18, 27, 36, 45, 54, 63) // Lunar cycle 9 and 18 year returns
            "Mercury" -> listOf(20, 40, 60, 80) // Mercury returns
            "Venus" -> listOf(8, 16, 24, 32, 40, 48, 56, 64) // Venus returns every 8 years
            "Mars" -> listOf(15, 30, 45, 60, 75) // Mars returns ~2 years, key ages
            "Jupiter" -> listOf(12, 24, 36, 48, 60, 72, 84) // Jupiter return every 12 years
            "Saturn" -> listOf(29, 59, 88) // Saturn returns
            else -> emptyList()
        }

        // Add return events
        returnAges.forEach { age ->
            if (age <= 90) { // Only show up to age 90
                events.add(
                    RulerTimelineEvent(
                        age = age,
                        title = "${rulerPlanet} Return - House ${ruledHouse}",
                        subtitle = "Ruler activation: ${prediction.ruledHouseName}",
                        description = buildReturnDescription(prediction, age),
                        theme = "Ruler of House ${ruledHouse} in House ${placementHouse}",
                        significance = calculateSignificance(prediction.condition),
                        isPast = age < currentAge,
                        isCurrent = age == currentAge || (currentAge in age-1..age+1),
                        isUpcoming = age > currentAge && (age - currentAge) <= 5,
                        condition = prediction.condition,
                        prediction = prediction.predictions.firstOrNull() ?: ""
                    )
                )
            }
        }

        // Add activation events at key profection years
        val profectionAges = when (ruledHouse) {
            1 -> listOf(12, 24, 36, 48, 60, 72, 84) // 1st house profection years
            2 -> listOf(13, 25, 37, 49, 61, 73, 85)
            3 -> listOf(14, 26, 38, 50, 62, 74, 86)
            4 -> listOf(15, 27, 39, 51, 63, 75, 87)
            5 -> listOf(16, 28, 40, 52, 64, 76, 88)
            6 -> listOf(17, 29, 41, 53, 65, 77, 89)
            7 -> listOf(18, 30, 42, 54, 66, 78, 90)
            8 -> listOf(19, 31, 43, 55, 67, 79)
            9 -> listOf(20, 32, 44, 56, 68, 80)
            10 -> listOf(21, 33, 45, 57, 69, 81)
            11 -> listOf(22, 34, 46, 58, 70, 82)
            12 -> listOf(23, 35, 47, 59, 71, 83)
            else -> emptyList()
        }

        // Add profection activation events if not already covered by returns
        profectionAges.forEach { age ->
            if (age <= 90 && returnAges.none { it in age-1..age+1 }) {
                events.add(
                    RulerTimelineEvent(
                        age = age,
                        title = "House ${ruledHouse} Profection",
                        subtitle = "Year of ${prediction.ruledHouseName.split("(").first().trim()}",
                        description = buildProfectionDescription(prediction),
                        theme = "Profection year activation",
                        significance = calculateSignificance(prediction.condition) - 1,
                        isPast = age < currentAge,
                        isCurrent = age == currentAge,
                        isUpcoming = age > currentAge && (age - currentAge) <= 3,
                        condition = prediction.condition,
                        prediction = prediction.predictions.firstOrNull() ?: ""
                    )
                )
            }
        }

        return events
    }

    private fun buildReturnDescription(prediction: HouseRulerPredictionInfo, age: Int): String {
        val baseText = when (prediction.ruledHouse) {
            7 -> "Marriage and partnership matters activated"
            2 -> "Financial and resource matters come into focus"
            10 -> "Career and public standing highlighted"
            4 -> "Home and family foundations emphasized"
            5 -> "Children, creativity, and pleasure activated"
            3 -> "Communication, siblings, and short journeys"
            9 -> "Travel, wisdom, and foreign connections"
            else -> "${prediction.ruledHouseName.split("(").first().trim()} matters activated"
        }

        val conditionText = when (prediction.condition) {
            RulerCondition.VERY_STRONG -> " with exceptional opportunity"
            RulerCondition.STRONG -> " with favorable conditions"
            RulerCondition.MODERATE -> " with balanced circumstances"
            RulerCondition.WEAK -> " requiring extra effort"
            RulerCondition.AFFLICTED -> " with significant challenges to navigate"
        }

        return baseText + conditionText
    }

    private fun buildProfectionDescription(prediction: HouseRulerPredictionInfo): String {
        return prediction.predictions.firstOrNull() 
            ?: "This profection year activates ${prediction.ruledHouseName.split("(").first().trim().lowercase()} matters"
    }

    private fun calculateSignificance(condition: RulerCondition): Int {
        return when (condition) {
            RulerCondition.VERY_STRONG -> 5
            RulerCondition.STRONG -> 4
            RulerCondition.MODERATE -> 3
            RulerCondition.WEAK -> 2
            RulerCondition.AFFLICTED -> 3 // Still significant, just challenging
        }
    }
}

/**
 * Timeline event for house ruler activation
 */
data class RulerTimelineEvent(
    val age: Int,
    val title: String,
    val subtitle: String,
    val description: String,
    val theme: String,
    val significance: Int, // 1-5, higher = more important
    val isPast: Boolean,
    val isCurrent: Boolean,
    val isUpcoming: Boolean,
    val condition: RulerCondition,
    val prediction: String
)
