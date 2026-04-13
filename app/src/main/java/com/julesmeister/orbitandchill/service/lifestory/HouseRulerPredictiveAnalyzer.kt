package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * House Ruler Predictive Analyzer
 * 
 * Traditional Hellenistic/Medieval house ruler techniques for life prediction.
 * Based on ancient texts showing how the placement of house rulers indicates outcomes.
 * 
 * Key techniques from traditional astrology:
 * - Ruler of III well-placed = increase of fortune before death
 * - Ruler of III inoperative/afflicted = suffering around death time
 * - Ruler of IX with foreigners, travel, religion
 * - Ruler of VII for marriage outcomes
 * - Ruler of VIII for death/transformation matters
 * 
 * "Well-placed" = angular houses (1, 4, 7, 10) or in domicile/exaltation
 * "Inoperative" = cadent houses (3, 6, 9, 12) or in detriment/fall
 * "Bad stars" = afflicted by Mars/Saturn aspects
 */
object HouseRulerPredictiveAnalyzer {

    /**
     * Complete predictive analysis from house rulers
     */
    data class RulerPredictions(
        val thirdHousePrediction: HouseRulerPrediction,
        val seventhHousePrediction: HouseRulerPrediction,
        val ninthHousePrediction: HouseRulerPrediction,
        val eighthHousePrediction: HouseRulerPrediction,
        val otherSignificantRulers: List<HouseRulerPrediction>,
        val summaryPrediction: String,
        val traditionalAdvice: String
    )

    /**
     * Prediction for a specific house ruler
     */
    data class HouseRulerPrediction(
        val ruledHouse: Int,
        val ruledHouseName: String,
        val rulerPlanet: String,
        val rulerPlacement: RulerPlacement,
        val condition: RulerCondition,
        val predictions: List<String>,
        val timingNotes: String,
        val traditionalQuote: String? = null
    )

    /**
     * Where the ruler is placed
     */
    data class RulerPlacement(
        val house: Int,
        val houseName: String,
        val sign: String,
        val dignityScore: Int, // From EssentialDignityCalculator
        val angularType: AngularType
    )

    enum class AngularType {
        ANGULAR, SUCCEDENT, CADENT
    }

    enum class RulerCondition {
        VERY_STRONG, STRONG, MODERATE, WEAK, AFFLICTED
    }

    // House significations for context
    private val houseSignifications = mapOf(
        1 to "Self, body, vitality",
        2 to "Resources, income, possessions",
        3 to "Siblings, short journeys, communication, death timing",
        4 to "Home, parents, end of life",
        5 to "Children, pleasure, creativity",
        6 to "Illness, service, daily work",
        7 to "Marriage, partnerships, opponents",
        8 to "Death, transformation, other's resources",
        9 to "Long travel, foreigners, religion, wisdom",
        10 to "Career, status, authority",
        11 to "Friends, hopes, benefactors",
        12 to "Hidden matters, secrets, undoing"
    )

    private val houseNames = mapOf(
        1 to "1st House",
        2 to "2nd House",
        3 to "3rd House",
        4 to "4th House",
        5 to "5th House",
        6 to "6th House",
        7 to "7th House",
        8 to "8th House",
        9 to "9th House",
        10 to "10th House",
        11 to "11th House",
        12 to "12th House"
    )

    /**
     * Analyze all house rulers for predictive outcomes
     */
    fun analyzeHouseRulers(chartData: NatalChartData, dignityAnalysis: EssentialDignityCalculator.DignityAnalysis): RulerPredictions {
        // Calculate dignity map for quick lookup
        val dignityMap = dignityAnalysis.planetDignities.associateBy { it.planet }

        // Analyze key houses
        val thirdPrediction = analyzeThirdHouseRuler(chartData, dignityMap)
        val seventhPrediction = analyzeSeventhHouseRuler(chartData, dignityMap)
        val ninthPrediction = analyzeNinthHouseRuler(chartData, dignityMap)
        val eighthPrediction = analyzeEighthHouseRuler(chartData, dignityMap)

        // Analyze other significant rulers
        val otherRulers = analyzeOtherSignificantRulers(chartData, dignityMap, 
            setOf(3, 7, 9, 8)) // Exclude already analyzed

        return RulerPredictions(
            thirdHousePrediction = thirdPrediction,
            seventhHousePrediction = seventhPrediction,
            ninthHousePrediction = ninthPrediction,
            eighthHousePrediction = eighthPrediction,
            otherSignificantRulers = otherRulers,
            summaryPrediction = buildSummaryPrediction(
                thirdPrediction, seventhPrediction, ninthPrediction, eighthPrediction
            ),
            traditionalAdvice = buildTraditionalAdvice(
                thirdPrediction, seventhPrediction, ninthPrediction, eighthPrediction
            )
        )
    }

