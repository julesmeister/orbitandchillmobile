package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.TransitAspect
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * House Themes Service
 *
 * Analyzes which life themes are being activated by transits based on house-to-house aspects.
 * Groups houses by thematic categories and calculates scores based on aspect types and quantities.
 *
 * Example: If transiting planets aspect 2nd and 8th house placements (both money-related),
 * this creates a strong "Money & Resources" theme activation.
 */
object HouseThemesService {

    /**
     * Life theme categories based on house groupings
     */
    enum class LifeTheme(
        val displayName: String,
        val houses: List<Int>,
        val description: String,
        val icon: String
    ) {
        IDENTITY(
            displayName = "Identity & Self",
            houses = listOf(1),
            description = "Personal identity, appearance, self-expression, how you present yourself to the world",
            icon = "✨"
        ),
        FINANCES(
            displayName = "Money",
            houses = listOf(2),
            description = "Income, business ventures, personal resources, values, material possessions, financial security, earnings",
            icon = "💰"
        ),
        COMMUNICATION(
            displayName = "Communication & Learning",
            houses = listOf(3),
            description = "Communication, short trips, siblings, neighbors, daily learning, mental activity",
            icon = "💬"
        ),
        HOME_FAMILY(
            displayName = "Home & Family",
            houses = listOf(4),
            description = "Home life, family roots, domestic foundation, emotional security, private life",
            icon = "🏠"
        ),
        CREATIVITY_ROMANCE(
            displayName = "Creativity & Romance",
            houses = listOf(5),
            description = "Creative expression, romance, children, pleasure, hobbies, fun, self-expression",
            icon = "❤️"
        ),
        HEALTH_WORK(
            displayName = "Health & Daily Work",
            houses = listOf(6),
            description = "Daily routines, health, service, work environment, habits, pets, wellness",
            icon = "⚕️"
        ),
        RELATIONSHIPS(
            displayName = "Relationships & Partnerships",
            houses = listOf(7),
            description = "One-on-one relationships, marriage, business partnerships, contracts, open enemies",
            icon = "💑"
        ),
        TRANSFORMATION(
            displayName = "Transformation & Intimacy",
            houses = listOf(8),
            description = "Transformation, intimacy, shared resources, inheritance, psychology, death and rebirth",
            icon = "🦋"
        ),
        EXPANSION(
            displayName = "Travel & Philosophy",
            houses = listOf(9),
            description = "Higher education, long-distance travel, philosophy, religion, publishing, beliefs",
            icon = "🌍"
        ),
        CAREER(
            displayName = "Career & Public Image",
            houses = listOf(10),
            description = "Career, public reputation, status, achievements, authority, life direction",
            icon = "🏆"
        ),
        COMMUNITY(
            displayName = "Friends & Community",
            houses = listOf(11),
            description = "Friendships, social groups, community, hopes, dreams, humanitarian causes, networks",
            icon = "🤝"
        ),
        SPIRITUALITY(
            displayName = "Spirituality & Inner Life",
            houses = listOf(12),
            description = "Spirituality, hidden matters, subconscious, solitude, healing, karma, transcendence",
            icon = "🌙"
        )
    }

    /**
     * Result of analyzing transit aspects for a life theme
     */
    data class ThemeActivation(
        val theme: LifeTheme,
        val score: Int,  // Positive for harmonious, negative for challenging
        val harmonious: Int,  // Count of harmonious aspects (trine, sextile)
        val challenging: Int,  // Count of challenging aspects (square, opposition)
        val neutral: Int,  // Count of neutral aspects (conjunction)
        val totalAspects: Int,
        val aspectBreakdown: Map<String, Int>,  // Aspect type -> count
        val affectedHouses: Set<Int>  // Which houses are being aspected
    )

    /**
     * Analyze all life themes based on current transit aspects
     * @param transitAspects List of transit aspects
     * @param natalPlanets List of natal planet positions (to look up houses)
     * @param transitPlanets List of current transiting planet positions (optional)
     */
    fun analyzeLifeThemes(
        transitAspects: List<TransitAspect>,
        natalPlanets: List<PlanetPosition>,
        transitPlanets: List<PlanetPosition> = emptyList()
    ): List<ThemeActivation> {
        // Create a map of planet name to house
        val planetHouses = natalPlanets.associate { it.name.lowercase() to it.house }

        // Create a map of transiting planet name to house (if transit planets provided)
        val transitHouses = transitPlanets.associate { it.name.lowercase() to it.house }

        android.util.Log.d("ThemeAnalysis", "=== STARTING THEME ANALYSIS ===")
        android.util.Log.d("ThemeAnalysis", "Transit aspects: ${transitAspects.size}")
        android.util.Log.d("ThemeAnalysis", "Natal planets with houses: ${planetHouses}")
        android.util.Log.d("ThemeAnalysis", "Transit planets with houses: ${transitHouses}")

        // Log planets by house
        (1..12).forEach { house ->
            val planetsInHouse = planetHouses.filter { it.value == house }.keys
            if (planetsInHouse.isNotEmpty()) {
                android.util.Log.d("ThemeAnalysis", "House $house natal planets: $planetsInHouse")
            }
        }

        transitAspects.forEach { aspect ->
            android.util.Log.d("ThemeAnalysis", "Aspect: ${aspect.transitingPlanet} ${aspect.aspectType} ${aspect.natalPlanet}")
        }

        return LifeTheme.values().map { theme ->
            analyzeTheme(theme, transitAspects, planetHouses, transitHouses)
        }.sortedByDescending { it.score.coerceAtLeast(0) + it.totalAspects }  // Sort by activity level
    }

