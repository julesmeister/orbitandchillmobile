package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.CAREER_HOUSES
import com.julesmeister.orbitandchill.service.CAREER_HOUSE_THEMES
import com.julesmeister.orbitandchill.service.HOUSE_THEMES
import com.julesmeister.orbitandchill.service.MODERN_RULERS
import com.julesmeister.orbitandchill.service.PERSONAL_PLANETS
import com.julesmeister.orbitandchill.service.getElementForSign
import com.julesmeister.orbitandchill.service.TRADITIONAL_RULERS
import com.julesmeister.orbitandchill.service.ZODIAC_SIGNS
import com.julesmeister.orbitandchill.service.career.CareerConstants.CAREER_DESCRIPTIONS
import com.julesmeister.orbitandchill.service.career.CareerConstants.ELEMENT_CAREER_TRAITS
import com.julesmeister.orbitandchill.service.career.CareerConstants.PLANET_CAREER_KEYWORDS
import com.julesmeister.orbitandchill.service.getOrdinalSuffix
import io.github.cosinekitty.astronomy.Body
import io.github.cosinekitty.astronomy.equatorialToEcliptic
import io.github.cosinekitty.astronomy.geoVector
import io.github.cosinekitty.astronomy.Time
import java.time.LocalDateTime
import kotlin.math.floor

internal object CareerCalculator {

    fun analyzeHouse(houseNumber: Int, chartData: NatalChartData): HouseCareerAnalysis {
        val house = chartData.houses.find { it.number == houseNumber }
            ?: return HouseCareerAnalysis(
                houseNumber = houseNumber,
                sign = "Unknown",
                signElement = "Unknown",
                planetsInHouse = emptyList(),
                interpretation = "House data not available",
                careerRelevance = 0.5f
            )

        val signIndex = (house.cusp / 30.0).toInt().coerceIn(0, 11)
        val sign = ZODIAC_SIGNS[signIndex]
        val element = getElementForSign(sign)
        val planetsInHouse = chartData.planets.filter { it.house == houseNumber }

        val relevance = when (houseNumber) {
            10 -> 1.0f
            2 -> 0.7f
            6 -> 0.8f
            else -> 0.5f
        }

        return HouseCareerAnalysis(
            houseNumber = houseNumber,
            sign = sign,
            signElement = element,
            planetsInHouse = planetsInHouse,
            interpretation = "", // Built by interpreter
            careerRelevance = relevance
        )
    }

    fun findCareerRuler(chartData: NatalChartData): CareerRulerAnalysis {
        val house10 = chartData.houses.find { it.number == 10 }
            ?: return CareerRulerAnalysis(
                rulerPlanet = "Unknown",
                modernRuler = "Unknown",
                rulerSign = "Unknown",
                rulerHouse = 0,
                rulerElement = "Unknown",
                interpretation = "Midheaven data not available",
                influenceScore = 0.5f
            )

        val signIndex = (house10.cusp / 30.0).toInt().coerceIn(0, 11)
        val sign = ZODIAC_SIGNS[signIndex]
        val traditionalRuler = TRADITIONAL_RULERS[sign] ?: "Sun"
        val modernRuler = MODERN_RULERS[sign] ?: traditionalRuler

        val rulerPosition = chartData.planets.find { it.name == modernRuler }
            ?: chartData.planets.find { it.name == traditionalRuler }

        val rulerHouse = rulerPosition?.house ?: 1
        val rulerSign = rulerPosition?.sign ?: sign
        val rulerElement = getElementForSign(rulerSign)

        return CareerRulerAnalysis(
            rulerPlanet = traditionalRuler,
            modernRuler = modernRuler,
            rulerSign = rulerSign,
            rulerHouse = rulerHouse,
            rulerElement = rulerElement,
            interpretation = "", // Built by interpreter
            influenceScore = 0.9f
        )
    }

    fun findPlanetaryClusters(chartData: NatalChartData): List<PlanetaryCluster> {
        val clusters = mutableListOf<PlanetaryCluster>()
        val planetsByHouse = chartData.planets.groupBy { it.house }

        planetsByHouse.forEach { (house, planets) ->
            if (planets.size >= 3) {
                val planetNames = planets.map { it.name }
                clusters.add(PlanetaryCluster(
                    planets = planetNames,
                    house = house,
                    description = "", // Built by interpreter
                    careerImpact = calculateClusterImpact(planets)
                ))
            }
        }

        return clusters.sortedByDescending { it.careerImpact }
    }

