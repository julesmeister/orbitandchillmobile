package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * House-based Analysis
 * Angular planets and house ruler derivations
 */

// ═════════════════════════════════════════════════════════════════════════════
// ANGULAR PLANETS ANALYZER
// ═════════════════════════════════════════════════════════════════════════════

object AngularPlanetsAnalyzer {

    fun analyzeAngularPlanets(chartData: NatalChartData): AngularPlanetsAnalysis {
        val angularHouses = listOf(1, 4, 7, 10)
        val angularHouseNames = mapOf(
            1 to ("Ascendant" to "Self & Identity"),
            4 to ("IC" to "Home & Roots"),
            7 to ("Descendant" to "Relationships & Others"),
            10 to ("Midheaven" to "Career & Public Standing")
        )

        val angularPlanets = chartData.planets
            .filter { it.house in angularHouses }
            .map { planet ->
                val (angleName, houseName) = angularHouseNames[planet.house] ?: ("Angle" to "House ${planet.house}")
                AngularPlanetInfo(
                    planet = planet.name,
                    house = planet.house,
                    houseName = houseName,
                    angularType = angleName,
                    interpretation = buildAngularPlanetInterpretation(planet.name, planet.house, angleName),
                    visibilityScore = calculateVisibilityScore(planet.name, planet.house)
                )
            }
            .sortedByDescending { it.visibilityScore }

        val mostAngular = angularPlanets.firstOrNull()

        val angularSummary = when {
            angularPlanets.isEmpty() -> "No planets in angular houses — your life themes are more internal and developmental."
            angularPlanets.size == 1 -> "One planet prominently placed in an angular house, highlighting ${mostAngular?.houseName?.lowercase()}."
            angularPlanets.size >= 3 -> "Multiple planets in angular houses — your life is highly visible and eventful, with significant public or relationship themes."
            else -> "${angularPlanets.size} planets in angular houses, bringing focus to ${angularPlanets.joinToString(" and ") { it.houseName.lowercase() }}."
        }

        val lifeVisibility = when {
            mostAngular == null -> "Your path unfolds more privately, with internal development taking precedence over public visibility."
            mostAngular.house == 1 -> "You lead with your authentic self — people see who you are immediately."
            mostAngular.house == 4 -> "Your home life and private foundations are central to your life story."
            mostAngular.house == 7 -> "Relationships define you — your story is written with significant others."
            mostAngular.house == 10 -> "Your career and public standing are highly visible — you're meant to be seen."
            else -> ""
        }

        return AngularPlanetsAnalysis(
            angularPlanets = angularPlanets,
            mostAngularPlanet = mostAngular,
            angularHouseSummary = angularSummary,
            lifeVisibility = lifeVisibility
        )
    }

    private fun buildAngularPlanetInterpretation(planet: String, house: Int, angleName: String): String {
        val houseFocus = when (house) {
            1 -> "identity and self-expression"
            4 -> "home life and emotional foundations"
            7 -> "relationships and partnerships"
            10 -> "career and public reputation"
            else -> "this life area"
        }
        return "Your $planet is angular at the $angleName, making $houseFocus highly prominent and visible in your life story."
    }

    private fun calculateVisibilityScore(planet: String, house: Int): Int {
        var score = 5 // Base score for being angular
        score += when (planet) {
            "Sun", "Moon" -> 3 // Luminaries are most visible
            "Mercury", "Venus", "Mars" -> 2 // Personal planets
            "Jupiter", "Saturn" -> 2 // Social planets
            else -> 1
        }
        score += when (house) {
            1, 10 -> 2 // Ascendant and MC most visible
            4, 7 -> 1 // IC and Descendant
            else -> 0
        }
        return score
    }
}

// ═════════════════════════════════════════════════════════════════════════════
// HOUSE RULER ANALYZER
// ═════════════════════════════════════════════════════════════════════════════

object HouseRulerAnalyzer {

