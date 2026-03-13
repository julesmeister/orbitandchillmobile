package com.julesmeister.orbitandchill.ui.components.aspectdialog

/**
 * Provides personality trait keywords based on planet pair and aspect type.
 * Used by AspectInfoDialog and TransitAspectDialog.
 */
fun getPersonalityTraits(planet1: String, planet2: String, aspectType: String): List<String> {
    val p1 = planet1.lowercase()
    val p2 = planet2.lowercase()
    val aspect = aspectType.lowercase()

    // Sun aspects - identity and ego traits
    if ((p1 == "sun" || p2 == "sun")) {
        return when {
            aspect == "conjunction" -> listOf("Confident", "Intense", "Focused", "Powerful")
            aspect == "opposition" -> listOf("Conflicted", "Aware", "Balanced", "Diplomatic")
            aspect == "trine" -> listOf("Creative", "Expressive", "Natural", "Gifted")
            aspect == "square" -> listOf("Driven", "Ambitious", "Restless", "Determined")
            aspect == "sextile" -> listOf("Talented", "Versatile", "Opportunistic", "Skillful")
            else -> listOf("Proud", "Vital", "Radiant")
        }
    }

    // Moon aspects - emotional and nurturing traits
    if ((p1 == "moon" || p2 == "moon")) {
        return when {
            aspect == "conjunction" -> listOf("Emotional", "Sensitive", "Intuitive", "Nurturing")
            aspect == "opposition" -> listOf("Moody", "Reflective", "Empathetic", "Understanding")
            aspect == "trine" -> listOf("Caring", "Gentle", "Peaceful", "Harmonious")
            aspect == "square" -> listOf("Reactive", "Protective", "Defensive", "Guarded")
            aspect == "sextile" -> listOf("Supportive", "Compassionate", "Receptive", "Kind")
            else -> listOf("Feeling", "Responsive", "Tender")
        }
    }

    // Mercury aspects - mental and communication traits
    if ((p1 == "mercury" || p2 == "mercury")) {
        return when {
            aspect == "conjunction" -> listOf("Articulate", "Quick-witted", "Analytical", "Curious")
            aspect == "opposition" -> listOf("Debating", "Questioning", "Objective", "Fair-minded")
            aspect == "trine" -> listOf("Eloquent", "Intelligent", "Logical", "Clear")
            aspect == "square" -> listOf("Argumentative", "Critical", "Sharp", "Restless")
            aspect == "sextile" -> listOf("Clever", "Adaptable", "Communicative", "Resourceful")
            else -> listOf("Talkative", "Thoughtful", "Inquisitive")
        }
    }

    // Venus aspects - love and values traits
    if ((p1 == "venus" || p2 == "venus")) {
        return when {
            aspect == "conjunction" -> listOf("Affectionate", "Charming", "Loving", "Attractive")
            aspect == "opposition" -> listOf("Compromising", "Indecisive", "Romantic", "Cooperative")
            aspect == "trine" -> listOf("Graceful", "Artistic", "Pleasant", "Harmonious")
            aspect == "square" -> listOf("Indulgent", "Lazy", "Pleasure-seeking", "Materialistic")
            aspect == "sextile" -> listOf("Sociable", "Diplomatic", "Tasteful", "Friendly")
            else -> listOf("Agreeable", "Beautiful", "Peaceful")
        }
    }

    // Mars aspects - action and drive traits
    if ((p1 == "mars" || p2 == "mars")) {
        return when {
            aspect == "conjunction" -> listOf("Aggressive", "Bold", "Courageous", "Energetic")
            aspect == "opposition" -> listOf("Competitive", "Confrontational", "Assertive", "Challenging")
            aspect == "trine" -> listOf("Active", "Athletic", "Dynamic", "Motivated")
            aspect == "square" -> listOf("Impulsive", "Angry", "Impatient", "Reckless")
            aspect == "sextile" -> listOf("Productive", "Proactive", "Enterprising", "Vigorous")
            else -> listOf("Passionate", "Strong", "Direct")
        }
    }

    // Jupiter aspects - growth and wisdom traits
    if ((p1 == "jupiter" || p2 == "jupiter")) {
        return when {
            aspect == "conjunction" -> listOf("Optimistic", "Generous", "Expansive", "Lucky")
            aspect == "opposition" -> listOf("Overconfident", "Excessive", "Philosophical", "Broad-minded")
            aspect == "trine" -> listOf("Fortunate", "Wise", "Joyful", "Benevolent")
            aspect == "square" -> listOf("Extravagant", "Wasteful", "Arrogant", "Overindulgent")
            aspect == "sextile" -> listOf("Hopeful", "Enthusiastic", "Growing", "Prosperous")
            else -> listOf("Abundant", "Faithful", "Jovial")
        }
    }

    // Saturn aspects - discipline and responsibility traits
    if ((p1 == "saturn" || p2 == "saturn")) {
        return when {
            aspect == "conjunction" -> listOf("Disciplined", "Responsible", "Serious", "Mature")
            aspect == "opposition" -> listOf("Burdened", "Restricted", "Dutiful", "Committed")
            aspect == "trine" -> listOf("Reliable", "Patient", "Structured", "Steady")
            aspect == "square" -> listOf("Pessimistic", "Inhibited", "Fearful", "Limited")
            aspect == "sextile" -> listOf("Practical", "Organized", "Prudent", "Methodical")
            else -> listOf("Cautious", "Hardworking", "Enduring")
        }
    }

    // Uranus aspects - individuality and change traits
    if ((p1 == "uranus" || p2 == "uranus")) {
        return when {
            aspect == "conjunction" -> listOf("Eccentric", "Revolutionary", "Innovative", "Original")
            aspect == "opposition" -> listOf("Rebellious", "Unpredictable", "Independent", "Unconventional")
            aspect == "trine" -> listOf("Inventive", "Progressive", "Unique", "Insightful")
            aspect == "square" -> listOf("Erratic", "Unstable", "Disruptive", "Radical")
            aspect == "sextile" -> listOf("Creative", "Forward-thinking", "Experimental", "Clever")
            else -> listOf("Individualistic", "Free-spirited", "Awakened")
        }
    }

    // Neptune aspects - spirituality and dreams traits
    if ((p1 == "neptune" || p2 == "neptune")) {
        return when {
            aspect == "conjunction" -> listOf("Mystical", "Imaginative", "Idealistic", "Compassionate")
            aspect == "opposition" -> listOf("Confused", "Deceptive", "Illusory", "Escapist")
            aspect == "trine" -> listOf("Spiritual", "Artistic", "Empathic", "Transcendent")
            aspect == "square" -> listOf("Delusional", "Addictive", "Unrealistic", "Lost")
            aspect == "sextile" -> listOf("Inspired", "Intuitive", "Creative", "Gentle")
            else -> listOf("Dreamy", "Sensitive", "Visionary")
        }
    }

    // Pluto aspects - transformation and power traits
    if ((p1 == "pluto" || p2 == "pluto")) {
        return when {
            aspect == "conjunction" -> listOf("Intense", "Transformative", "Powerful", "Magnetic")
            aspect == "opposition" -> listOf("Controlling", "Obsessive", "Confronting", "Compulsive")
            aspect == "trine" -> listOf("Regenerative", "Insightful", "Resilient", "Deep")
            aspect == "square" -> listOf("Manipulative", "Destructive", "Extreme", "Ruthless")
            aspect == "sextile" -> listOf("Perceptive", "Strategic", "Healing", "Empowered")
            else -> listOf("Penetrating", "Profound", "Secretive")
        }
    }

    // Default for other combinations
    return listOf("Complex", "Unique", "Evolving", "Multifaceted")
}
