package com.julesmeister.orbitandchill.service

/**
 * Celestial Point Aspect Interpretation Service
 *
 * Provides interpretations for aspects between planets and celestial points:
 * - Lilith (Black Moon Lilith): Shadow self, wild feminine power, authentic expression
 * - Chiron: Wounded healer, transformation through healing, service
 * - North Node: Soul purpose, karmic destiny, spiritual evolution
 * - South Node: Past-life gifts, comfortable patterns, spiritual balance
 * - Part of Fortune: Joy, prosperity, material success through spiritual alignment
 * - Vertex: Fated encounters, destiny points, significant relationships
 *
 * These interpretations cover natal aspects (planets to celestial points) and
 * celestial point to celestial point aspects.
 */
object CelestialPointAspectInterpretationService {

    data class CelestialPointInterpretation(
        val point1: String,
        val point2: String,
        val aspect: String,
        val interpretation: String
    )

    // Map structure: point1 -> point2 -> aspect -> interpretation
    private val interpretations = mapOf(
        // SUN ASPECTS TO CELESTIAL POINTS
        "Sun" to mapOf(
            "Lilith" to mapOf(
                "Conjunction" to "Personal identity merges with shadow self and wild feminine power. This creates magnetic personalities who embody authentic power but may struggle with social acceptance of their raw nature.",
                "Sextile" to "Self-expression and shadow integration support each other through conscious work. This brings the ability to express authentic power while maintaining social connections when shadow work is actively pursued.",
                "Square" to "Personal identity conflicts with shadow aspects and wild nature, creating tension between social acceptance and authentic expression. This develops authentic power through learning to integrate rather than suppress instinctual wisdom.",
                "Trine" to "Self-expression and shadow integration flow together naturally. This creates magnetic personalities who easily express authentic power and wild nature without compromising social relationships.",
                "Opposition" to "Conscious identity faces shadow self and repressed aspects. This creates awareness of what has been rejected or suppressed and the need to integrate authentic power with social identity.",
                "Quincunx" to "Self-expression requires ongoing adjustment to shadow aspects and authentic power. This develops the ability to express wild nature appropriately while maintaining social connections."
            ),
            "Chiron" to mapOf(
                "Conjunction" to "Personal identity merges with wounded healer energy. This creates personalities who embody healing wisdom but may struggle with wounds around self-expression and identity.",
                "Sextile" to "Self-expression and healing abilities support each other through conscious development. This brings the ability to help others while maintaining healthy identity when healing gifts are actively cultivated.",
                "Square" to "Personal identity conflicts with wounded patterns and healing work, creating challenges around expressing self while helping others. This develops authentic healing through learning to balance self-care with service.",
                "Trine" to "Self-expression and healing wisdom flow together naturally. This creates natural healers who easily help others while maintaining strong, healthy identity and self-expression.",
                "Opposition" to "Personal identity faces wounded healer role and others' pain. This creates awareness of boundaries between self and others while developing capacity to help without losing personal identity.",
                "Quincunx" to "Self-expression requires ongoing adjustment to healing work and wounded patterns. This develops the ability to help others while maintaining authentic identity and appropriate boundaries."
            ),
            "NorthNode" to mapOf(
                "Conjunction" to "Personal identity aligns with soul purpose and karmic destiny. This creates personalities whose self-expression naturally serves spiritual evolution and life mission.",
                "Sextile" to "Self-expression and soul purpose support each other through conscious alignment. This brings opportunities to fulfill life mission through authentic self-expression when growth is actively pursued.",
                "Square" to "Personal identity conflicts with soul purpose, creating tension between comfortable self-expression and karmic growth. This develops authentic identity through embracing unfamiliar aspects of soul evolution.",
                "Trine" to "Self-expression and soul purpose flow together harmoniously. This creates natural ability to fulfill karmic destiny through authentic identity and self-expression without internal conflict.",
                "Opposition" to "Personal identity faces karmic destiny and future potential. This creates awareness of how current self-expression may need to evolve to serve soul purpose and spiritual growth.",
                "Quincunx" to "Self-expression requires ongoing adjustment to soul purpose and karmic requirements. This develops the ability to evolve identity in service of spiritual growth and life mission."
            ),
            "SouthNode" to mapOf(
                "Conjunction" to "Personal identity draws heavily on past-life patterns and familiar talents. This creates natural abilities and comfortable self-expression but may limit spiritual growth and evolution.",
                "Sextile" to "Self-expression and past wisdom support each other when consciously balanced. This brings the ability to use natural talents while ensuring they serve current growth rather than spiritual stagnation.",
                "Square" to "Personal identity conflicts with over-reliance on past patterns, creating challenges around growth versus comfort. This develops authentic identity through using past gifts to support rather than avoid evolution.",
                "Trine" to "Self-expression and past talents flow together effortlessly. This creates natural abilities and comfortable identity, though conscious effort is needed to ensure they serve current spiritual growth.",
                "Opposition" to "Personal identity faces past-life comfort and familiar patterns. This creates awareness of how natural talents may need to serve growth rather than provide spiritual avoidance.",
                "Quincunx" to "Self-expression requires ongoing adjustment to past patterns and spiritual growth needs. This develops the ability to use natural talents in service of evolution rather than comfort."
            ),
            "PartOfFortune" to mapOf(
                "Conjunction" to "Personal identity aligns with joy and material prosperity. This creates personalities whose authentic self-expression naturally attracts success and happiness.",
                "Sextile" to "Self-expression and prosperity support each other through conscious alignment. This brings opportunities for success and joy when authentic identity is actively expressed and developed.",
                "Square" to "Personal identity conflicts with prosperity needs, creating tension between authentic expression and material success. This develops true prosperity through learning to find joy in authentic self-expression.",
                "Trine" to "Self-expression and prosperity flow together naturally. This creates natural magnetism for success and joy through authentic identity without compromising personal values.",
                "Opposition" to "Personal identity faces external prosperity and material focus. This creates awareness of the balance between authentic self-expression and social expectations for success.",
                "Quincunx" to "Self-expression requires ongoing adjustment to changing prosperity needs and material circumstances. This develops flexible identity that can adapt while maintaining authenticity."
            )
        )
        // Note: More planet-to-celestial-point aspects will be added in subsequent modular files
        // to keep file size manageable (under 300 lines per file)
    )

