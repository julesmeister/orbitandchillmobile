package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition

// Import shared zodiac constants
import com.julesmeister.orbitandchill.service.ZODIAC_SIGNS
import com.julesmeister.orbitandchill.service.SIGN_ELEMENTS
import com.julesmeister.orbitandchill.service.TRADITIONAL_RULERS
import com.julesmeister.orbitandchill.service.MODERN_RULERS
import com.julesmeister.orbitandchill.service.HOUSE_THEMES
import com.julesmeister.orbitandchill.service.CAREER_HOUSE_THEMES
import com.julesmeister.orbitandchill.service.CAREER_HOUSES
import com.julesmeister.orbitandchill.service.PERSONAL_PLANETS
import com.julesmeister.orbitandchill.service.getOrdinalSuffix

/**
 * Career Analysis Result containing comprehensive career insights.
 */
data class CareerResult(
    // House Analysis
    val house2: HouseCareerAnalysis,
    val house6: HouseCareerAnalysis,
    val house10: HouseCareerAnalysis,

    // Career Ruler
    val careerRuler: CareerRulerAnalysis,

    // Planetary Analysis
    val planetaryClusters: List<PlanetaryCluster>,

    // Elemental Balance
    val elementalProfile: CareerElementalProfile,

    // Career Recommendations
    val topCareerPaths: List<CareerPathScore>,
    val workEnvironmentScore: WorkEnvironmentScore,
    val workStyleAnalysis: WorkStyleAnalysis,

    // Summary
    val careerSummary: String,
    val strengths: List<String>,
    val challenges: List<String>,
    val actionSteps: List<String>
)

data class HouseCareerAnalysis(
    val houseNumber: Int,
    val sign: String,
    val signElement: String,
    val planetsInHouse: List<PlanetPosition>,
    val interpretation: String,
    val careerRelevance: Float // 0.0-1.0 score
)

data class CareerRulerAnalysis(
    val rulerPlanet: String,
    val modernRuler: String,
    val rulerSign: String,
    val rulerHouse: Int,
    val rulerElement: String,
    val interpretation: String,
    val influenceScore: Float // 0.0-1.0
)

data class PlanetaryCluster(
    val planets: List<String>,
    val house: Int,
    val description: String,
    val careerImpact: Float // 0.0-1.0
)

data class CareerElementalProfile(
    val fire: Float,
    val earth: Float,
    val air: Float,
    val water: Float,
    val dominantElement: String,
    val careerImplication: String
)

data class CareerPathScore(
    val careerType: String,
    val score: Float, // 0.0-1.0
    val description: String,
    val matchingFactors: List<String>
)

data class WorkEnvironmentScore(
    val leadershipPotential: Float,
    val teamworkOrientation: Float,
    val independenceNeed: Float,
    val structurePreference: Float,
    val creativityNeed: Float,
    val socialInteraction: Float
)

data class WorkStyleAnalysis(
    val primaryStyle: String,
    val secondaryStyle: String,
    val description: String,
    val idealRoles: List<String>
)

/**
 * Career Analysis Service - Synthesizes career direction from natal chart.
 * Analyzes the "what" (skills), "how" (work environment), and "why" (public status).
 */
object CareerService {

    private val PLANET_CAREER_KEYWORDS = mapOf(
        "Sun" to listOf("Leadership", "Management", "Public Relations", "Entertainment", "Government"),
        "Moon" to listOf("Healthcare", "Hospitality", "Real Estate", "Nurturing Professions", "Food Industry"),
        "Mercury" to listOf("Writing", "Teaching", "Communications", "Tech", "Analytics", "Sales"),
        "Venus" to listOf("Arts", "Design", "Fashion", "Beauty", "Diplomacy", "Finance"),
        "Mars" to listOf("Entrepreneurship", "Engineering", "Sports", "Military", "Surgery", "Construction"),
        "Jupiter" to listOf("Law", "Higher Education", "Publishing", "Travel", "Philanthropy", "Coaching"),
        "Saturn" to listOf("Corporate", "Finance", "Architecture", "Administration", "Research", "Elder Care"),
        "Uranus" to listOf("Technology", "Innovation", "Activism", "Science", "Aviation", "Astrology"),
        "Neptune" to listOf("Film", "Music", "Spirituality", "Healing", "Maritime", "Charity Work"),
        "Pluto" to listOf("Psychology", "Investigation", "Mining", "Transformation", "Taxes", "Crisis Management")
    )

