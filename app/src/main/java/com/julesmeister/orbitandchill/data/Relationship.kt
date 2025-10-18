package com.julesmeister.orbitandchill.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import java.time.LocalDateTime

@Entity(tableName = "relationships")
@TypeConverters(Converters::class)
data class Relationship(
    @PrimaryKey
    val id: String, // Generated from person1Id-person2Id
    val person1Id: String,
    val person2Id: String,
    val meetingDateTime: LocalDateTime? = null,
    val meetingPlace: String? = null,
    val meetingLatitude: Double? = null,
    val meetingLongitude: Double? = null,
    val meetingTimezone: String? = null,
    val notes: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
