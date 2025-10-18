package com.julesmeister.orbitandchill.ui.components.dignity

/**
 * Celestial Point Personality Traits
 *
 * Provides personality traits for celestial points based on their house placement.
 * These traits describe the qualities, energies, and characteristics manifested
 * through each celestial point in different life areas (houses).
 *
 * Used by: DignityInfoDialog, AspectInfoDialog, and other UI components
 */

/**
 * Get personality traits for a celestial point in a specific house
 * @param point Celestial point name (lowercase: chiron, lilith, northnode, southnode, partoffortune, vertex)
 * @param house House number (1-12)
 * @return List of personality trait keywords
 */
fun getCelestialPointHouseTraits(point: String, house: Int): List<String> {
    if (house < 1 || house > 12) {
        return emptyList()
    }

    val pointNormalized = point.lowercase().replace(" ", "")

    return when (pointNormalized) {
        "chiron" -> chironHouseTraits[house] ?: emptyList()
        "lilith", "blackmoonlilith" -> lilithHouseTraits[house] ?: emptyList()
        "northnode", "nn", "truenorthnode" -> northNodeHouseTraits[house] ?: emptyList()
        "southnode", "sn", "truesouthnode" -> southNodeHouseTraits[house] ?: emptyList()
        "partoffortune", "pof" -> partOfFortuneHouseTraits[house] ?: emptyList()
        "vertex" -> vertexHouseTraits[house] ?: emptyList()
        else -> emptyList()
    }
}

// Chiron in Houses - Wounded Healer traits by house
private val chironHouseTraits = mapOf(
    1 to listOf("Self-healing", "Vulnerable", "Authentic", "Wounded-warrior", "Courageous"),
    2 to listOf("Self-worth", "Grounded-healer", "Resourceful", "Value-conscious", "Practical"),
    3 to listOf("Communicative-healer", "Teaching", "Wise-speaker", "Curious", "Empathetic"),
    4 to listOf("Emotional-healer", "Nurturing", "Family-conscious", "Protective", "Home-builder"),
    5 to listOf("Creative-healer", "Expressive", "Heart-centered", "Generous", "Playful"),
    6 to listOf("Service-healer", "Helpful", "Health-conscious", "Practical", "Dedicated"),
    7 to listOf("Relationship-healer", "Balanced", "Compassionate-partner", "Diplomatic", "Understanding"),
    8 to listOf("Deep-healer", "Transformative", "Resilient", "Intense", "Regenerative"),
    9 to listOf("Philosophical-healer", "Wise-teacher", "Optimistic", "Truth-seeking", "Expansive"),
    10 to listOf("Professional-healer", "Responsible", "Authoritative", "Purpose-driven", "Mature"),
    11 to listOf("Humanitarian-healer", "Progressive", "Community-focused", "Innovative", "Friendly"),
    12 to listOf("Spiritual-healer", "Compassionate", "Transcendent", "Intuitive", "Selfless")
)

// Lilith (Black Moon Lilith) in Houses - Shadow self traits by house
private val lilithHouseTraits = mapOf(
    1 to listOf("Authentic", "Wild", "Fearless", "Magnetic", "Unapologetic"),
    2 to listOf("Sensual", "Self-valuing", "Possessive", "Abundant", "Earthy"),
    3 to listOf("Provocative-speaker", "Witty", "Truth-teller", "Clever", "Sharp-minded"),
    4 to listOf("Emotionally-raw", "Protective", "Family-rebel", "Instinctive", "Deep-feeling"),
    5 to listOf("Creatively-wild", "Dramatic", "Passionate", "Expressive", "Uninhibited"),
    6 to listOf("Work-rebel", "Perfectionist-shadow", "Health-conscious", "Service-resistant", "Analytical"),
    7 to listOf("Partnership-rebel", "Independent-lover", "Intense-partner", "Authentic-relating", "Empowered"),
    8 to listOf("Sexually-empowered", "Transformative", "Intense", "Powerful", "Psychological"),
    9 to listOf("Belief-rebel", "Philosophically-wild", "Truth-seeker", "Free-spirited", "Visionary"),
    10 to listOf("Ambitious", "Authority-rebel", "Professionally-powerful", "Career-driven", "Unapologetic-leader"),
    11 to listOf("Socially-rebellious", "Community-reformer", "Progressive", "Unconventional", "Revolutionary"),
    12 to listOf("Spiritually-wild", "Mystical", "Shadow-aware", "Psychic", "Transcendent")
)

// North Node in Houses - Soul growth traits by house
private val northNodeHouseTraits = mapOf(
    1 to listOf("Self-reliant", "Independent", "Courageous", "Initiating", "Self-aware"),
    2 to listOf("Self-sufficient", "Grounded", "Value-building", "Stable", "Resourceful"),
    3 to listOf("Communicative", "Curious", "Learning", "Social", "Mentally-flexible"),
    4 to listOf("Nurturing", "Family-focused", "Emotionally-secure", "Home-centered", "Protective"),
    5 to listOf("Creative", "Self-expressing", "Heart-led", "Playful", "Generous"),
    6 to listOf("Service-oriented", "Health-focused", "Organized", "Practical", "Helpful"),
    7 to listOf("Partnership-focused", "Cooperative", "Diplomatic", "Balanced", "Relationship-oriented"),
    8 to listOf("Transformative", "Psychologically-aware", "Intimate", "Deep", "Regenerative"),
    9 to listOf("Wisdom-seeking", "Philosophical", "Expansive", "Truth-oriented", "Optimistic"),
    10 to listOf("Achievement-oriented", "Responsible", "Ambitious", "Professional", "Authoritative"),
    11 to listOf("Community-minded", "Humanitarian", "Progressive", "Friendship-focused", "Idealistic"),
    12 to listOf("Spiritual", "Compassionate", "Transcendent", "Service-focused", "Faith-based")
)

