package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.*
import io.github.cosinekitty.astronomy.*
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.util.*
import kotlin.math.abs
import kotlin.math.floor

/**
 * Service for calculating Moon transits and phases
 */
object MoonTransitService {

    /**
     * Convert LocalDateTime to Astronomy Engine Time
     * IMPORTANT: Astronomy Engine requires UTC time, so we must convert from system timezone to UTC
     */
    private fun localDateTimeToTime(dateTime: LocalDateTime): Time {
        // Convert local time to UTC using system default timezone
        val utc = dateTime.atZone(ZoneId.systemDefault()).withZoneSameInstant(ZoneOffset.UTC)

        return Time(
            utc.year,
            utc.monthValue,
            utc.dayOfMonth,
            utc.hour,
            utc.minute,
            utc.second.toDouble()
        )
    }

    /**
     * Convert Astronomy Engine Time to LocalDateTime
     */
    private fun timeToLocalDateTime(time: Time): LocalDateTime {
        val date = Date(((time.ut + 10957.5) * 86400000).toLong())
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime()
    }

    /**
     * Get Moon's zodiac sign at a specific time
     */
    fun getMoonSign(dateTime: LocalDateTime): String {
        val astroTime = localDateTimeToTime(dateTime)
        val geoVec = geoVector(Body.Moon, astroTime, Aberration.Corrected)
        val eclipticCoords = equatorialToEcliptic(geoVec)
        val longitude = eclipticCoords.elon

        return SIGNS[floor(longitude / 30).toInt()]
    }

    /**
     * Calculate moon transits through zodiac signs for a date range
     */
    fun calculateMoonTransits(startDate: LocalDateTime, daysAhead: Int): List<MoonTransit> {
        val transits = mutableListOf<MoonTransit>()
        var currentDate = startDate
        val endDate = startDate.plusDays(daysAhead.toLong())

        var currentSign = getMoonSign(currentDate)
        var transitStartTime = currentDate

        // Check every 6 hours to detect sign changes (Moon stays in a sign for ~2.5 days)
        while (currentDate.isBefore(endDate)) {
            currentDate = currentDate.plusHours(6)
            val newSign = getMoonSign(currentDate)

            if (newSign != currentSign) {
                // Find exact transit time (refine to within an hour)
                val exactTransitTime = findExactTransitTime(
                    transitStartTime,
                    currentDate,
                    currentSign
                )

                // Get moon longitude at transit start
                val astroTime = localDateTimeToTime(transitStartTime)
                val geoVec = geoVector(Body.Moon, astroTime, Aberration.Corrected)
                val eclipticCoords = equatorialToEcliptic(geoVec)

                transits.add(
                    MoonTransit(
                        sign = currentSign,
                        startTime = transitStartTime,
                        endTime = exactTransitTime,
                        longitude = eclipticCoords.elon,
                        description = "Moon in ${currentSign.replaceFirstChar { it.uppercase() }}"
                    )
                )

                transitStartTime = exactTransitTime
                currentSign = newSign
            }
        }

        // Add the final transit segment
        val astroTime = localDateTimeToTime(transitStartTime)
        val geoVec = geoVector(Body.Moon, astroTime, Aberration.Corrected)
        val eclipticCoords = equatorialToEcliptic(geoVec)

        transits.add(
            MoonTransit(
                sign = currentSign,
                startTime = transitStartTime,
                endTime = endDate,
                longitude = eclipticCoords.elon,
                description = "Moon in ${currentSign.replaceFirstChar { it.uppercase() }}"
            )
        )

        return transits
    }

    /**
     * Find exact time of moon sign change
     */
    private fun findExactTransitTime(
        startTime: LocalDateTime,
        endTime: LocalDateTime,
        startSign: String
    ): LocalDateTime {
        var start = startTime
        var end = endTime

        // Binary search to find exact transition time (within 1 minute)
        while (java.time.Duration.between(start, end).toMinutes() > 1) {
            val midTime = start.plusMinutes(
                java.time.Duration.between(start, end).toMinutes() / 2
            )
            val midSign = getMoonSign(midTime)

            if (midSign == startSign) {
                start = midTime
            } else {
                end = midTime
            }
        }

        return end
    }

    /**
     * Get moon phase for a specific birth date/time using the person's timezone
     * (not system default). This is important for accurate birth chart moon phases.
     */
    fun getBirthMoonPhase(birthDateTime: LocalDateTime, timezone: String): MoonPhase {
        val utc = birthDateTime.atZone(ZoneId.of(timezone)).withZoneSameInstant(ZoneOffset.UTC)
        val astroTime = Time(
            utc.year, utc.monthValue, utc.dayOfMonth,
            utc.hour, utc.minute, utc.second.toDouble()
        )
        return calculateMoonPhaseFromTime(astroTime, birthDateTime)
    }

    /**
     * Get current moon phase name and illumination
     */
    fun getCurrentMoonPhase(dateTime: LocalDateTime): MoonPhase {
        val astroTime = localDateTimeToTime(dateTime)
        return calculateMoonPhaseFromTime(astroTime, dateTime)
    }

