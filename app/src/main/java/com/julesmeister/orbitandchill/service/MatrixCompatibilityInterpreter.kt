package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.service.MatrixCompatibilityService.MatchType
import com.julesmeister.orbitandchill.service.MatrixCompatibilityService.PositionCompatibility

/**
 * Core interpretation generators for Matrix of Destiny compatibility
 */
object MatrixCompatibilityInterpreter {

    /**
     * Generate position description based on match type
     */
    fun generatePositionDescription(
        positionName: String,
        matchType: MatchType,
        name1: String,
        name2: String,
        value1: Int,
        value2: Int
    ): String {
        return when (matchType) {
            MatchType.IDENTICAL -> 
                "You both share the same $positionName energy (Arcana $value1). This creates an instant soul recognition - you understand this part of each other without words."
            MatchType.COMPLEMENTARY -> 
                "Your $positionName energies complement each other beautifully (${name1} - Arcana $value1, ${name2} - Arcana $value2). These arcana naturally support and enhance one another."
            MatchType.CHALLENGING -> 
                "Your $positionName energies have different approaches (${name1} - Arcana $value1, ${name2} - Arcana $value2). This creates growth opportunities through gentle compromise."
            MatchType.NEUTRAL -> 
                "Your $positionName energies operate independently (${name1} - Arcana $value1, ${name2} - Arcana $value2). You bring different but non-conflicting energies to this area."
        }
    }

    /**
     * Generate dynamic description for how this position manifests in relationship
     */
    fun generatePositionDynamic(
        positionName: String,
        matchType: MatchType,
        person1Name: String,
        person2Name: String
    ): String {
        return when (positionName) {
            "Life Purpose" -> when (matchType) {
                MatchType.IDENTICAL -> "$person1Name and $person2Name are walking similar life paths. You inspire each other's growth."
                MatchType.COMPLEMENTARY -> "Your life purposes support each other. Together you accomplish more than alone."
                MatchType.CHALLENGING -> "Different callings require understanding. Respect each other's unique mission."
                MatchType.NEUTRAL -> "Independent life purposes give space for individual expression within the relationship."
            }
            "Love Style" -> when (matchType) {
                MatchType.IDENTICAL -> "You love similarly - you both need the same things to feel cherished."
                MatchType.COMPLEMENTARY -> "Your love languages complement each other naturally. You fill each other's gaps."
                MatchType.CHALLENGING -> "Different emotional needs require patience. Learn what makes each other feel loved."
                MatchType.NEUTRAL -> "Independent love styles mean you'll need to consciously learn each other's preferences."
            }
            "Money Energy" -> when (matchType) {
                MatchType.IDENTICAL -> "Similar money mindset makes financial decisions easier. You see eye-to-eye on resources."
                MatchType.COMPLEMENTARY -> "Complementary money skills - one generates, the other manages or invests wisely."
                MatchType.CHALLENGING -> "Different money approaches need compromise. Create systems that honor both styles."
                MatchType.NEUTRAL -> "Independent money energies work fine with clear communication about finances."
            }
            "Destiny Line" -> when (matchType) {
                MatchType.IDENTICAL -> "Your destinies intertwine deeply. Major life turning points may align."
                MatchType.COMPLEMENTARY -> "Your life trajectories support each other's soul evolution."
                MatchType.CHALLENGING -> "Different karmic paths require giving each other space for individual growth."
                MatchType.NEUTRAL -> "Independent destiny lines mean you support without interfering in each other's karma."
            }
            else -> "Your energies interact in ways that shape your shared experience."
        }
    }

    /**
     * Get overall compatibility description
     */
    fun getOverallDescription(score: Int, person1Name: String, person2Name: String): String {
        return when {
            score >= 90 -> "$person1Name and $person2Name share a profound Matrix connection. Your souls recognize each other across multiple dimensions of destiny."
            score >= 80 -> "Strong Matrix compatibility. Your cosmic blueprints align well, creating natural harmony."
            score >= 70 -> "Good Matrix compatibility with some areas for growth. Your differences complement more than conflict."
            score >= 60 -> "Moderate Matrix compatibility. Conscious awareness of your different energies helps navigate challenges."
            else -> "Challenging Matrix compatibility that offers deep growth. Your different paths require mutual respect and patience."
        }
    }

    /**
     * Generate combined interpretation
     */
    fun generateCombinedInterpretation(
        lifePurpose: PositionCompatibility,
        loveStyle: PositionCompatibility,
        money: PositionCompatibility,
        destiny: PositionCompatibility,
        person1Name: String,
        person2Name: String
    ): String {
        val identicalCount = listOf(lifePurpose, loveStyle, money, destiny).count { it.matchType == MatchType.IDENTICAL }
        val complementaryCount = listOf(lifePurpose, loveStyle, money, destiny).count { it.matchType == MatchType.COMPLEMENTARY }
        
        return when {
            identicalCount >= 2 -> 
                "$person1Name and $person2Name share remarkable similarities in your Matrix of Destiny. With $identicalCount identical positions, you experience deep soul recognition. This connection feels familiar and comfortable, like coming home. You understand each other's core drives, love needs, and life direction instinctively."
            complementaryCount >= 2 ->
                "Your matrices show beautiful complementary patterns. $person1Name and $person2Name bring different but harmonious energies that create a complete picture together. You fill in each other's gaps naturally - where one is strong, the other receives support. This is a partnership of mutual enhancement."
            identicalCount == 1 && complementaryCount == 1 ->
                "$person1Name and $person2Name have a balanced Matrix connection. You share one key similarity that creates instant rapport, while your differences complement rather than clash. This blend gives you both comfort and growth."
            else ->
                "$person1Name and $person2Name bring different Matrix energies to this relationship. Your distinct cosmic blueprints offer rich opportunities for learning and expansion. While you may need more conscious communication to understand each other, the diversity of your paths creates a relationship full of discovery and mutual enrichment."
        }
    }