    private val ELEMENT_CAREER_TRAITS = mapOf(
        "Fire" to listOf(
            "Leadership", "Entrepreneurship", "Creative Direction", "Public Speaking",
            "Sales", "Entertainment", "Competitive Sports", "Politics"
        ),
        "Earth" to listOf(
            "Finance", "Medicine", "Engineering", "Agriculture", "Real Estate",
            "Architecture", "Project Management", "Quality Assurance"
        ),
        "Air" to listOf(
            "Technology", "Writing", "Public Relations", "Consulting", "Law",
            "Journalism", "Marketing", "Network Administration"
        ),
        "Water" to listOf(
            "Counseling", "Healing", "Art Therapy", "Social Work", "Marine Biology",
            "Non-profit", "Nursing", "Human Resources"
        )
    )

    fun analyzeCareer(chartData: NatalChartData): CareerResult {
        val house2Analysis = analyzeHouse(2, chartData)
        val house6Analysis = analyzeHouse(6, chartData)
        val house10Analysis = analyzeHouse(10, chartData)

        val careerRuler = findCareerRuler(chartData)
        val clusters = findPlanetaryClusters(chartData)
        val elementalBalance = calculateElementalBalance(chartData)

        val topPaths = calculateCareerPaths(
            house2Analysis, house6Analysis, house10Analysis,
            careerRuler, elementalBalance, clusters, chartData
        )

        val workEnvironment = calculateWorkEnvironment(
            house2Analysis, house6Analysis, house10Analysis, careerRuler, elementalBalance
        )

        val workStyle = analyzeWorkStyle(elementalBalance, careerRuler, clusters)

        return CareerResult(
            house2 = house2Analysis,
            house6 = house6Analysis,
            house10 = house10Analysis,
            careerRuler = careerRuler,
            planetaryClusters = clusters,
            elementalBalance = elementalBalance,
            topCareerPaths = topPaths,
            workEnvironmentScore = workEnvironment,
            workStyleAnalysis = workStyle,
            careerSummary = buildSummary(house10Analysis, careerRuler, elementalBalance),
            strengths = buildStrengths(careerRuler, elementalBalance, clusters),
            challenges = buildChallenges(house10Analysis, careerRuler, elementalBalance),
            actionSteps = buildActionSteps(house2Analysis, house6Analysis, house10Analysis, careerRuler)
        )
    }

    private fun analyzeHouse(houseNumber: Int, chartData: NatalChartData): HouseCareerAnalysis {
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
        val element = SIGN_ELEMENTS[sign] ?: "Unknown"

        val planetsInHouse = chartData.planets.filter { it.house == houseNumber }

        val relevance = when (houseNumber) {
            10 -> 1.0f // Most important for career
            2 -> 0.7f  // Financial foundation
            6 -> 0.8f  // Daily work
            else -> 0.5f
        }

        val interpretation = buildHouseInterpretation(houseNumber, sign, element, planetsInHouse)

        return HouseCareerAnalysis(
            houseNumber = houseNumber,
            sign = sign,
            signElement = element,
            planetsInHouse = planetsInHouse,
            interpretation = interpretation,
            careerRelevance = relevance
        )
    }

    private fun buildHouseInterpretation(
        houseNumber: Int,
        sign: String,
        element: String,
        planets: List<PlanetPosition>
    ): String {
        val baseTheme = CAREER_HOUSE_THEMES[houseNumber] ?: "Unknown house"

        val signFlavor = when (sign) {
            "Aries" -> "approached with initiative and pioneering spirit"
            "Taurus" -> "handled with patience and steady determination"
            "Gemini" -> "managed through communication and adaptability"
            "Cancer" -> "nurtured with care and emotional intelligence"
            "Leo" -> "pursued with creativity and confident self-expression"
            "Virgo" -> "executed with precision and attention to detail"
            "Libra" -> "balanced through harmony and diplomatic skill"
            "Scorpio" -> "transformed through depth and strategic focus"
            "Sagittarius" -> "expanded through vision and exploration"
            "Capricorn" -> "built through discipline and long-term planning"
            "Aquarius" -> "innovated through original thinking and collaboration"
            "Pisces" -> "experienced through intuition and compassionate service"
            else -> "approached naturally"
        }

        val planetInfluence = if (planets.isEmpty()) {
            "No planets here suggest this area flows without dramatic emphasis."
        } else {
            val planetNames = planets.joinToString(" and ") { it.name }
            val planetCount = if (planets.size == 1) "planet" else "planets"
            "With $planetNames in this house, there's significant energy here — these $planetCount actively shape your approach."
        }

        return "$baseTheme. This area is $signFlavor. $planetInfluence"
    }

