package com.julesmeister.orbitandchill.viewmodel

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.calculatePlanetaryPositions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDateTime
import java.time.ZoneId

/**
 * Current Day Chart helper functions for ChartViewModel
 * Extracted to reduce file size and improve maintainability
 */

/**
 * Data class representing current day chart info
 */
data class CurrentDayChartInfo(
    val chartData: NatalChartData,
    val dateTime: LocalDateTime,
    val location: Pair<Double, Double> // latitude, longitude
)

/**
 * Calculate chart for current day/time at a default location (Greenwich/UTC)
 * This shows the current planetary positions without requiring a person
 */
suspend fun calculateCurrentDayChartInternal(): Result<CurrentDayChartInfo> = withContext(Dispatchers.Default) {
    try {
        val now = LocalDateTime.now(ZoneId.of("UTC"))
        val astroTime = io.github.cosinekitty.astronomy.Time(
            now.year,
            now.monthValue,
            now.dayOfMonth,
            now.hour,
            now.minute,
            now.second.toDouble()
        )

        // Use Greenwich as default location (0, 0) for current day chart
        val chartData = calculatePlanetaryPositions(
            astroTime = astroTime,
            latitude = 51.4769, // Greenwich Royal Observatory
            longitude = -0.0005
        )

        Result.success(
            CurrentDayChartInfo(
                chartData = chartData,
                dateTime = now,
                location = Pair(51.4769, -0.0005)
            )
        )
    } catch (e: Exception) {
        Result.failure(e)
    }
}
