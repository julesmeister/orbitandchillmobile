package com.julesmeister.orbitandchill.service.love

import android.util.Log
import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * House Analyses - Relationship houses (5, 7, 8)
 */
internal object LoveHouseCalculator {

    fun analyzeHouse5(chartData: NatalChartData): House5Analysis {
        val house5 = chartData.houses.find { it.number == 5 }
        val rawSign = house5?.sign ?: "Leo"
        val sign = rawSign.replaceFirstChar { it.uppercase() }
        Log.d("LoveHouseCalculator", "House5 raw: '$rawSign', capitalized: '$sign'")

        val element = LoveCalculatorUtils.getElementForSign(sign)
        val planets = LoveCalculatorUtils.getPlanetsInHouse(5, chartData)
        val ruler = LoveCalculatorUtils.getRulerForSign(sign)

        val house5Const = LoveEmotionalConstants.HOUSE5_INTERPRETATIONS
        val house5Data = house5Const[sign] ?: LoveCalculatorUtils.getDefaultHouse5Data()
        Log.d("LoveHouseCalculator", "House5 data is default: ${house5Data === LoveCalculatorUtils.getDefaultHouse5Data()}")

        // NEW: Calculate deep 5th house analysis
        val deepAnalysis = calculateDeepHouse5Analysis(sign, element, planets, ruler, chartData)

        return House5Analysis(
            sign = sign,
            element = element,
            planetsInHouse = planets,
            rulerPlanet = ruler,
            interpretation = "Your 5th house in $sign shows how you experience romance, pleasure, creativity, and joy.",
            romanceStyle = house5Data.romanceStyle,
            datingApproach = house5Data.datingApproach,
            funExpression = house5Data.funExpression,
            creativityInLove = house5Data.creativityInLove,
            pleasureSeeking = house5Data.pleasureSeeking,
            deepAnalysis = deepAnalysis
        )
    }

    fun analyzeHouse7(chartData: NatalChartData): House7Analysis {
        val house7 = chartData.houses.find { it.number == 7 }
        val rawSign = house7?.sign ?: "Libra"
        val sign = rawSign.replaceFirstChar { it.uppercase() }
        Log.d("LoveHouseCalculator", "House7 raw: '$rawSign', capitalized: '$sign'")

        val element = LoveCalculatorUtils.getElementForSign(sign)
        val planets = LoveCalculatorUtils.getPlanetsInHouse(7, chartData)
        val ruler = LoveCalculatorUtils.getRulerForSign(sign)

        val house7Const = LoveEmotionalConstants.HOUSE7_INTERPRETATIONS
        val house7Data = house7Const[sign] ?: LoveCalculatorUtils.getDefaultHouse7Data()
        Log.d("LoveHouseCalculator", "House7 data is default: ${house7Data === LoveCalculatorUtils.getDefaultHouse7Data()}")

        return House7Analysis(
            sign = sign,
            element = element,
            planetsInHouse = planets,
            rulerPlanet = ruler,
            interpretation = "Your 7th house in $sign reveals your approach to committed partnerships.",
            partnershipStyle = house7Data.partnershipStyle,
            commitmentApproach = house7Data.commitmentApproach,
            idealPartnerTraits = house7Data.idealPartnerTraits,
            relationshipDynamics = house7Data.relationshipDynamics,
            marriageIndications = house7Data.marriageIndications
        )
    }