    /**
     * Analyze Ruler of 3rd House - Death timing, travel, siblings
     * Traditional teaching: "Ruler of III well placed signifies increase of fortune 
     * and authority before death, but inoperative and beheld by bad stars, 
     * it signifies suffering around that time."
     */
    private fun analyzeThirdHouseRuler(
        chartData: NatalChartData,
        dignityMap: Map<String, EssentialDignityCalculator.PlanetDignity>
    ): HouseRulerPrediction {
        val ruler = getRulerOfHouse(3, chartData)
        val rulerPlanet = chartData.planets.find { it.name == ruler }
        val placement = getRulerPlacement(rulerPlanet, dignityMap, 3)
        val condition = assessRulerCondition(placement, chartData, ruler)

        val predictions = mutableListOf<String>()
        val traditionalQuote = "Ruler of III well placed signifies increase of fortune and authority before death, but inoperative and beheld by bad stars, it signifies suffering around that time."

        // Death timing prediction
        when (condition) {
            RulerCondition.VERY_STRONG, RulerCondition.STRONG -> {
                predictions.add("End of life period likely brings increased status, recognition, or fortunate circumstances")
                predictions.add("Passing occurs with dignity, possibly surrounded by authority or achievements")
                if (placement.house == 9 || placement.house == 12) {
                    predictions.add("Travel or foreign connections significant at end of life")
                }
            }
            RulerCondition.MODERATE -> {
                predictions.add("End of life unfolds naturally without extreme fortune or suffering")
            }
            RulerCondition.WEAK, RulerCondition.AFFLICTED -> {
                predictions.add("Challenges around end of life period - prepare practically and spiritually")
                if (placement.house == 6 || placement.house == 8 || placement.house == 12) {
                    predictions.add("Health complications or hidden difficulties may arise")
                }
                if (isAfflictedByMalefics(ruler, chartData)) {
                    predictions.add("Mars/Saturn afflictions suggest need for caution in final years")
                }
            }
        }

        // Travel prediction
        val travelPrediction = when (placement.house) {
            3, 9 -> "Significant travel indicated, possibly abroad"
            12 -> "Travel may involve isolation or behind-the-scenes matters"
            4 -> "Travel related to home or family"
            7 -> "Travel connected to partnerships or business"
            else -> "Travel opportunities moderate, depend on transits"
        }
        predictions.add(travelPrediction)

        // Sibling prediction
        val siblingPrediction = when {
            condition == RulerCondition.VERY_STRONG || condition == RulerCondition.STRONG -> 
                "Siblings are a source of support and communication"
            placement.house == 8 || placement.house == 12 ->
                "Sibling relationships may involve secrets, resources, or distance"
            isAfflictedByMalefics(ruler, chartData) ->
                "Sibling relationships may experience challenges or conflicts"
            else -> "Sibling matters unfold typically"
        }
        predictions.add(siblingPrediction)

        return HouseRulerPrediction(
            ruledHouse = 3,
            ruledHouseName = "3rd House (Siblings, Travel, Communication)",
            rulerPlanet = ruler,
            rulerPlacement = placement,
            condition = condition,
            predictions = predictions,
            timingNotes = if (condition == RulerCondition.VERY_STRONG || condition == RulerCondition.STRONG) 
                "Favorable final chapter" else "Pay attention to health in later years",
            traditionalQuote = traditionalQuote
        )
    }

