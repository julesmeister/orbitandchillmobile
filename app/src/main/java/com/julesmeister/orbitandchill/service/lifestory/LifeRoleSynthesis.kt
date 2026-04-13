package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.NatalInsightsService

/**
 * Life Role Synthesis Service
 * 
 * Creates cohesive narrative synthesis combining:
 * - Chart Sect (Day/Night + Most Positive/Challenging planets)
 * - Chart Ruler placement (where the "avatar" of the person is)
 * - House stelliums (areas of concentrated energy)
 * 
 * Based on Chris Brennan's approach of connecting multiple chart factors
 * into a unified life story narrative rather than isolated interpretations.
 * 
 * Key concept: "The person becomes the avatar of their chart ruler in the 
 * house where it's placed." This creates a coherent life role narrative.
 */
object LifeRoleSynthesis {

    data class LifeRole(
        val roleTitle: String,
        val roleDescription: String,
        val primaryGift: String,
        val primaryChallenge: String,
        val lifeThemes: List<String>,
        val narrativeArc: String
    )

    data class SynthesizedTheme(
        val themeName: String,
        val connectedHouses: List<Int>,
        val involvedPlanets: List<String>,
        val interpretation: String,
        val lifeManifestation: String
    )

    /**
     * Synthesize a complete life role based on chart sect and ruler placement
     * This creates the "avatar" concept - the person becomes the embodiment 
     * of their chart ruler in the house where it's placed
     */
    fun synthesizeLifeRole(
        chartData: NatalChartData,
        insights: NatalInsightsService.NatalInsights,
        sectInfo: LifeStoryService.ChartSectInfo
    ): LifeRole {
        val ruler = insights.chartRuler
        val isDayChart = sectInfo.isDayChart
        val mostPositive = sectInfo.mostPositivePlanet
        val mostChallenging = sectInfo.mostChallengingPlanet

        // Find planet positions
        val rulerPlanet = ruler?.rulerPlanet?.let { planetName ->
            chartData.planets.find { it.name.equals(planetName, ignoreCase = true) }
        }
        
        val positivePlanet = chartData.planets.find { it.name.equals(mostPositive, ignoreCase = true) }
        val challengingPlanet = chartData.planets.find { it.name.equals(mostChallenging, ignoreCase = true) }

        // Build the role title based on ruler + house combination
        val roleTitle = buildRoleTitle(ruler, rulerPlanet?.house, isDayChart)
        
        // Build role description combining sect analysis with ruler placement
        val roleDescription = buildRoleDescription(
            ruler, rulerPlanet, positivePlanet, challengingPlanet, isDayChart, mostPositive, mostChallenging
        )

        // Identify primary gift (from most positive planet + its house)
        val primaryGift = buildPrimaryGift(positivePlanet, isDayChart)

        // Identify primary challenge (from most challenging planet + its house)
        val primaryChallenge = buildPrimaryChallenge(challengingPlanet, isDayChart)

        // Extract life themes from stelliums and concentrations
        val lifeThemes = extractLifeThemes(insights, rulerPlanet?.house)

        // Create narrative arc
        val narrativeArc = buildNarrativeArc(ruler, rulerPlanet, positivePlanet, challengingPlanet, isDayChart)

        return LifeRole(
            roleTitle = roleTitle,
            roleDescription = roleDescription,
            primaryGift = primaryGift,
            primaryChallenge = primaryChallenge,
            lifeThemes = lifeThemes,
            narrativeArc = narrativeArc
        )
    }

