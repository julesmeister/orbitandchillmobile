package com.julesmeister.orbitandchill.service.love

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Shared helper functions and default data for Love Calculator modules
 */
internal object LoveCalculatorUtils {

    // ═════════════════════════════════════════════════════════════════════════════
    // HOUSE AND PLANET HELPERS
    // ═════════════════════════════════════════════════════════════════════════════

    fun getHouseForPlanet(planet: PlanetPosition, chartData: NatalChartData): Int {
        return chartData.houses.find { house ->
            val houseStart = house.cusp
            val nextHouse = chartData.houses.find { it.number == (house.number % 12) + 1 }
            val houseEnd = nextHouse?.cusp ?: (houseStart + 30.0)

            val planetLongitude = planet.longitude
            if (houseEnd < houseStart) {
                // House crosses 0 degrees
                planetLongitude >= houseStart || planetLongitude < houseEnd
            } else {
                planetLongitude >= houseStart && planetLongitude < houseEnd
            }
        }?.number ?: 1
    }

    fun getPlanetsInHouse(houseNumber: Int, chartData: NatalChartData): List<String> {
        val house = chartData.houses.find { it.number == houseNumber }
            ?: return emptyList()

        return chartData.planets.filter { planet ->
            val houseStart = house.cusp
            val nextHouse = chartData.houses.find { it.number == (house.number % 12) + 1 }
            val houseEnd = nextHouse?.cusp ?: (houseStart + 30.0)

            val planetLongitude = planet.longitude
            if (houseEnd < houseStart) {
                planetLongitude >= houseStart || planetLongitude < houseEnd
            } else {
                planetLongitude >= houseStart && planetLongitude < houseEnd
            }
        }.map { it.name }
    }

    // ═════════════════════════════════════════════════════════════════════════════
    // SIGN ATTRIBUTE HELPERS
    // ═════════════════════════════════════════════════════════════════════════════

    fun getElementForSign(sign: String): String {
        return when (sign.replaceFirstChar { it.uppercase() }) {
            "Aries", "Leo", "Sagittarius" -> "Fire"
            "Taurus", "Virgo", "Capricorn" -> "Earth"
            "Gemini", "Libra", "Aquarius" -> "Air"
            "Cancer", "Scorpio", "Pisces" -> "Water"
            else -> "Fire"
        }
    }

    fun getModeForSign(sign: String): String {
        return when (sign.replaceFirstChar { it.uppercase() }) {
            "Aries", "Cancer", "Libra", "Capricorn" -> "Cardinal"
            "Taurus", "Leo", "Scorpio", "Aquarius" -> "Fixed"
            "Gemini", "Virgo", "Sagittarius", "Pisces" -> "Mutable"
            else -> "Cardinal"
        }
    }

    fun getRulerForSign(sign: String): String {
        return when (sign.replaceFirstChar { it.uppercase() }) {
            "Aries" -> "Mars"
            "Taurus" -> "Venus"
            "Gemini" -> "Mercury"
            "Cancer" -> "Moon"
            "Leo" -> "Sun"
            "Virgo" -> "Mercury"
            "Libra" -> "Venus"
            "Scorpio" -> "Pluto"
            "Sagittarius" -> "Jupiter"
            "Capricorn" -> "Saturn"
            "Aquarius" -> "Uranus"
            "Pisces" -> "Neptune"
            else -> "Sun"
        }
    }

    // ═════════════════════════════════════════════════════════════════════════════
    // DEFAULT DATA HELPERS
    // ═════════════════════════════════════════════════════════════════════════════

    fun getDefaultVenusSignData() = VenusSignData(
        loveLanguage = "You show love through genuine care and authentic connection.",
        attractionStyle = "You're drawn to people who are genuine, kind, and share your values.",
        relationshipNeeds = "You need trust, respect, and mutual understanding in relationships.",
        strengths = listOf("Authentic in love", "Values genuine connection", "Seeks harmony"),
        challenges = listOf("May idealize relationships", "Can be cautious opening up"),
        giftGiving = "You give thoughtful gifts that show you understand the person.",
        aesthetics = "You appreciate beauty that feels authentic and meaningful.",
        primaryStrength = "Authentic and genuine in love",
        primaryChallenge = "May need to balance idealism with reality",
        summaryPhrase = "genuinely and authentically"
    )