    fun analyzeHouse8(chartData: NatalChartData): House8Analysis {
        val house8 = chartData.houses.find { it.number == 8 }
        val sign = (house8?.sign ?: "Scorpio").replaceFirstChar { it.uppercase() }
        val element = LoveCalculatorUtils.getElementForSign(sign)
        val planets = LoveCalculatorUtils.getPlanetsInHouse(8, chartData)
        val ruler = LoveCalculatorUtils.getRulerForSign(sign)

        return House8Analysis(
            sign = sign,
            element = element,
            planetsInHouse = planets,
            rulerPlanet = ruler,
            interpretation = "Your 8th house in $sign shows how you handle intimacy and deep bonding.",
            intimacyDepth = LoveCalculatorUtils.getIntimacyDepthForSign(sign),
            transformationStyle = LoveCalculatorUtils.getTransformationStyleForSign(sign),
            sharedResources = LoveCalculatorUtils.getSharedResourcesForSign(sign),
            emotionalBonding = LoveCalculatorUtils.getEmotionalBondingForSign(sign),
            crisisHandling = LoveCalculatorUtils.getCrisisHandlingForSign(sign)
        )
    }

    /**
     * Calculate deep 5th house analysis
     * Source: The Fifth House in Astrology Significations.log
     */
    private fun calculateDeepHouse5Analysis(
        sign: String,
        element: String,
        planets: List<String>,
        ruler: String,
        chartData: NatalChartData
    ): House5DeepAnalysis {

        // Children indicators based on sign and planets
        val childrenIndicator = calculateChildrenIndicator(sign, planets, ruler)

        // Sexuality based on sign element and planets present
        val sexualNature = calculateSexualNature(sign, element, planets)

        // Creativity talents based on sign
        val creativeTalents = calculateCreativeTalents(sign, planets)

        // Good fortune areas
        val goodFortuneAreas = calculateGoodFortuneAreas(sign, planets, ruler)

        // Venus joy manifestations
        val venusJoyManifestations = calculateVenusJoyManifestations(sign, planets)

        return House5DeepAnalysis(
            childrenIndicator = childrenIndicator,
            parentingStyle = calculateParentingStyle(sign, element),
            fertilityBlessings = calculateFertilityBlessings(sign, planets),

            sexualNature = sexualNature,
            intimacyApproach = calculateIntimacyApproach(sign, element, planets),
            pleasureCapacity = calculatePleasureCapacity(sign, element, planets),

            creativeTalents = creativeTalents,
            artisticExpression = calculateArtisticExpression(sign, planets),
            hobbyInterests = calculateHobbyInterests(sign, element),

            goodFortuneAreas = goodFortuneAreas,
            blessingsIndicator = calculateBlessingsIndicator(sign, planets, ruler),
            auspiciousTiming = calculateAuspiciousTiming(sign),

            friendshipStyle = calculateFriendshipStyle(sign, element),
            socialEnjoyment = calculateSocialEnjoyment(sign, element),

            venusJoyManifestations = venusJoyManifestations,
            beautyAppreciation = calculateBeautyAppreciation(sign, element),
            joyCapacity = calculateJoyCapacity(sign, element, planets)
        )
    }

    private fun calculateChildrenIndicator(sign: String, planets: List<String>, ruler: String): ChildrenIndicator {
        // Signs that favor children
        val fertileSigns = listOf("Cancer", "Scorpio", "Pisces", "Taurus", "Libra")
        val challengingSigns = listOf("Virgo", "Gemini", "Aquarius")

        val hasJupiter = planets.any { it.equals("Jupiter", ignoreCase = true) }
        val hasVenus = planets.any { it.equals("Venus", ignoreCase = true) }
        val hasSaturn = planets.any { it.equals("Saturn", ignoreCase = true) }

        val likelihood = when {
            sign in fertileSigns && (hasJupiter || hasVenus) -> "High"
            sign in challengingSigns || hasSaturn -> "Delayed"
            sign in fertileSigns -> "Moderate"
            else -> "Moderate"
        }

        val numberTendency = when {
            hasJupiter && sign in fertileSigns -> "Several children possible"
            hasSaturn -> "Fewer children or later in life"
            sign in listOf("Gemini", "Virgo") -> "Smaller family likely"
            else -> "Moderate number"
        }

        val timingIndicator = when {
            hasSaturn -> "Children may come later (after 30)"
            hasJupiter -> "Favorable timing for children"
            else -> "Standard timing"
        }

        return ChildrenIndicator(
            hasStrongIndicator = sign in fertileSigns || hasJupiter || hasVenus,
            likelihood = likelihood,
            numberTendency = numberTendency,
            timingIndicator = timingIndicator,
            description = buildChildrenDescription(sign, likelihood, hasJupiter, hasSaturn)
        )
    }