    private fun calculateClusterImpact(planets: List<PlanetPosition>): Float {
        var score = 0.5f
        score += (planets.size - 3) * 0.1f
        val personalCount = planets.count { it.name in PERSONAL_PLANETS }
        score += personalCount * 0.1f
        if (planets.firstOrNull()?.house in CAREER_HOUSES) {
            score += 0.2f
        }
        return score.coerceIn(0.0f, 1.0f)
    }

    fun calculateElementalBalance(chartData: NatalChartData): CareerElementalProfile {
        var fire = 0f
        var earth = 0f
        var air = 0f
        var water = 0f

        chartData.planets.forEach { planet ->
            when (getElementForSign(planet.sign)) {
                "Fire" -> fire += 1f
                "Earth" -> earth += 1f
                "Air" -> air += 1f
                "Water" -> water += 1f
            }
        }

        chartData.houses.filter { it.number in CAREER_HOUSES || it.number == 1 }.forEach { house ->
            when (getElementForSign(house.sign)) {
                "Fire" -> fire += 0.5f
                "Earth" -> earth += 0.5f
                "Air" -> air += 0.5f
                "Water" -> water += 0.5f
            }
        }

        val total = fire + earth + air + water
        return CareerElementalProfile(
            fire = if (total > 0) fire / total else 0.25f,
            earth = if (total > 0) earth / total else 0.25f,
            air = if (total > 0) air / total else 0.25f,
            water = if (total > 0) water / total else 0.25f,
            dominantElement = calculateDominant(fire, earth, air, water),
            careerImplication = "" // Built by interpreter
        )
    }

    private fun calculateDominant(fire: Float, earth: Float, air: Float, water: Float): String {
        return when {
            fire >= earth && fire >= air && fire >= water -> "Fire"
            earth >= fire && earth >= air && earth >= water -> "Earth"
            air >= fire && air >= earth && air >= water -> "Air"
            else -> "Water"
        }
    }

    fun calculateCareerPaths(
        house2: HouseCareerAnalysis,
        house6: HouseCareerAnalysis,
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis,
        elementalProfile: CareerElementalProfile,
        clusters: List<PlanetaryCluster>,
        chartData: NatalChartData
    ): List<CareerPathScore> {
        val careerScores = mutableMapOf<String, Float>()
        val matchingFactors = mutableMapOf<String, MutableList<String>>()

        // Elemental balance influence
        val elementCareers = ELEMENT_CAREER_TRAITS[elementalProfile.dominantElement] ?: emptyList()
        elementCareers.forEach { career ->
            careerScores[career] = when (elementalProfile.dominantElement) {
                "Fire" -> elementalProfile.fire
                "Earth" -> elementalProfile.earth
                "Air" -> elementalProfile.air
                "Water" -> elementalProfile.water
                else -> 0.5f
            }
            matchingFactors.getOrPut(career) { mutableListOf() }.add("${elementalProfile.dominantElement} dominance")
        }

        // Career ruler influence
        val rulerCareers = PLANET_CAREER_KEYWORDS[careerRuler.modernRuler]
            ?: PLANET_CAREER_KEYWORDS[careerRuler.rulerPlanet]
            ?: emptyList()
        rulerCareers.forEach { career ->
            careerScores[career] = (careerScores[career] ?: 0f) + (careerRuler.influenceScore * 0.3f)
            matchingFactors.getOrPut(career) { mutableListOf() }.add("${careerRuler.modernRuler} as career ruler")
        }

        // House 10 influence
        val house10Careers = ELEMENT_CAREER_TRAITS[house10.signElement] ?: emptyList()
        house10Careers.forEach { career ->
            careerScores[career] = (careerScores[career] ?: 0f) + 0.15f
            matchingFactors.getOrPut(career) { mutableListOf() }.add("10th house in ${house10.sign}")
        }

        // Stellium influences
        clusters.forEach { cluster ->
            cluster.planets.forEach { planetName ->
                val planetCareers = PLANET_CAREER_KEYWORDS[planetName] ?: emptyList()
                planetCareers.forEach { career ->
                    careerScores[career] = (careerScores[career] ?: 0f) + (cluster.careerImpact * 0.2f)
                    matchingFactors.getOrPut(career) { mutableListOf() }.add("$planetName in stellium")
                }
            }
        }

        // Individual planet influences in career houses
        chartData.planets.filter { it.house in CAREER_HOUSES }.forEach { planet ->
            val planetCareers = PLANET_CAREER_KEYWORDS[planet.name] ?: emptyList()
            planetCareers.forEach { career ->
                careerScores[career] = (careerScores[career] ?: 0f) + 0.1f
                matchingFactors.getOrPut(career) { mutableListOf() }
                    .add("${planet.name} in ${planet.house}${getOrdinalSuffix(planet.house)} house")
            }
        }

        return careerScores.map { (career, score) ->
            CareerPathScore(
                careerType = career,
                score = score.coerceIn(0.0f, 1.0f),
                description = CAREER_DESCRIPTIONS[career] ?: "Professional path utilizing your natural strengths",
                matchingFactors = matchingFactors[career]?.distinct()?.take(3) ?: emptyList()
            )
        }.sortedByDescending { it.score }.take(8)
    }

