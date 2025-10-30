package com.julesmeister.orbitandchill.service

import java.time.LocalDateTime
import java.time.temporal.ChronoUnit
import kotlin.math.abs

/**
 * Service for calculating transit durations based on planetary speeds
 * and orbital characteristics
 */
object TransitDurationService {

    /**
     * Average daily motion for each planet (degrees per day)
     */
    private val PLANET_DAILY_MOTION = mapOf(
        "Sun" to 1.0,          // ~1° per day
        "Moon" to 13.0,        // ~13° per day (fastest)
        "Mercury" to 1.4,      // ~1.4° per day (varies widely due to retrograde)
        "Venus" to 1.2,        // ~1.2° per day
        "Mars" to 0.5,         // ~0.5° per day
        "Jupiter" to 0.083,    // ~5' per day (~0.083° per day)
        "Saturn" to 0.033,     // ~2' per day (~0.033° per day)
        "Uranus" to 0.012,     // ~42" per day (~0.012° per day)
        "Neptune" to 0.006,    // ~24" per day (~0.006° per day)
        "Pluto" to 0.004       // ~15" per day (~0.004° per day, slowest)
    )

    /**
     * Orb allowance for each aspect type (degrees)
     */
    private val ASPECT_ORBS = mapOf(
        "conjunction" to 8.0,
        "opposition" to 8.0,
        "trine" to 8.0,
        "square" to 7.0,
        "sextile" to 6.0,
        "quincunx" to 3.0,
        "semisextile" to 2.0,
        "semisquare" to 2.0,
        "sesquisquare" to 2.0
    )

    /**
     * Calculate transit duration data for an aspect
     */
    data class TransitDuration(
        val startDate: LocalDateTime,      // When aspect enters orb
        val exactDate: LocalDateTime,      // When aspect is exact (0° orb)
        val endDate: LocalDateTime,        // When aspect leaves orb
        val totalDurationDays: Long,       // Total duration in days
        val daysRemaining: Long?,          // Days remaining from now (null if past)
        val hoursRemaining: Long?,         // Hours remaining from now (null if past)
        val isPast: Boolean,               // Whether transit has ended
        val isActive: Boolean,             // Whether transit is currently active
        val isFuture: Boolean,             // Whether transit hasn't started yet
        val percentComplete: Double,       // Percentage of transit complete (0-100)
        val speedCategory: SpeedCategory   // Fast, Medium, or Slow
    )

    enum class SpeedCategory {
        FAST,      // Hours to days (Moon, Sun, Mercury, Venus)
        MEDIUM,    // Days to weeks (Mars, Jupiter)
        SLOW       // Weeks to years (Saturn, Uranus, Neptune, Pluto)
    }

    /**
     * Calculate when a transit aspect starts, peaks, and ends
     */
    fun calculateTransitDuration(
        transitingPlanet: String,
        aspectType: String,
        currentOrb: Double,
        applying: Boolean,
        referenceTime: LocalDateTime = LocalDateTime.now()
    ): TransitDuration {
        val dailyMotion = PLANET_DAILY_MOTION[transitingPlanet] ?: 0.5
        val maxOrb = ASPECT_ORBS[aspectType.lowercase()] ?: 6.0
        val speedCategory = getSpeedCategory(transitingPlanet)

        // Calculate exact date (when orb = 0)
        val daysToExact = if (applying) {
            currentOrb / dailyMotion
        } else {
            -currentOrb / dailyMotion  // Negative because separating
        }
        val exactDate = referenceTime.plusMinutes((daysToExact * 24 * 60).toLong())

        // Calculate start date (when aspect first enters orb)
        val daysFromExactToStart = maxOrb / dailyMotion
        val startDate = exactDate.minusMinutes((daysFromExactToStart * 24 * 60).toLong())

        // Calculate end date (when aspect leaves orb)
        val endDate = exactDate.plusMinutes((daysFromExactToStart * 24 * 60).toLong())

        // Calculate total duration
        val totalDurationDays = ChronoUnit.DAYS.between(startDate, endDate)

        // Calculate remaining time
        val now = LocalDateTime.now()
        val isPast = now.isAfter(endDate)
        val isFuture = now.isBefore(startDate)
        val isActive = !isPast && !isFuture

        val daysRemaining = if (isPast) null else ChronoUnit.DAYS.between(now, endDate)
        val hoursRemaining = if (isPast) null else ChronoUnit.HOURS.between(now, endDate)

        // Calculate percent complete
        val totalMinutes = ChronoUnit.MINUTES.between(startDate, endDate).toDouble()
        val elapsedMinutes = ChronoUnit.MINUTES.between(startDate, now).toDouble()
        val percentComplete = if (isPast) 100.0
                             else if (isFuture) 0.0
                             else (elapsedMinutes / totalMinutes * 100.0).coerceIn(0.0, 100.0)

        return TransitDuration(
            startDate = startDate,
            exactDate = exactDate,
            endDate = endDate,
            totalDurationDays = totalDurationDays,
            daysRemaining = daysRemaining,
            hoursRemaining = hoursRemaining,
            isPast = isPast,
            isActive = isActive,
            isFuture = isFuture,
            percentComplete = percentComplete,
            speedCategory = speedCategory
        )
    }

