package com.julesmeister.orbitandchill.service.career

import android.util.Log
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.CAREER_HOUSES
import com.julesmeister.orbitandchill.service.getOrdinalSuffix
import com.julesmeister.orbitandchill.service.career.CareerConstants.CAREER_DESCRIPTIONS
import com.julesmeister.orbitandchill.service.career.CareerConstants.ELEMENT_CAREER_TRAITS
import com.julesmeister.orbitandchill.service.career.CareerAstrologyConstants.HOUSE11_CAREER_THEMES
import com.julesmeister.orbitandchill.service.career.CareerAstrologyConstants.House11Data
import com.julesmeister.orbitandchill.service.career.CareerAstrologyConstants.JUPITER_HOUSE_CAREER_THEMES
import com.julesmeister.orbitandchill.service.career.CareerAstrologyConstants.JupiterHouseData
import com.julesmeister.orbitandchill.service.career.CareerAstrologyConstants.PART_OF_FORTUNE_HOUSE_CAREER
import com.julesmeister.orbitandchill.service.career.CareerConstants.PLANET_CAREER_KEYWORDS
import com.julesmeister.orbitandchill.service.career.CareerConstants.SPECIFIC_CAREER_DESCRIPTIONS
import com.julesmeister.orbitandchill.service.career.CareerConstants.SPECIFIC_CAREER_MAPPINGS
import com.julesmeister.orbitandchill.service.career.CareerFactorImportance.FactorType
import com.julesmeister.orbitandchill.service.career.CareerFactorImportance.calculateDynamicFactorImportance
import com.julesmeister.orbitandchill.service.career.CareerFactorImportance.getWeightForFactorType
import com.julesmeister.orbitandchill.service.career.CareerMappingUtils.extractCareersFromText
import com.julesmeister.orbitandchill.service.career.CareerMappingUtils.mapExpansionAreaToCareers
import com.julesmeister.orbitandchill.service.career.CareerMappingUtils.mapWorkStyleRoleToCareers
import com.julesmeister.orbitandchill.service.career.CareerPenaltyCalculator.applySignConflictPenalties

/**
 * Career path scoring and calculation.
 * Delegates to specialized calculators for specific functionality.
 */
internal object CareerPathCalculator {

    /**
     * Calculate career path scores based on all chart factors.
     * Delegates penalty calculation to CareerPenaltyCalculator.
     */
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

        // Calculate factor importance dynamically
        val factorImportance = calculateDynamicFactorImportance(
            house10, house11, careerRuler, elementalProfile, clusters, jupiterCareer
        )

        // Helper to add score and factor
        fun addCareerFactor(broadCareer: String, baseScore: Float, factor: String, factorType: FactorType) {
            val specificCareers = SPECIFIC_CAREER_MAPPINGS[broadCareer] ?: listOf(broadCareer)
            val importanceMultiplier = factorImportance.getWeightForFactorType(factorType)
            val weightedScore = baseScore * importanceMultiplier

            specificCareers.forEach { specificCareer ->
                careerScores[specificCareer] = (careerScores[specificCareer] ?: 0f) + weightedScore
                matchingFactors.getOrPut(specificCareer) { mutableListOf() }.add(factor)
            }
        }

        // Apply all positive scoring factors
        applyElementalInfluence(elementalProfile, careerScores, matchingFactors, ::addCareerFactor)
        applyCareerRulerInfluence(careerRuler, careerScores, matchingFactors, ::addCareerFactor)
        applyHouse10Influence(house10, careerScores, matchingFactors, ::addCareerFactor)
        applyHouse11Influence(house11, careerScores, matchingFactors, ::addCareerFactor)
        applyJupiterInfluence(jupiterCareer, careerScores, matchingFactors, ::addCareerFactor)
        applyPartOfFortuneInfluence(partOfFortune, careerScores, matchingFactors, ::addCareerFactor)
        applyWorkStyleInfluence(workStyle, careerScores, matchingFactors, ::addCareerFactor)
        applyStelliumInfluence(clusters, careerScores, matchingFactors, ::addCareerFactor)
        applyIndividualPlanetInfluences(chartData, careerScores, matchingFactors, ::addCareerFactor)

