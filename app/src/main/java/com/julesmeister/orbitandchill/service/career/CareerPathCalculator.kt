package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.CAREER_HOUSES
import com.julesmeister.orbitandchill.service.PERSONAL_PLANETS
import com.julesmeister.orbitandchill.service.getOrdinalSuffix
import com.julesmeister.orbitandchill.service.career.CareerConstants.CAREER_DESCRIPTIONS
import com.julesmeister.orbitandchill.service.career.CareerConstants.ELEMENT_CAREER_TRAITS
import com.julesmeister.orbitandchill.service.career.CareerConstants.HOUSE11_CAREER_THEMES
import com.julesmeister.orbitandchill.service.career.CareerConstants.House11Data
import com.julesmeister.orbitandchill.service.career.CareerConstants.JUPITER_HOUSE_CAREER_THEMES
import com.julesmeister.orbitandchill.service.career.CareerConstants.JupiterHouseData
import com.julesmeister.orbitandchill.service.career.CareerConstants.PART_OF_FORTUNE_HOUSE_CAREER
import com.julesmeister.orbitandchill.service.career.CareerConstants.PLANET_CAREER_KEYWORDS
import com.julesmeister.orbitandchill.service.career.CareerConstants.SPECIFIC_CAREER_DESCRIPTIONS
import com.julesmeister.orbitandchill.service.career.CareerConstants.SPECIFIC_CAREER_MAPPINGS

/**
 * Career path scoring, work environment preferences, and work style analysis
 */
internal object CareerPathCalculator {