    /**
     * Get speed category for a planet
     */
    private fun getSpeedCategory(planet: String): SpeedCategory {
        return when (planet) {
            "Moon", "Sun", "Mercury", "Venus" -> SpeedCategory.FAST
            "Mars", "Jupiter" -> SpeedCategory.MEDIUM
            "Saturn", "Uranus", "Neptune", "Pluto" -> SpeedCategory.SLOW
            else -> SpeedCategory.MEDIUM
        }
    }

    /**
     * Format duration as human-readable string
     */
    fun formatDuration(duration: TransitDuration): String {
        return when (duration.speedCategory) {
            SpeedCategory.FAST -> {
                if (duration.totalDurationDays < 2) {
                    "${duration.totalDurationDays * 24} hours"
                } else {
                    "${duration.totalDurationDays} days"
                }
            }
            SpeedCategory.MEDIUM -> {
                if (duration.totalDurationDays < 14) {
                    "${duration.totalDurationDays} days"
                } else {
                    "${duration.totalDurationDays / 7} weeks"
                }
            }
            SpeedCategory.SLOW -> {
                if (duration.totalDurationDays < 60) {
                    "${duration.totalDurationDays / 7} weeks"
                } else if (duration.totalDurationDays < 365) {
                    "${duration.totalDurationDays / 30} months"
                } else {
                    "${duration.totalDurationDays / 365} years"
                }
            }
        }
    }

    /**
     * Format time remaining as human-readable string
     */
    fun formatTimeRemaining(duration: TransitDuration): String {
        if (duration.isPast) return "Ended"
        if (duration.isFuture) {
            val daysUntilStart = ChronoUnit.DAYS.between(LocalDateTime.now(), duration.startDate)
            return if (daysUntilStart == 0L) {
                "Starts today"
            } else {
                "Starts in $daysUntilStart days"
            }
        }

        val hoursRemaining = duration.hoursRemaining ?: 0
        val daysRemaining = duration.daysRemaining ?: 0

        return when (duration.speedCategory) {
            SpeedCategory.FAST -> {
                if (hoursRemaining < 24) {
                    "$hoursRemaining hours left"
                } else {
                    "$daysRemaining days left"
                }
            }
            SpeedCategory.MEDIUM -> {
                if (daysRemaining < 14) {
                    "$daysRemaining days left"
                } else {
                    "${daysRemaining / 7} weeks left"
                }
            }
            SpeedCategory.SLOW -> {
                if (daysRemaining < 60) {
                    "${daysRemaining / 7} weeks left"
                } else if (daysRemaining < 365) {
                    "${daysRemaining / 30} months left"
                } else {
                    "${daysRemaining / 365} years left"
                }
            }
        }
    }

    /**
     * Get descriptive text about transit energy manifestation
     */
    fun getEnergyManifestationText(duration: TransitDuration, planetName: String): String {
        return when (duration.speedCategory) {
            SpeedCategory.FAST ->
                "$planetName moves quickly. This energy is fleeting - seize the moment!"
            SpeedCategory.MEDIUM ->
                "$planetName takes its time. Work with this energy over the coming ${formatDuration(duration)}."
            SpeedCategory.SLOW ->
                "$planetName moves very slowly. This transformative energy will unfold over ${formatDuration(duration)}."
        }
    }
}
