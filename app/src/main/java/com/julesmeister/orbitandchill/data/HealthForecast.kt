package com.julesmeister.orbitandchill.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import java.time.LocalDateTime

/**
 * Health Forecast - Long-term health predictions based on sustained transits
 * Focuses on outer planet transits (Saturn, Uranus, Neptune, Pluto) which indicate
 * chronic conditions, major health transformations, and sustained health periods
 */
@Entity(
    tableName = "health_forecasts",
    foreignKeys = [
        ForeignKey(
            entity = Person::class,
            parentColumns = ["id"],
            childColumns = ["personId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["personId"])]
)
data class HealthForecast(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val personId: String,

    // Forecast period
    val startDate: LocalDateTime,
    val endDate: LocalDateTime,

    // Transit details
    val transitingPlanet: String,  // Saturn, Uranus, Neptune, Pluto
    val aspectType: String,        // Conjunction, Square, Opposition
    val natalPoint: String,         // "6th House Cusp" or planet name
    val natalPointLongitude: Double,

    // Timing
    val exactDate: LocalDateTime?,   // When aspect becomes exact
    val orb: Double,                 // Current orb in degrees

    // Health impact
    val affectedBodySystems: String,  // Comma-separated list
    val severityLevel: String,        // "Low", "Moderate", "High", "Critical"
    val healthConcern: String,        // Main health concern description
    val recommendations: String,      // Health recommendations

    // Additional context
    val isRetrograde: Boolean = false,
    val notes: String = "",

    // Timestamps
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

/**
 * Forecast Time Frame options
 */
enum class ForecastTimeFrame(val label: String, val months: Int) {
    THREE_MONTHS("3 Months", 3),
    SIX_MONTHS("6 Months", 6),
    ONE_YEAR("1 Year", 12),
    TWO_YEARS("2 Years", 24),
    FIVE_YEARS("5 Years", 60)
}

/**
 * Health Severity Levels based on astrological factors
 */
enum class HealthSeverity(val label: String, val color: Long) {
    LOW("Low", 0xFF10B981),           // Green - minor adjustments needed
    MODERATE("Moderate", 0xFFFBBF24), // Yellow - attention required
    HIGH("High", 0xFFFB923C),         // Orange - significant concern
    CRITICAL("Critical", 0xFFEF4444)  // Red - major health focus needed
}