    /**
     * Generate key strengths list
     */
    fun generateKeyStrengths(
        lifePurpose: PositionCompatibility,
        loveStyle: PositionCompatibility,
        money: PositionCompatibility,
        destiny: PositionCompatibility,
        center: PositionCompatibility
    ): List<String> {
        val strengths = mutableListOf<String>()
        
        if (lifePurpose.matchType == MatchType.IDENTICAL || lifePurpose.matchType == MatchType.COMPLEMENTARY) {
            strengths.add("Life purpose alignment - you support each other's soul mission")
        }
        if (loveStyle.matchType == MatchType.IDENTICAL || loveStyle.matchType == MatchType.COMPLEMENTARY) {
            strengths.add("Emotional harmony - love flows naturally between you")
        }
        if (money.matchType == MatchType.IDENTICAL || money.matchType == MatchType.COMPLEMENTARY) {
            strengths.add("Financial compatibility - shared or complementary money wisdom")
        }
        if (destiny.matchType == MatchType.IDENTICAL || destiny.matchType == MatchType.COMPLEMENTARY) {
            strengths.add("Karmic connection - your life paths naturally intertwine")
        }
        if (center.matchType == MatchType.IDENTICAL) {
            strengths.add("Core essence match - deep soul-level understanding")
        }
        
        if (strengths.isEmpty()) {
            strengths.add("Diverse perspectives that expand each other's worldview")
            strengths.add("Opportunity for conscious growth through your differences")
        }
        
        return strengths
    }

    /**
     * Generate potential challenges list
     */
    fun generatePotentialChallenges(
        lifePurpose: PositionCompatibility,
        loveStyle: PositionCompatibility,
        money: PositionCompatibility,
        destiny: PositionCompatibility,
        center: PositionCompatibility
    ): List<String> {
        val challenges = mutableListOf<String>()
        
        if (lifePurpose.matchType == MatchType.CHALLENGING) {
            challenges.add("Different life directions may require compromise on major decisions")
        }
        if (loveStyle.matchType == MatchType.CHALLENGING) {
            challenges.add("Different emotional needs - be explicit about what makes you feel loved")
        }
        if (money.matchType == MatchType.CHALLENGING) {
            challenges.add("Money mindset differences need conscious financial communication")
        }
        if (destiny.matchType == MatchType.CHALLENGING) {
            challenges.add("Karmic paths may pull in different directions at times")
        }
        if (challenges.isEmpty() && listOf(lifePurpose, loveStyle, money, destiny, center).all { it.matchType == MatchType.NEUTRAL }) {
            challenges.add("May need to work harder to deeply understand each other's inner world")
            challenges.add("Conscious effort required to build soul-level connection")
        }
        
        return challenges.ifEmpty { listOf("Minor adjustments needed - overall flow is positive") }
    }

    /**
     * Generate growth areas list
     */
    fun generateGrowthAreas(
        lifePurpose: PositionCompatibility,
        loveStyle: PositionCompatibility,
        money: PositionCompatibility,
        destiny: PositionCompatibility
    ): List<String> {
        val areas = mutableListOf<String>()
        
        if (loveStyle.matchType == MatchType.CHALLENGING || loveStyle.matchType == MatchType.NEUTRAL) {
            areas.add("Practice each other's love languages - learn what fills their cup")
        }
        if (money.matchType == MatchType.CHALLENGING || money.matchType == MatchType.NEUTRAL) {
            areas.add("Create shared financial rituals and regular money check-ins")
        }
        if (lifePurpose.matchType == MatchType.CHALLENGING || lifePurpose.matchType == MatchType.NEUTRAL) {
            areas.add("Celebrate each other's individual achievements and goals")
        }
        if (destiny.matchType == MatchType.CHALLENGING || destiny.matchType == MatchType.NEUTRAL) {
            areas.add("Give space for individual spiritual growth and karmic lessons")
        }
        
        if (areas.isEmpty()) {
            areas.add("Deepen your already strong connection through shared spiritual practices")
            areas.add("Use your natural harmony to support each other's highest potential")
        }
        
        return areas
    }

    /**
     * Get arcana name for display
     */
    fun getArcanaName(number: Int): String {
        return MatrixCompatibilityConstants.ARCANA_NAMES[number] ?: "Arcana $number"
    }
}