    fun getDefaultMarsAnalysis() = MarsAnalysis(
        marsSign = "Aries", marsHouse = 1, marsElement = "Fire",
        interpretation = "You pursue desires with natural enthusiasm and initiative.",
        desireStyle = "You pursue what you want with determination and focus.",
        passionExpression = "You express passion authentically and genuinely.",
        pursuitApproach = "You pursue relationships with sincerity and clear intentions.",
        sexualNature = "You approach intimacy with respect and mutual pleasure in mind.",
        conflictStyle = "You prefer to address issues directly and seek resolution.",
        initiativeStyle = "You take initiative when you feel confident and ready."
    )

    fun getDefaultMarsSignData() = MarsSignData(
        desireStyle = "You pursue what you want with determination and focus.",
        passionExpression = "You express passion authentically and genuinely.",
        pursuitApproach = "You pursue relationships with sincerity and clear intentions.",
        sexualNature = "You approach intimacy with respect and mutual pleasure in mind.",
        conflictStyle = "You prefer to address issues directly and seek resolution.",
        initiativeStyle = "You take initiative when you feel confident and ready.",
        strength = "Authentic pursuit of what you want",
        challenge = "May need to balance persistence with patience",
        summaryPhrase = "determined and authentic"
    )

    fun getDefaultMoonAnalysis() = MoonLoveAnalysis(
        moonSign = "Cancer", moonHouse = 4, moonElement = "Water",
        interpretation = "Your emotional nature seeks security and nurturing connections.",
        emotionalNeeds = "You need emotional security and understanding from partners.",
        securityNeeds = "You feel secure when emotionally connected and accepted.",
        nurturingStyle = "You nurture through caring actions and emotional support.",
        comfortLanguage = "Quality time, kind words, and physical comfort help you feel loved.",
        intimacyTriggers = listOf("Emotional connection", "Trust", "Shared moments")
    )

    fun getDefaultMoonLoveData() = MoonLoveData(
        emotionalNeeds = "You need emotional security and understanding from partners.",
        securityNeeds = "You feel secure when emotionally connected and accepted.",
        nurturingStyle = "You nurture through caring actions and emotional support.",
        comfortLanguage = "Quality time, kind words, and physical comfort help you feel loved.",
        intimacyTriggers = listOf("Emotional connection", "Trust", "Shared moments"),
        strength = "Adaptable emotional nature",
        challenge = "May need to develop clearer emotional boundaries",
        summaryPhrase = "balanced emotional support"
    )

    fun getDefaultHouse5Data() = House5Data(
        romanceStyle = "You approach romance with an open heart and willingness to explore.",
        datingApproach = "You enjoy varied dating experiences that help you learn about yourself and others.",
        funExpression = "You have fun through shared activities and creating happy memories.",
        creativityInLove = "You express love through creative gestures and thoughtful surprises.",
        pleasureSeeking = "You seek pleasure through connection, joy, and life's simple pleasures."
    )

    fun getDefaultHouse7Data() = House7Data(
        partnershipStyle = "You seek balanced partnerships based on mutual respect and shared goals.",
        commitmentApproach = "You commit thoughtfully, valuing stability and genuine connection.",
        idealPartnerTraits = "Someone who complements your strengths and shares your core values.",
        relationshipDynamics = "Balanced give-and-take with room for individual growth.",
        marriageIndications = "Marriage potential depends on finding the right partner who supports your growth."
    )