        // Apply sign conflict penalties via CareerPenaltyCalculator
        val penaltiesApplied = applySignConflictPenalties(
            careerScores, matchingFactors, chartData, house10.sign
        )

        Log.d("CareerPathCalc", "Total penalties applied: $penaltiesApplied")

        // Sort and return results
        return sortAndFormatResults(careerScores, matchingFactors)
    }

    // Helper methods for different scoring factors

    private fun applyElementalInfluence(
        elementalProfile: CareerElementalProfile,
        careerScores: MutableMap<String, Float>,
        matchingFactors: MutableMap<String, MutableList<String>>,
        addFactor: (String, Float, String, FactorType) -> Unit
    ) {
        val elementCareers = ELEMENT_CAREER_TRAITS[elementalProfile.dominantElement] ?: emptyList()
        elementCareers.forEach { career ->
            addFactor(career, 0.3f, "${elementalProfile.dominantElement} element dominant", FactorType.ELEMENT)
        }
    }

    private fun applyCareerRulerInfluence(
        careerRuler: CareerRulerAnalysis,
        careerScores: MutableMap<String, Float>,
        matchingFactors: MutableMap<String, MutableList<String>>,
        addFactor: (String, Float, String, FactorType) -> Unit
    ) {
        val rulerPlanetCapitalized = careerRuler.modernRuler.replaceFirstChar { it.uppercase() }
        val fallbackPlanetCapitalized = careerRuler.rulerPlanet.replaceFirstChar { it.uppercase() }
        val rulerCareers = PLANET_CAREER_KEYWORDS[rulerPlanetCapitalized]
            ?: PLANET_CAREER_KEYWORDS[fallbackPlanetCapitalized]
            ?: emptyList()
        rulerCareers.forEach { career ->
            addFactor(career, 0.25f, "${careerRuler.modernRuler} as career ruler", FactorType.CAREER_RULER)
        }
    }

    private fun applyHouse10Influence(
        house10: HouseCareerAnalysis,
        careerScores: MutableMap<String, Float>,
        matchingFactors: MutableMap<String, MutableList<String>>,
        addFactor: (String, Float, String, FactorType) -> Unit
    ) {
        val house10Careers = ELEMENT_CAREER_TRAITS[house10.signElement] ?: emptyList()
        house10Careers.forEach { career ->
            addFactor(career, 0.15f, "10th house in ${house10.sign}", FactorType.HOUSE_10)
        }
    }

    private fun applyHouse11Influence(
        house11: House11Analysis,
        careerScores: MutableMap<String, Float>,
        matchingFactors: MutableMap<String, MutableList<String>>,
        addFactor: (String, Float, String, FactorType) -> Unit
    ) {
        val house11Data = HOUSE11_CAREER_THEMES[house11.sign]
        house11Data?.let { data: House11Data ->
            val modernCareers = extractCareersFromText(data.modernRelevance)
            modernCareers.forEach { career ->
                addFactor(career, 0.12f, "11th House in ${house11.sign}", FactorType.HOUSE_11)
            }
        }
    }

    private fun applyJupiterInfluence(
        jupiterCareer: JupiterCareerAnalysis,
        careerScores: MutableMap<String, Float>,
        matchingFactors: MutableMap<String, MutableList<String>>,
        addFactor: (String, Float, String, FactorType) -> Unit
    ) {
        val jupiterData = JUPITER_HOUSE_CAREER_THEMES[jupiterCareer.jupiterHouse]
        jupiterData?.let { data: JupiterHouseData ->
            data.expansionAreas.forEach { expansionArea: String ->
                val mappedCareers = mapExpansionAreaToCareers(expansionArea)
                mappedCareers.forEach { career ->
                    addFactor(career, 0.15f, "Jupiter in ${jupiterCareer.jupiterHouse}${getOrdinalSuffix(jupiterCareer.jupiterHouse)} house: $expansionArea", FactorType.JUPITER)
                }
            }
        }
    }

    private fun applyPartOfFortuneInfluence(
        partOfFortune: PartOfFortuneCareer,
        careerScores: MutableMap<String, Float>,
        matchingFactors: MutableMap<String, MutableList<String>>,
        addFactor: (String, Float, String, FactorType) -> Unit
    ) {
        val pofText = PART_OF_FORTUNE_HOUSE_CAREER[partOfFortune.house]
        pofText?.let { text: String ->
            val pofCareers = extractCareersFromText(text)
            pofCareers.forEach { career ->
                addFactor(career, 0.10f, "Part of Fortune in ${partOfFortune.house}${getOrdinalSuffix(partOfFortune.house)} house", FactorType.PART_OF_FORTUNE)
            }
        }
    }

    private fun applyWorkStyleInfluence(
        workStyle: WorkStyleAnalysis,
        careerScores: MutableMap<String, Float>,
        matchingFactors: MutableMap<String, MutableList<String>>,
        addFactor: (String, Float, String, FactorType) -> Unit
    ) {
        workStyle.idealRoles.forEach { role ->
            val mappedCareers = mapWorkStyleRoleToCareers(role)
            mappedCareers.forEach { career ->
                addFactor(career, 0.08f, "Work style: $role", FactorType.WORK_STYLE)
            }
        }
    }

    private fun applyStelliumInfluence(
        clusters: List<PlanetaryCluster>,
        careerScores: MutableMap<String, Float>,
        matchingFactors: MutableMap<String, MutableList<String>>,
        addFactor: (String, Float, String, FactorType) -> Unit
    ) {
        clusters.forEach { cluster ->
            val planetList = cluster.planets.take(4).joinToString(", ") + if (cluster.planets.size > 4) ", ..." else ""
            val factorText = if (cluster.planets.size >= 4) {
                "Strong ${cluster.planets.size}-planet stellium in ${cluster.house}${getOrdinalSuffix(cluster.house)} house ($planetList)"
            } else {
                "${cluster.planets.size}-planet concentration in ${cluster.house}${getOrdinalSuffix(cluster.house)} house ($planetList)"
            }

            val allClusterCareers = cluster.planets.flatMap { planetName ->
                val capitalizedPlanet = planetName.replaceFirstChar { it.uppercase() }
                PLANET_CAREER_KEYWORDS[capitalizedPlanet] ?: emptyList()
            }.distinct()

            allClusterCareers.forEach { career ->
                val baseWeight = 0.25f * cluster.careerImpact
                addFactor(career, baseWeight, factorText, FactorType.STELLIUM)
            }
        }
    }

    private fun applyIndividualPlanetInfluences(
        chartData: NatalChartData,
        careerScores: MutableMap<String, Float>,
        matchingFactors: MutableMap<String, MutableList<String>>,
        addFactor: (String, Float, String, FactorType) -> Unit
    ) {
        chartData.planets.filter { it.house in CAREER_HOUSES }.forEach { planet ->
            val capitalizedPlanet = planet.name.replaceFirstChar { it.uppercase() }
            val planetCareers = PLANET_CAREER_KEYWORDS[capitalizedPlanet] ?: emptyList()
            planetCareers.forEach { career ->
                addFactor(career, 0.05f, "${planet.name} in ${planet.house}${getOrdinalSuffix(planet.house)} house", FactorType.INDIVIDUAL_PLANET)
            }
        }
    }

    private fun sortAndFormatResults(
        careerScores: MutableMap<String, Float>,
        matchingFactors: MutableMap<String, MutableList<String>>
    ): List<CareerPathScore> {
        val sortedCareers = careerScores.map { (career, score) ->
            val description = SPECIFIC_CAREER_DESCRIPTIONS[career]
                ?: CAREER_DESCRIPTIONS[career]
                ?: "Professional path utilizing your natural strengths"

            val factorsForCareer = matchingFactors[career]?.distinct() ?: emptyList()
            val hasStelliumFactor = factorsForCareer.any {
                it.contains("stellium", ignoreCase = true) || it.contains("concentration", ignoreCase = true)
            }

            CareerPathScore(
                careerType = career,
                score = score.coerceIn(0.0f, 1.0f),
                description = description,
                matchingFactors = factorsForCareer
            ) to hasStelliumFactor
        }.sortedByDescending { it.first.score }

        return sortedCareers.map { it.first }
    }
}