    /**
     * Analyze Ruler of 7th House - Marriage, partnerships, opponents
     */
    private fun analyzeSeventhHouseRuler(
        chartData: NatalChartData,
        dignityMap: Map<String, EssentialDignityCalculator.PlanetDignity>
    ): HouseRulerPrediction {
        val ruler = getRulerOfHouse(7, chartData)
        val rulerPlanet = chartData.planets.find { it.name == ruler }
        val placement = getRulerPlacement(rulerPlanet, dignityMap, 7)
        val condition = assessRulerCondition(placement, chartData, ruler)

        val predictions = mutableListOf<String>()

        // Marriage prediction
        when (condition) {
            RulerCondition.VERY_STRONG -> {
                predictions.add("Marriage/partnerships bring significant benefit and status")
                predictions.add("Partner likely well-placed in life, possibly authority figure")
            }
            RulerCondition.STRONG -> {
                predictions.add("Marriage/partnerships are supportive and fortunate")
                predictions.add("Good timing for commitment when this planet is activated")
            }
            RulerCondition.MODERATE -> {
                predictions.add("Marriage unfolds with normal ups and downs")
            }
            RulerCondition.WEAK -> {
                predictions.add("Partnerships require extra effort and patience")
                predictions.add("Delays or obstacles in marriage timing possible")
            }
            RulerCondition.AFFLICTED -> {
                predictions.add("Significant challenges in partnerships - choose wisely")
                predictions.add("May attract difficult partners or face opposition")
                if (isAfflictedByMalefics(ruler, chartData)) {
                    predictions.add("Mars/Saturn afflictions suggest conflict or restriction in relationships")
                }
            }
        }

        // Business partnerships
        val businessPrediction = when (placement.house) {
            2, 10 -> "Business partnerships favorable, especially financially"
            6 -> "Partnerships may involve service or daily work contexts"
            8 -> "Partnerships involve shared resources, transformation, or power dynamics"
            12 -> "Hidden partnerships or behind-the-scenes collaborations"
            else -> "Partnership matters depend on other chart factors"
        }
        predictions.add(businessPrediction)

        // Open enemies
        if (condition == RulerCondition.AFFLICTED || isAfflictedByMalefics(ruler, chartData)) {
            predictions.add("Open opposition or legal challenges possible - prepare defenses")
        }

        return HouseRulerPrediction(
            ruledHouse = 7,
            ruledHouseName = "7th House (Marriage, Partnerships, Enemies)",
            rulerPlanet = ruler,
            rulerPlacement = placement,
            condition = condition,
            predictions = predictions,
            timingNotes = if (condition == RulerCondition.VERY_STRONG) "Excellent for marriage/business" 
                else if (condition == RulerCondition.AFFLICTED) "Caution in partnerships advised"
                else "Mixed results, depends on transits"
        )
    }

    /**
     * Analyze Ruler of 9th House - Long travel, foreigners, religion, wisdom
     */
    private fun analyzeNinthHouseRuler(
        chartData: NatalChartData,
        dignityMap: Map<String, EssentialDignityCalculator.PlanetDignity>
    ): HouseRulerPrediction {
        val ruler = getRulerOfHouse(9, chartData)
        val rulerPlanet = chartData.planets.find { it.name == ruler }
        val placement = getRulerPlacement(rulerPlanet, dignityMap, 9)
        val condition = assessRulerCondition(placement, chartData, ruler)

        val predictions = mutableListOf<String>()

        // Foreigners/Travel
        when (condition) {
            RulerCondition.VERY_STRONG, RulerCondition.STRONG -> {
                predictions.add("Affairs with foreigners bring fortune and expansion")
                predictions.add("Long-distance travel is highly beneficial")
                if (placement.house == 10) {
                    predictions.add("Foreign connections may bring career advancement")
                }
            }
            RulerCondition.MODERATE -> {
                predictions.add("Travel and foreign matters proceed normally")
            }
            RulerCondition.WEAK, RulerCondition.AFFLICTED -> {
                predictions.add("Travel may involve difficulties or delays")
                predictions.add("Foreign affairs require caution and preparation")
                if (placement.house == 6 || placement.house == 8 || placement.house == 12) {
                    predictions.add("Travel for health, crisis, or hidden matters indicated")
                }
            }
        }

        // Religion/Spirituality
        val religionPrediction = when {
            condition == RulerCondition.VERY_STRONG || condition == RulerCondition.STRONG ->
                "Spiritual path brings wisdom and guidance - teachers appear when needed"
            ruler == "Jupiter" || ruler == "Venus" ->
                "Natural connection to spiritual or philosophical traditions"
            ruler == "Saturn" ->
                "Structured or traditional spiritual practice suits you"
            ruler == "Mercury" ->
                "Intellectual approach to spirituality, study of texts"
            condition == RulerCondition.AFFLICTED ->
                "Spiritual journey may involve tests or challenges - crisis of faith possible"
            else -> "Spiritual matters develop gradually"
        }
        predictions.add(religionPrediction)

        // Higher learning
        if (placement.house == 3 || placement.house == 9) {
            predictions.add("Education and higher learning are favored paths")
        }

        return HouseRulerPrediction(
            ruledHouse = 9,
            ruledHouseName = "9th House (Travel, Foreigners, Religion, Wisdom)",
            rulerPlanet = ruler,
            rulerPlacement = placement,
            condition = condition,
            predictions = predictions,
            timingNotes = if (condition == RulerCondition.VERY_STRONG) "Excellent for travel and higher learning"
                else if (condition == RulerCondition.AFFLICTED) "Caution in foreign ventures"
                else "Moderate results from travel/education"
        )
    }

