package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.electional.*
import java.time.LocalDate

/**
 * Service for finding optimal timing based on electional astrology principles
 *
 * This is the main orchestration service that coordinates the analysis.
 * Implementation details are split into modular files:
 * - ElectionalCriteriaCheckers.kt - Goal-specific factor checking
 * - ElectionalHelpers.kt - Utility functions and calculations
 */
object ElectionalAstrologyService {

    /**
     * Find optimal windows for a specific goal
     */
    fun findElectionWindows(
        person: Person,
        preferences: ElectionPreferences,
        natalChart: Map<String, PlanetPosition>,
        onProgress: ((currentDate: LocalDate, totalDays: Int, scannedDays: Int) -> Unit)? = null
    ): List<ElectionWindow> {
        val windows = mutableListOf<ElectionWindow>()
        val startDate = java.time.LocalDateTime.now()

        // Calculate end date based on time range
        val endDate = when (preferences.timeRange) {
            TimeRange.ONE_WEEK -> startDate.plusDays(7)
            TimeRange.TWO_WEEKS -> startDate.plusDays(14)
            else -> startDate.plusMonths(preferences.timeRange.months.toLong())
        }

        // Scan day by day
        var currentDate = startDate.toLocalDate()
        val scanEndDate = endDate.toLocalDate()

        // Calculate total days for progress tracking
        val totalDays = java.time.temporal.ChronoUnit.DAYS.between(currentDate, scanEndDate).toInt() + 1
        var scannedDays = 0

        while (currentDate.isBefore(scanEndDate) || currentDate.isEqual(scanEndDate)) {
            scannedDays++

            // Report progress only every 30 days to reduce logging
            if (scannedDays % 30 == 0 || scannedDays == 1 || scannedDays == totalDays) {
                onProgress?.invoke(currentDate, totalDays, scannedDays)
            }

            val dayRating = analyzeDayForGoal(person, currentDate, preferences.goalType, natalChart)

            // Include ALL days that are above neutral (50+) - let user see all options!
            // Any day with even one favorable aspect will show
            if (dayRating.score > 50) {
                val window = createWindowFromDay(person, currentDate, dayRating, preferences.goalType, natalChart)
                windows.add(window)
            }

            currentDate = currentDate.plusDays(1)
        }

        // Merge adjacent high-scoring days into windows
        return mergeAdjacentWindows(windows).sortedByDescending { it.rating }
    }

    /**
     * Analyze a specific day for a goal
     */
    fun analyzeDayForGoal(
        person: Person,
        date: LocalDate,
        goalType: ElectionGoalType,
        natalChart: Map<String, PlanetPosition>
    ): DayRating {
        val dateTime = date.atStartOfDay()
        val transits = calculateTransitsForDate(person, dateTime)

        val factors = mutableListOf<String>()
        var score = 50 // Start neutral

        // Check goal-specific requirements
        val pointsAdded = when (goalType) {
            ElectionGoalType.LAUNCH_PROJECT -> checkLaunchFactors(transits, natalChart, factors)
            ElectionGoalType.CAREER_MOVE -> checkCareerFactors(transits, natalChart, factors)
            ElectionGoalType.ROMANCE -> checkRomanceFactors(transits, natalChart, factors)
            ElectionGoalType.SIGN_CONTRACT -> checkContractFactors(transits, natalChart, factors)
            ElectionGoalType.REAL_ESTATE -> checkRealEstateFactors(transits, natalChart, factors)
            ElectionGoalType.FINANCIAL -> checkFinancialFactors(transits, natalChart, factors)
            else -> checkGeneralFactors(transits, natalChart, factors)
        }
        score += pointsAdded

        // Universal negative factors
        if (isMercuryRetrograde(dateTime) && goalType in listOf(
                ElectionGoalType.SIGN_CONTRACT,
                ElectionGoalType.COMMUNICATION,
                ElectionGoalType.LAUNCH_PROJECT
            )) {
            score -= 30
            factors.add("Mercury Retrograde ⚠️")
        }

        if (isMoonVoidOfCourse(dateTime, person)) {
            score -= 15
            factors.add("Moon Void of Course")
        }

        // Cap score
        score = score.coerceIn(0, 100)

        val color = when {
            score >= 90 -> DayColor.POWER_DAY
            score >= 75 -> DayColor.GREAT
            score >= 60 -> DayColor.GOOD
            score >= 40 -> DayColor.NEUTRAL
            score >= 25 -> DayColor.CAUTION
            else -> DayColor.AVOID
        }

        return DayRating(date, score, color, factors.take(3))
    }
}