    private fun buildChildrenDescription(sign: String, likelihood: String, hasJupiter: Boolean, hasSaturn: Boolean): String {
        return when (likelihood) {
            "High" -> "Your 5th house suggests strong indicators for children. This is a fertile placement that often indicates joy through parenting and family creation."
            "Delayed" -> "Children may come later in life or require more patience. Saturn's influence suggests maturity and readiness are key factors."
            "Moderate" -> "Standard indications for children. Family planning may require some attention but generally favorable."
            else -> "Children and fertility are areas where conscious attention can support positive outcomes."
        }
    }

    private fun calculateSexualNature(sign: String, element: String, planets: List<String>): String {
        return when (element) {
            "Fire" -> "Passionate and spontaneous in intimacy. You express desire directly and with enthusiasm."
            "Earth" -> "Sensual and tactile, appreciating physical connection deeply. Slow and steady approach."
            "Air" -> "Mental stimulation is key. You enjoy variety and intellectual connection in intimate settings."
            "Water" -> "Deeply emotional and intuitive. Intimacy is about soul connection and emotional merging."
            else -> "Your sexuality is expressed through your unique personal style."
        }
    }

    private fun calculateIntimacyApproach(sign: String, element: String, planets: List<String>): String {
        val hasMars = planets.any { it.equals("Mars", ignoreCase = true) }
        val hasVenus = planets.any { it.equals("Venus", ignoreCase = true) }

        return when {
            hasMars && hasVenus -> "Balanced approach combining passion and romance"
            hasMars -> "Direct and assertive in pursuing desires"
            hasVenus -> "Romantic and pleasure-focused approach"
            element == "Fire" -> "Passionate and spontaneous"
            element == "Water" -> "Deeply emotional and bonding-focused"
            else -> "Approach varies based on context and connection"
        }
    }

    private fun calculatePleasureCapacity(sign: String, element: String, planets: List<String>): String {
        val hasVenus = planets.any { it.equals("Venus", ignoreCase = true) }
        val hasJupiter = planets.any { it.equals("Jupiter", ignoreCase = true) }

        return when {
            hasVenus && hasJupiter -> "Exceptional capacity for joy and pleasure - true Venus joy manifestation"
            hasVenus -> "Strong ability to experience and share pleasure"
            hasJupiter -> "Expansive joy and generous pleasure-sharing"
            element == "Fire" || element == "Water" -> "High emotional and passionate pleasure capacity"
            else -> "Good capacity for enjoyment with mindful attention"
        }
    }

    private fun calculateCreativeTalents(sign: String, planets: List<String>): List<String> {
        val talents = mutableListOf<String>()

        when (sign) {
            "Leo" -> talents.addAll(listOf("Performance", "Drama", "Creative leadership"))
            "Pisces" -> talents.addAll(listOf("Music", "Poetry", "Spiritual arts"))
            "Libra" -> talents.addAll(listOf("Visual arts", "Design", "Aesthetic curation"))
            "Gemini" -> talents.addAll(listOf("Writing", "Communication arts", "Multimedia"))
            "Taurus" -> talents.addAll(listOf("Sculpture", "Crafts", "Culinary arts"))
            "Virgo" -> talents.addAll(listOf("Technical arts", "Editing", "Detailed crafts"))
            "Scorpio" -> talents.addAll(listOf("Transformative arts", "Psychological writing", "Deep performance"))
            "Sagittarius" -> talents.addAll(listOf("Storytelling", "Teaching", "Adventure media"))
            "Aquarius" -> talents.addAll(listOf("Digital arts", "Innovation", "Community art"))
            "Capricorn" -> talents.addAll(listOf("Architecture", "Traditional crafts", "Professional art"))
            "Aries" -> talents.addAll(listOf("Athletic performance", "Competitive arts", "Bold expression"))
            "Cancer" -> talents.addAll(listOf("Nurturing arts", "Home crafts", "Emotional expression"))
        }

        // Add planetary influences
        if (planets.any { it.equals("Venus", ignoreCase = true) }) {
            talents.add("Fine arts and beauty creation")
        }
        if (planets.any { it.equals("Mercury", ignoreCase = true) }) {
            talents.add("Writing and communication")
        }
        if (planets.any { it.equals("Jupiter", ignoreCase = true) }) {
            talents.add("Teaching and expansive creativity")
        }

        return talents
    }

