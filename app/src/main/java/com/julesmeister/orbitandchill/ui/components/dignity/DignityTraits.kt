package com.julesmeister.orbitandchill.ui.components.dignity

import com.julesmeister.orbitandchill.service.DignityType

// Get personality traits for planet-sign combinations
fun getQualityTraits(planet: String, sign: String, dignity: DignityType?): List<String> {
    val planetLower = planet.lowercase()
    val signLower = sign.lowercase()

    // If there's a dignity, use dignity-based traits
    if (dignity != null) {
        return when (planetLower) {
            "sun" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Confident", "Radiant", "Generous", "Warm")  // Leo
                DignityType.EXALTATION -> listOf("Energetic", "Ambitious", "Dynamic", "Driven")  // Aries
                DignityType.DETRIMENT -> listOf("Reserved", "Diplomatic", "Modest", "Cooperative")  // Aquarius
                DignityType.FALL -> listOf("Balanced", "Fair", "Compromising", "Indecisive")  // Libra
            }
            "moon" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Nurturing", "Protective", "Sensitive", "Intuitive")  // Cancer
                DignityType.EXALTATION -> listOf("Compassionate", "Patient", "Reliable", "Caring")  // Taurus
                DignityType.DETRIMENT -> listOf("Ambitious", "Reserved", "Practical", "Controlled")  // Capricorn
                DignityType.FALL -> listOf("Intense", "Strategic", "Passionate", "Guarded")  // Scorpio
            }
            "mercury" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Articulate", "Clever", "Adaptable", "Quick-witted")  // Gemini/Virgo
                DignityType.EXALTATION -> listOf("Analytical", "Detail-oriented", "Methodical", "Precise")  // Virgo
                DignityType.DETRIMENT -> listOf("Philosophical", "Idealistic", "Scattered", "Restless")  // Sagittarius/Pisces
                DignityType.FALL -> listOf("Intuitive", "Imaginative", "Vague", "Dreamy")  // Pisces
            }
            "venus" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Charming", "Artistic", "Sociable", "Harmonious")  // Taurus/Libra
                DignityType.EXALTATION -> listOf("Romantic", "Compassionate", "Dreamy", "Idealistic")  // Pisces
                DignityType.DETRIMENT -> listOf("Passionate", "Intense", "Magnetic", "Possessive")  // Aries/Scorpio
                DignityType.FALL -> listOf("Practical", "Reserved", "Analytical", "Critical")  // Virgo
            }
            "mars" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Courageous", "Bold", "Energetic", "Direct")  // Aries/Scorpio
                DignityType.EXALTATION -> listOf("Ambitious", "Determined", "Disciplined", "Strategic")  // Capricorn
                DignityType.DETRIMENT -> listOf("Patient", "Gentle", "Diplomatic", "Passive")  // Taurus/Libra
                DignityType.FALL -> listOf("Sensitive", "Emotional", "Protective", "Moody")  // Cancer
            }
            "jupiter" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Optimistic", "Philosophical", "Generous", "Wise")  // Sagittarius/Pisces
                DignityType.EXALTATION -> listOf("Nurturing", "Protective", "Lucky", "Abundant")  // Cancer
                DignityType.DETRIMENT -> listOf("Analytical", "Detailed", "Critical", "Anxious")  // Gemini/Virgo
                DignityType.FALL -> listOf("Practical", "Ambitious", "Serious", "Restricted")  // Capricorn
            }
            "saturn" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Disciplined", "Responsible", "Ambitious", "Patient")  // Capricorn/Aquarius
                DignityType.EXALTATION -> listOf("Balanced", "Fair", "Mature", "Structured")  // Libra
                DignityType.DETRIMENT -> listOf("Nurturing", "Emotional", "Sensitive", "Burdened")  // Cancer/Leo
                DignityType.FALL -> listOf("Impulsive", "Impatient", "Reckless", "Frustrated")  // Aries
            }
            else -> listOf("Unique", "Complex", "Evolving", "Multifaceted")
        }
    }

    // For neutral placements (no dignity), combine planet energy with sign characteristics
    return when (planetLower) {
        "sun" -> when (signLower) {
            "aries" -> listOf("Pioneering", "Bold", "Independent", "Spontaneous")
            "taurus" -> listOf("Stable", "Sensual", "Determined", "Practical")
            "gemini" -> listOf("Versatile", "Witty", "Sociable", "Curious")
            "cancer" -> listOf("Protective", "Emotional", "Intuitive", "Caring")
            "virgo" -> listOf("Analytical", "Helpful", "Modest", "Precise")
            "sagittarius" -> listOf("Adventurous", "Philosophical", "Optimistic", "Free-spirited")
            "capricorn" -> listOf("Ambitious", "Responsible", "Reserved", "Mature")
            "scorpio" -> listOf("Intense", "Magnetic", "Perceptive", "Transformative")
            "pisces" -> listOf("Compassionate", "Artistic", "Sensitive", "Dreamy")
            else -> listOf("Expressive", "Creative", "Vital", "Proud")
        }
        "moon" -> when (signLower) {
            "aries" -> listOf("Spontaneous", "Passionate", "Impulsive", "Direct")
            "gemini" -> listOf("Curious", "Changeable", "Talkative", "Restless")
            "leo" -> listOf("Warm", "Dramatic", "Generous", "Loyal")
            "virgo" -> listOf("Analytical", "Helpful", "Practical", "Worrying")
            "libra" -> listOf("Harmonious", "Diplomatic", "Social", "Indecisive")
            "sagittarius" -> listOf("Optimistic", "Adventurous", "Honest", "Restless")
            "aquarius" -> listOf("Detached", "Progressive", "Friendly", "Eccentric")
            "pisces" -> listOf("Empathetic", "Dreamy", "Artistic", "Escapist")
            else -> listOf("Emotional", "Receptive", "Gentle", "Moody")
        }
        "mercury" -> when (signLower) {
            "aries" -> listOf("Quick", "Direct", "Decisive", "Impatient")
            "taurus" -> listOf("Deliberate", "Practical", "Stubborn", "Thorough")
            "cancer" -> listOf("Intuitive", "Subjective", "Retentive", "Sensitive")
            "leo" -> listOf("Confident", "Dramatic", "Creative", "Proud")
            "libra" -> listOf("Diplomatic", "Fair", "Indecisive", "Social")
            "scorpio" -> listOf("Perceptive", "Secretive", "Investigative", "Intense")
            "capricorn" -> listOf("Serious", "Strategic", "Practical", "Cautious")
            "aquarius" -> listOf("Original", "Objective", "Inventive", "Detached")
            else -> listOf("Communicative", "Curious", "Logical", "Versatile")
        }
        "venus" -> when (signLower) {
            "gemini" -> listOf("Flirtatious", "Social", "Playful", "Fickle")
            "cancer" -> listOf("Tender", "Loyal", "Protective", "Sentimental")
            "leo" -> listOf("Generous", "Dramatic", "Warm", "Attention-seeking")
            "sagittarius" -> listOf("Adventurous", "Optimistic", "Freedom-loving", "Honest")
            "capricorn" -> listOf("Loyal", "Traditional", "Reserved", "Practical")
            "aquarius" -> listOf("Unconventional", "Friendly", "Detached", "Progressive")
            else -> listOf("Loving", "Pleasant", "Diplomatic", "Indulgent")
        }
        "mars" -> when (signLower) {
            "gemini" -> listOf("Quick", "Scattered", "Versatile", "Restless")
            "leo" -> listOf("Dramatic", "Confident", "Proud", "Creative")
            "virgo" -> listOf("Precise", "Critical", "Productive", "Anxious")
            "sagittarius" -> listOf("Adventurous", "Enthusiastic", "Direct", "Restless")
            "aquarius" -> listOf("Rebellious", "Innovative", "Detached", "Unpredictable")
            "pisces" -> listOf("Passionate", "Imaginative", "Indirect", "Compassionate")
            else -> listOf("Active", "Assertive", "Competitive", "Impulsive")
        }
        "jupiter" -> when (signLower) {
            "aries" -> listOf("Enthusiastic", "Pioneering", "Confident", "Impatient")
            "taurus" -> listOf("Generous", "Stable", "Indulgent", "Materialistic")
            "leo" -> listOf("Magnanimous", "Confident", "Dramatic", "Extravagant")
            "libra" -> listOf("Fair", "Diplomatic", "Social", "Idealistic")
            "scorpio" -> listOf("Intense", "Perceptive", "Transformative", "Obsessive")
            "aquarius" -> listOf("Progressive", "Humanitarian", "Unconventional", "Detached")
            else -> listOf("Expansive", "Joyful", "Faithful", "Extravagant")
        }
        "saturn" -> when (signLower) {
            "aries" -> listOf("Controlled", "Frustrated", "Determined", "Cautious")
            "taurus" -> listOf("Persistent", "Stubborn", "Practical", "Reliable")
            "gemini" -> listOf("Serious", "Analytical", "Anxious", "Focused")
            "leo" -> listOf("Authoritative", "Proud", "Reserved", "Dignified")
            "virgo" -> listOf("Perfectionist", "Methodical", "Critical", "Efficient")
            "scorpio" -> listOf("Intense", "Controlled", "Strategic", "Secretive")
            "sagittarius" -> listOf("Philosophical", "Disciplined", "Realistic", "Traditional")
            "pisces" -> listOf("Compassionate", "Melancholic", "Spiritual", "Self-sacrificing")
            else -> listOf("Cautious", "Reliable", "Serious", "Hardworking")
        }
        "uranus" -> when (signLower) {
            "aries" -> listOf("Revolutionary", "Impulsive", "Independent", "Original")
            "taurus" -> listOf("Stubborn", "Innovative", "Unpredictable", "Resourceful")
            "gemini" -> listOf("Inventive", "Eccentric", "Quick-minded", "Restless")
            "cancer" -> listOf("Unconventional", "Emotional", "Independent", "Unpredictable")
            "leo" -> listOf("Creative", "Dramatic", "Rebellious", "Original")
            "virgo" -> listOf("Analytical", "Unconventional", "Inventive", "Nervous")
            "libra" -> listOf("Progressive", "Unconventional", "Social", "Unpredictable")
            "scorpio" -> listOf("Intense", "Transformative", "Rebellious", "Perceptive")
            else -> listOf("Innovative", "Independent", "Eccentric", "Progressive")
        }
        "neptune" -> when (signLower) {
            "aries" -> listOf("Idealistic", "Passionate", "Confused", "Spiritual")
            "taurus" -> listOf("Sensual", "Artistic", "Practical", "Materialistic")
            "gemini" -> listOf("Imaginative", "Scattered", "Intuitive", "Dreamy")
            "cancer" -> listOf("Empathetic", "Nurturing", "Psychic", "Sensitive")
            "leo" -> listOf("Creative", "Romantic", "Dramatic", "Idealistic")
            "virgo" -> listOf("Service-oriented", "Healing", "Confused", "Perfectionist")
            "libra" -> listOf("Romantic", "Artistic", "Idealistic", "Indecisive")
            "scorpio" -> listOf("Mystical", "Intense", "Psychic", "Secretive")
            else -> listOf("Intuitive", "Spiritual", "Imaginative", "Compassionate")
        }
        "pluto" -> when (signLower) {
            "aries" -> listOf("Powerful", "Pioneering", "Intense", "Transformative")
            "taurus" -> listOf("Resourceful", "Stubborn", "Transformative", "Materialistic")
            "gemini" -> listOf("Perceptive", "Investigative", "Intense", "Communicative")
            "cancer" -> listOf("Protective", "Emotional", "Transformative", "Deep")
            "leo" -> listOf("Powerful", "Creative", "Dramatic", "Magnetic")
            "virgo" -> listOf("Analytical", "Healing", "Perfectionistic", "Transformative")
            "libra" -> listOf("Diplomatic", "Strategic", "Intense", "Transformative")
            "scorpio" -> listOf("Intense", "Powerful", "Magnetic", "Regenerative")
            else -> listOf("Intense", "Transformative", "Powerful", "Deep")
        }
        // Celestial points - unique archetypal energies
        "lilith", "blackmoonlilith" -> when (signLower) {
            "aries" -> listOf("Assertive", "Wild", "Fearless", "Primal")
            "taurus" -> listOf("Sensual", "Possessive", "Stubborn", "Earthy")
            "gemini" -> listOf("Provocative", "Witty", "Rebellious", "Cunning")
            "cancer" -> listOf("Protective", "Vengeful", "Nurturing", "Emotional")
            "leo" -> listOf("Dramatic", "Proud", "Seductive", "Powerful")
            "virgo" -> listOf("Critical", "Perfectionist", "Pure", "Analytical")
            "libra" -> listOf("Seductive", "Balanced", "Manipulative", "Charming")
            "scorpio" -> listOf("Magnetic", "Sexual", "Intense", "Secretive")
            "sagittarius" -> listOf("Wild", "Free", "Adventurous", "Rebellious")
            "capricorn" -> listOf("Ambitious", "Controlled", "Powerful", "Reserved")
            "aquarius" -> listOf("Unconventional", "Independent", "Rebellious", "Detached")
            "pisces" -> listOf("Mystical", "Intuitive", "Escapist", "Spiritual")
            else -> listOf("Primal", "Rebellious", "Authentic", "Untamed")
        }
        "chiron" -> when (signLower) {
            "aries" -> listOf("Wounded-warrior", "Brave", "Self-healing", "Pioneering")
            "taurus" -> listOf("Self-worth-issues", "Grounded", "Healing", "Practical")
            "gemini" -> listOf("Communication-healer", "Wise", "Teaching", "Curious")
            "cancer" -> listOf("Emotional-healer", "Nurturing", "Empathetic", "Protective")
            "leo" -> listOf("Creative-healer", "Confident", "Generous", "Expressive")
            "virgo" -> listOf("Healing-perfectionist", "Analytical", "Service", "Practical")
            "libra" -> listOf("Relationship-healer", "Balanced", "Diplomatic", "Fair")
            "scorpio" -> listOf("Deep-healer", "Transformative", "Intense", "Perceptive")
            "sagittarius" -> listOf("Philosophical-healer", "Wise", "Optimistic", "Teaching")
            "capricorn" -> listOf("Structural-healer", "Disciplined", "Responsible", "Mature")
            "aquarius" -> listOf("Humanitarian-healer", "Progressive", "Innovative", "Detached")
            "pisces" -> listOf("Spiritual-healer", "Compassionate", "Intuitive", "Empathic")
            else -> listOf("Wounded-healer", "Wise", "Teaching", "Compassionate")
        }
        "northnode", "truenorthnode" -> when (signLower) {
            "aries" -> listOf("Self-reliant", "Courageous", "Independent", "Assertive")
            "taurus" -> listOf("Grounded", "Stable", "Patient", "Practical")
            "gemini" -> listOf("Communicative", "Curious", "Adaptable", "Social")
            "cancer" -> listOf("Nurturing", "Emotional", "Protective", "Intuitive")
            "leo" -> listOf("Confident", "Creative", "Generous", "Expressive")
            "virgo" -> listOf("Organized", "Analytical", "Helpful", "Practical")
            "libra" -> listOf("Diplomatic", "Balanced", "Cooperative", "Fair")
            "scorpio" -> listOf("Transformative", "Deep", "Intense", "Perceptive")
            "sagittarius" -> listOf("Adventurous", "Philosophical", "Optimistic", "Free")
            "capricorn" -> listOf("Disciplined", "Responsible", "Ambitious", "Mature")
            "aquarius" -> listOf("Progressive", "Humanitarian", "Independent", "Innovative")
            "pisces" -> listOf("Spiritual", "Compassionate", "Intuitive", "Transcendent")
            else -> listOf("Evolving", "Growing", "Learning", "Developing")
        }
        "southnode", "truesouthnode" -> when (signLower) {
            "aries" -> listOf("Self-focused", "Impulsive", "Independent", "Pioneering")
            "taurus" -> listOf("Comfortable", "Stubborn", "Materialistic", "Sensual")
            "gemini" -> listOf("Scattered", "Talkative", "Curious", "Restless")
            "cancer" -> listOf("Emotional", "Dependent", "Nurturing", "Protective")
            "leo" -> listOf("Dramatic", "Attention-seeking", "Proud", "Creative")
            "virgo" -> listOf("Critical", "Perfectionist", "Analytical", "Worrying")
            "libra" -> listOf("People-pleasing", "Indecisive", "Diplomatic", "Dependent")
            "scorpio" -> listOf("Controlling", "Intense", "Secretive", "Obsessive")
            "sagittarius" -> listOf("Restless", "Scattered", "Philosophical", "Overconfident")
            "capricorn" -> listOf("Rigid", "Controlling", "Responsible", "Reserved")
            "aquarius" -> listOf("Detached", "Rebellious", "Eccentric", "Aloof")
            "pisces" -> listOf("Escapist", "Victim", "Compassionate", "Lost")
            else -> listOf("Familiar", "Comfortable", "Habitual", "Past-oriented")
        }
        "partoffortune" -> when (signLower) {
            "aries" -> listOf("Lucky-warrior", "Bold", "Independent", "Fortunate")
            "taurus" -> listOf("Prosperous", "Stable", "Abundant", "Resourceful")
            "gemini" -> listOf("Fortunate-communicator", "Versatile", "Lucky", "Social")
            "cancer" -> listOf("Emotionally-blessed", "Nurturing", "Protected", "Fortunate")
            "leo" -> listOf("Creatively-blessed", "Generous", "Lucky", "Radiant")
            "virgo" -> listOf("Blessed-service", "Practical", "Helpful", "Efficient")
            "libra" -> listOf("Harmoniously-blessed", "Balanced", "Lucky", "Diplomatic")
            "scorpio" -> listOf("Powerfully-blessed", "Transformative", "Magnetic", "Deep")
            "sagittarius" -> listOf("Abundantly-lucky", "Optimistic", "Fortunate", "Adventurous")
            "capricorn" -> listOf("Success-oriented", "Ambitious", "Fortunate", "Disciplined")
            "aquarius" -> listOf("Innovatively-blessed", "Progressive", "Lucky", "Unique")
            "pisces" -> listOf("Spiritually-blessed", "Compassionate", "Intuitive", "Fortunate")
            else -> listOf("Fortunate", "Blessed", "Lucky", "Abundant")
        }
        "vertex" -> when (signLower) {
            "aries" -> listOf("Fated-pioneer", "Destined", "Bold", "Assertive")
            "taurus" -> listOf("Fated-stability", "Destined", "Grounded", "Resourceful")
            "gemini" -> listOf("Fated-communicator", "Destined", "Curious", "Social")
            "cancer" -> listOf("Fated-nurturer", "Destined", "Emotional", "Protective")
            "leo" -> listOf("Fated-creator", "Destined", "Creative", "Expressive")
            "virgo" -> listOf("Fated-healer", "Destined", "Analytical", "Helpful")
            "libra" -> listOf("Fated-partnership", "Destined", "Balanced", "Diplomatic")
            "scorpio" -> listOf("Fated-transformation", "Destined", "Intense", "Deep")
            "sagittarius" -> listOf("Fated-seeker", "Destined", "Philosophical", "Adventurous")
            "capricorn" -> listOf("Fated-achievement", "Destined", "Ambitious", "Responsible")
            "aquarius" -> listOf("Fated-innovator", "Destined", "Progressive", "Unique")
            "pisces" -> listOf("Fated-mystic", "Destined", "Spiritual", "Compassionate")
            else -> listOf("Fated", "Destined", "Karmic", "Significant")
        }
        else -> listOf("Unique", "Complex", "Evolving", "Multifaceted")
    }
}