// South Node in Houses - Past life comfort zone traits by house
private val southNodeHouseTraits = mapOf(
    1 to listOf("Self-focused", "Independent-comfort", "Impulsive", "Self-reliant-past", "Pioneering"),
    2 to listOf("Materially-comfortable", "Self-sufficient-past", "Possessive", "Stable-comfort", "Value-attached"),
    3 to listOf("Intellectually-comfortable", "Communicative-past", "Scattered", "Curious-comfort", "Information-focused"),
    4 to listOf("Family-attached", "Emotionally-comfortable", "Home-bound", "Nurturing-past", "Protective-comfort"),
    5 to listOf("Creatively-comfortable", "Attention-seeking", "Dramatic-past", "Self-expressive-comfort", "Playful"),
    6 to listOf("Service-comfortable", "Routine-attached", "Analytical-past", "Health-focused-comfort", "Perfectionist"),
    7 to listOf("Partnership-dependent", "Relationship-comfortable", "People-pleasing", "Cooperative-past", "Diplomatic-comfort"),
    8 to listOf("Intensity-comfortable", "Crisis-familiar", "Transformative-past", "Power-focused", "Deep-comfort"),
    9 to listOf("Philosophically-comfortable", "Wisdom-attached", "Wandering-past", "Truth-seeking-comfort", "Expansive"),
    10 to listOf("Achievement-comfortable", "Authority-familiar", "Ambitious-past", "Professional-comfort", "Responsible"),
    11 to listOf("Community-comfortable", "Friendship-attached", "Group-focused-past", "Humanitarian-comfort", "Idealistic"),
    12 to listOf("Spiritually-comfortable", "Solitude-familiar", "Compassionate-past", "Service-comfort", "Transcendent")
)

// Part of Fortune in Houses - Natural joy and success traits by house
private val partOfFortuneHouseTraits = mapOf(
    1 to listOf("Lucky-personality", "Fortunate-presence", "Blessed-identity", "Charismatic", "Naturally-confident"),
    2 to listOf("Prosperous", "Abundant", "Financially-blessed", "Resource-lucky", "Value-fortunate"),
    3 to listOf("Communication-blessed", "Learning-fortunate", "Socially-lucky", "Mentally-gifted", "Curious-blessed"),
    4 to listOf("Home-blessed", "Family-fortunate", "Emotionally-lucky", "Nurturing-gifted", "Secure-blessed"),
    5 to listOf("Creatively-blessed", "Romantically-lucky", "Joyful", "Heart-fortunate", "Expressive-gifted"),
    6 to listOf("Work-blessed", "Health-fortunate", "Service-lucky", "Productive-gifted", "Routine-blessed"),
    7 to listOf("Partnership-blessed", "Relationship-lucky", "Socially-fortunate", "Cooperative-gifted", "Diplomatic-blessed"),
    8 to listOf("Transformatively-blessed", "Intimacy-lucky", "Resource-fortunate", "Regenerative-gifted", "Power-blessed"),
    9 to listOf("Wisdom-blessed", "Travel-lucky", "Philosophically-fortunate", "Teaching-gifted", "Expansive-blessed"),
    10 to listOf("Career-blessed", "Publicly-fortunate", "Achievement-lucky", "Leadership-gifted", "Success-blessed"),
    11 to listOf("Friendship-blessed", "Community-lucky", "Socially-fortunate", "Humanitarian-gifted", "Idealistic-blessed"),
    12 to listOf("Spiritually-blessed", "Compassion-lucky", "Service-fortunate", "Transcendent-gifted", "Faith-blessed")
)

// Vertex in Houses - Fated encounter traits by house
private val vertexHouseTraits = mapOf(
    1 to listOf("Fated-identity", "Destined-presence", "Karmic-self", "Magnetic-personality", "Fated-encounters"),
    2 to listOf("Fated-resources", "Destined-values", "Karmic-abundance", "Fated-worth", "Resource-destiny"),
    3 to listOf("Fated-communication", "Destined-learning", "Karmic-connections", "Fated-thoughts", "Mental-destiny"),
    4 to listOf("Fated-home", "Destined-family", "Karmic-roots", "Fated-emotions", "Family-destiny"),
    5 to listOf("Fated-creativity", "Destined-romance", "Karmic-love", "Fated-expression", "Heart-destiny"),
    6 to listOf("Fated-service", "Destined-work", "Karmic-health", "Fated-routine", "Work-destiny"),
    7 to listOf("Fated-partnership", "Destined-relationships", "Karmic-marriage", "Fated-commitment", "Partnership-destiny"),
    8 to listOf("Fated-transformation", "Destined-intimacy", "Karmic-crisis", "Fated-power", "Transformative-destiny"),
    9 to listOf("Fated-wisdom", "Destined-travel", "Karmic-beliefs", "Fated-teaching", "Philosophical-destiny"),
    10 to listOf("Fated-career", "Destined-recognition", "Karmic-achievement", "Fated-purpose", "Professional-destiny"),
    11 to listOf("Fated-friendship", "Destined-community", "Karmic-groups", "Fated-ideals", "Social-destiny"),
    12 to listOf("Fated-spirituality", "Destined-service", "Karmic-compassion", "Fated-transcendence", "Spiritual-destiny")
)