    fun calculateWorkEnvironment(
        house2: HouseCareerAnalysis,
        house6: HouseCareerAnalysis,
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis,
        elementalProfile: CareerElementalProfile
    ): WorkEnvironmentScore {
        val leadership = when {
            elementalProfile.dominantElement == "Fire" -> 0.8f
            careerRuler.modernRuler in PERSONAL_PLANETS.take(3) + "Jupiter" -> 0.75f
            house10.planetsInHouse.any { it.name in PERSONAL_PLANETS.take(3) } -> 0.7f
            else -> 0.5f
        }

        val teamwork = when {
            elementalProfile.dominantElement == "Air" -> 0.8f
            careerRuler.modernRuler in listOf("Venus", "Jupiter", "Moon") -> 0.75f
            else -> 0.5f
        }

        val independence = when {
            careerRuler.modernRuler in listOf("Uranus", "Saturn", "Sun") -> 0.8f
            elementalProfile.dominantElement in listOf("Fire", "Air") -> 0.65f
            else -> 0.5f
        }

        val structure = when {
            elementalProfile.dominantElement == "Earth" -> 0.85f
            careerRuler.modernRuler == "Saturn" -> 0.8f
            house6.planetsInHouse.any { it.name == "Saturn" } -> 0.75f
            else -> 0.5f
        }

        val creativity = when {
            elementalProfile.dominantElement in listOf("Fire", "Water") -> 0.75f
            careerRuler.modernRuler in listOf("Venus", "Neptune", "Sun") -> 0.7f
            house10.planetsInHouse.any { it.name in listOf("Venus", "Neptune") } -> 0.7f
            else -> 0.5f
        }

        val social = when {
            elementalProfile.dominantElement in listOf("Air", "Water") -> 0.75f
            careerRuler.modernRuler in PERSONAL_PLANETS.take(4) -> 0.7f
            else -> 0.5f
        }

        return WorkEnvironmentScore(
            leadershipPotential = leadership.coerceIn(0.0f, 1.0f),
            teamworkOrientation = teamwork.coerceIn(0.0f, 1.0f),
            independenceNeed = independence.coerceIn(0.0f, 1.0f),
            structurePreference = structure.coerceIn(0.0f, 1.0f),
            creativityNeed = creativity.coerceIn(0.0f, 1.0f),
            socialInteraction = social.coerceIn(0.0f, 1.0f)
        )
    }

