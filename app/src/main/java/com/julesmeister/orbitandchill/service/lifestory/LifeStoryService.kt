package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.NatalInsightsService

/**
 * Life Story Service - Extended natal insights with timeline view
 *
 * Synthesizes chart data into a comprehensive life narrative.
 * This is a coordinator service that delegates to specialized analyzers.
 */
object LifeStoryService {

    /**
     * Main entry point for life story analysis
     */
    fun analyzeLifeStory(chartData: NatalChartData, person: Person): LifeStoryResult {
        val natalInsights = NatalInsightsService.generateInsights(chartData)
        val chartSect = ChartSectAnalyzer.analyzeChartSect(chartData)
        val lifeChapters = LifeChaptersCalculator.calculateLifeChapters(person)

        // Enhanced eclipse detection
        val eclipseBirth = EclipseAnalyzer.detectEnhancedEclipseBirth(chartData, person)

        val narrativeSummary = buildNarrativeSummary(natalInsights, chartSect, eclipseBirth)

        // Generate Life Role Synthesis
        val lifeRole = LifeRoleSynthesis.synthesizeLifeRole(chartData, natalInsights, chartSect)
        val synthesizedThemes = LifeRoleSynthesis.findSynthesizedThemes(chartData, natalInsights, chartSect)

        // Extended LifeStory Analyses
        val angularPlanets = AngularPlanetsAnalyzer.analyzeAngularPlanets(chartData)
        val houseRulerDerivations = HouseRulerAnalyzer.analyzeHouseRulerDerivations(chartData)
        val fateFortuneHouses = FateFortuneAnalyzer.analyzeFateFortuneHouses(chartData, chartSect)

        // Podcast-derived analyses
        val uniquePlacements = UniquePlacementsAnalyzer.analyzeUniquePlacements(chartData, natalInsights)
        val philosophyOrientation = PhilosophyAnalyzer.analyzePhilosophyOrientation(chartData, chartSect, fateFortuneHouses)
        val enhancedChapters = EnhancedChaptersAnalyzer.calculateEnhancedChapters(person, chartData)

        return LifeStoryResult(
            natalInsights = natalInsights,
            eclipseBirth = eclipseBirth,
            chartSect = chartSect,
            lifeChapters = lifeChapters,
            narrativeSummary = narrativeSummary,
            lifeRole = lifeRole,
            synthesizedThemes = synthesizedThemes,
            angularPlanets = angularPlanets,
            houseRulerDerivations = houseRulerDerivations,
            fateFortuneHouses = fateFortuneHouses,
            uniquePlacements = uniquePlacements,
            philosophyOrientation = philosophyOrientation,
            enhancedChapters = enhancedChapters
        )
    }

    /**
     * Build narrative summary combining insights
     */
    private fun buildNarrativeSummary(
        insights: NatalInsightsService.NatalInsights,
        chartSect: ChartSectInfo,
        eclipseBirth: EnhancedEclipseInfo?
    ): String {
        val parts = mutableListOf<String>()

        // Chart ruler foundation
        insights.chartRuler?.let { ruler ->
            parts.add("Your life story is shaped by ${ruler.rulerDisplayName} as your chart ruler, placed in House ${ruler.rulerHouse}.")
        }

        // Sect influence
        parts.add(chartSect.interpretation)

        // Eclipse significance
        eclipseBirth?.let { eclipse ->
            if (eclipse.isEclipseBirth) {
                parts.add(eclipse.interpretation)
            }
        }

        // Dominant element
        val dominant = insights.elementBalance.dominant
        parts.add("With $dominant as your dominant element, you naturally express yourself through ${getElementMode(dominant)}.")

        return parts.joinToString(" ")
    }

    private fun getElementMode(element: String): String {
        return when (element) {
            "Fire" -> "passion, inspiration, and visible action"
            "Earth" -> "practical achievement, stability, and tangible results"
            "Air" -> "intellectual exploration, communication, and social connection"
            "Water" -> "emotional depth, intuition, and meaningful relationships"
            else -> "balanced adaptability"
        }
    }
}
