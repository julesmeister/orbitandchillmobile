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
import com.julesmeister.orbitandchill.service.career.CareerConstants.SIGN_WORK_PREFERENCES
import com.julesmeister.orbitandchill.service.career.CareerConstants.CAREER_WORK_ENVIRONMENT
import com.julesmeister.orbitandchill.service.career.CareerConstants.SignWorkPreference
import com.julesmeister.orbitandchill.service.career.CareerConstants.CareerEnvironment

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

        // Calculate factor importance dynamically (mirrors CareerImportanceLogic)
        val factorImportance = calculateDynamicFactorImportance(
            house10, house11, careerRuler, elementalProfile, clusters, jupiterCareer
        )

        // Helper to add score and factor - expands broad categories to specific careers
        fun addCareerFactor(broadCareer: String, baseScore: Float, factor: String, factorType: FactorType) {
            // Get specific careers from the mapping, or use the broad category if no mapping exists
            val specificCareers = SPECIFIC_CAREER_MAPPINGS[broadCareer] ?: listOf(broadCareer)

            // Apply dynamic importance multiplier based on factor type
            val importanceMultiplier = when (factorType) {
                FactorType.STELLIUM -> factorImportance.stelliumWeight
                FactorType.CAREER_RULER -> factorImportance.careerRulerWeight
                FactorType.HOUSE_10 -> factorImportance.house10Weight
                FactorType.ELEMENT -> factorImportance.elementWeight
                FactorType.JUPITER -> factorImportance.jupiterWeight
                FactorType.HOUSE_11 -> factorImportance.house11Weight
                FactorType.PART_OF_FORTUNE -> factorImportance.partOfFortuneWeight
                FactorType.WORK_STYLE -> factorImportance.workStyleWeight
                FactorType.INDIVIDUAL_PLANET -> factorImportance.individualPlanetWeight
                FactorType.SIGN_CONFLICT -> factorImportance.signConflictWeight
            }

            val weightedScore = baseScore * importanceMultiplier

            specificCareers.forEach { specificCareer ->
                careerScores[specificCareer] = (careerScores[specificCareer] ?: 0f) + weightedScore
                matchingFactors.getOrPut(specificCareer) { mutableListOf() }.add(factor)
            }
        }

        // Elemental balance influence - weighted by dynamic importance
        val elementCareers = ELEMENT_CAREER_TRAITS[elementalProfile.dominantElement] ?: emptyList()
        elementCareers.forEach { career ->
            addCareerFactor(career, 0.3f, "${elementalProfile.dominantElement} element dominant", FactorType.ELEMENT)
        }

        // Career ruler influence - weighted by dynamic importance
        val rulerPlanetCapitalized = careerRuler.modernRuler.replaceFirstChar { it.uppercase() }
        val fallbackPlanetCapitalized = careerRuler.rulerPlanet.replaceFirstChar { it.uppercase() }
        val rulerCareers = PLANET_CAREER_KEYWORDS[rulerPlanetCapitalized]
            ?: PLANET_CAREER_KEYWORDS[fallbackPlanetCapitalized]
            ?: emptyList()
        rulerCareers.forEach { career ->
            addCareerFactor(career, 0.25f, "${careerRuler.modernRuler} as career ruler", FactorType.CAREER_RULER)
        }

        // House 10 influence - weighted by dynamic importance (boosted if many planets)
        val house10Careers = ELEMENT_CAREER_TRAITS[house10.signElement] ?: emptyList()
        house10Careers.forEach { career ->
            addCareerFactor(career, 0.15f, "10th house in ${house10.sign}", FactorType.HOUSE_10)
        }

        // 11th House - Modern Career Applications - weighted by dynamic importance
        val house11Data = HOUSE11_CAREER_THEMES[house11.sign]
        house11Data?.let { data: House11Data ->
            // Parse careers from modern relevance text
            val modernCareers = extractCareersFromText(data.modernRelevance)
            modernCareers.forEach { career ->
                addCareerFactor(career, 0.12f, "11th House in ${house11.sign}", FactorType.HOUSE_11)
            }
        }

        // Jupiter expansion areas - weighted by dynamic importance (higher if career ruler)
        val jupiterData = JUPITER_HOUSE_CAREER_THEMES[jupiterCareer.jupiterHouse]
        jupiterData?.let { data: JupiterHouseData ->
            data.expansionAreas.forEach { expansionArea: String ->
                // Map expansion areas to career keywords
                val mappedCareers = mapExpansionAreaToCareers(expansionArea)
                mappedCareers.forEach { career ->
                    addCareerFactor(career, 0.15f, "Jupiter in ${jupiterCareer.jupiterHouse}th house: $expansionArea", FactorType.JUPITER)
                }
            }
        }

        // Part of Fortune - weighted by dynamic importance
        val pofText = PART_OF_FORTUNE_HOUSE_CAREER[partOfFortune.house]
        pofText?.let { text: String ->
            val pofCareers = extractCareersFromText(text)
            pofCareers.forEach { career ->
                addCareerFactor(career, 0.10f, "Part of Fortune in ${partOfFortune.house}th house", FactorType.PART_OF_FORTUNE)
            }
        }

        // Work Style ideal roles - weighted by dynamic importance
        workStyle.idealRoles.forEach { role ->
            val mappedCareers = mapWorkStyleRoleToCareers(role)
            mappedCareers.forEach { career ->
                addCareerFactor(career, 0.08f, "Work style: $role", FactorType.WORK_STYLE)
            }
        }

        // Stellium influences - CRITICAL weight based on dynamic importance
        // Consolidate into one factor per cluster with all planets listed
        clusters.forEach { cluster ->
            // Build consolidated factor text showing all planets in the stellium
            val planetList = cluster.planets.take(4).joinToString(", ") + if (cluster.planets.size > 4) ", ..." else ""
            val factorText = if (cluster.planets.size >= 4) {
                "Strong ${cluster.planets.size}-planet stellium in ${cluster.house}th house ($planetList)"
            } else {
                "${cluster.planets.size}-planet concentration in ${cluster.house}th house ($planetList)"
            }

            // Add the stellium factor to all careers associated with ANY planet in the cluster
            // Capitalize first letter since PLANET_CAREER_KEYWORDS uses "Mars" not "mars"
            val allClusterCareers = cluster.planets.flatMap { planetName ->
                val capitalizedPlanet = planetName.replaceFirstChar { it.uppercase() }
                PLANET_CAREER_KEYWORDS[capitalizedPlanet] ?: emptyList()
            }.distinct()

            allClusterCareers.forEach { career ->
                val baseWeight = 0.25f * cluster.careerImpact
                addCareerFactor(career, baseWeight, factorText, FactorType.STELLIUM)
            }
        }

        // Individual planet influences in career houses - weighted by dynamic importance
        chartData.planets.filter { it.house in CAREER_HOUSES }.forEach { planet ->
            val capitalizedPlanet = planet.name.replaceFirstChar { it.uppercase() }
            val planetCareers = PLANET_CAREER_KEYWORDS[capitalizedPlanet] ?: emptyList()
            planetCareers.forEach { career ->
                addCareerFactor(career, 0.05f, "${planet.name} in ${planet.house}${getOrdinalSuffix(planet.house)} house", FactorType.INDIVIDUAL_PLANET)
            }
        }

        // NEW: Sign conflict penalties - deduct points for careers that conflict with Sun/Moon sign preferences
        val sunSign = chartData.planets.find { it.name == "Sun" }?.sign
        val moonSign = chartData.planets.find { it.name == "Moon" }?.sign
        val risingSign = house10.sign  // MC sign as proxy for rising

        // Apply sign conflict penalties
        careerScores.keys.forEach { career ->
            val careerEnv = CAREER_WORK_ENVIRONMENT[career] ?: CareerEnvironment(false, false, false)
            val signConflicts = mutableListOf<String>()

            // Check Sun sign conflicts - STRONGER PENALTIES
            sunSign?.let { sign ->
                SIGN_WORK_PREFERENCES[sign]?.let { pref ->
                    if (pref.hatesRoutine && careerEnv.routineHeavy) {
                        careerScores[career] = (careerScores[career] ?: 0f) - 0.25f
                        signConflicts.add("⚠️ Sun in $sign hates routine work")
                    }
                    if (pref.hatesMicromanagement && careerEnv.micromanagement) {
                        careerScores[career] = (careerScores[career] ?: 0f) - 0.20f
                        signConflicts.add("⚠️ Sun in $sign needs autonomy")
                    }
                    if (pref.prefersFlexible && careerEnv.rigid9to5) {
                        careerScores[career] = (careerScores[career] ?: 0f) - 0.20f
                        signConflicts.add("⚠️ Sun in $sign needs flexibility")
                    }
                }
            }

            // Check Moon sign conflicts (emotional needs) - MODERATE PENALTIES
            moonSign?.let { sign ->
                SIGN_WORK_PREFERENCES[sign]?.let { pref ->
                    if (pref.hatesRoutine && careerEnv.routineHeavy && !signConflicts.any { it.contains("hates routine") }) {
                        careerScores[career] = (careerScores[career] ?: 0f) - 0.18f
                        signConflicts.add("⚠️ Moon in $sign needs variety")
                    }
                    if (pref.prefersIndependence && (careerEnv.rigid9to5 || careerEnv.micromanagement)) {
                        careerScores[career] = (careerScores[career] ?: 0f) - 0.15f
                        signConflicts.add("⚠️ Moon in $sign needs independence")
                    }
                }
            }

            // Add conflict factors to matching factors (so they show in UI)
            if (signConflicts.isNotEmpty()) {
                matchingFactors.getOrPut(career) { mutableListOf() }.addAll(signConflicts)
            }
        }

        val sortedCareers = careerScores.map { (career, score) ->
            // Try specific career descriptions first, then fall back to broad category descriptions
            val description = SPECIFIC_CAREER_DESCRIPTIONS[career]
                ?: CAREER_DESCRIPTIONS[career]
                ?: "Professional path utilizing your natural strengths"

            val factorsForCareer = matchingFactors[career]?.distinct() ?: emptyList()
            val hasStelliumFactor = factorsForCareer.any { it.contains("stellium", ignoreCase = true) || it.contains("concentration", ignoreCase = true) }

            CareerPathScore(
                careerType = career,
                score = score.coerceIn(0.0f, 1.0f),
                description = description,
                matchingFactors = factorsForCareer.take(5)
            ) to hasStelliumFactor
        }.sortedByDescending { it.first.score }

        return sortedCareers.map { it.first }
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

    /**
     * Factor types for dynamic importance weighting
     */
    private enum class FactorType {
        STELLIUM,           // CRITICAL - stelliums in career houses
        CAREER_RULER,       // MAJOR - MC ruler planet
        HOUSE_10,           // MAJOR - 10th house/MC
        ELEMENT,            // MAJOR - dominant element
        JUPITER,            // SUPPORTING - Jupiter expansion
        HOUSE_11,           // SUPPORTING - 11th house/networks
        PART_OF_FORTUNE,    // SUPPORTING - Part of Fortune
        WORK_STYLE,         // CONTEXTUAL - work style analysis
        INDIVIDUAL_PLANET,  // MINOR - individual planets in houses
        SIGN_CONFLICT       // PENALTY - career conflicts with sign preferences
    }

    /**
     * Dynamic importance weights based on chart analysis
     * Mirrors the logic in CareerImportanceLogic.calculateFactorImportance()
     */
    private data class DynamicFactorImportance(
        val stelliumWeight: Float,
        val careerRulerWeight: Float,
        val house10Weight: Float,
        val elementWeight: Float,
        val jupiterWeight: Float,
        val house11Weight: Float,
        val partOfFortuneWeight: Float,
        val workStyleWeight: Float,
        val individualPlanetWeight: Float,
        val signConflictWeight: Float = 1.0f  // Consistent weight for sign conflicts
    )

    private fun calculateDynamicFactorImportance(
        house10: HouseCareerAnalysis,
        house11: House11Analysis,
        careerRuler: CareerRulerAnalysis,
        elementalProfile: CareerElementalProfile,
        clusters: List<PlanetaryCluster>,
        jupiterCareer: JupiterCareerAnalysis
    ): DynamicFactorImportance {
        // Determine critical factors (stelliums)
        val hasStrongStellium = clusters.any { it.planets.size >= 4 && it.house in listOf(2, 6, 10, 11) }
        val hasStellium = clusters.any { it.planets.size >= 3 }
        val house10PlanetCount = house10.planetsInHouse.size

        // Stellium weight: 1.5-2.0x if critical, 1.2x if present, 1.0x if none
        val stelliumWeight = when {
            hasStrongStellium -> 2.0f
            hasStellium -> 1.5f
            else -> 1.0f
        }

        // House 10 weight: 1.5x if planets present, 1.2x if just sign emphasis
        val house10Weight = if (house10PlanetCount > 0) 1.5f else 1.2f

        // Career ruler weight: 1.3-1.5x based on influence score
        val careerRulerWeight = 1.0f + (careerRuler.influenceScore * 0.5f)

        // Element weight: 1.2-1.4x based on how dominant the element is
        val maxElement = maxOf(elementalProfile.fire, elementalProfile.earth, elementalProfile.air, elementalProfile.water)
        val elementWeight = 1.0f + (maxElement * 0.4f)

        // Jupiter weight: 1.4x if career ruler, 1.2x otherwise
        val jupiterWeight = if (jupiterCareer.isCareerRuler) 1.4f else 1.2f

        // House 11 weight: 1.2x if planets present, 1.0x otherwise
        val house11Weight = if (house11.planetsInHouse.isNotEmpty()) 1.2f else 1.0f

        // Part of Fortune weight: consistent 1.1x
        val partOfFortuneWeight = 1.1f

        // Work style weight: consistent 1.0x (contextual)
        val workStyleWeight = 1.0f

        // Individual planet weight: 0.8x (minor factor)
        val individualPlanetWeight = 0.8f

        return DynamicFactorImportance(
            stelliumWeight = stelliumWeight,
            careerRulerWeight = careerRulerWeight,
            house10Weight = house10Weight,
            elementWeight = elementWeight,
            jupiterWeight = jupiterWeight,
            house11Weight = house11Weight,
            partOfFortuneWeight = partOfFortuneWeight,
            workStyleWeight = workStyleWeight,
            individualPlanetWeight = individualPlanetWeight
        )
    }
}
