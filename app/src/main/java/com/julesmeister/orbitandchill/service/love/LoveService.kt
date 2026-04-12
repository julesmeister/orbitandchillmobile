package com.julesmeister.orbitandchill.service.love

import android.util.Log
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import java.time.LocalDate
import java.time.Period

/**
 * Love Analysis Service - Synthesizes love and relationship insights from natal chart.
 * Analyzes the "how" (Venus), "pursuit" (Mars), "needs" (Moon), and "partnership" (House 7).
 *
 * This is a facade that delegates to specialized components:
 * - [LoveCalculator] for calculations
 * - [LoveInterpreter] for text generation
 * - [LoveConstants] for lookup data
 * - [LoveModels] for data structures
 */
object LoveService {

    fun analyzeLove(chartData: NatalChartData, person: Person? = null): LoveResult {
        Log.d("LoveService", "analyzeLove called with chartData: ${chartData.planets.size} planets")

        // Calculate person's age for timing analysis
        val personAge = person?.let { calculatePersonAge(it) } ?: 30.0

        // Calculate core planetary analyses
        val venusAnalysis = LoveCalculator.analyzeVenus(chartData)
        Log.d("LoveService", "Venus result: sign=${venusAnalysis.venusSign}, loveLanguage empty=${venusAnalysis.loveLanguage.isEmpty()}")

        val marsAnalysis = LoveCalculator.analyzeMars(chartData)
        Log.d("LoveService", "Mars result: sign=${marsAnalysis.marsSign}, desireStyle empty=${marsAnalysis.desireStyle.isEmpty()}")

        val moonAnalysis = LoveCalculator.analyzeMoon(chartData)
        Log.d("LoveService", "Moon result: sign=${moonAnalysis.moonSign}, emotionalNeeds empty=${moonAnalysis.emotionalNeeds.isEmpty()}")

        // Calculate house analyses
        val house5Analysis = LoveCalculator.analyzeHouse5(chartData)
        val house7Analysis = LoveCalculator.analyzeHouse7(chartData)
        val house8Analysis = LoveCalculator.analyzeHouse8(chartData)

        // Calculate asteroid/point analyses
        val junoAnalysis = LoveCalculator.analyzeJuno(chartData)
        val erosAnalysis = LoveCalculator.analyzeEros(chartData)
        val descendantAnalysis = LoveCalculator.analyzeDescendant(chartData)

        // Calculate timing analyses
        val venusReturnStatus = LoveCalculator.calculateVenusReturnStatus(personAge)
        val marsReturnStatus = LoveCalculator.calculateMarsReturnStatus(personAge)
        val relationshipTiming = LoveCalculator.calculateRelationshipTiming(chartData, personAge)

        // Calculate style and compatibility
        val loveStyleProfile = LoveCalculator.calculateLoveStyleProfile(venusAnalysis, marsAnalysis, moonAnalysis)
        val compatibilityIndicators = LoveCalculator.calculateCompatibilityIndicators(venusAnalysis, house7Analysis)

        // Calculate top matches and ranked qualities
        val topLoveMatches = LoveCalculator.calculateLoveMatches(venusAnalysis.venusSign)
        val rankedQualities = LoveCalculator.calculateRankedQualities(
            venusAnalysis, marsAnalysis, moonAnalysis,
            house5Analysis, house7Analysis, house8Analysis, chartData
        )

        // Build interpretations
        val loveSummary = LoveInterpreter.buildLoveSummary(
            venusAnalysis, marsAnalysis, moonAnalysis, house7Analysis, loveStyleProfile
        )
        val strengths = LoveInterpreter.buildLoveStrengths(venusAnalysis, marsAnalysis, moonAnalysis, house5Analysis)
        val challenges = LoveInterpreter.buildLoveChallenges(venusAnalysis, marsAnalysis, moonAnalysis)
        val actionSteps = LoveInterpreter.buildLoveActionSteps(venusAnalysis.venusSign)

        Log.d("LoveService", "Returning LoveResult - venus loveLanguage: ${venusAnalysis.loveLanguage.take(20)}...")

        return LoveResult(
            venusAnalysis = venusAnalysis,
            marsAnalysis = marsAnalysis,
            moonAnalysis = moonAnalysis,
            house5Analysis = house5Analysis,
            house7Analysis = house7Analysis,
            house8Analysis = house8Analysis,
            junoAnalysis = junoAnalysis,
            erosAnalysis = erosAnalysis,
            descendantAnalysis = descendantAnalysis,
            venusReturnStatus = venusReturnStatus,
            marsReturnStatus = marsReturnStatus,
            relationshipTiming = relationshipTiming,
            loveStyleProfile = loveStyleProfile,
            compatibilityIndicators = compatibilityIndicators,
            topLoveMatches = topLoveMatches,
            rankedQualities = rankedQualities,
            loveSummary = loveSummary,
            strengths = strengths,
            challenges = challenges,
            actionSteps = actionSteps
        )
    }

    private fun calculatePersonAge(person: Person): Double {
        val birthDate = person.birthDateTime.toLocalDate()
        val today = LocalDate.now()
        val period = Period.between(birthDate, today)
        return period.years + period.months / 12.0
    }
}
