package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * Career Calculator - delegates to specialized calculators:
 * - CareerCoreCalculator: House analysis, career ruler, clusters, elemental balance
 * - CareerPathCalculator: Career paths scoring
 * - CareerWorkStyleCalculator: Work environment and work style analysis
 * - CareerTimingCalculator: Saturn/Jupiter returns, transit windows
 * - CareerAdvancedCalculator: Moon, Saturn, House 11, Part of Fortune, Jupiter
 * - CareerPenaltyCalculator: Sign conflict penalties
 */

internal object CareerCalculator {

    // Core calculations - delegated to CareerCoreCalculator
    fun analyzeHouse(houseNumber: Int, chartData: NatalChartData): HouseCareerAnalysis =
        CareerCoreCalculator.analyzeHouse(houseNumber, chartData)

    fun findCareerRuler(chartData: NatalChartData): CareerRulerAnalysis =
        CareerCoreCalculator.findCareerRuler(chartData)

    fun findPlanetaryClusters(chartData: NatalChartData): List<PlanetaryCluster> =
        CareerCoreCalculator.findPlanetaryClusters(chartData)

    fun calculateElementalBalance(chartData: NatalChartData): CareerElementalProfile =
        CareerCoreCalculator.calculateElementalBalance(chartData)

    // Career paths and environment - delegated to CareerPathCalculator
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
    ): List<CareerPathScore> =
        CareerPathCalculator.calculateCareerPaths(
            house2, house6, house10, house11, careerRuler, elementalProfile, clusters,
            jupiterCareer, partOfFortune, workStyle, chartData
        )

    fun calculateWorkEnvironment(
        house2: HouseCareerAnalysis,
        house6: HouseCareerAnalysis,
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis,
        elementalProfile: CareerElementalProfile
    ): WorkEnvironmentScore =
        CareerWorkStyleCalculator.calculateWorkEnvironment(house2, house6, house10, careerRuler, elementalProfile)

    fun analyzeWorkStyle(
        elementalProfile: CareerElementalProfile,
        careerRuler: CareerRulerAnalysis,
        clusters: List<PlanetaryCluster>
    ): WorkStyleAnalysis =
        CareerWorkStyleCalculator.analyzeWorkStyle(elementalProfile, careerRuler, clusters)

    // Timing layer - delegated to CareerTimingCalculator
    fun calculateTimingLayer(chartData: NatalChartData, personAge: Double): TimingLayerAnalysis =
        CareerTimingCalculator.calculateTimingLayer(chartData, personAge)

    fun calculateSaturnReturnStatus(age: Double): SaturnReturnStatus =
        CareerTimingCalculator.calculateSaturnReturnStatus(age)

    fun calculateJupiterReturnStatus(age: Double): JupiterReturnStatus =
        CareerTimingCalculator.calculateJupiterReturnStatus(age)

    fun identifyCareerTransitWindows(chartData: NatalChartData, age: Double): List<CareerTransitWindow> =
        CareerTimingCalculator.identifyCareerTransitWindows(chartData, age)

    // Advanced analysis - delegated to CareerAdvancedCalculator
    fun analyzeMoonCareer(chartData: NatalChartData): MoonCareerAnalysis =
        CareerAdvancedCalculator.analyzeMoonCareer(chartData)

    // Podcast-derived extensions - delegated to CareerPodcastExtensionsCalculator
    fun analyzeSaturnCareerHouses(chartData: NatalChartData, isNightChart: Boolean): SaturnCareerHousesAnalysis =
        CareerPodcastExtensionsCalculator.analyzeSaturnCareerHouses(chartData, isNightChart)

    fun analyzeRecoveryCalling(chartData: NatalChartData): RecoveryCallingAnalysis =
        CareerPodcastExtensionsCalculator.analyzeRecoveryCalling(chartData)

    fun analyzeSaturn(chartData: NatalChartData): SaturnAnalysis =
        CareerAdvancedCalculator.analyzeSaturn(chartData)

    fun analyzeHouse11(chartData: NatalChartData): House11Analysis =
        CareerAdvancedCalculator.analyzeHouse11(chartData)

    fun analyzePartOfFortuneCareer(chartData: NatalChartData): PartOfFortuneCareer =
        CareerAdvancedCalculator.analyzePartOfFortuneCareer(chartData)

    fun analyzeJupiterCareer(chartData: NatalChartData, personAge: Double): JupiterCareerAnalysis =
        CareerAdvancedCalculator.analyzeJupiterCareer(chartData, personAge)
}