    fun analyzeHouseRulerDerivations(chartData: NatalChartData): List<HouseRulerDerivation> {
        val derivations = mutableListOf<HouseRulerDerivation>()

        val houseRulers = (1..12).associateWith { house ->
            getRulerOfHouse(house)
        }

        houseRulers.forEach { (ruledHouse, ruler) ->
            val rulerPlanet = chartData.planets.find { it.name.equals(ruler, ignoreCase = true) }
            if (rulerPlanet != null) {
                val derivation = createHouseRulerDerivation(
                    ruledHouse = ruledHouse,
                    rulerPlanet = ruler,
                    rulerPlacementHouse = rulerPlanet.house
                )
                derivations.add(derivation)
            }
        }

        return derivations.filter { it.ruledHouse != it.rulerPlacementHouse }
    }

    fun getRulerOfHouse(house: Int): String {
        return when (house) {
            1 -> "Mars" // Aries
            2 -> "Venus" // Taurus
            3 -> "Mercury" // Gemini
            4 -> "Moon" // Cancer
            5 -> "Sun" // Leo
            6 -> "Mercury" // Virgo
            7 -> "Venus" // Libra
            8 -> "Mars" // Scorpio (Pluto in modern)
            9 -> "Jupiter" // Sagittarius
            10 -> "Saturn" // Capricorn
            11 -> "Saturn" // Aquarius (Uranus in modern)
            12 -> "Jupiter" // Pisces (Neptune in modern)
            else -> "Unknown"
        }
    }