    /**
     * Analyze Ruler of 8th House - Death, transformation, other's resources
     */
    private fun analyzeEighthHouseRuler(
        chartData: NatalChartData,
        dignityMap: Map<String, EssentialDignityCalculator.PlanetDignity>
    ): HouseRulerPrediction {
        val ruler = getRulerOfHouse(8, chartData)
        val rulerPlanet = chartData.planets.find { it.name == ruler }
        val placement = getRulerPlacement(rulerPlanet, dignityMap, 8)
        val condition = assessRulerCondition(placement, chartData, ruler)

        val predictions = mutableListOf<String>()

        // Death/nature of passing
        when (condition) {
            RulerCondition.VERY_STRONG -> {
                predictions.add("Transformation and legacy matters end positively")
                predictions.add("Inheritance or shared resources bring benefit")
            }
            RulerCondition.STRONG -> {
                predictions.add("Crisis and transformation handled with resources and support")
            }
            RulerCondition.MODERATE -> {
                predictions.add("Transformation unfolds as part of natural life cycle")
            }
            RulerCondition.WEAK -> {
                predictions.add("Difficulties with shared resources or inheritances possible")
            }
            RulerCondition.AFFLICTED -> {
                predictions.add("Significant crisis or transformation challenges indicated")
                if (isAfflictedByMalefics(ruler, chartData)) {
                    predictions.add("Sudden or difficult endings possible - preparation advised")
                }
            }
        }

        // Other's resources
        val resourcesPrediction = when (placement.house) {
            2 -> "Your resources connected to others' resources - shared finances"
            10 -> "Career involves managing others' resources, possibly banking/estates"
            4 -> "Family inheritance or property matters significant"
            7 -> "Partner's resources deeply intertwined with yours"
            else -> "Resource sharing depends on other chart factors"
        }
        predictions.add(resourcesPrediction)

        return HouseRulerPrediction(
            ruledHouse = 8,
            ruledHouseName = "8th House (Death, Transformation, Shared Resources)",
            rulerPlanet = ruler,
            rulerPlacement = placement,
            condition = condition,
            predictions = predictions,
            timingNotes = if (condition == RulerCondition.AFFLICTED) "Prepare for significant transformations"
                else "Crisis can be managed with resources"
        )
    }

    /**
     * Analyze other significant house rulers (1, 2, 4, 5, 6, 10, 11)
     */
    private fun analyzeOtherSignificantRulers(
        chartData: NatalChartData,
        dignityMap: Map<String, EssentialDignityCalculator.PlanetDignity>,
        excludedHouses: Set<Int>
    ): List<HouseRulerPrediction> {
        val significantHouses = listOf(1, 2, 4, 5, 6, 10, 11).filter { it !in excludedHouses }
        
        return significantHouses.map { houseNum ->
            val ruler = getRulerOfHouse(houseNum, chartData)
            val rulerPlanet = chartData.planets.find { it.name == ruler }
            val placement = getRulerPlacement(rulerPlanet, dignityMap, houseNum)
            val condition = assessRulerCondition(placement, chartData, ruler)

            HouseRulerPrediction(
                ruledHouse = houseNum,
                ruledHouseName = "${houseNames[houseNum]} (${houseSignifications[houseNum]})",
                rulerPlanet = ruler,
                rulerPlacement = placement,
                condition = condition,
                predictions = generateGeneralPredictions(houseNum, condition, placement),
                timingNotes = generateTimingNote(condition)
            )
        }.sortedBy { it.ruledHouse }
    }

