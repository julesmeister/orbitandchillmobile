package com.julesmeister.orbitandchill.ui.components

/**
 * Calculate transit aspect score based on aspect type, orb, and applying/separating status
 */
fun calculateTransitAspectScore(aspectType: String, orb: Double, applying: Boolean): Int {
    // Base score by aspect type
    val baseScore = when (aspectType.lowercase()) {
        "trine" -> 8
        "sextile" -> 5
        "conjunction" -> 0  // Neutral - can be harmonious or challenging depending on planets
        "square" -> -6
        "opposition" -> -7
        "quincunx" -> -3
        "semisextile" -> 2
        "semisquare" -> -2
        "sesquisquare" -> -3
        else -> 0
    }

    // Orb multiplier: tighter orb = more significant
    val orbMultiplier = when {
        orb < 1.0 -> 1.5  // Very tight orb
        orb < 3.0 -> 1.2  // Tight orb
        orb < 6.0 -> 1.0  // Moderate orb
        else -> 0.7       // Wide orb
    }

    // Applying bonus: aspects building toward exact are stronger
    val applyingBonus = if (applying) 1.2 else 0.9

    return (baseScore * orbMultiplier * applyingBonus).toInt()
}

/**
 * Get personality traits that are temporarily influenced by a transit
 * These describe the energies being activated during the transit period
 */
fun getTransitPersonalityTraits(transitPlanet: String, natalPlanet: String, aspectType: String): List<String> {
    val tp = transitPlanet.lowercase()
    val np = natalPlanet.lowercase()
    val aspect = aspectType.lowercase()

    // Transit-specific traits describe temporary states/energies
    return when {
        // Jupiter transits - expansion and growth
        tp == "jupiter" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Optimistic", "Expansive", "Fortunate", "Growing", "Confident", "Generous")
        tp == "jupiter" && aspect in listOf("square", "opposition") ->
            listOf("Overconfident", "Excessive", "Restless", "Scattered", "Wasteful", "Overindulgent")

        // Saturn transits - discipline and lessons
        tp == "saturn" && aspect in listOf("conjunction", "square", "opposition") ->
            listOf("Restricted", "Disciplined", "Serious", "Tested", "Mature", "Responsible")
        tp == "saturn" && aspect in listOf("trine", "sextile") ->
            listOf("Structured", "Patient", "Reliable", "Grounded", "Practical", "Steady")

        // Uranus transits - change and awakening
        tp == "uranus" && aspect in listOf("conjunction", "square", "opposition") ->
            listOf("Restless", "Revolutionary", "Unpredictable", "Innovative", "Free", "Awakening")
        tp == "uranus" && aspect in listOf("trine", "sextile") ->
            listOf("Original", "Progressive", "Inventive", "Unique", "Insightful", "Creative")

        // Neptune transits - spirituality and dissolution
        tp == "neptune" && aspect in listOf("conjunction", "square", "opposition") ->
            listOf("Confused", "Idealistic", "Escapist", "Sensitive", "Dreamy", "Compassionate")
        tp == "neptune" && aspect in listOf("trine", "sextile") ->
            listOf("Inspired", "Spiritual", "Artistic", "Intuitive", "Empathic", "Transcendent")

        // Pluto transits - transformation and power
        tp == "pluto" && aspect in listOf("conjunction", "square", "opposition") ->
            listOf("Intense", "Transforming", "Obsessive", "Powerful", "Confronting", "Releasing")
        tp == "pluto" && aspect in listOf("trine", "sextile") ->
            listOf("Empowered", "Regenerating", "Insightful", "Deep", "Resilient", "Healing")

        // Mars transits - energy and action
        tp == "mars" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Energetic", "Assertive", "Motivated", "Active", "Courageous", "Dynamic")
        tp == "mars" && aspect in listOf("square", "opposition") ->
            listOf("Angry", "Impulsive", "Aggressive", "Impatient", "Frustrated", "Reckless")

        // Venus transits - love and harmony
        tp == "venus" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Loving", "Harmonious", "Attractive", "Sociable", "Pleasant", "Peaceful")
        tp == "venus" && aspect in listOf("square", "opposition") ->
            listOf("Indulgent", "Lazy", "Compromising", "Indecisive", "Vain", "Materialistic")

        // Mercury transits - communication and thinking
        tp == "mercury" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Articulate", "Quick-witted", "Curious", "Communicative", "Clear", "Clever")
        tp == "mercury" && aspect in listOf("square", "opposition") ->
            listOf("Scattered", "Nervous", "Critical", "Argumentative", "Restless", "Overthinking")

        // Sun transits - vitality and identity
        tp == "sun" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Vital", "Confident", "Radiant", "Creative", "Expressive", "Strong")
        tp == "sun" && aspect in listOf("square", "opposition") ->
            listOf("Challenged", "Proud", "Conflicted", "Driven", "Tested", "Aware")

        // Moon transits - emotions and instincts
        tp == "moon" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Nurturing", "Sensitive", "Emotional", "Caring", "Intuitive", "Protective")
        tp == "moon" && aspect in listOf("square", "opposition") ->
            listOf("Moody", "Reactive", "Defensive", "Insecure", "Nostalgic", "Fluctuating")

        // Default: use natal aspect traits as a fallback
        else -> getPersonalityTraits(np, tp, aspect)
    }
}