    private fun findCareerRuler(chartData: NatalChartData): CareerRulerAnalysis {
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

        // Find where the ruler is placed
        val rulerPosition = chartData.planets.find { it.name == modernRuler }
            ?: chartData.planets.find { it.name == traditionalRuler }

        val rulerHouse = rulerPosition?.house ?: 1
        val rulerSign = rulerPosition?.sign ?: sign
        val rulerElement = SIGN_ELEMENTS[rulerSign] ?: "Unknown"

        val interpretation = buildCareerRulerInterpretation(
            traditionalRuler, modernRuler, sign, rulerHouse, rulerSign, rulerElement
        )

        return CareerRulerAnalysis(
            rulerPlanet = traditionalRuler,
            modernRuler = modernRuler,
            rulerSign = rulerSign,
            rulerHouse = rulerHouse,
            rulerElement = rulerElement,
            interpretation = interpretation,
            influenceScore = 0.9f // Career ruler is highly influential
        )
    }

    private fun buildCareerRulerInterpretation(
        traditionalRuler: String,
        modernRuler: String,
        mcSign: String,
        rulerHouse: Int,
        rulerSign: String,
        rulerElement: String
    ): String {
        val houseTheme = HOUSE_THEMES.getOrNull(rulerHouse - 1) ?: "your life path"

        val rulerDescription = if (traditionalRuler == modernRuler) {
            "Your career ruler is $traditionalRuler (ruling $mcSign), placed in the ${rulerHouse}${getOrdinalSuffix(rulerHouse)} house of $houseTheme."
        } else {
            "Your career ruler is $traditionalRuler traditionally, $modernRuler modernly (ruling $mcSign), placed in the ${rulerHouse}${getOrdinalSuffix(rulerHouse)} house of $houseTheme."
        }

        val careerKeywords = PLANET_CAREER_KEYWORDS[modernRuler] ?: PLANET_CAREER_KEYWORDS[traditionalRuler]
        val keywordsText = careerKeywords?.let { "Career paths connected to $modernRuler include: ${it.joinToString(", ")}." }
            ?: ""

        return "$rulerDescription This brings $rulerElement energy to your public vocation. $keywordsText"
    }

    private fun findPlanetaryClusters(chartData: NatalChartData): List<PlanetaryCluster> {
        val clusters = mutableListOf<PlanetaryCluster>()

        // Group planets by house
        val planetsByHouse = chartData.planets.groupBy { it.house }

        planetsByHouse.forEach { (house, planets) ->
            if (planets.size >= 3) {
                val planetNames = planets.map { it.name }
                val description = buildClusterDescription(house, planetNames)
                val impact = calculateClusterImpact(planets)

                clusters.add(PlanetaryCluster(
                    planets = planetNames,
                    house = house,
                    description = description,
                    careerImpact = impact
                ))
            }
        }

        return clusters.sortedByDescending { it.careerImpact }
    }

    private fun buildClusterDescription(house: Int, planets: List<String>): String {
        val houseFocus = when (house) {
            1 -> "personal identity"
            2 -> "financial and material resources"
            3 -> "communication and skills"
            4 -> "foundations and roots"
            5 -> "creativity and self-expression"
            6 -> "daily work and health"
            7 -> "partnerships"
            8 -> "transformation and resources"
            9 -> "higher learning and vision"
            10 -> "career and public status — this is highly significant"
            11 -> "community and networks"
            12 -> "behind-the-scenes and spiritual work"
            else -> "life experience"
        }

        val planetText = planets.joinToString(", ")
        return "A stellium with $planetText concentrated in the ${house}${getOrdinalSuffix(house)} house creates intense focus on $houseFocus. This concentration drives much of your professional energy."
    }

    private fun calculateClusterImpact(planets: List<PlanetPosition>): Float {
        var score = 0.5f

        // More planets = higher impact
        score += (planets.size - 3) * 0.1f

        // Personal planets increase impact
        val personalCount = planets.count { it.name in PERSONAL_PLANETS }
        score += personalCount * 0.1f

        // Career-related houses increase impact
        if (planets.firstOrNull()?.house in CAREER_HOUSES) {
            score += 0.2f
        }

        return score.coerceIn(0.0f, 1.0f)
    }