    fun analyzeWorkStyle(
        elementalProfile: CareerElementalProfile,
        careerRuler: CareerRulerAnalysis,
        clusters: List<PlanetaryCluster>
    ): WorkStyleAnalysis {
        val primary = when (elementalProfile.dominantElement) {
            "Fire" -> "Initiator"
            "Earth" -> "Builder"
            "Air" -> "Thinker"
            "Water" -> "Nurturer"
            else -> "Adapter"
        }

        val secondary = when (careerRuler.rulerPlanet) {
            "Sun" -> "Leader"
            "Moon" -> "Supporter"
            "Mercury" -> "Analyst"
            "Venus" -> "Collaborator"
            "Mars" -> "Achiever"
            "Jupiter" -> "Visionary"
            "Saturn" -> "Master"
            "Uranus" -> "Innovator"
            "Neptune" -> "Dreamer"
            "Pluto" -> "Transformer"
            else -> "Specialist"
        }

        // Calculate contributing factors
        val contributingFactors = mutableListOf<String>()

        // Primary factor: Dominant element
        contributingFactors.add("${elementalProfile.dominantElement} element dominant")

        // Secondary factor: Career ruler
        contributingFactors.add("${careerRuler.modernRuler} as career ruler")

        // Additional factor: Ruler's house position
        val rulerHouseMeaning = when (careerRuler.rulerHouse) {
            1 -> "Career ruler in 1st house (self-driven)"
            2 -> "Career ruler in 2nd house (value-focused)"
            3 -> "Career ruler in 3rd house (communication)"
            4 -> "Career ruler in 4th house (nurturing)"
            5 -> "Career ruler in 5th house (creative)"
            6 -> "Career ruler in 6th house (service)"
            7 -> "Career ruler in 7th house (partnership)"
            8 -> "Career ruler in 8th house (transformation)"
            9 -> "Career ruler in 9th house (expansion)"
            10 -> "Career ruler in 10th house (career focus)"
            11 -> "Career ruler in 11th house (community)"
            12 -> "Career ruler in 12th house (behind scenes)"
            else -> "Career ruler in ${careerRuler.rulerHouse}th house"
        }
        contributingFactors.add(rulerHouseMeaning)

        // Stellium bonus factor (if present)
        clusters.firstOrNull()?.let { cluster ->
            contributingFactors.add("${cluster.planets.size} planets in ${cluster.house}th house concentration")
        }

        return WorkStyleAnalysis(
            primaryStyle = primary,
            secondaryStyle = secondary,
            description = "", // Built by interpreter
            idealRoles = emptyList(), // Built by interpreter
            contributingFactors = contributingFactors.take(4)
        )
    }

    // NEW: Calculate Timing Layer (Saturn Return, Jupiter Return, transits)
    fun calculateTimingLayer(chartData: NatalChartData, personAge: Double): TimingLayerAnalysis {
        val saturnReturn = calculateSaturnReturnStatus(personAge)
        val jupiterReturn = calculateJupiterReturnStatus(personAge)
        val activeTransits = identifyCareerTransitWindows(chartData, personAge)

        return TimingLayerAnalysis(
            saturnReturnStatus = saturnReturn,
            jupiterReturnStatus = jupiterReturn,
            activeCareerTransits = activeTransits,
            nextOpportunityWindow = calculateNextOpportunityWindow(saturnReturn, jupiterReturn, activeTransits),
            timingSummary = "" // Built by interpreter
        )
    }

    private fun calculateSaturnReturnStatus(age: Double): SaturnReturnStatus {
        val saturnReturnAges = listOf(29.5, 59.0, 88.5)
        var hasOccurred = false
        var nextReturnAge = saturnReturnAges.first()
        var yearsUntilNext = nextReturnAge - age

        for (returnAge in saturnReturnAges) {
            if (age >= returnAge) {
                hasOccurred = true
            }
            if (returnAge > age) {
                nextReturnAge = returnAge
                yearsUntilNext = returnAge - age
                break
            }
        }

        val careerPhase = when {
            age < 29.5 -> "Pre-Mastery"
            age < 35 -> "Mastery Building"
            age < 59 -> "Established Authority"
            else -> "Legacy Phase"
        }

        return SaturnReturnStatus(
            hasOccurred = hasOccurred,
            ageAtFirstReturn = 29,
            ageAtSecondReturn = 59,
            nextReturnAge = nextReturnAge.toInt(),
            yearsUntilNext = yearsUntilNext,
            interpretation = "", // Built by interpreter
            careerPhase = careerPhase
        )
    }

    private fun calculateJupiterReturnStatus(age: Double): JupiterReturnStatus {
        val jupiterInterval = 12.0
        val lastReturn = (age / jupiterInterval).toInt() * jupiterInterval.toInt()
        val nextReturnAge = lastReturn + jupiterInterval.toInt()
        val yearsUntilNext = nextReturnAge - age

        return JupiterReturnStatus(
            lastReturnAge = lastReturn,
            nextReturnAge = nextReturnAge,
            yearsUntilNext = yearsUntilNext,
            interpretation = "", // Built by interpreter
            expansionTheme = "" // Built by interpreter
        )
    }

