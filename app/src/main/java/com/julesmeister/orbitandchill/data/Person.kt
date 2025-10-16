package com.julesmeister.orbitandchill.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "persons")
data class Person(
    @PrimaryKey
    val id: String,
    val name: String,
    val birthDateTime: LocalDateTime,
    val birthPlace: String,
    val latitude: Double,
    val longitude: Double,
    val timezone: String = "UTC" // Timezone identifier (e.g., "Asia/Manila", "America/New_York")
)
