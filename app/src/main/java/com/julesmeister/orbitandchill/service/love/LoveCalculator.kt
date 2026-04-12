package com.julesmeister.orbitandchill.service.love

import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * Love Calculator - Facade that delegates to specialized calculator modules
 *
 * This object maintains backward compatibility while delegating to:
 * - LovePlanetaryCalculator: Venus, Mars, Moon analyses
 * - LoveHouseCalculator: Houses 5, 7, 8 analyses
 * - LovePointCalculator: Juno, Eros, Descendant
 * - LoveTimingCalculator: Venus/Mars returns, relationship timing
 * - LoveStyleCalculator: Style profiles, compatibility, matches
 * - LoveCalculatorUtils: Shared helpers and defaults
 */
internal object LoveCalculator {

    // ═════════════════════════════════════════════════════════════════════════════
    // PLANETARY POSITION ANALYSES - Delegated to LovePlanetaryCalculator
    // ═════════════════════════════════════════════════════════════════════════════

    fun analyzeVenus(chartData: NatalChartData): VenusAnalysis =
        LovePlanetaryCalculator.analyzeVenus(chartData)

    fun analyzeMars(chartData: NatalChartData): MarsAnalysis =
        LovePlanetaryCalculator.analyzeMars(chartData)

    fun analyzeMoon(chartData: NatalChartData): MoonLoveAnalysis =
        LovePlanetaryCalculator.analyzeMoon(chartData)

    // ═════════════════════════════════════════════════════════════════════════════
    // HOUSE ANALYSES - Delegated to LoveHouseCalculator
    // ═════════════════════════════════════════════════════════════════════════════

    fun analyzeHouse5(chartData: NatalChartData): House5Analysis =
        LoveHouseCalculator.analyzeHouse5(chartData)

    fun analyzeHouse7(chartData: NatalChartData): House7Analysis =
        LoveHouseCalculator.analyzeHouse7(chartData)

    fun analyzeHouse8(chartData: NatalChartData): House8Analysis =
        LoveHouseCalculator.analyzeHouse8(chartData)

    // ═════════════════════════════════════════════════════════════════════════════
    // ASTEROID AND POINT ANALYSES - Delegated to LovePointCalculator
    // ═════════════════════════════════════════════════════════════════════════════

    fun analyzeJuno(chartData: NatalChartData): JunoAnalysis =
        LovePointCalculator.analyzeJuno(chartData)

    fun analyzeEros(chartData: NatalChartData): ErosAnalysis =
        LovePointCalculator.analyzeEros(chartData)

    fun analyzeDescendant(chartData: NatalChartData): DescendantAnalysis =
        LovePointCalculator.analyzeDescendant(chartData)

    // ═════════════════════════════════════════════════════════════════════════════
    // TIMING ANALYSES - Delegated to LoveTimingCalculator
    // ═════════════════════════════════════════════════════════════════════════════

    fun calculateVenusReturnStatus(personAge: Double): VenusReturnStatus =
        LoveTimingCalculator.calculateVenusReturnStatus(personAge)

    fun calculateMarsReturnStatus(personAge: Double): MarsReturnStatus =
        LoveTimingCalculator.calculateMarsReturnStatus(personAge)

    fun calculateRelationshipTiming(chartData: NatalChartData, personAge: Double): RelationshipTiming =
        LoveTimingCalculator.calculateRelationshipTiming(chartData, personAge)

    // ═════════════════════════════════════════════════════════════════════════════
    // STYLE AND COMPATIBILITY - Delegated to LoveStyleCalculator
    // ═════════════════════════════════════════════════════════════════════════════

    fun calculateLoveStyleProfile(
        venus: VenusAnalysis,
        mars: MarsAnalysis,
        moon: MoonLoveAnalysis
    ): LoveStyleProfile = LoveStyleCalculator.calculateLoveStyleProfile(venus, mars, moon)

    fun calculateCompatibilityIndicators(
        venus: VenusAnalysis,
        house7: House7Analysis
    ): CompatibilityIndicators = LoveStyleCalculator.calculateCompatibilityIndicators(venus, house7)

    fun calculateLoveMatches(venusSign: String): List<LoveMatchScore> =
        LoveStyleCalculator.calculateLoveMatches(venusSign)

    // ═════════════════════════════════════════════════════════════════════════════
    // QUALITY RANKING - Delegated to LoveQualityCalculator
    // ═════════════════════════════════════════════════════════════════════════════

    fun calculateRankedQualities(
        venus: VenusAnalysis,
        mars: MarsAnalysis,
        moon: MoonLoveAnalysis,
        house5: House5Analysis,
        house7: House7Analysis,
        house8: House8Analysis,
        chartData: NatalChartData
    ): List<LoveQualityScore> = LoveQualityCalculator.calculateRankedQualities(
        venus, mars, moon, house5, house7, house8, chartData
    )
}