    fun getDefaultLoveStyleProfile() = LoveStyleProfileData(
        description = "You approach love with a unique, balanced style that blends different elements of romance.",
        idealDate = "A comfortable setting where you can be yourself and connect authentically.",
        flirtingStyle = "Warm and genuine, showing interest through authentic conversation.",
        relationshipPace = "Steady",
        commitmentReadiness = "You commit when you find someone who truly understands and accepts you."
    )

    // ═════════════════════════════════════════════════════════════════════════════
    // INTERPRETATION HELPERS - House 8
    // ═════════════════════════════════════════════════════════════════════════════

    fun getIntimacyDepthForSign(sign: String): String {
        return when (getElementForSign(sign)) {
            "Water" -> "You seek deep, transformative emotional intimacy"
            "Fire" -> "You approach intimacy with passion and enthusiasm"
            "Earth" -> "You build intimacy slowly through physical trust"
            "Air" -> "You connect through mental intimacy and communication"
            else -> "You have a balanced approach to intimacy"
        }
    }

    fun getTransformationStyleForSign(sign: String): String {
        return when (sign.replaceFirstChar { it.uppercase() }) {
            "Scorpio", "Pluto" -> "Intense and complete transformation through crisis"
            "Taurus" -> "Slow, steady evolution of shared resources"
            "Leo" -> "Dramatic transformation through creative rebirth"
            else -> "Steady growth through shared experiences"
        }
    }

    fun getSharedResourcesForSign(sign: String): String {
        return when (getElementForSign(sign)) {
            "Earth" -> "Practical approach to shared finances and assets"
            "Water" -> "Emotional approach to shared resources and intimacy"
            "Fire" -> "Generous but independent with shared resources"
            "Air" -> "Intellectual approach to resource sharing agreements"
            else -> "Balanced approach to shared resources"
        }
    }

    fun getEmotionalBondingForSign(sign: String): String {
        return when (sign.replaceFirstChar { it.uppercase() }) {
            "Cancer", "Scorpio", "Pisces" -> "Deep emotional fusion with partners"
            "Taurus", "Virgo", "Capricorn" -> "Practical loyalty and steady bonding"
            "Aries", "Leo", "Sagittarius" -> "Passionate but independent bonding"
            else -> "Mental connection alongside emotional bonds"
        }
    }

    fun getCrisisHandlingForSign(sign: String): String {
        return when (sign.replaceFirstChar { it.uppercase() }) {
            "Scorpio" -> "Thrives in crisis, transforms through intensity"
            "Capricorn" -> "Handles crisis with practical control"
            "Cancer" -> "Needs emotional support during crisis"
            "Aries" -> "Confronts crisis directly and quickly"
            else -> "Adapts to crisis with available resources"
        }
    }

    // ═════════════════════════════════════════════════════════════════════════════
    // INTERPRETATION HELPERS - Juno
    // ═════════════════════════════════════════════════════════════════════════════

    fun getCommitmentStyleForSign(sign: String): String {
        return when (sign.replaceFirstChar { it.uppercase() }) {
            "Taurus", "Cancer", "Capricorn" -> "deep commitment for security and building"
            "Aries", "Sagittarius", "Aquarius" -> "freedom within commitment"
            "Leo", "Libra" -> "proud, loyal partnership commitment"
            else -> "intellectual commitment with mental connection"
        }
    }

    fun getSoulMateIndicatorsForSign(sign: String): String {
        return "Look for partners with ${getElementForSign(sign)} element qualities that complement your Venus expression"
    }

    fun getCommitmentNeedsForSign(sign: String): String {
        return when (getElementForSign(sign)) {
            "Water" -> "Emotional security and deep bonding"
            "Earth" -> "Practical stability and loyalty"
            "Fire" -> "Passion and continued excitement"
            "Air" -> "Mental connection and friendship"
            else -> "Balanced partnership with growth"
        }
    }

    fun getMarriagePotentialForSign(sign: String): String {
        return when (sign.replaceFirstChar { it.uppercase() }) {
            "Cancer", "Libra", "Taurus", "Capricorn" -> "Strong marriage potential with lasting commitment"
            "Aries", "Sagittarius", "Aquarius" -> "Marriage works best with freedom and friendship foundation"
            "Leo", "Scorpio" -> "Intense, transformative marriage potential"
            else -> "Marriage success depends on mental and practical compatibility"
        }
    }