    private fun calculateArtisticExpression(sign: String, planets: List<String>): String {
        val hasVenus = planets.any { it.equals("Venus", ignoreCase = true) }

        return if (hasVenus) {
            "With Venus in your 5th house, artistic expression comes naturally. You create beauty effortlessly and enjoy aesthetic pursuits."
        } else {
            "Your artistic expression is channeled through ${sign.lowercase()} qualities - " + when (sign) {
                "Leo" -> "dramatic and attention-catching"
                "Pisces" -> "flowing and imaginative"
                "Taurus" -> "tactile and sensual"
                else -> "unique to your personal style"
            }
        }
    }

    private fun calculateHobbyInterests(sign: String, element: String): String {
        return when (element) {
            "Fire" -> "Active hobbies, sports, competitive games, and anything that gets your energy moving"
            "Earth" -> "Gardening, crafts, cooking, and hands-on creative projects"
            "Air" -> "Social games, puzzles, reading, and intellectual hobbies"
            "Water" -> "Water activities, emotional processing through art, and nurturing hobbies"
            else -> "Varied interests that bring personal joy"
        }
    }

    private fun calculateGoodFortuneAreas(sign: String, planets: List<String>, ruler: String): List<String> {
        val areas = mutableListOf("Romance", "Creative projects")

        if (planets.any { it.equals("Jupiter", ignoreCase = true) }) {
            areas.addAll(listOf("Speculation", "Investments", "Travel for pleasure"))
        }
        if (planets.any { it.equals("Venus", ignoreCase = true) }) {
            areas.addAll(listOf("Artistic ventures", "Beauty-related pursuits"))
        }

        areas.add("Children and family creation")
        areas.add("Personal joy and fulfillment")

        return areas
    }

    private fun calculateBlessingsIndicator(sign: String, planets: List<String>, ruler: String): String {
        val beneficialPlanets = planets.filter {
            it.equals("Venus", ignoreCase = true) ||
            it.equals("Jupiter", ignoreCase = true) ||
            it.equals("Sun", ignoreCase = true)
        }

        return when {
            beneficialPlanets.size >= 2 -> "Highly auspicious placement - multiple blessings indicated"
            beneficialPlanets.isNotEmpty() -> "Favorable indications for good fortune"
            planets.any { it.equals("Saturn", ignoreCase = true) } -> "Fortune comes through patience and maturity"
            else -> "Standard good fortune potential - engage actively with 5th house topics"
        }
    }

    private fun calculateAuspiciousTiming(sign: String): String {
        return when (sign) {
            "Leo", "Aries", "Sagittarius" -> "Summer months and when the Sun is prominent"
            "Taurus", "Virgo", "Capricorn" -> "Late summer and harvest seasons"
            "Gemini", "Libra", "Aquarius" -> "Spring and social seasons"
            "Cancer", "Scorpio", "Pisces" -> "Water-oriented timing, emotional flows"
            else -> "When Venus transits your 5th house"
        }
    }