    /**
     * Analyze a single life theme
     */
    private fun analyzeTheme(
        theme: LifeTheme,
        transitAspects: List<TransitAspect>,
        planetHouses: Map<String, Int>,
        transitHouses: Map<String, Int>
    ): ThemeActivation {
        // Find all aspects that affect this theme's houses
        // An aspect is relevant if EITHER:
        // 1. The natal planet being aspected is in this theme's house(s), OR
        // 2. The transiting planet making the aspect is currently in this theme's house(s)
        val relevantAspects = transitAspects.filter { aspect ->
            val natalPlanetHouse = planetHouses[aspect.natalPlanet.lowercase()]
            val transitingPlanetHouse = transitHouses[aspect.transitingPlanet.lowercase()]

            val matchesNatal = natalPlanetHouse != null && natalPlanetHouse in theme.houses
            val matchesTransit = transitingPlanetHouse != null && transitingPlanetHouse in theme.houses

            if (matchesNatal || matchesTransit) {
                android.util.Log.d("ThemeAnalysis", "${theme.displayName} (house ${theme.houses.first()}): ${aspect.transitingPlanet} (house $transitingPlanetHouse) ${aspect.aspectType} natal ${aspect.natalPlanet} (house $natalPlanetHouse) - matchesNatal=$matchesNatal, matchesTransit=$matchesTransit")
            }

            matchesNatal || matchesTransit
        }

        // Count harmonious vs challenging aspects
        var harmonious = 0
        var challenging = 0
        var neutral = 0
        val aspectBreakdown = mutableMapOf<String, Int>()
        val affectedHouses = mutableSetOf<Int>()

        relevantAspects.forEach { aspect ->
            // Track which houses are being aspected (both natal and transit)
            val natalPlanetHouse = planetHouses[aspect.natalPlanet.lowercase()]
            if (natalPlanetHouse != null && natalPlanetHouse in theme.houses) {
                affectedHouses.add(natalPlanetHouse)
            }

            val transitingPlanetHouse = transitHouses[aspect.transitingPlanet.lowercase()]
            if (transitingPlanetHouse != null && transitingPlanetHouse in theme.houses) {
                affectedHouses.add(transitingPlanetHouse)
            }

            // Count aspect types
            aspectBreakdown[aspect.aspectType] = aspectBreakdown.getOrDefault(aspect.aspectType, 0) + 1

            // Categorize by tone
            when (getAspectTone(aspect.aspectType)) {
                "harmonious" -> harmonious++
                "challenging" -> challenging++
                else -> neutral++
            }
        }

        // Calculate score (use applying from first aspect if any exist)
        val applying = relevantAspects.firstOrNull()?.applying ?: false
        val score = calculateThemeScore(harmonious, challenging, neutral, applying)

        return ThemeActivation(
            theme = theme,
            score = score,
            harmonious = harmonious,
            challenging = challenging,
            neutral = neutral,
            totalAspects = relevantAspects.size,
            aspectBreakdown = aspectBreakdown,
            affectedHouses = affectedHouses
        )
    }

    /**
     * Calculate theme score based on aspect qualities
     */
    private fun calculateThemeScore(harmonious: Int, challenging: Int, neutral: Int, applying: Boolean): Int {
        // Base score from aspect types
        val baseScore = (harmonious * 3) - (challenging * 2) + (neutral * 1)

        // Applying aspects get a 20% bonus
        val applyingMultiplier = if (applying) 1.2 else 1.0

        return (baseScore * applyingMultiplier).toInt()
    }

    /**
     * Get aspect tone (harmonious, challenging, or neutral)
     */
    private fun getAspectTone(aspectType: String): String {
        return when (aspectType.lowercase()) {
            "trine", "sextile" -> "harmonious"
            "square", "opposition" -> "challenging"
            "conjunction" -> "neutral"
            "quincunx" -> "challenging"
            "semisextile" -> "harmonious"
            "semisquare", "sesquisquare" -> "challenging"
            else -> "neutral"
        }
    }

    /**
     * Get a summary message for a theme activation
     */
    fun getThemeSummary(activation: ThemeActivation): String {
        if (activation.totalAspects == 0) {
            return "No current transits affecting ${activation.theme.displayName.lowercase()}"
        }

        val intensity = when {
            activation.totalAspects >= 5 -> "Highly active"
            activation.totalAspects >= 3 -> "Very active"
            activation.totalAspects >= 2 -> "Active"
            else -> "Lightly active"
        }

        val tone = when {
            activation.score > 5 -> "with very favorable energy"
            activation.score > 0 -> "with favorable energy"
            activation.score < -5 -> "with very challenging energy"
            activation.score < 0 -> "with challenging energy"
            else -> "with mixed energy"
        }

        val housesText = if (activation.affectedHouses.size > 1) {
            "houses ${activation.affectedHouses.sorted().joinToString(", ")}"
        } else {
            "house ${activation.affectedHouses.first()}"
        }

        return "$intensity in $housesText $tone"
    }

    /**
     * Get detailed breakdown text
     */
    fun getDetailedBreakdown(activation: ThemeActivation): String {
        if (activation.totalAspects == 0) return ""

        val parts = mutableListOf<String>()

        if (activation.harmonious > 0) {
            parts.add("${activation.harmonious} harmonious aspect${if (activation.harmonious > 1) "s" else ""}")
        }
        if (activation.challenging > 0) {
            parts.add("${activation.challenging} challenging aspect${if (activation.challenging > 1) "s" else ""}")
        }
        if (activation.neutral > 0) {
            parts.add("${activation.neutral} neutral aspect${if (activation.neutral > 1) "s" else ""}")
        }

        return parts.joinToString(", ")
    }
}