    /**
     * Get interpretation for an aspect between a planet/point and a celestial point
     */
    fun getInterpretation(point1: String, point2: String, aspect: String): CelestialPointInterpretation? {
        // Normalize inputs to capitalized form
        val normalizedPoint1 = normalizePointName(point1)
        val normalizedPoint2 = normalizePointName(point2)
        val normalizedAspect = aspect.lowercase().replaceFirstChar { it.uppercase() }

        // Try both orderings
        val interpretation = interpretations[normalizedPoint1]?.get(normalizedPoint2)?.get(normalizedAspect)
            ?: interpretations[normalizedPoint2]?.get(normalizedPoint1)?.get(normalizedAspect)

        return interpretation?.let {
            CelestialPointInterpretation(
                point1 = normalizedPoint1,
                point2 = normalizedPoint2,
                aspect = normalizedAspect,
                interpretation = it
            )
        }
    }

    /**
     * Normalize point names to match the keys in the interpretation map
     */
    private fun normalizePointName(name: String): String {
        return when (name.lowercase().replace(" ", "")) {
            "sun" -> "Sun"
            "moon" -> "Moon"
            "mercury" -> "Mercury"
            "venus" -> "Venus"
            "mars" -> "Mars"
            "jupiter" -> "Jupiter"
            "saturn" -> "Saturn"
            "uranus" -> "Uranus"
            "neptune" -> "Neptune"
            "pluto" -> "Pluto"
            "lilith", "blackmoonlilith" -> "Lilith"
            "chiron" -> "Chiron"
            "northnode", "truenode" -> "NorthNode"
            "southnode" -> "SouthNode"
            "partoffortune", "pof" -> "PartOfFortune"
            "vertex" -> "Vertex"
            else -> name.lowercase().replaceFirstChar { it.uppercase() }
        }
    }

    /**
     * Check if a celestial point aspect interpretation exists
     */
    fun hasInterpretation(point1: String, point2: String, aspect: String): Boolean {
        return getInterpretation(point1, point2, aspect) != null
    }
}