    /**
     * Find synthesized themes - areas where multiple chart factors converge
     * Example: 7th house stellium + Venus ruling it + Day chart = "The Connector"
     */
    fun findSynthesizedThemes(
        chartData: NatalChartData,
        insights: NatalInsightsService.NatalInsights,
        sectInfo: LifeStoryService.ChartSectInfo
    ): List<SynthesizedTheme> {
        val themes = mutableListOf<SynthesizedTheme>()
        
        // Analyze each stellium for synthesis with ruler
        insights.stelliums.forEach { stellium ->
            val houseNumber = extractHouseNumber(stellium.location)
            if (houseNumber != null) {
                val rulerOfHouse = getRulerOfHouse(houseNumber, chartData)
                val theme = synthesizeStelliumTheme(stellium, houseNumber, rulerOfHouse, sectInfo)
                themes.add(theme)
            }
        }

        // Check for chart ruler in angular house (1, 4, 7, 10)
        insights.chartRuler?.rulerHouse?.let { rulerHouse ->
            if (rulerHouse in listOf(1, 4, 7, 10)) {
                val angularTheme = synthesizeAngularRulerTheme(rulerHouse, insights.chartRuler, sectInfo)
                themes.add(angularTheme)
            }
        }

        return themes
    }

    private fun buildRoleTitle(ruler: NatalInsightsService.ChartRulerInfo?, rulerHouse: Int?, isDayChart: Boolean): String {
        val planet = ruler?.rulerDisplayName ?: "Unknown"
        
        return when (rulerHouse) {
            1 -> if (isDayChart) "The Bright Pioneer" else "The Intuitive Trailblazer"
            2 -> if (isDayChart) "The Resource Builder" else "The Value Guardian"
            3 -> if (isDayChart) "The Knowledge Messenger" else "The Story Weaver"
            4 -> if (isDayChart) "The Foundation Keeper" else "The Root Protector"
            5 -> if (isDayChart) "The Creative Director" else "The Joy Bringer"
            6 -> if (isDayChart) "The Service Leader" else "The Healing Helper"
            7 -> if (isDayChart) "The Relationship Catalyst" else "The Partnership Mirror"
            8 -> if (isDayChart) "The Transformation Guide" else "The Depth Explorer"
            9 -> if (isDayChart) "The Wisdom Seeker" else "The Truth Pilgrim"
            10 -> if (isDayChart) "The Public Achiever" else "The Authority Builder"
            11 -> if (isDayChart) "The Community Organizer" else "The Hope Networker"
            12 -> if (isDayChart) "The Behind-the-Scenes Strategist" else "The Spiritual Conduit"
            else -> "The ${planet} Embodied"
        }
    }

    private fun buildRoleDescription(
        ruler: NatalInsightsService.ChartRulerInfo?,
        rulerPlanet: com.julesmeister.orbitandchill.data.PlanetPosition?,
        positivePlanet: com.julesmeister.orbitandchill.data.PlanetPosition?,
        challengingPlanet: com.julesmeister.orbitandchill.data.PlanetPosition?,
        isDayChart: Boolean,
        mostPositive: String,
        mostChallenging: String
    ): String {
        val parts = mutableListOf<String>()
        
        val rulerName = ruler?.rulerDisplayName ?: "your chart ruler"
        val rulerHouse = rulerPlanet?.house ?: 0
        
        // Opening: Chart ruler as avatar
        parts.add("As someone with $rulerName as your chart ruler placed in the ${getHouseName(rulerHouse)}, ")
        parts.add("you naturally embody the qualities of this planet in that area of life. ")
        
        // Sect influence
        if (isDayChart) {
            parts.add("Born during the day, your most positive planet is $mostPositive ")
            parts.add("(where you find natural luck) and your challenge is $mostChallenging")
            parts.add(" (where you may face obstacles or need to develop strength). ")
            
            // Specific day chart synthesis
            when (mostPositive) {
                "Jupiter" -> parts.add("Jupiter's placement shows where you naturally bring growth and positivity to others. ")
                "Venus" -> parts.add("Venus brings harmony and attraction to its house area. ")
            }
        } else {
            parts.add("Born at night, your most positive planet is $mostPositive ")
            parts.add("(your natural gift) and your challenge is $mostChallenging")
            parts.add(" (requiring patience and persistence). ")
            
            when (mostPositive) {
                "Venus" -> parts.add("Venus in a night chart brings special blessing to relationships and creative matters. ")
                "Moon" -> parts.add("The Moon's placement emphasizes intuition and emotional intelligence. ")
            }
        }
        
        // Ruler house specifics
        parts.add(buildRulerHouseSynthesis(rulerHouse, rulerName, isDayChart))
        
        return parts.joinToString("")
    }