    private fun identifyCareerTransitWindows(chartData: NatalChartData, age: Double): List<CareerTransitWindow> {
        val windows = mutableListOf<CareerTransitWindow>()

        // Career houses to check for active transits
        val careerHouses = listOf(2, 6, 10, 11)

        // Calculate actual current positions of Jupiter and Saturn
        val now = LocalDateTime.now()
        val astroTime = Time(
            now.year, now.monthValue, now.dayOfMonth,
            now.hour, now.minute, now.second.toDouble()
        )

        // Get current Jupiter position and determine which natal house it's transiting
        try {
            val jupiterGeoVec = geoVector(Body.Jupiter, astroTime, io.github.cosinekitty.astronomy.Aberration.Corrected)
            val jupiterEcliptic = equatorialToEcliptic(jupiterGeoVec)
            val jupiterLongitude = jupiterEcliptic.elon
            val jupiterHouse = determineHouseFromLongitude(jupiterLongitude, chartData.houses)

            if (jupiterHouse in careerHouses) {
                windows.add(CareerTransitWindow(
                    planet = "Jupiter",
                    targetHouse = jupiterHouse,
                    windowType = "12-month expansion",
                    timing = "Current transit",
                    opportunityDescription = "Jupiter amplifies opportunities in ${getHouseTheme(jupiterHouse)}",
                    actionRecommendation = "Take calculated risks and expand in this area"
                ))
            }
        } catch (_: Exception) {
            // If calculation fails, don't add Jupiter transit
        }

        // Get current Saturn position and determine which natal house it's transiting
        try {
            val saturnGeoVec = geoVector(Body.Saturn, astroTime, io.github.cosinekitty.astronomy.Aberration.Corrected)
            val saturnEcliptic = equatorialToEcliptic(saturnGeoVec)
            val saturnLongitude = saturnEcliptic.elon
            val saturnHouse = determineHouseFromLongitude(saturnLongitude, chartData.houses)

            if (saturnHouse in careerHouses) {
                windows.add(CareerTransitWindow(
                    planet = "Saturn",
                    targetHouse = saturnHouse,
                    windowType = "90-day experiment",
                    timing = "Current transit",
                    opportunityDescription = "Saturn demands structure and discipline in ${getHouseTheme(saturnHouse)}",
                    actionRecommendation = "Build lasting foundations and commit to mastery"
                ))
            }
        } catch (_: Exception) {
            // If calculation fails, don't add Saturn transit
        }

        return windows
    }

    /**
     * Determine which house a longitude falls into based on house cusps
     */
    private fun determineHouseFromLongitude(longitude: Double, houses: List<com.julesmeister.orbitandchill.data.HousePosition>): Int {
        val normalizedLongitude = if (longitude < 0) longitude + 360 else longitude

        // Check each house: if longitude is between cusp and next cusp, it's in that house
        for (i in houses.indices) {
            val house = houses[i]
            val nextHouse = houses[(i + 1) % houses.size]
            val cusp = house.cusp
            val nextCusp = nextHouse.cusp

            // Handle the wrap-around case (e.g., house 12 to house 1)
            val inHouse = if (cusp > nextCusp) {
                // House spans the 0° Aries point
                normalizedLongitude >= cusp || normalizedLongitude < nextCusp
            } else {
                // Normal case
                normalizedLongitude >= cusp && normalizedLongitude < nextCusp
            }

            if (inHouse) {
                return house.number
            }
        }

        return 1 // Default to house 1 if not found
    }

    private fun getHouseTheme(house: Int): String {
        return when (house) {
            2 -> "financial resources and values"
            6 -> "daily work and service"
            10 -> "career and public status"
            11 -> "community and goals"
            else -> "life experience"
        }
    }

    private fun calculateNextOpportunityWindow(
        saturnReturn: SaturnReturnStatus,
        jupiterReturn: JupiterReturnStatus,
        activeTransits: List<CareerTransitWindow>
    ): String {
        return if (activeTransits.isNotEmpty()) {
            val house = activeTransits.first().targetHouse
            "Active now: ${activeTransits.first().planet} transit to ${house}${getOrdinalSuffix(house)} house"
        } else if (jupiterReturn.yearsUntilNext < 2) {
            "Jupiter return approaching in ${jupiterReturn.yearsUntilNext.toInt()} years"
        } else if (saturnReturn.yearsUntilNext < 5) {
            "Saturn return approaching in ${saturnReturn.yearsUntilNext.toInt()} years"
        } else {
            "Focus on building skills before next major cycle"
        }
    }

