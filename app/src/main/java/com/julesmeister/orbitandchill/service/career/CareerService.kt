package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.roundToInt
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.career.CareerCalculator.analyzeHouse
import com.julesmeister.orbitandchill.service.career.CareerCalculator.analyzeHouse11
import com.julesmeister.orbitandchill.service.career.CareerCalculator.analyzeJupiterCareer
import com.julesmeister.orbitandchill.service.career.CareerCalculator.analyzeMoonCareer
import com.julesmeister.orbitandchill.service.career.CareerCalculator.analyzePartOfFortuneCareer
import com.julesmeister.orbitandchill.service.career.CareerCalculator.analyzeSaturn
import com.julesmeister.orbitandchill.service.career.CareerCalculator.analyzeWorkStyle
import com.julesmeister.orbitandchill.service.career.CareerCalculator.calculateCareerPaths
import com.julesmeister.orbitandchill.service.career.CareerCalculator.calculateElementalBalance
import com.julesmeister.orbitandchill.service.career.CareerCalculator.calculateTimingLayer
import com.julesmeister.orbitandchill.service.career.CareerCalculator.calculateWorkEnvironment
import com.julesmeister.orbitandchill.service.career.CareerCalculator.findCareerRuler
import com.julesmeister.orbitandchill.service.career.CareerCalculator.findPlanetaryClusters
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildActionSteps
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildCareerRulerInterpretation
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildChallenges
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildClusterDescription
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildHouse11Interpretation
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildHouseInterpretation
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildJupiterInterpretation
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildJupiterReturnInterpretation
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildMoonCareerInterpretation
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildPartOfFortuneInterpretation
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildSaturnInterpretation
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildSaturnReturnInterpretation
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildStrengths
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildSummary
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.buildTimingSummary
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getElementalCareerImplication
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getHouse11Audience
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getHouse11Engagement
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getHouse11ModernRelevance
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getHouse11Platform
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getJupiterKeyInsight
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getMoonBurnoutRisks
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getMoonIdealAtmosphere
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getPartOfFortuneFortuneArea
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getSaturnMasteryZone
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getWorkStyleDescription
import com.julesmeister.orbitandchill.service.career.CareerInterpreter.getWorkStyleRoles
import java.time.LocalDate
import java.time.Period

/**
 * Career Analysis Service - Synthesizes career direction from natal chart.
 * Analyzes the "what" (skills), "how" (work environment), and "why" (public status).
 *
 * This is a facade that delegates to specialized components:
 * - [CareerCalculator] for calculations
 * - [CareerInterpreter] for text generation
 * - [CareerConstants] for lookup data
 * - [CareerModels] for data structures
 */
object CareerService {

    fun analyzeCareer(chartData: NatalChartData, person: Person? = null): CareerResult {
        // Calculate person's age for timing analysis
        val personAge = person?.let { calculatePersonAge(it) } ?: 30.0

        // Calculate base analyses
        val house2Analysis = analyzeHouse(2, chartData).withInterpretation(chartData)
        val house6Analysis = analyzeHouse(6, chartData).withInterpretation(chartData)
        val house10Analysis = analyzeHouse(10, chartData).withInterpretation(chartData)

        val careerRuler = findCareerRuler(chartData).withInterpretation()
        val clusters = findPlanetaryClusters(chartData).withDescriptions()
        val elementalProfile = calculateElementalBalance(chartData).withImplication()

        // Calculate expanded analyses (needed for career path scoring)
        val workStyle = analyzeWorkStyle(elementalProfile, careerRuler, clusters)
            .withInterpretation()
        val house11Analysis = analyzeHouse11(chartData).withInterpretation()
        val partOfFortuneCareer = analyzePartOfFortuneCareer(chartData).withInterpretation()
        val jupiterCareer = analyzeJupiterCareer(chartData, personAge).withInterpretation()

        // Derive recommendations (now includes all factors)
        val topPaths = calculateCareerPaths(
            house2Analysis, house6Analysis, house10Analysis, house11Analysis,
            careerRuler, elementalProfile, clusters,
            jupiterCareer, partOfFortuneCareer, workStyle, chartData
        )

        val workEnvironment = calculateWorkEnvironment(
            house2Analysis, house6Analysis, house10Analysis, careerRuler, elementalProfile
        )

        // NEW: Calculate timing and other analyses
        val timingLayer = calculateTimingLayer(chartData, personAge).withInterpretations()
        val moonCareer = analyzeMoonCareer(chartData).withInterpretation()
        val saturnAnalysis = analyzeSaturn(chartData).withInterpretation()

        // NEW: Podcast-derived analyses
        val isNightChart = determineIfNightChart(chartData)
        val saturnCareerHouses = CareerCalculator.analyzeSaturnCareerHouses(chartData, isNightChart)
        val recoveryCalling = CareerCalculator.analyzeRecoveryCalling(chartData)

        return CareerResult(
            house2 = house2Analysis,
            house6 = house6Analysis,
            house10 = house10Analysis,
            house11 = house11Analysis,
            careerRuler = careerRuler,
            planetaryClusters = clusters,
            elementalProfile = elementalProfile,
            topCareerPaths = topPaths,
            workEnvironmentScore = workEnvironment,
            workStyleAnalysis = workStyle,
            timingLayer = timingLayer,
            moonCareer = moonCareer,
            saturnAnalysis = saturnAnalysis,
            partOfFortuneCareer = partOfFortuneCareer,
            jupiterCareer = jupiterCareer,
            saturnCareerHouses = saturnCareerHouses,
            recoveryCalling = recoveryCalling,
            careerSummary = buildSummary(house10Analysis, careerRuler, elementalProfile),
            strengths = buildStrengths(careerRuler, elementalProfile, clusters),
            challenges = buildChallenges(house10Analysis, careerRuler, elementalProfile),
            actionSteps = buildActionSteps(house2Analysis, house6Analysis, house10Analysis, careerRuler)
        )
    }