    private fun calculateParentingStyle(sign: String, element: String): String {
        return when (element) {
            "Fire" -> "Energetic and playful parent who encourages children's independence and confidence"
            "Earth" -> "Practical and supportive parent focused on stability and tangible care"
            "Air" -> "Intellectually stimulating parent who encourages curiosity and communication"
            "Water" -> "Nurturing and emotionally attuned parent with deep bonding capacity"
            else -> "Parenting style reflects your unique personal approach to nurturing"
        }
    }

    private fun calculateFertilityBlessings(sign: String, planets: List<String>): String {
        val hasJupiter = planets.any { it.equals("Jupiter", ignoreCase = true) }
        val hasVenus = planets.any { it.equals("Venus", ignoreCase = true) }

        return when {
            hasJupiter && hasVenus -> "Exceptional fertility blessings with Jupiter and Venus influence"
            hasJupiter -> "Jupiter expands fertility potential and brings blessings to family creation"
            hasVenus -> "Venus brings grace and pleasure to the fertility journey"
            else -> "Fertility supported through attention to 5th house matters of joy and creativity"
        }
    }

    private fun calculateFriendshipStyle(sign: String, element: String): String {
        return when (element) {
            "Fire" -> "Outgoing and enthusiastic with friends, organizing activities and fun"
            "Earth" -> "Loyal and dependable friend who creates stable, lasting bonds"
            "Air" -> "Socially versatile friend who enjoys variety and intellectual exchange"
            "Water" -> "Deeply loyal and emotionally supportive friend with intimate connections"
            else -> "Friendships based on shared enjoyment and mutual pleasure"
        }
    }

    private fun calculateSocialEnjoyment(sign: String, element: String): String {
        return when (element) {
            "Fire" -> "Thrives in lively, energetic social settings with lots of activity"
            "Earth" -> "Enjoys comfortable, grounded social gatherings with good food and atmosphere"
            "Air" -> "Loves social variety, conversation, and intellectual exchange"
            "Water" -> "Prefers intimate, meaningful social connections with emotional depth"
            else -> "Social enjoyment through shared creative or pleasurable activities"
        }
    }

    private fun calculateVenusJoyManifestations(sign: String, planets: List<String>): List<String> {
        val manifestations = mutableListOf<String>()

        manifestations.add("Beauty and aesthetic appreciation")
        manifestations.add("Pleasure and enjoyment capacity")
        manifestations.add("Creative expression and arts")

        if (planets.any { it.equals("Venus", ignoreCase = true) }) {
            manifestations.add("Enhanced Venusian gifts - charm, grace, artistic talent")
        }

        manifestations.add("Laughter and merriment")
        manifestations.add("Love and companionship")
        manifestations.add("Music and sweet sounds")

        return manifestations
    }

    private fun calculateBeautyAppreciation(sign: String, element: String): String {
        return when (element) {
            "Fire" -> "Appreciates bold, dramatic beauty and attention-catching aesthetics"
            "Earth" -> "Values natural beauty, tactile quality, and enduring craftsmanship"
            "Air" -> "Enjoys intellectual beauty, symmetry, and conceptual aesthetics"
            "Water" -> "Drawn to emotional beauty, flowing forms, and soulful expression"
            else -> "Appreciates beauty in its many forms, particularly in creative contexts"
        }
    }

    private fun calculateJoyCapacity(sign: String, element: String, planets: List<String>): String {
        val hasVenus = planets.any { it.equals("Venus", ignoreCase = true) }
        val hasJupiter = planets.any { it.equals("Jupiter", ignoreCase = true) }

        return when {
            hasVenus && hasJupiter -> "Exceptional joy capacity - Venus rejoices in her natural home with Jupiter's expansion"
            hasVenus -> "Strong capacity for joy, pleasure, and happiness in life"
            hasJupiter -> "Expansive joy that grows and brings blessings to others"
            else -> "Good joy capacity activated through engaging with creative and pleasurable activities"
        }
    }
}