    fun calculateCareerPaths(
        house2: HouseCareerAnalysis,
        house6: HouseCareerAnalysis,
        house10: HouseCareerAnalysis,
        house11: House11Analysis,
        careerRuler: CareerRulerAnalysis,
        elementalProfile: CareerElementalProfile,
        clusters: List<PlanetaryCluster>,
        jupiterCareer: JupiterCareerAnalysis,
        partOfFortune: PartOfFortuneCareer,
        workStyle: WorkStyleAnalysis,
        chartData: NatalChartData
    ): List<CareerPathScore> {
        val careerScores = mutableMapOf<String, Float>()
        val matchingFactors = mutableMapOf<String, MutableList<String>>()

        // Helper to add score and factor - expands broad categories to specific careers
        fun addCareerFactor(broadCareer: String, score: Float, factor: String) {
            // Get specific careers from the mapping, or use the broad category if no mapping exists
            val specificCareers = SPECIFIC_CAREER_MAPPINGS[broadCareer] ?: listOf(broadCareer)

            specificCareers.forEach { specificCareer ->
                careerScores[specificCareer] = (careerScores[specificCareer] ?: 0f) + score
                matchingFactors.getOrPut(specificCareer) { mutableListOf() }.add(factor)
            }
        }

        // Elemental balance influence (weight: 0.25-0.35)
        val elementCareers = ELEMENT_CAREER_TRAITS[elementalProfile.dominantElement] ?: emptyList()
        val elementWeight = when (elementalProfile.dominantElement) {
            "Fire" -> elementalProfile.fire * 0.35f
            "Earth" -> elementalProfile.earth * 0.35f
            "Air" -> elementalProfile.air * 0.35f
            "Water" -> elementalProfile.water * 0.35f
            else -> 0.25f
        }
        elementCareers.forEach { career ->
            addCareerFactor(career, elementWeight, "${elementalProfile.dominantElement} element dominant")
        }

        // Career ruler influence (weight: 0.20-0.30)
        val rulerCareers = PLANET_CAREER_KEYWORDS[careerRuler.modernRuler]
            ?: PLANET_CAREER_KEYWORDS[careerRuler.rulerPlanet]
            ?: emptyList()
        rulerCareers.forEach { career ->
            addCareerFactor(career, careerRuler.influenceScore * 0.25f, "${careerRuler.modernRuler} as career ruler")
        }

        // House 10 influence (weight: 0.15)
        val house10Careers = ELEMENT_CAREER_TRAITS[house10.signElement] ?: emptyList()
        house10Careers.forEach { career ->
            addCareerFactor(career, 0.12f, "10th house in ${house10.sign}")
        }

        // 11th House - Modern Career Applications (weight: 0.10-0.15)
        val house11Data = HOUSE11_CAREER_THEMES[house11.sign]
        house11Data?.let { data: House11Data ->
            // Parse careers from modern relevance text
            val modernCareers = extractCareersFromText(data.modernRelevance)
            modernCareers.forEach { career ->
                val weight = if (house11.planetsInHouse.isNotEmpty()) 0.15f else 0.10f
                addCareerFactor(career, weight, "11th House in ${house11.sign}")
            }
        }

        // Jupiter expansion areas (weight: 0.10-0.20)
        val jupiterData = JUPITER_HOUSE_CAREER_THEMES[jupiterCareer.jupiterHouse]
        jupiterData?.let { data: JupiterHouseData ->
            data.expansionAreas.forEach { expansionArea: String ->
                // Map expansion areas to career keywords
                val mappedCareers = mapExpansionAreaToCareers(expansionArea)
                val weight = if (jupiterCareer.isCareerRuler) 0.18f else 0.12f
                mappedCareers.forEach { career ->
                    addCareerFactor(career, weight, "Jupiter in ${jupiterCareer.jupiterHouse}th house: $expansionArea")
                }
            }
        }

        // Part of Fortune (weight: 0.08-0.12)
        val pofText = PART_OF_FORTUNE_HOUSE_CAREER[partOfFortune.house]
        pofText?.let { text: String ->
            val pofCareers = extractCareersFromText(text)
            pofCareers.forEach { career ->
                addCareerFactor(career, 0.10f, "Part of Fortune in ${partOfFortune.house}th house")
            }
        }

        // Work Style ideal roles (weight: 0.08-0.10)
        workStyle.idealRoles.forEach { role ->
            val mappedCareers = mapWorkStyleRoleToCareers(role)
            mappedCareers.forEach { career ->
                addCareerFactor(career, 0.08f, "Work style: $role")
            }
        }

        // Stellium influences (weight: 0.15-0.35 based on impact - BOOSTED for visibility)
        clusters.forEach { cluster ->
            cluster.planets.forEach { planetName ->
                val planetCareers = PLANET_CAREER_KEYWORDS[planetName] ?: emptyList()
                planetCareers.forEach { career ->
                    val weight = cluster.careerImpact * 0.35f
                    val factorText = if (cluster.planets.size >= 4) {
                        "Strong ${cluster.planets.size}-planet stellium in ${cluster.house}th house ($planetName)"
                    } else {
                        "${cluster.planets.size}-planet concentration in ${cluster.house}th house ($planetName)"
                    }
                    addCareerFactor(career, weight, factorText)
                }
            }
        }

        // Individual planet influences in career houses (weight: 0.05)
        chartData.planets.filter { it.house in CAREER_HOUSES }.forEach { planet ->
            val planetCareers = PLANET_CAREER_KEYWORDS[planet.name] ?: emptyList()
            planetCareers.forEach { career ->
                addCareerFactor(career, 0.05f, "${planet.name} in ${planet.house}${getOrdinalSuffix(planet.house)} house")
            }
        }

        return careerScores.map { (career, score) ->
            // Try specific career descriptions first, then fall back to broad category descriptions
            val description = SPECIFIC_CAREER_DESCRIPTIONS[career]
                ?: CAREER_DESCRIPTIONS[career]
                ?: "Professional path utilizing your natural strengths"

            CareerPathScore(
                careerType = career,
                score = score.coerceIn(0.0f, 1.0f),
                description = description,
                matchingFactors = matchingFactors[career]?.distinct()?.take(5) ?: emptyList()
            )
        }.sortedByDescending { it.score }
    }