    /**
     * Get the ruler of a specific house (traditional rulers)
     */
    private fun getRulerOfHouse(house: Int, chartData: NatalChartData): String {
        // Get the sign on the house cusp
        val houseCusp = chartData.houses.find { it.number == house }?.sign
            ?: return getTraditionalHouseRuler(house)

        // Use traditional rulerships
        return when (houseCusp.replaceFirstChar { it.uppercase() }) {
            "Aries" -> "Mars"
            "Taurus" -> "Venus"
            "Gemini" -> "Mercury"
            "Cancer" -> "Moon"
            "Leo" -> "Sun"
            "Virgo" -> "Mercury"
            "Libra" -> "Venus"
            "Scorpio" -> "Mars"
            "Sagittarius" -> "Jupiter"
            "Capricorn" -> "Saturn"
            "Aquarius" -> "Saturn"
            "Pisces" -> "Jupiter"
            else -> getTraditionalHouseRuler(house)
        }
    }

    private fun getTraditionalHouseRuler(house: Int): String {
        return when (house) {
            1 -> "Mars"
            2 -> "Venus"
            3 -> "Mercury"
            4 -> "Moon"
            5 -> "Sun"
            6 -> "Mercury"
            7 -> "Venus"
            8 -> "Mars"
            9 -> "Jupiter"
            10 -> "Saturn"
            11 -> "Saturn"
            12 -> "Jupiter"
            else -> "Unknown"
        }
    }

    /**
     * Get ruler placement details
     */
    private fun getRulerPlacement(
        rulerPlanet: PlanetPosition?,
        dignityMap: Map<String, EssentialDignityCalculator.PlanetDignity>,
        originalHouse: Int
    ): RulerPlacement {
        if (rulerPlanet == null) {
            return RulerPlacement(
                house = originalHouse,
                houseName = houseNames[originalHouse] ?: "House $originalHouse",
                sign = "Unknown",
                dignityScore = 0,
                angularType = AngularType.CADENT
            )
        }

        val angularType = when (rulerPlanet.house) {
            1, 4, 7, 10 -> AngularType.ANGULAR
            2, 5, 8, 11 -> AngularType.SUCCEDENT
            else -> AngularType.CADENT
        }

        val dignity = dignityMap[rulerPlanet.name]

        return RulerPlacement(
            house = rulerPlanet.house,
            houseName = houseNames[rulerPlanet.house] ?: "House ${rulerPlanet.house}",
            sign = rulerPlanet.sign,
            dignityScore = dignity?.totalScore ?: 0,
            angularType = angularType
        )
    }

    /**
     * Assess ruler condition based on placement and dignity
     */
    private fun assessRulerCondition(
        placement: RulerPlacement,
        chartData: NatalChartData,
        rulerName: String
    ): RulerCondition {
        val angularBonus = when (placement.angularType) {
            AngularType.ANGULAR -> 2
            AngularType.SUCCEDENT -> 1
            AngularType.CADENT -> -1
        }

        val totalStrength = placement.dignityScore + angularBonus
        val afflicted = isAfflictedByMalefics(rulerName, chartData)

        return when {
            totalStrength >= 8 && !afflicted -> RulerCondition.VERY_STRONG
            totalStrength >= 4 && !afflicted -> RulerCondition.STRONG
            totalStrength >= 0 -> RulerCondition.MODERATE
            totalStrength >= -3 -> RulerCondition.WEAK
            else -> RulerCondition.AFFLICTED
        }
    }

    /**
     * Check if planet is afflicted by Mars or Saturn
     */
    private fun isAfflictedByMalefics(planetName: String, chartData: NatalChartData): Boolean {
        val maleficAspects = chartData.aspects.filter { aspect ->
            (aspect.planet1.equals(planetName, ignoreCase = true) || 
             aspect.planet2.equals(planetName, ignoreCase = true)) &&
            (aspect.planet1.equals("Mars", ignoreCase = true) || 
             aspect.planet2.equals("Mars", ignoreCase = true) ||
             aspect.planet1.equals("Saturn", ignoreCase = true) || 
             aspect.planet2.equals("Saturn", ignoreCase = true))
        }

        // Check for hard aspects to malefics
        return maleficAspects.any { aspect ->
            aspect.aspect in listOf("conjunction", "square", "opposition")
        }
    }