    private fun createHouseRulerDerivation(
        ruledHouse: Int,
        rulerPlanet: String,
        rulerPlacementHouse: Int
    ): HouseRulerDerivation {
        val ruledHouseName = getFullHouseName(ruledHouse)
        val placementName = getFullHouseName(rulerPlacementHouse)

        val (meaning, manifestation) = when (ruledHouse to rulerPlacementHouse) {
            1 to 7 -> "Your self-identity develops through relationships" to "You discover who you are primarily through partnership and one-on-one connections"
            4 to 7 -> "Your family becomes connected to your partnerships" to "Friends become like family, or you create family through marriage/partnership"
            7 to 4 -> "Your partnerships are rooted in home life" to "You prefer relationships with people who feel like 'home' or you live with partners early"
            2 to 10 -> "Your resources support your career" to "Your income and assets are closely tied to your professional success and public standing"
            10 to 2 -> "Your career builds your resources" to "You earn money through your career, and your reputation creates financial opportunities"
            3 to 9 -> "Your everyday mind seeks higher meaning" to "Your curiosity and learning naturally lead to philosophy, travel, or higher education"
            9 to 3 -> "Your wisdom is expressed through communication" to "You share your beliefs and knowledge through writing, teaching, or local community"
            5 to 11 -> "Your creativity serves the community" to "Your personal creative expression finds an audience or contributes to collective goals"
            11 to 5 -> "Your community supports your creativity" to "Friends and groups encourage your self-expression and creative projects"
            6 to 12 -> "Your daily work connects to spiritual or hidden matters" to "Your job may involve helping others, healing, or working behind the scenes"
            12 to 6 -> "Your inner life is expressed through service" to "You process spiritual or unconscious matters through daily routines and helping others"
            1 to 10 -> "Your identity is expressed through career" to "You are what you do — your career defines you and you're highly visible publicly"
            10 to 1 -> "Your career shapes your identity" to "Your professional path transforms who you are and how you see yourself"
            2 to 7 -> "Your resources support partnerships" to "You provide material or financial support to partners, or money comes through relationships"
            7 to 2 -> "Partnerships affect your resources" to "Marriage or business partnerships significantly impact your financial situation"
            3 to 6 -> "Your communication serves your work" to "Your skills are applied to daily tasks, or you communicate as part of your job"
            6 to 3 -> "Your work involves communication" to "Your daily routines involve writing, speaking, or working with siblings/neighbors"
            5 to 10 -> "Your creativity becomes your career" to "You may work in creative fields, or your self-expression contributes to professional success"
            10 to 5 -> "Your career involves creativity or children" to "Your profession may involve working with children, entertainment, or creative industries"
            4 to 10 -> "Your home life supports your career" to "Your family provides foundation for professional success, or you work from home"
            10 to 4 -> "Your career affects your home life" to "Your professional status influences where and how you live"
            8 to 2 -> "Transformation affects your resources" to "Inheritance, debt, or shared finances significantly impact your personal resources"
            2 to 8 -> "Your resources go through transformation" to "You invest deeply, share resources with others, or experience financial transformation"
            11 to 2 -> "Your community brings resources" to "Friends, groups, or networks provide financial opportunities or material support"
            2 to 11 -> "Your resources support community goals" to "You contribute financially to groups, or your values align with collective causes"
            9 to 10 -> "Your beliefs guide your career" to "Your philosophy, spirituality, or higher learning influences your professional path"
            10 to 9 -> "Your career expands your horizons" to "Your profession involves travel, teaching, publishing, or international connections"
            12 to 4 -> "Your inner life affects your home" to "Your private spiritual life or hidden matters influence your family and living situation"
            4 to 12 -> "Your home is a place of retreat" to "Your home serves as a sanctuary, or family matters involve hidden or spiritual elements"
            5 to 7 -> "Romance leads to partnership" to "Dating naturally progresses to committed relationships for you"
            7 to 5 -> "Partnership brings joy" to "Your relationships are a source of pleasure, creativity, and fun"
            3 to 7 -> "Communication leads to partnership" to "You meet partners through communication, writing, or local connections"
            7 to 3 -> "Partnerships involve communication" to "Your relationships emphasize talking, learning together, or sharing ideas"
            1 to 4 -> "Your identity is rooted in home" to "Your sense of self is closely tied to family, home, and your private life"
            4 to 1 -> "Your home life shapes your identity" to "Your family and upbringing fundamentally influence who you are"
            1 to 1 -> "Your chart ruler is in its own house" to "This house theme is doubly emphasized in your life"
            else -> {
                val area1 = getHouseTheme(ruledHouse)
                val area2 = getHouseTheme(rulerPlacementHouse)
                "Your $area1 connects to your $area2" to "Matters of the ${ruledHouse}th house unfold through ${area2} themes"
            }
        }

        return HouseRulerDerivation(
            ruledHouse = ruledHouse,
            ruledHouseName = ruledHouseName,
            rulerPlanet = rulerPlanet,
            rulerPlacementHouse = rulerPlacementHouse,
            rulerPlacementName = placementName,
            connectionMeaning = meaning,
            lifeManifestation = manifestation
        )
    }

    fun getFullHouseName(house: Int): String {
        return when (house) {
            1 -> "1st House (Identity)"
            2 -> "2nd House (Resources)"
            3 -> "3rd House (Communication)"
            4 -> "4th House (Home)"
            5 -> "5th House (Creativity)"
            6 -> "6th House (Work/Health)"
            7 -> "7th House (Partnership)"
            8 -> "8th House (Transformation)"
            9 -> "9th House (Higher Learning)"
            10 -> "10th House (Career)"
            11 -> "11th House (Community)"
            12 -> "12th House (Spirituality)"
            else -> "House $house"
        }
    }

    fun getHouseTheme(house: Int): String {
        return when (house) {
            1 -> "identity"
            2 -> "resources and values"
            3 -> "communication"
            4 -> "home and family"
            5 -> "creativity and romance"
            6 -> "daily work"
            7 -> "relationships"
            8 -> "transformation"
            9 -> "higher understanding"
            10 -> "career"
            11 -> "community"
            12 -> "spiritual life"
            else -> "life area"
        }
    }
}