    /**
     * Core moon phase calculation from an Astronomy Engine Time object
     */
    private fun calculateMoonPhaseFromTime(astroTime: Time, originalDateTime: LocalDateTime): MoonPhase {
        val illumination = illumination(Body.Moon, astroTime)

        // Calculate Sun and Moon longitudes to determine if moon is waxing or waning
        val moonVec = geoVector(Body.Moon, astroTime, Aberration.Corrected)
        val sunVec = geoVector(Body.Sun, astroTime, Aberration.Corrected)
        val moonEcliptic = equatorialToEcliptic(moonVec)
        val sunEcliptic = equatorialToEcliptic(sunVec)

        // Calculate elongation (angle between Sun and Moon as seen from Earth)
        // Normalize to 0-360 range
        var elongation = moonEcliptic.elon - sunEcliptic.elon
        if (elongation < 0) elongation += 360.0
        if (elongation >= 360) elongation -= 360.0

        // Determine phase name based on elongation
        // Using narrower ranges for New Moon and Full Moon for better accuracy
        val phaseName = when {
            elongation < 11.25 || elongation >= 348.75 -> "New Moon"  // ±11.25° around 0°/360°
            elongation < 67.5 -> "Waxing Crescent"
            elongation < 112.5 -> "First Quarter"
            elongation < 157.5 -> "Waxing Gibbous"
            elongation < 191.25 -> "Full Moon"  // ±11.25° around 180°
            elongation < 247.5 -> "Waning Gibbous"
            elongation < 292.5 -> "Last Quarter"
            else -> "Waning Crescent"  // 292.5° to 348.75°
        }

        return MoonPhase(
            phaseName = phaseName,
            illumination = illumination.phaseFraction,
            dateTime = originalDateTime,
            nextPhaseDate = null,
            emoji = getPhaseEmoji(phaseName)
        )
    }

    /**
     * Generate moon calendar for date range
     */
    fun generateMoonCalendar(startDate: LocalDateTime, days: Int): List<MoonDay> {
        val calendar = mutableListOf<MoonDay>()
        val transits = calculateMoonTransits(startDate, days)

        for (day in 0 until days) {
            val currentDate = startDate.plusDays(day.toLong())
            val moonSign = getMoonSign(currentDate)
            val moonPhase = getCurrentMoonPhase(currentDate)
            val correspondences = getMoonSignCorrespondences(moonSign)

            // Check if Moon is void of course on this day
            val vocInfo = checkVoidOfCourse(currentDate, transits)

            calendar.add(
                MoonDay(
                    date = currentDate,
                    sign = moonSign,
                    phase = moonPhase.phaseName,
                    illumination = moonPhase.illumination,
                    isVoidOfCourse = vocInfo.first,
                    voidStart = vocInfo.second,
                    voidEnd = vocInfo.third,
                    magicalCorrespondences = correspondences
                )
            )
        }

        return calendar
    }

    /**
     * Check if Moon is void of course on a given day
     * VOC occurs when Moon makes its last major aspect before changing signs
     * Simplified: We assume VOC is the last 6 hours before sign change
     */
    private fun checkVoidOfCourse(
        date: LocalDateTime,
        transits: List<MoonTransit>
    ): Triple<Boolean, LocalDateTime?, LocalDateTime?> {
        // Find the transit that ends on or after this date
        val relevantTransit = transits.find { transit ->
            val transitEnd = transit.endTime
            val dayStart = date.withHour(0).withMinute(0).withSecond(0)
            val dayEnd = date.withHour(23).withMinute(59).withSecond(59)

            // Check if transit end time falls within this day
            transitEnd.isAfter(dayStart) && transitEnd.isBefore(dayEnd)
        }

        return if (relevantTransit != null) {
            // VOC period is approximately 6 hours before sign change
            val vocStart = relevantTransit.endTime.minusHours(6)
            val vocEnd = relevantTransit.endTime

            // Check if current date overlaps with VOC period
            val dayStart = date.withHour(0).withMinute(0).withSecond(0)
            val dayEnd = date.withHour(23).withMinute(59).withSecond(59)

            val isVOC = (vocStart.isBefore(dayEnd) || vocStart.isEqual(dayEnd)) &&
                        (vocEnd.isAfter(dayStart) || vocEnd.isEqual(dayStart))

            Triple(isVOC, if (isVOC) vocStart else null, if (isVOC) vocEnd else null)
        } else {
            Triple(false, null, null)
        }
    }

    /**
     * Get Moon's current longitude
     */
    fun getMoonLongitude(dateTime: LocalDateTime): Double {
        val astroTime = localDateTimeToTime(dateTime)
        val geoVec = geoVector(Body.Moon, astroTime, Aberration.Corrected)
        val eclipticCoords = equatorialToEcliptic(geoVec)
        return eclipticCoords.elon
    }

    /**
     * Calculate when Moon will enter a specific sign
     */
    fun findNextSignEntry(currentDate: LocalDateTime, targetSign: String): LocalDateTime? {
        var checkDate = currentDate
        val maxDaysToCheck = 30 // Moon cycles through all signs in ~28 days

        for (day in 0 until maxDaysToCheck) {
            checkDate = currentDate.plusDays(day.toLong())
            val sign = getMoonSign(checkDate)

            if (sign.equals(targetSign, ignoreCase = true)) {
                // Refine to find exact entry time
                return findExactSignEntry(checkDate.minusDays(1), checkDate, targetSign)
            }
        }

        return null
    }

    /**
     * Find exact time Moon enters a sign
     */
    private fun findExactSignEntry(
        startTime: LocalDateTime,
        endTime: LocalDateTime,
        targetSign: String
    ): LocalDateTime {
        var start = startTime
        var end = endTime

        while (java.time.Duration.between(start, end).toMinutes() > 1) {
            val midTime = start.plusMinutes(
                java.time.Duration.between(start, end).toMinutes() / 2
            )
            val midSign = getMoonSign(midTime)

            if (midSign.equals(targetSign, ignoreCase = true)) {
                end = midTime
            } else {
                start = midTime
            }
        }

        return end
    }
}