    private fun generateGeneralPredictions(
        house: Int,
        condition: RulerCondition,
        placement: RulerPlacement
    ): List<String> {
        val predictions = mutableListOf<String>()
        
        val area = when (house) {
            1 -> "physical vitality and self-expression"
            2 -> "financial resources and income"
            4 -> "home life and family foundations"
            5 -> "creativity, children, and pleasure"
            6 -> "daily work and health"
            10 -> "career and public standing"
            11 -> "friendships and community"
            else -> "this life area"
        }

        when (condition) {
            RulerCondition.VERY_STRONG -> predictions.add("$area brings exceptional fortune and success")
            RulerCondition.STRONG -> predictions.add("$area is well-supported and positive")
            RulerCondition.MODERATE -> predictions.add("$area proceeds with normal ups and downs")
            RulerCondition.WEAK -> predictions.add("$area requires extra effort and patience")
            RulerCondition.AFFLICTED -> predictions.add("$area faces significant challenges - prepare accordingly")
        }

        return predictions
    }

    private fun generateTimingNote(condition: RulerCondition): String {
        return when (condition) {
            RulerCondition.VERY_STRONG -> "Excellent timing for this area"
            RulerCondition.STRONG -> "Favorable outcomes likely"
            RulerCondition.MODERATE -> "Mixed results, depend on transits"
            RulerCondition.WEAK -> "Proceed with caution"
            RulerCondition.AFFLICTED -> "Significant delays or obstacles possible"
        }
    }

    private fun buildSummaryPrediction(
        third: HouseRulerPrediction,
        seventh: HouseRulerPrediction,
        ninth: HouseRulerPrediction,
        eighth: HouseRulerPrediction
    ): String {
        val strongPredictions = listOf(third, seventh, ninth, eighth)
            .filter { it.condition == RulerCondition.VERY_STRONG || it.condition == RulerCondition.STRONG }
        
        val afflictedPredictions = listOf(third, seventh, ninth, eighth)
            .filter { it.condition == RulerCondition.WEAK || it.condition == RulerCondition.AFFLICTED }

        return buildString {
            if (strongPredictions.isNotEmpty()) {
                append("Your chart shows strength in: ${strongPredictions.joinToString(", ") { it.ruledHouseName.split(" ").first() }}. ")
            }
            
            if (afflictedPredictions.isNotEmpty()) {
                append("Challenges indicated in: ${afflictedPredictions.joinToString(", ") { it.ruledHouseName.split(" ").first() }}.")
            }

            // Death/life end summary from 3rd house ruler
            if (third.condition == RulerCondition.VERY_STRONG || third.condition == RulerCondition.STRONG) {
                append(" Final life chapter likely brings dignity and some fortune.")
            } else if (third.condition == RulerCondition.AFFLICTED) {
                append(" Careful preparation advised for later life transitions.")
            }
        }
    }

    private fun buildTraditionalAdvice(
        third: HouseRulerPrediction,
        seventh: HouseRulerPrediction,
        ninth: HouseRulerPrediction,
        eighth: HouseRulerPrediction
    ): String {
        return buildString {
            append("Traditional guidance: ")
            
            // Marriage advice from 7th
            when (seventh.condition) {
                RulerCondition.VERY_STRONG, RulerCondition.STRONG -> 
                    append("Marriage/partnership timing is favorable; choose partners with dignity. ")
                RulerCondition.AFFLICTED -> 
                    append("Exercise great caution in partnerships - not all alliances are beneficial. ")
                else -> { }
            }

            // Travel advice from 9th
            when (ninth.condition) {
                RulerCondition.VERY_STRONG, RulerCondition.STRONG ->
                    append("Travel and foreign ventures are favored. ")
                RulerCondition.AFFLICTED, RulerCondition.WEAK ->
                    append("Plan carefully for travel and foreign affairs. ")
                else -> { }
            }

            // Life end advice from 3rd
            if (third.condition == RulerCondition.AFFLICTED) {
                append("Traditional texts advise spiritual preparation and practical arrangements for final years.")
            } else if (third.condition == RulerCondition.VERY_STRONG) {
                append("End of life likely to reflect well-earned achievements and status.")
            }
        }
    }
}