    private fun buildPrimaryGift(positivePlanet: com.julesmeister.orbitandchill.data.PlanetPosition?, isDayChart: Boolean): String {
        if (positivePlanet == null) return "Natural resilience and adaptability"
        
        val planet = positivePlanet.name
        val house = positivePlanet.house
        val houseName = getHouseName(house)
        
        return when (planet) {
            "Jupiter" -> when (house) {
                1 -> "Natural optimism and confidence that inspires others"
                2 -> "Financial luck and ability to attract resources"
                6 -> "Bringing positivity and growth to workplace and health routines"
                7 -> "Expanding others through relationships and partnerships"
                10 -> "Career success and public recognition comes naturally"
                11 -> "Building communities and connecting people"
                else -> "Growth and expansion in $houseName matters"
            }
            "Venus" -> when (house) {
                1 -> "Natural charm and attractive presence"
                2 -> "Creating beauty and value in material things"
                7 -> "Deep capacity for harmony in relationships"
                10 -> "Professional grace and diplomatic success"
                else -> "Harmony and artistic sensibility in $houseName"
            }
            else -> "The blessing of $planet in your $houseName"
        }
    }

    private fun buildPrimaryChallenge(challengingPlanet: com.julesmeister.orbitandchill.data.PlanetPosition?, isDayChart: Boolean): String {
        if (challengingPlanet == null) return "Learning patience and persistence"
        
        val planet = challengingPlanet.name
        val house = challengingPlanet.house
        val houseName = getHouseName(house)
        
        return when (planet) {
            "Mars" -> when (house) {
                1 -> "Managing impulsiveness and channeling energy constructively"
                5 -> "Learning patience with romance and creative projects"
                7 -> "Navigating conflict in relationships without burning bridges"
                else -> "Directing energy wisely in $houseName matters"
            }
            "Saturn" -> when (house) {
                1 -> "Building self-confidence and overcoming self-doubt"
                4 -> "Creating emotional security despite early challenges"
                7 -> "Learning commitment without losing independence"
                10 -> "Achieving recognition through sustained effort over time"
                else -> "Developing mastery and responsibility in $houseName"
            }
            else -> "Working with $planet's lessons in your $houseName"
        }
    }

    private fun extractLifeThemes(insights: NatalInsightsService.NatalInsights, rulerHouse: Int?): List<String> {
        val themes = mutableListOf<String>()
        
        // Add stellium themes
        insights.stelliums.forEach { stellium ->
            val theme = when {
                stellium.location.contains("7th") -> "Deep relationship focus - connections transform your life"
                stellium.location.contains("10th") -> "Career as calling - public life is central"
                stellium.location.contains("5th") -> "Creativity and self-expression drive your story"
                stellium.location.contains("9th") -> "Expanding horizons through learning and travel"
                stellium.location.contains("4th") -> "Home and family roots shape your path"
                else -> "Concentrated energy in ${stellium.location}"
            }
            themes.add(theme)
        }
        
        // Add chart ruler theme
        rulerHouse?.let { house ->
            val rulerTheme = when (house) {
                7 -> "Your identity develops through significant relationships"
                10 -> "Career and public achievement define your journey"
                4 -> "Home life and emotional foundations are central"
                1 -> "Self-development and personal identity lead your story"
                9 -> "Learning, travel, and expanding worldviews drive you"
                else -> "House $house themes are central to your life narrative"
            }
            themes.add(rulerTheme)
        }
        
        return themes
    }

