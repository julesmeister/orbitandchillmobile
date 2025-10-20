package com.julesmeister.orbitandchill.service.electional

import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.calculatePlanetaryPositions
import io.github.cosinekitty.astronomy.Time
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset

/**
 * Electional Astrology Helper Functions
 * Utilities for calculating transits, checking conditions, and creating windows
 */

/**
 * Calculate transits for a specific date
 */
fun calculateTransitsForDate(
    person: Person,
    dateTime: LocalDateTime
): Map<String, PlanetPosition> {
    try {
        // Convert to UTC for astronomy calculations
        val timezone = ZoneId.of(person.timezone)
        val utcDateTime = dateTime.atZone(timezone).withZoneSameInstant(ZoneOffset.UTC)

        val astroTime = Time(
            utcDateTime.year,
            utcDateTime.monthValue,
            utcDateTime.dayOfMonth,
            utcDateTime.hour,
            utcDateTime.minute,
            utcDateTime.second.toDouble()
        )

        // Calculate current planetary positions
        val chartData = calculatePlanetaryPositions(
            astroTime,
            person.latitude,
            person.longitude
        )

        return chartData.planets.associateBy { it.name }
    } catch (e: Exception) {
        return emptyMap()
    }
}

/**
 * Check if Mercury is retrograde on given date
 */
fun isMercuryRetrograde(dateTime: LocalDateTime): Boolean {
    try {
        val utcDateTime = dateTime.atZone(ZoneOffset.UTC)
        val astroTime = Time(
            utcDateTime.year,
            utcDateTime.monthValue,
            utcDateTime.dayOfMonth,
            utcDateTime.hour,
            utcDateTime.minute,
            utcDateTime.second.toDouble()
        )

        // Check Mercury's apparent motion
        val mercuryToday = io.github.cosinekitty.astronomy.geoVector(
            io.github.cosinekitty.astronomy.Body.Mercury,
            astroTime,
            io.github.cosinekitty.astronomy.Aberration.None
        )
        val mercuryTomorrow = io.github.cosinekitty.astronomy.geoVector(
            io.github.cosinekitty.astronomy.Body.Mercury,
            astroTime.addDays(1.0),
            io.github.cosinekitty.astronomy.Aberration.None
        )

        val eclipticToday = io.github.cosinekitty.astronomy.equatorialToEcliptic(mercuryToday)
        val eclipticTomorrow = io.github.cosinekitty.astronomy.equatorialToEcliptic(mercuryTomorrow)

        return eclipticTomorrow.elon < eclipticToday.elon
    } catch (e: Exception) {
        return false
    }
}

/**
 * Check if Moon is void of course (simplified check)
 */
fun isMoonVoidOfCourse(dateTime: LocalDateTime, person: Person): Boolean {
    // Simplified: Check if Moon is within 6 hours of sign change
    // A more complete implementation would check for last major aspect before sign change
    try {
        val timezone = ZoneId.of(person.timezone)
        val utcDateTime = dateTime.atZone(timezone).withZoneSameInstant(ZoneOffset.UTC)

        val astroTime = Time(
            utcDateTime.year,
            utcDateTime.monthValue,
            utcDateTime.dayOfMonth,
            utcDateTime.hour,
            utcDateTime.minute,
            utcDateTime.second.toDouble()
        )

        val moonNow = io.github.cosinekitty.astronomy.geoVector(
            io.github.cosinekitty.astronomy.Body.Moon,
            astroTime,
            io.github.cosinekitty.astronomy.Aberration.None
        )
        val eclipticNow = io.github.cosinekitty.astronomy.equatorialToEcliptic(moonNow)

        val moonIn6Hours = io.github.cosinekitty.astronomy.geoVector(
            io.github.cosinekitty.astronomy.Body.Moon,
            astroTime.addDays(0.25), // 6 hours
            io.github.cosinekitty.astronomy.Aberration.None
        )
        val eclipticIn6Hours = io.github.cosinekitty.astronomy.equatorialToEcliptic(moonIn6Hours)

        // Check if Moon crosses a sign boundary in next 6 hours
        val signNow = (eclipticNow.elon / 30.0).toInt()
        val signIn6Hours = (eclipticIn6Hours.elon / 30.0).toInt()

        return signNow != signIn6Hours
    } catch (e: Exception) {
        return false
    }
}

