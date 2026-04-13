package com.julesmeister.orbitandchill.service.lifestory

/**
 * House Ruler Data Models
 * 
 * Data classes for traditional Hellenistic/Medieval house ruler predictive techniques.
 * Based on ancient texts showing how the placement of house rulers indicates outcomes.
 */

/**
 * Complete predictive analysis from house rulers
 */
data class RulerPredictions(
    val thirdHousePrediction: HouseRulerPrediction,
    val seventhHousePrediction: HouseRulerPrediction,
    val ninthHousePrediction: HouseRulerPrediction,
    val eighthHousePrediction: HouseRulerPrediction,
    val otherSignificantRulers: List<HouseRulerPrediction>,
    val summaryPrediction: String,
    val traditionalAdvice: String
)

/**
 * Prediction for a specific house ruler
 */
data class HouseRulerPrediction(
    val ruledHouse: Int,
    val ruledHouseName: String,
    val rulerPlanet: String,
    val rulerPlacement: RulerPlacement,
    val condition: RulerCondition,
    val predictions: List<String>,
    val timingNotes: String,
    val traditionalQuote: String? = null
)

/**
 * Where the ruler is placed
 */
data class RulerPlacement(
    val house: Int,
    val houseName: String,
    val sign: String,
    val dignityScore: Int, // From EssentialDignityCalculator
    val angularType: AngularType
)

enum class AngularType {
    ANGULAR,    // Houses 1, 4, 7, 10 - strongest
    SUCCEDENT,  // Houses 2, 5, 8, 11 - moderate
    CADENT      // Houses 3, 6, 9, 12 - weakest
}

enum class RulerCondition {
    VERY_STRONG,  // Angular + high dignity
    STRONG,       // Angular or high dignity
    MODERATE,     // Succedent + neutral dignity
    WEAK,         // Cadent or low dignity
    AFFLICTED     // Cadent + debilitated or afflicted by malefics
}

// House significations for context
internal val houseSignifications = mapOf(
    1 to "Self, body, vitality",
    2 to "Resources, income, possessions",
    3 to "Siblings, short journeys, communication, death timing",
    4 to "Home, parents, end of life",
    5 to "Children, pleasure, creativity",
    6 to "Illness, service, daily work",
    7 to "Marriage, partnerships, opponents",
    8 to "Death, transformation, other's resources",
    9 to "Long travel, foreigners, religion, wisdom",
    10 to "Career, status, authority",
    11 to "Friends, hopes, benefactors",
    12 to "Hidden matters, secrets, undoing"
)

internal val houseNames = mapOf(
    1 to "1st House",
    2 to "2nd House",
    3 to "3rd House",
    4 to "4th House",
    5 to "5th House",
    6 to "6th House",
    7 to "7th House",
    8 to "8th House",
    9 to "9th House",
    10 to "10th House",
    11 to "11th House",
    12 to "12th House"
)