    private fun calculateElementalBalance(chartData: NatalChartData): ElementalBalance {
        var fire = 0f
        var earth = 0f
        var air = 0f
        var water = 0f

        // Count by planets in signs
        chartData.planets.forEach { planet ->
            val element = SIGN_ELEMENTS[planet.sign] ?: return@forEach
            when (element) {
                "Fire" -> fire += 1f
                "Earth" -> earth += 1f
                "Air" -> air += 1f
                "Water" -> water += 1f
            }
        }

        // Add weight for house cusps (especially career houses)
        chartData.houses.filter { it.number in CAREER_HOUSES || it.number == 1 }.forEach { house ->
            val element = SIGN_ELEMENTS[house.sign] ?: return@forEach
            when (element) {
                "Fire" -> fire += 0.5f
                "Earth" -> earth += 0.5f
                "Air" -> air += 0.5f
                "Water" -> water += 0.5f
            }
        }

        val total = fire + earth + air + water
        val normalizedFire = if (total > 0) fire / total else 0.25f
        val normalizedEarth = if (total > 0) earth / total else 0.25f
        val normalizedAir = if (total > 0) air / total else 0.25f
        val normalizedWater = if (total > 0) water / total else 0.25f

        val dominant = when {
            fire >= earth && fire >= air && fire >= water -> "Fire"
            earth >= fire && earth >= air && earth >= water -> "Earth"
            air >= fire && air >= earth && air >= water -> "Air"
            else -> "Water"
        }

        val careerImpl = when (dominant) {
            "Fire" -> "You thrive in dynamic, visible roles where initiative and leadership are valued. High energy, competitive environments suit you best."
            "Earth" -> "You excel in stable, results-oriented settings where tangible outcomes matter. Structured environments with clear goals are ideal."
            "Air" -> "You shine in intellectually stimulating roles with variety and social interaction. Communication, strategy, and networking are your strengths."
            "Water" -> "You need emotionally meaningful work that connects you to others. Roles involving care, creativity, or depth of understanding fulfill you."
            else -> "Balanced elemental energy gives you adaptability across various career types."
        }

        return CareerElementalProfile(
            fire = normalizedFire,
            earth = normalizedEarth,
            air = normalizedAir,
            water = normalizedWater,
            dominantElement = dominant,
            careerImplication = careerImpl
        )
    }

    private fun calculateCareerPaths(
        house2: HouseCareerAnalysis,
        house6: HouseCareerAnalysis,
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis,
        elementalBalance: ElementalBalance,
        clusters: List<PlanetaryCluster>,
        chartData: NatalChartData
    ): List<CareerPathScore> {
        val careerScores = mutableMapOf<String, Float>()
        val matchingFactors = mutableMapOf<String, MutableList<String>>()

        // Base scores from elemental balance
        val elementCareers = ELEMENT_CAREER_TRAITS[elementalBalance.dominantElement] ?: emptyList()
        elementCareers.forEach { career ->
            careerScores[career] = elementalBalance.run {
                when (dominantElement) {
                    "Fire" -> fire
                    "Earth" -> earth
                    "Air" -> air
                    "Water" -> water
                    else -> 0.5f
                }
            }
            matchingFactors.getOrPut(career) { mutableListOf() }.add("${elementalBalance.dominantElement} dominance")
        }

        // Career ruler influence
        val rulerCareers = PLANET_CAREER_KEYWORDS[careerRuler.modernRuler]
            ?: PLANET_CAREER_KEYWORDS[careerRuler.rulerPlanet]
            ?: emptyList()
        rulerCareers.forEach { career ->
            careerScores[career] = (careerScores[career] ?: 0f) + (careerRuler.influenceScore * 0.3f)
            matchingFactors.getOrPut(career) { mutableListOf() }.add("${careerRuler.modernRuler} as career ruler")
        }

        // House 10 sign influence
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

        // Individual planet influences
        chartData.planets.filter { it.house in CAREER_HOUSES }.forEach { planet ->
            val planetCareers = PLANET_CAREER_KEYWORDS[planet.name] ?: emptyList()
            planetCareers.forEach { career ->
                careerScores[career] = (careerScores[career] ?: 0f) + 0.1f
                matchingFactors.getOrPut(career) { mutableListOf() }.add("${planet.name} in ${planet.house}${getOrdinalSuffix(planet.house)} house")
            }
        }

        // Convert to list and normalize
        return careerScores.map { (career, score) ->
            CareerPathScore(
                careerType = career,
                score = score.coerceIn(0.0f, 1.0f),
                description = generateCareerDescription(career, matchingFactors[career] ?: emptyList()),
                matchingFactors = matchingFactors[career]?.distinct()?.take(3) ?: emptyList()
            )
        }.sortedByDescending { it.score }.take(8)
    }

