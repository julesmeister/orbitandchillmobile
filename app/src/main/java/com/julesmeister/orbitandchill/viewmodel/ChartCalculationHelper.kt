package com.julesmeister.orbitandchill.viewmodel

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.calculatePlanetaryPositions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.ZoneId

/**
 * Chart calculation helper functions for ChartViewModel
 * Extracted to reduce file size and improve maintainability
 */

/**
 * Calculate chart for a person with optional cache loading
 */
suspend fun calculateChartInternal(
    person: Person,
    forceRecalculate: Boolean = false,
    loadCachedChartData: suspend (Person) -> NatalChartData?,
    saveCachedChartData: suspend (Person, NatalChartData) -> Unit
): Result<NatalChartData> = withContext(Dispatchers.Default) {
    try {
        // Try to load from cache first (unless force recalculate)
        val cachedChartData = if (!forceRecalculate) {
            loadCachedChartData(person)
        } else {
            null
        }

        val chartData = if (cachedChartData != null) {
            cachedChartData
        } else {
            // Convert LocalDateTime to UTC for astronomy calculations
            val zoneId = try {
                ZoneId.of(person.timezone)
            } catch (e: Exception) {
                ZoneId.of("UTC")
            }

            // Convert local birth time to UTC
            val zonedDateTime = person.birthDateTime.atZone(zoneId)
            val utcDateTime = zonedDateTime.withZoneSameInstant(ZoneId.of("UTC"))

            // Create astronomy Time with UTC values
            val astroTime = io.github.cosinekitty.astronomy.Time(
                utcDateTime.year,
                utcDateTime.monthValue,
                utcDateTime.dayOfMonth,
                utcDateTime.hour,
                utcDateTime.minute,
                utcDateTime.second.toDouble()
            )

            // Calculate natal chart using astronomy Time directly
            val newChartData = calculatePlanetaryPositions(
                astroTime = astroTime,
                latitude = person.latitude,
                longitude = person.longitude
            )

            // Save to cache for next time
            saveCachedChartData(person, newChartData)

            newChartData
        }

        Result.success(chartData)
    } catch (e: Exception) {
        Result.failure(e)
    }
}

/**
 * Calculate chart with a temporary override date/time.
 * Used by the Birth Time Navigator to explore hypothetical birth times.
 * Does NOT cache the result or update the person entity.
 */
suspend fun calculateChartWithDateTimeInternal(
    person: Person,
    overrideDateTime: java.time.LocalDateTime
): Result<NatalChartData> = withContext(Dispatchers.Default) {
    try {
        val zoneId = try {
            ZoneId.of(person.timezone)
        } catch (e: Exception) {
            ZoneId.of("UTC")
        }

        val zonedDateTime = overrideDateTime.atZone(zoneId)
        val utcDateTime = zonedDateTime.withZoneSameInstant(ZoneId.of("UTC"))

        val astroTime = io.github.cosinekitty.astronomy.Time(
            utcDateTime.year,
            utcDateTime.monthValue,
            utcDateTime.dayOfMonth,
            utcDateTime.hour,
            utcDateTime.minute,
            utcDateTime.second.toDouble()
        )

        val newChartData = calculatePlanetaryPositions(
            astroTime = astroTime,
            latitude = person.latitude,
            longitude = person.longitude
        )

        Result.success(newChartData)
    } catch (e: Exception) {
        Result.failure(e)
    }
}