    private fun buildNarrativeArc(
        ruler: NatalInsightsService.ChartRulerInfo?,
        rulerPlanet: com.julesmeister.orbitandchill.data.PlanetPosition?,
        positivePlanet: com.julesmeister.orbitandchill.data.PlanetPosition?,
        challengingPlanet: com.julesmeister.orbitandchill.data.PlanetPosition?,
        isDayChart: Boolean
    ): String {
        val parts = mutableListOf<String>()
        
        // Beginning: Early life focus
        parts.add("Your life story begins with the development of ")
        when (rulerPlanet?.house) {
            1 -> parts.add("a strong sense of self and personal identity")
            2 -> parts.add("values and understanding of what matters")
            3 -> parts.add("curiosity and communication skills")
            4 -> parts.add("emotional foundations and family connections")
            5 -> parts.add("creative expression and joy")
            6 -> parts.add("work ethic and service to others")
            7 -> parts.add("relationship skills and partnership dynamics")
            8 -> parts.add("resilience through transformational experiences")
            9 -> parts.add("a quest for meaning and higher understanding")
            10 -> parts.add("ambition and awareness of public reputation")
            11 -> parts.add("social consciousness and community belonging")
            12 -> parts.add("inner awareness and spiritual sensitivity")
            else -> parts.add("your unique path")
        }
        parts.add(". ")
        
        // Middle: The challenge and growth
        val challengePlanet = challengingPlanet?.name ?: "challenge"
        parts.add("Along the way, you encounter the lessons of $challengePlanet, ")
        parts.add("which initially appear as obstacles but eventually become ")
        parts.add("sources of strength and wisdom. ")
        
        // Resolution: The gift
        val giftPlanet = positivePlanet?.name ?: "growth"
        parts.add("Your greatest gift comes through $giftPlanet, ")
        parts.add("where you naturally bring positive influence to others. ")
        
        // Synthesis
        parts.add("This creates a life narrative where you ")
        if (isDayChart) {
            parts.add("bring light and growth to ")
        } else {
            parts.add("provide depth and emotional wisdom to ")
        }
        parts.add(getHouseDomain(rulerPlanet?.house))
        parts.add(" while learning to work with the challenges that ultimately forge your character.")
        
        return parts.joinToString("")
    }

    private fun buildRulerHouseSynthesis(house: Int, ruler: String, isDayChart: Boolean): String {
        return when (house) {
            1 -> "With the ruler in your 1st house, your identity is strongly defined - you are unmistakably yourself."
            2 -> "The ruler in your 2nd house emphasizes that your values and resources shape your path."
            3 -> "With the ruler in your 3rd house, communication and learning are constant themes in your story."
            4 -> "The ruler in your 4th house makes home, family, and emotional foundations central to your identity."
            5 -> "With the ruler in your 5th house, creativity, romance, and joy-seeking define your approach to life."
            6 -> "The ruler in your 6th house shows that service, work, and health routines are where you become yourself."
            7 -> "With the ruler in your 7th house, relationships are where your identity fully develops and expresses."
            8 -> "The ruler in your 8th house indicates that transformation and deep experiences shape who you are."
            9 -> "With the ruler in your 9th house, meaning, travel, and higher understanding drive your life story."
            10 -> "The ruler in your 10th house shows that career and public achievement are central to your identity."
            11 -> "With the ruler in your 11th house, community, friends, and future visions shape your path."
            12 -> "The ruler in your 12th house suggests that solitude, spirituality, and behind-the-scenes work define you."
            else -> ""
        }
    }

    private fun getHouseName(house: Int): String {
        return when (house) {
            1 -> "1st house of identity"
            2 -> "2nd house of resources"
            3 -> "3rd house of communication"
            4 -> "4th house of home"
            5 -> "5th house of creativity"
            6 -> "6th house of work and health"
            7 -> "7th house of relationships"
            8 -> "8th house of transformation"
            9 -> "9th house of higher learning"
            10 -> "10th house of career"
            11 -> "11th house of community"
            12 -> "12th house of solitude"
            else -> "house $house"
        }
    }