    private fun generateCareerDescription(career: String, factors: List<String>): String {
        val baseDescription = when (career) {
            "Leadership" -> "Natural ability to guide and inspire teams toward shared goals"
            "Management" -> "Organizing people and resources to achieve efficient outcomes"
            "Entrepreneurship" -> "Building something from nothing, taking calculated risks"
            "Engineering" -> "Applying analytical skills to solve practical problems"
            "Medicine" -> "Healing and caring for others' physical wellbeing"
            "Finance" -> "Managing money, investments, and economic systems"
            "Technology" -> "Working with digital systems, coding, or technical innovation"
            "Writing" -> "Communicating ideas through written word effectively"
            "Teaching" -> "Educating others and sharing knowledge"
            "Arts" -> "Creative expression through visual or performing arts"
            "Design" -> "Creating aesthetic and functional solutions"
            "Counseling" -> "Supporting others through psychological guidance"
            "Law" -> "Working within legal systems and justice"
            "Research" -> "Investigating questions and discovering new knowledge"
            "Sales" -> "Persuading and connecting products with people who need them"
            else -> "Professional path utilizing your natural strengths"
        }

        return baseDescription
    }

    private fun calculateWorkEnvironment(
        house2: HouseCareerAnalysis,
        house6: HouseCareerAnalysis,
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis,
        elementalBalance: ElementalBalance
    ): WorkEnvironmentScore {
        // Calculate each dimension based on chart factors

        // Leadership: Fire element, Sun/Mars/Jupiter as rulers, 10th house emphasis
        val leadership = when {
            elementalBalance.dominantElement == "Fire" -> 0.8f
            careerRuler.modernRuler in PERSONAL_PLANETS.take(3) + "Jupiter" -> 0.75f
            house10.planetsInHouse.any { it.name in PERSONAL_PLANETS.take(3) } -> 0.7f
            else -> 0.5f
        }

        // Teamwork: Air element, Venus/Jupiter emphasis, 7th house connections
        val teamwork = when {
            elementalBalance.dominantElement == "Air" -> 0.8f
            careerRuler.modernRuler in listOf("Venus", "Jupiter", "Moon") -> 0.75f
            else -> 0.5f
        }

        // Independence: Fire/Air, Uranus/Saturn emphasis
        val independence = when {
            careerRuler.modernRuler in listOf("Uranus", "Saturn", "Sun") -> 0.8f
            elementalBalance.dominantElement in listOf("Fire", "Air") -> 0.65f
            else -> 0.5f
        }

        // Structure: Earth element, Saturn/Capricorn emphasis
        val structure = when {
            elementalBalance.dominantElement == "Earth" -> 0.85f
            careerRuler.modernRuler == "Saturn" -> 0.8f
            house6.planetsInHouse.any { it.name == "Saturn" } -> 0.75f
            else -> 0.5f
        }

        // Creativity: Fire/Water, Venus/Neptune emphasis
        val creativity = when {
            elementalBalance.dominantElement in listOf("Fire", "Water") -> 0.75f
            careerRuler.modernRuler in listOf("Venus", "Neptune", "Sun") -> 0.7f
            house10.planetsInHouse.any { it.name in listOf("Venus", "Neptune") } -> 0.7f
            else -> 0.5f
        }

        // Social: Air/Water, Moon/Venus/Mercury emphasis
        val social = when {
            elementalBalance.dominantElement in listOf("Air", "Water") -> 0.75f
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

    private fun analyzeWorkStyle(
        elementalBalance: ElementalBalance,
        careerRuler: CareerRulerAnalysis,
        clusters: List<PlanetaryCluster>
    ): WorkStyleAnalysis {
        val primary = when (elementalBalance.dominantElement) {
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

        val description = when (primary) {
            "Initiator" -> "You excel at starting projects, taking risks, and inspiring others to action. Fast-paced environments where you can lead and create energize you."
            "Builder" -> "You thrive when creating tangible results through steady effort. Reliable, patient, and methodical, you're the foundation others depend on."
            "Thinker" -> "Your mind is your greatest asset. You need intellectual stimulation, variety, and opportunities to solve complex problems through analysis."
            "Nurturer" -> "You work best when emotionally connected to your purpose. Creating meaning, supporting others, and working with depth fulfills you."
            else -> "You adapt your style to the situation, drawing on multiple strengths as needed."
        }

        val idealRoles = when (primary) {
            "Initiator" -> listOf("Founder", "Director", "Sales Lead", "Project Initiator", "Team Captain")
            "Builder" -> listOf("Operations Manager", "Financial Analyst", "Engineer", "Quality Assurance", "Project Manager")
            "Thinker" -> listOf("Strategist", "Consultant", "Developer", "Writer", "Researcher")
            "Nurturer" -> listOf("Counselor", "HR Specialist", "Caregiver", "Artist", "Healer")
            else -> listOf("Generalist", "Coordinator", "Facilitator")
        }

        return WorkStyleAnalysis(
            primaryStyle = primary,
            secondaryStyle = secondary,
            description = description,
            idealRoles = idealRoles
        )
    }

    private fun buildSummary(
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis,
        elementalBalance: ElementalBalance
    ): String {
        return "Your career path is shaped by ${house10.sign} energy in your 10th house, with ${careerRuler.modernRuler} as your career ruler bringing ${careerRuler.rulerElement} qualities. " +
               "As a ${elementalBalance.dominantElement}-dominant individual, you naturally gravitate toward ${getElementCareerSummary(elementalBalance.dominantElement)}. " +
               "Your public reputation builds through ${getSignStrength(house10.sign)}."
    }

    private fun getElementCareerSummary(element: String): String {
        return when (element) {
            "Fire" -> "roles offering visibility, challenge, and opportunities to lead"
            "Earth" -> "positions providing stability, tangible results, and steady growth"
            "Air" -> "careers involving communication, ideas, and intellectual exchange"
            "Water" -> "work that connects you emotionally and serves others deeply"
            else -> "diverse professional experiences"
        }
    }

    private fun getSignStrength(sign: String): String {
        return when (sign) {
            "Aries" -> "bold initiative and courageous innovation"
            "Taurus" -> "patient persistence and reliable expertise"
            "Gemini" -> "versatile communication and adaptive thinking"
            "Cancer" -> "nurturing leadership and emotional intelligence"
            "Leo" -> "creative vision and charismatic presence"
            "Virgo" -> "meticulous skill and helpful service"
            "Libra" -> "diplomatic grace and balanced judgment"
            "Scorpio" -> "strategic depth and transformative power"
            "Sagittarius" -> "expansive vision and philosophical guidance"
            "Capricorn" -> "disciplined ambition and authoritative mastery"
            "Aquarius" -> "innovative thinking and humanitarian vision"
            "Pisces" -> "intuitive creativity and compassionate service"
            else -> "natural talents"
        }
    }

    private fun buildStrengths(
        careerRuler: CareerRulerAnalysis,
        elementalBalance: ElementalBalance,
        clusters: List<PlanetaryCluster>
    ): List<String> {
        val strengths = mutableListOf<String>()

        // Element-based strengths
        when (elementalBalance.dominantElement) {
            "Fire" -> {
                strengths.add("Natural confidence and ability to inspire others")
                strengths.add("High energy and enthusiasm for new challenges")
            }
            "Earth" -> {
                strengths.add("Reliability and ability to deliver consistent results")
                strengths.add("Practical wisdom and resource management skills")
            }
            "Air" -> {
                strengths.add("Intellectual agility and communication excellence")
                strengths.add("Networking abilities and strategic thinking")
            }
            "Water" -> {
                strengths.add("Emotional intelligence and deep empathy")
                strengths.add("Creative intuition and adaptive sensitivity")
            }
        }

        // Career ruler strengths
        val rulerStrengths = when (careerRuler.modernRuler) {
            "Sun" -> listOf("Natural leadership presence", "Ability to shine in public roles")
            "Moon" -> listOf("Strong intuition about public needs", "Nurturing professional relationships")
            "Mercury" -> listOf("Excellent communication skills", "Versatility across different roles")
            "Venus" -> listOf("Artistic sensibility and diplomacy", "Creating harmony in work environments")
            "Mars" -> listOf("Drive to achieve ambitious goals", "Courage to take initiative")
            "Jupiter" -> listOf("Big-picture vision and optimism", "Ability to mentor and expand others")
            "Saturn" -> listOf("Exceptional discipline and work ethic", "Building lasting structures")
            "Uranus" -> listOf("Innovative problem-solving", "Embracing change and technology")
            "Neptune" -> listOf("Creative imagination", "Spiritual connection to work")
            "Pluto" -> listOf("Transformational impact", "Handling crisis and depth with skill")
            else -> emptyList()
        }
        strengths.addAll(rulerStrengths)

        // Stellium strengths
        clusters.firstOrNull()?.let { cluster ->
            strengths.add("Concentrated focus in ${cluster.house}${getOrdinalSuffix(cluster.house)} house matters")
        }

        return strengths.take(5)
    }

    private fun buildChallenges(
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis,
        elementalBalance: ElementalBalance
    ): List<String> {
        val challenges = mutableListOf<String>()

        // Element-based challenges
        when (elementalBalance.dominantElement) {
            "Fire" -> {
                challenges.add("May need to develop patience for long-term projects")
                challenges.add("Can come across as overly dominant or impulsive")
            }
            "Earth" -> {
                challenges.add("May resist necessary change or innovation")
                challenges.add("Can become overly focused on material security")
            }
            "Air" -> {
                challenges.add("May struggle with emotional aspects of leadership")
                challenges.add("Can become scattered across too many interests")
            }
            "Water" -> {
                challenges.add("May absorb workplace stress too deeply")
                challenges.add("Can struggle with boundaries in professional settings")
            }
        }

        // Career ruler challenges
        val rulerChallenges = when (careerRuler.modernRuler) {
            "Sun" -> listOf("Need for recognition may create dependency on external validation")
            "Moon" -> listOf("Emotional sensitivity to professional criticism")
            "Mercury" -> listOf("Tendency to overthink or spread focus too thin")
            "Venus" -> listOf("May prioritize harmony over necessary difficult decisions")
            "Mars" -> listOf("Competitive drive could create workplace conflicts")
            "Jupiter" -> listOf("May overcommit or take on more than manageable")
            "Saturn" -> listOf("Tendency toward workaholism or excessive caution")
            "Uranus" -> listOf("Restlessness with routine may limit mastery")
            "Neptune" -> listOf("Difficulty with practical boundaries or financial clarity")
            "Pluto" -> listOf("May experience power struggles or intense professional transformations")
            else -> emptyList()
        }
        challenges.addAll(rulerChallenges.take(1))

        return challenges.take(3)
    }

    private fun buildActionSteps(
        house2: HouseCareerAnalysis,
        house6: HouseCareerAnalysis,
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis
    ): List<String> {
        return listOf(
            "Develop your ${house10.sign} strengths: ${getSignDevelopment(house10.sign)}",
            "Leverage ${careerRuler.modernRuler} energy through activities ruled by this planet",
            "Build financial foundations (2nd house in ${house2.sign}) to support career growth",
            "Refine daily routines (6th house in ${house6.sign}) for professional effectiveness",
            "Honor your ${elementalBalanceToAction(careerRuler.rulerElement)} nature in career choices"
        )
    }

    private fun getSignDevelopment(sign: String): String {
        return when (sign) {
            "Aries" -> "take bold initiative and embrace leadership challenges"
            "Taurus" -> "build expertise gradually and demonstrate reliability"
            "Gemini" -> "cultivate versatile skills and communication networks"
            "Cancer" -> "develop nurturing leadership and emotional intelligence"
            "Leo" -> "embrace creative visibility and mentor others"
            "Virgo" -> "master specific skills and offer exceptional service"
            "Libra" -> "build collaborative partnerships and diplomatic expertise"
            "Scorpio" -> "develop strategic depth and transformational impact"
            "Sagittarius" -> "expand through teaching, publishing, or global connections"
            "Capricorn" -> "demonstrate mastery through patience and authority"
            "Aquarius" -> "innovate within communities and embrace uniqueness"
            "Pisces" -> "integrate creativity and compassion into professional service"
            else -> "develop your natural talents"
        }
    }

    private fun elementalBalanceToAction(element: String): String {
        return when (element) {
            "Fire" -> "action-oriented, visible"
            "Earth" -> "steady, results-focused"
            "Air" -> "intellectually engaging"
            "Water" -> "emotionally meaningful"
            else -> "balanced"
        }
    }

}