    // NEW: Calculate Moon Career Analysis
    fun analyzeMoonCareer(chartData: NatalChartData): MoonCareerAnalysis {
        val moon = chartData.planets.find { it.name == "moon" }
            ?: return MoonCareerAnalysis(
                moonSign = "Unknown",
                moonHouse = 0,
                moonElement = "Unknown",
                emotionalNeedsAtWork = "",
                workEnvironmentSustainability = "",
                burnoutRiskFactors = emptyList(),
                idealWorkAtmosphere = ""
            )

        val moonSign = moon.sign
        val moonHouse = moon.house
        val moonElement = getElementForSign(moonSign)

        return MoonCareerAnalysis(
            moonSign = moonSign,
            moonHouse = moonHouse,
            moonElement = moonElement,
            emotionalNeedsAtWork = "", // Built by interpreter
            workEnvironmentSustainability = "", // Built by interpreter
            burnoutRiskFactors = emptyList(), // Built by interpreter
            idealWorkAtmosphere = "" // Built by interpreter
        )
    }

    // NEW: Calculate Saturn Analysis
    fun analyzeSaturn(chartData: NatalChartData): SaturnAnalysis {
        val saturn = chartData.planets.find { it.name == "saturn" }
            ?: return SaturnAnalysis(
                saturnSign = "Unknown",
                saturnHouse = 0,
                saturnElement = "Unknown",
                earlyCareerObstacle = "",
                masteryZone = "",
                ageOfMastery = 40,
                masteryTrajectory = "",
                saturnRetrograde = false
            )

        val saturnSign = saturn.sign
        val saturnHouse = saturn.house
        val saturnElement = getElementForSign(saturnSign)

        return SaturnAnalysis(
            saturnSign = saturnSign,
            saturnHouse = saturnHouse,
            saturnElement = saturnElement,
            earlyCareerObstacle = "", // Built by interpreter
            masteryZone = "", // Built by interpreter
            ageOfMastery = CareerConstants.SATURN_HOUSE_CAREER_THEMES[saturnHouse]?.ageOfMastery ?: 40,
            masteryTrajectory = "", // Built by interpreter
            saturnRetrograde = saturn.retrograde
        )
    }

    // NEW: Calculate 11th House Analysis
    fun analyzeHouse11(chartData: NatalChartData): House11Analysis {
        val house11 = chartData.houses.find { it.number == 11 }
        val planetsIn11 = chartData.planets.filter { it.house == 11 }.map { it.name }

        val sign = house11?.sign ?: "Unknown"
        val element = getElementForSign(sign)

        // Find 11th house ruler (modern ruler of Aquarius is Uranus, traditional is Saturn)
        val rulerPlanet = if (sign == "Aquarius") "Uranus" else {
            MODERN_RULERS[sign] ?: "Saturn"
        }

        return House11Analysis(
            sign = sign,
            element = element,
            planetsInHouse = planetsIn11,
            rulerPlanet = rulerPlanet,
            audienceAndGoals = "", // Built by interpreter
            platformPotential = "", // Built by interpreter
            communityEngagement = "", // Built by interpreter
            modernCareerRelevance = "" // Built by interpreter
        )
    }

    // NEW: Calculate Part of Fortune Career Analysis
    fun analyzePartOfFortuneCareer(chartData: NatalChartData): PartOfFortuneCareer {
        val partOfFortune = chartData.planets.find { it.name.equals("partOfFortune", ignoreCase = true) }
            ?: return PartOfFortuneCareer(
                house = 0,
                sign = "Unknown",
                interpretation = "Part of Fortune data not available",
                careerImplication = "",
                fortuneArea = ""
            )

        val house = partOfFortune.house
        val sign = partOfFortune.sign

        return PartOfFortuneCareer(
            house = house,
            sign = sign,
            interpretation = "", // Built by interpreter
            careerImplication = CareerConstants.PART_OF_FORTUNE_HOUSE_CAREER[house] ?: "Career success through natural talents",
            fortuneArea = "" // Built by interpreter
        )
    }
}