    private fun getHouseDomain(house: Int?): String {
        return when (house) {
            1 -> "the world through your authentic self"
            2 -> "others through your values and resources"
            3 -> "your community through communication"
            4 -> "your family and home environment"
            5 -> "creative and romantic expression"
            6 -> "daily work and service"
            7 -> "partnerships and relationships"
            8 -> "deep transformative experiences"
            9 -> "expanded understanding and meaning"
            10 -> "public achievement and career"
            11 -> "community and collective visions"
            12 -> "spiritual and hidden dimensions"
            else -> "your unique path"
        }
    }

    private fun extractHouseNumber(location: String): Int? {
        return when {
            location.contains("1st") -> 1
            location.contains("2nd") -> 2
            location.contains("3rd") -> 3
            location.contains("4th") -> 4
            location.contains("5th") -> 5
            location.contains("6th") -> 6
            location.contains("7th") -> 7
            location.contains("8th") -> 8
            location.contains("9th") -> 9
            location.contains("10th") -> 10
            location.contains("11th") -> 11
            location.contains("12th") -> 12
            else -> null
        }
    }

    private fun getRulerOfHouse(house: Int, chartData: NatalChartData): String {
        // Simplified - in real implementation would use actual sign on house cusp
        val signOnCusp = when (house) {
            1 -> "aries"
            2 -> "taurus"
            3 -> "gemini"
            4 -> "cancer"
            5 -> "leo"
            6 -> "virgo"
            7 -> "libra"
            8 -> "scorpio"
            9 -> "sagittarius"
            10 -> "capricorn"
            11 -> "aquarius"
            12 -> "pisces"
            else -> "aries"
        }
        
        return when (signOnCusp) {
            "aries", "scorpio" -> "Mars"
            "taurus", "libra" -> "Venus"
            "gemini", "virgo" -> "Mercury"
            "cancer" -> "Moon"
            "leo" -> "Sun"
            "sagittarius", "pisces" -> "Jupiter"
            "capricorn", "aquarius" -> "Saturn"
            else -> "Unknown"
        }
    }

    private fun synthesizeStelliumTheme(
        stellium: NatalInsightsService.Stellium,
        house: Int,
        ruler: String,
        sectInfo: LifeStoryService.ChartSectInfo
    ): SynthesizedTheme {
        val themeName = when (house) {
            7 -> "The Connector"
            10 -> "The Achiever"
            5 -> "The Creator"
            4 -> "The Nurturer"
            9 -> "The Explorer"
            else -> "The ${stellium.location} Concentration"
        }
        
        return SynthesizedTheme(
            themeName = themeName,
            connectedHouses = listOf(house),
            involvedPlanets = stellium.planets,
            interpretation = "You have ${stellium.planets.size} planets concentrated in your ${stellium.location}, making this area of life exceptionally significant.",
            lifeManifestation = stellium.narrative
        )
    }

    private fun synthesizeAngularRulerTheme(
        house: Int,
        ruler: NatalInsightsService.ChartRulerInfo?,
        sectInfo: LifeStoryService.ChartSectInfo
    ): SynthesizedTheme {
        val (themeName, manifestation) = when (house) {
            1 -> "The Self-Defined" to "Your identity is front and center - you lead with your authentic self"
            4 -> "The Foundation-Builder" to "Home and family create the base for everything you do"
            7 -> "The Partner" to "Relationships are where you work out your life purpose"
            10 -> "The Public Figure" to "Career and reputation drive your life narrative"
            else -> "Angular Focus" to "Public matters are central to your life story"
        }
        
        return SynthesizedTheme(
            themeName = themeName,
            connectedHouses = listOf(house),
            involvedPlanets = listOf(ruler?.rulerPlanet ?: "Unknown"),
            interpretation = "Your chart ruler in an angular house makes ${getHouseName(house)} matters highly visible and significant in your life.",
            lifeManifestation = manifestation
        )
    }
}