    /**
     * Extract career keywords from text descriptions
     */
    private fun extractCareersFromText(text: String): List<String> {
        val careerKeywords = listOf(
            "Leadership", "Management", "Entrepreneurship", "Innovation", "Technology",
            "Finance", "Healthcare", "Education", "Arts", "Design", "Science",
            "Research", "Writing", "Communications", "Marketing", "Sales",
            "Consulting", "Coaching", "Therapy", "Healing", "Engineering",
            "Architecture", "Law", "Publishing", "Travel", "Hospitality",
            "Real Estate", "Government", "Politics", "Social Work", "Non-profit",
            "Media", "Entertainment", "Sports", "Fitness", "Fashion",
            "Beauty", "Spirituality", "Astrology", "Investigation", "Crisis Management"
        )
        return careerKeywords.filter { keyword ->
            text.contains(keyword, ignoreCase = true)
        }
    }

    /**
     * Map Jupiter expansion areas to career keywords
     */
    private fun mapExpansionAreaToCareers(expansionArea: String): List<String> {
        return when {
            expansionArea.contains("Personal branding", ignoreCase = true) ->
                listOf("Public Relations", "Marketing", "Entertainment", "Media")
            expansionArea.contains("Entrepreneurship", ignoreCase = true) ->
                listOf("Entrepreneurship", "Leadership", "Management")
            expansionArea.contains("Leadership", ignoreCase = true) ->
                listOf("Leadership", "Management", "Government", "Politics")
            expansionArea.contains("Finance", ignoreCase = true) ->
                listOf("Finance", "Accounting", "Investing", "Real Estate")
            expansionArea.contains("Communication", ignoreCase = true) ->
                listOf("Communications", "Writing", "Teaching", "Marketing")
            expansionArea.contains("Publishing", ignoreCase = true) ->
                listOf("Publishing", "Writing", "Journalism", "Media")
            expansionArea.contains("Technology", ignoreCase = true) ->
                listOf("Technology", "Innovation", "Science", "Engineering")
            expansionArea.contains("Service", ignoreCase = true) ->
                listOf("Healthcare", "Social Work", "Nursing", "Hospitality")
            expansionArea.contains("Partnership", ignoreCase = true) ->
                listOf("Consulting", "Law", "Diplomacy", "Counseling")
            expansionArea.contains("Research", ignoreCase = true) ->
                listOf("Research", "Science", "Investigation", "Psychology")
            expansionArea.contains("Philosophy", ignoreCase = true) ->
                listOf("Higher Education", "Publishing", "Coaching", "Law")
            expansionArea.contains("Career", ignoreCase = true) ->
                listOf("Leadership", "Management", "Government", "Public Relations")
            expansionArea.contains("Community", ignoreCase = true) ->
                listOf("Social Work", "Non-profit", "Politics", "Activism")
            expansionArea.contains("Behind-the-scenes", ignoreCase = true) ->
                listOf("Research", "Healing", "Spirituality", "Psychology")
            else -> listOf("Consulting", "Coaching", "Innovation")
        }
    }

    /**
     * Map work style roles to career keywords
     */
    private fun mapWorkStyleRoleToCareers(role: String): List<String> {
        return when {
            role.contains("Initiator", ignoreCase = true) ->
                listOf("Entrepreneurship", "Leadership", "Sales", "Marketing")
            role.contains("Builder", ignoreCase = true) ->
                listOf("Engineering", "Architecture", "Project Management", "Finance")
            role.contains("Thinker", ignoreCase = true) ->
                listOf("Technology", "Research", "Analytics", "Consulting")
            role.contains("Nurturer", ignoreCase = true) ->
                listOf("Healthcare", "Social Work", "Education", "Counseling")
            role.contains("Leader", ignoreCase = true) ->
                listOf("Leadership", "Management", "Government", "Politics")
            role.contains("Visionary", ignoreCase = true) ->
                listOf("Innovation", "Technology", "Publishing", "Higher Education")
            role.contains("Innovator", ignoreCase = true) ->
                listOf("Technology", "Innovation", "Science", "Design")
            role.contains("Master", ignoreCase = true) ->
                listOf("Finance", "Research", "Architecture", "Law")
            role.contains("Collaborator", ignoreCase = true) ->
                listOf("Human Resources", "Consulting", "Team Management", "Diplomacy")
            role.contains("Analyst", ignoreCase = true) ->
                listOf("Analytics", "Research", "Technology", "Finance")
            else -> emptyList()
        }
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
}
