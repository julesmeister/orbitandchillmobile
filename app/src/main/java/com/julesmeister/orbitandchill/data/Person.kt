package com.julesmeister.orbitandchill.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import java.time.LocalDateTime

@Entity(tableName = "persons")
@TypeConverters(Converters::class)
data class Person(
    @PrimaryKey
    val id: String,
    val name: String,
    val birthDateTime: LocalDateTime,
    val birthPlace: String,
    val latitude: Double,
    val longitude: Double,
    val timezone: String = "UTC", // Timezone identifier (e.g., "Asia/Manila", "America/New_York")

    // Cached chart data - calculated once and stored for performance
    val cachedPlanets: String? = null,      // JSON string of List<PlanetPosition>
    val cachedHouses: String? = null,       // JSON string of List<HousePosition>
    val cachedAspects: String? = null,      // JSON string of List<ChartAspect>
    val cachedAscendant: Double? = null,    // Ascendant degree
    val cachedMidheaven: Double? = null,    // Midheaven degree
    val chartCalculatedAt: Long? = null,    // Timestamp when chart was last calculated

    // Transit time preferences - persisted per person
    val selectedTransitDateTime: LocalDateTime? = null,  // Last selected transit date/time
    val selectedTransitTimeSpan: String? = null          // Last selected time span (e.g., "ONE_DAY", "ONE_WEEK", "ONE_MONTH")
)