    // Helper function to calculate person's age
    private fun calculatePersonAge(person: Person): Double {
        val birthDate = person.birthDateTime.toLocalDate()
        val today = LocalDate.now()
        val period = Period.between(birthDate, today)
        return period.years + period.months / 12.0
    }

    // Helper function to determine if chart is night chart (Sun below horizon)
    private fun determineIfNightChart(chartData: NatalChartData): Boolean {
        val sun = chartData.planets.find { it.name.equals("Sun", ignoreCase = true) }
        return sun?.let { it.house in 1..6 } ?: false
    }

    // Extension functions to add interpretations to calculated data

    private fun HouseCareerAnalysis.withInterpretation(chartData: NatalChartData): HouseCareerAnalysis {
        return this.copy(
            interpretation = buildHouseInterpretation(houseNumber, sign, signElement, planetsInHouse)
        )
    }

    private fun CareerRulerAnalysis.withInterpretation(): CareerRulerAnalysis {
        return this.copy(
            interpretation = buildCareerRulerInterpretation(
                rulerPlanet, modernRuler, rulerSign, rulerHouse, rulerSign, rulerElement
            )
        )
    }

    private fun List<PlanetaryCluster>.withDescriptions(): List<PlanetaryCluster> {
        return this.map { cluster ->
            cluster.copy(description = buildClusterDescription(cluster.house, cluster.planets))
        }
    }

    private fun CareerElementalProfile.withImplication(): CareerElementalProfile {
        return this.copy(careerImplication = getElementalCareerImplication(dominantElement))
    }

    private fun WorkStyleAnalysis.withInterpretation(): WorkStyleAnalysis {
        return this.copy(
            description = getWorkStyleDescription(primaryStyle),
            idealRoles = getWorkStyleRoles(primaryStyle)
        )
    }

    // NEW: Extension functions for new analyses
    private fun TimingLayerAnalysis.withInterpretations(): TimingLayerAnalysis {
        return this.copy(
            timingSummary = buildTimingSummary(saturnReturnStatus, jupiterReturnStatus),
            saturnReturnStatus = saturnReturnStatus.copy(
                interpretation = buildSaturnReturnInterpretation(saturnReturnStatus)
            ),
            jupiterReturnStatus = jupiterReturnStatus.copy(
                interpretation = buildJupiterReturnInterpretation(jupiterReturnStatus)
            )
        )
    }

    private fun MoonCareerAnalysis.withInterpretation(): MoonCareerAnalysis {
        return this.copy(
            emotionalNeedsAtWork = buildMoonCareerInterpretation(this),
            workEnvironmentSustainability = "${getMoonIdealAtmosphere(moonSign)} supports long-term career sustainability",
            burnoutRiskFactors = getMoonBurnoutRisks(moonSign),
            idealWorkAtmosphere = getMoonIdealAtmosphere(moonSign)
        )
    }

    private fun SaturnAnalysis.withInterpretation(): SaturnAnalysis {
        return this.copy(
            earlyCareerObstacle = CareerAstrologyConstants.SATURN_HOUSE_CAREER_THEMES[saturnHouse]?.earlyObstacle ?: "",
            masteryZone = getSaturnMasteryZone(saturnHouse),
            masteryTrajectory = CareerAstrologyConstants.SATURN_HOUSE_CAREER_THEMES[saturnHouse]?.trajectory ?: ""
        )
    }

    private fun House11Analysis.withInterpretation(): House11Analysis {
        return this.copy(
            audienceAndGoals = getHouse11Audience(sign),
            platformPotential = getHouse11Platform(sign),
            communityEngagement = getHouse11Engagement(sign),
            modernCareerRelevance = getHouse11ModernRelevance(sign)
        )
    }

    private fun PartOfFortuneCareer.withInterpretation(): PartOfFortuneCareer {
        return this.copy(
            interpretation = buildPartOfFortuneInterpretation(this),
            fortuneArea = getPartOfFortuneFortuneArea(house)
        )
    }

    private fun JupiterCareerAnalysis.withInterpretation(): JupiterCareerAnalysis {
        return this.copy(
            houseInterpretation = buildJupiterInterpretation(this),
            timingRelevance = if (jupiterReturnStatus.yearsUntilNext < 2) {
                val yearsInt = jupiterReturnStatus.yearsUntilNext.toInt()
                val yearsText = if (yearsInt == 1) "1 year" else "$yearsInt years"
                "Major opportunity window in $yearsText"
            } else {
                "Next growth cycle at age ${jupiterReturnStatus.nextReturnAge}"
            }
        )
    }
}