    fun getPartnerCharacteristicsForSign(sign: String): String {
        return "Partners with ${getElementForSign(sign).lowercase()} qualities help you feel most committed"
    }

    // ═════════════════════════════════════════════════════════════════════════════
    // INTERPRETATION HELPERS - Eros
    // ═════════════════════════════════════════════════════════════════════════════

    fun getEroticNatureForSign(sign: String): String {
        return when (getElementForSign(sign)) {
            "Fire" -> "Passionate and enthusiastic expression of desire"
            "Earth" -> "Sensual and physical approach to passion"
            "Air" -> "Mental stimulation enhances physical connection"
            "Water" -> "Emotional depth transforms physical intimacy"
            else -> "Balanced approach to passion"
        }
    }

    fun getTurnOnsForSign(sign: String): String {
        return when (sign.replaceFirstChar { it.uppercase() }) {
            "Aries" -> "Confidence, directness, and physical vitality"
            "Taurus" -> "Sensuality, patience, and physical comfort"
            "Gemini" -> "Intelligence, wit, and variety"
            "Cancer" -> "Emotional safety and nurturing care"
            "Leo" -> "Admiration, drama, and attention"
            "Virgo" -> "Competence, health, and helpfulness"
            "Libra" -> "Beauty, romance, and partnership"
            "Scorpio" -> "Mystery, intensity, and emotional depth"
            "Sagittarius" -> "Adventure, honesty, and freedom"
            "Capricorn" -> "Ambition, maturity, and control"
            "Aquarius" -> "Uniqueness, intellect, and experimentation"
            "Pisces" -> "Artistry, spirituality, and empathy"
            else -> "Authentic connection and mutual respect"
        }
    }

    fun getSeductionStyleForSign(sign: String): String {
        return when (sign.replaceFirstChar { it.uppercase() }) {
            "Aries" -> "Bold and direct pursuit"
            "Taurus" -> "Slow, sensual courtship"
            "Gemini" -> "Witty conversation and mental games"
            "Cancer" -> "Emotional nurturing and protective care"
            "Leo" -> "Grand romantic gestures"
            "Virgo" -> "Helpful attention to detail"
            "Libra" -> "Charming diplomacy and beauty"
            "Scorpio" -> "Intense, magnetic mystery"
            "Sagittarius" -> "Adventurous invitation to explore"
            "Capricorn" -> "Strategic, patient climbing toward goal"
            "Aquarius" -> "Unconventional friendship approach"
            "Pisces" -> "Romantic fantasy and artistic expression"
            else -> "Authentic connection"
        }
    }

    fun getPassionTriggersForSign(sign: String): String {
        return "Your passion is ignited by ${getTurnOnsForSign(sign).lowercase()}"
    }

    // ═════════════════════════════════════════════════════════════════════════════
    // INTERPRETATION HELPERS - Descendant
    // ═════════════════════════════════════════════════════════════════════════════

    fun getPartnerProjectionForSign(sign: String): String {
        return "You tend to attract or seek partners with ${sign} qualities - ${getElementForSign(sign).lowercase()} energy that complements you"
    }

    fun getRelationshipApproachForSign(sign: String): String {
        return LoveEmotionalConstants.HOUSE7_INTERPRETATIONS[sign.replaceFirstChar { it.uppercase() }]?.partnershipStyle
            ?: "You approach relationships with ${getElementForSign(sign).lowercase()} qualities"
    }

    fun getShadowIntegrationForSign(sign: String): String {
        return "Integrating ${sign} qualities helps you achieve relationship balance"
    }

    fun getOthersFirstImpressionForSign(sign: String): String {
        return "Others may first see you as ${getElementForSign(sign).lowercase()} - ${getModeForSign(sign).lowercase()} in your approach"
    }
}