/**
 * Create a window from a high-scoring day
 */
fun createWindowFromDay(
    person: Person,
    date: LocalDate,
    dayRating: DayRating,
    goalType: ElectionGoalType,
    natalChart: Map<String, PlanetPosition>
): ElectionWindow {
    val startDateTime = date.atTime(9, 0)
    val endDateTime = date.atTime(17, 0)

    val rating = when (dayRating.score) {
        in 90..100 -> 5
        in 75..89 -> 4
        in 60..74 -> 3
        in 45..59 -> 2
        else -> 1
    }

    // Combine transit factors from dayRating with strategy tips
    val allTips = mutableListOf<String>()

    // Add the actual transit aspects from the analysis
    allTips.addAll(dayRating.mainFactors)

    // Add strategy tips
    allTips.addAll(getStrategyTipsForGoal(goalType, rating))

    return ElectionWindow(
        startDate = startDateTime,
        endDate = endDateTime,
        rating = rating,
        bestMoment = findBestMomentInDay(date, goalType),
        supportiveFactors = emptyList(), // Could be populated with ElectionFactor objects if needed
        challenges = emptyList(),
        strategyTips = allTips, // Now includes both transit aspects AND strategy tips
        avoidDates = emptyList()
    )
}

/**
 * Find the best specific moment within a day
 */
fun findBestMomentInDay(date: LocalDate, goalType: ElectionGoalType): LocalDateTime {
    // Default to mid-morning for most activities
    return date.atTime(10, 30)
}

/**
 * Get strategy tips based on goal type
 */
fun getStrategyTipsForGoal(goalType: ElectionGoalType, rating: Int): List<String> {
    val tips = mutableListOf<String>()

    when (goalType) {
        ElectionGoalType.LAUNCH_PROJECT -> {
            tips.add("Schedule launch for morning hours (9-11 AM)")
            if (rating >= 4) {
                tips.add("This is a power window - go bold!")
            }
            tips.add("Prepare materials in advance, don't wait for last minute")
        }
        ElectionGoalType.CAREER_MOVE -> {
            tips.add("Make your request in person if possible")
            tips.add("Have specific numbers/achievements ready")
            if (rating >= 4) {
                tips.add("Confidence is high - ask for more than you think!")
            }
        }
        ElectionGoalType.ROMANCE -> {
            tips.add("Evening dates (7-9 PM) work best")
            tips.add("Choose a comfortable, familiar setting")
            if (rating >= 4) {
                tips.add("The energy is magical - be authentic!")
            }
        }
        ElectionGoalType.SIGN_CONTRACT -> {
            tips.add("Read everything twice before signing")
            tips.add("Mid-morning (10 AM - 12 PM) is ideal")
            tips.add("Have a lawyer review if possible")
        }
        ElectionGoalType.FINANCIAL -> {
            tips.add("Review all numbers and projections carefully")
            tips.add("Consult with a financial advisor if possible")
            if (rating >= 4) {
                tips.add("Strong timing for major financial decisions")
            }
        }
        else -> {
            tips.add("Trust the timing and prepare well")
        }
    }

    return tips
}

/**
 * Merge adjacent high-scoring days into continuous windows
 */
fun mergeAdjacentWindows(windows: List<ElectionWindow>): List<ElectionWindow> {
    if (windows.isEmpty()) return emptyList()

    val sorted = windows.sortedBy { it.startDate }
    val merged = mutableListOf<ElectionWindow>()
    var current = sorted[0]

    for (i in 1 until sorted.size) {
        val next = sorted[i]
        if (current.endDate.toLocalDate().plusDays(1) == next.startDate.toLocalDate() &&
            current.rating == next.rating) {
            // Merge windows
            current = current.copy(endDate = next.endDate)
        } else {
            merged.add(current)
            current = next
        }
    }
    merged.add(current)

    return merged
}
