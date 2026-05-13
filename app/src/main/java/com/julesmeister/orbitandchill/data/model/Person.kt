package com.julesmeister.orbitandchill.data.model

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.UUID

/**
 * Person entity for saved people list
 * Represents a person (family member, friend, client) that the user wants to track
 * Persisted in Turso DB
 */
data class Person(
    val id: String = UUID.randomUUID().toString(), // Unique person ID
    val userId: String,                              // Owner user ID (who saved this person)
    val name: String,                                // Person's display name
    val relationship: RelationshipType? = null,      // Relationship to user (optional)
    
    // Birth information
    val birthDate: LocalDate,                        // Birth date (required)
    val birthTime: LocalTime? = null,              // Birth time (optional, for accurate chart)
    val birthLocation: String? = null,             // Birth city/location
    val birthLatitude: Double? = null,               // Birth location latitude
    val birthLongitude: Double? = null,              // Birth location longitude
    val birthTimeZone: String? = null,             // Birth timezone ID (e.g., "America/New_York")
    
    // Calculated fields (optional - can be computed on demand)
    val chineseZodiac: String? = null,               // Chinese zodiac animal
    val westernZodiac: String? = null,               // Western zodiac sign
    val chineseElement: String? = null,              // Chinese element (Wood, Fire, Earth, Metal, Water)
    
    // Metadata
    val notes: String? = null,                     // User notes about this person
    val isFavorite: Boolean = false,                 // Mark as favorite
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val lastViewedAt: LocalDateTime? = null          // Last time user viewed this person's chart
) {
    /**
     * Check if person has complete birth information for accurate calculations
     */
    fun hasCompleteBirthInfo(): Boolean {
        return birthLocation != null && 
               birthLatitude != null && 
               birthLongitude != null
    }
    
    /**
     * Get formatted birth date string
     */
    fun getFormattedBirthDate(): String {
        return birthDate.toString() // Format: YYYY-MM-DD
    }
    
    /**
     * Create an updated copy with new timestamp
     */
    fun withUpdated(): Person {
        return copy(updatedAt = LocalDateTime.now())
    }
}

/**
 * Relationship types for categorizing people
 */
enum class RelationshipType {
    FAMILY,           // Family member (parent, sibling, child, etc.)
    PARTNER,          // Romantic partner/spouse
    FRIEND,           // Friend
    COLLEAGUE,        // Work colleague
    CLIENT,           // Client (for professional astrologers)
    OTHER             // Other/Custom relationship
}

/**
 * Data class for creating a new person (simplified input)
 */
data class PersonInput(
    val name: String,
    val relationship: RelationshipType? = null,
    val birthDate: LocalDate,
    val birthTime: LocalTime? = null,
    val birthLocation: String? = null,
    val birthLatitude: Double? = null,
    val birthLongitude: Double? = null,
    val birthTimeZone: String? = null,
    val notes: String? = null,
    val isFavorite: Boolean = false
) {
    fun toPerson(userId: String): Person {
        return Person(
            userId = userId,
            name = name,
            relationship = relationship,
            birthDate = birthDate,
            birthTime = birthTime,
            birthLocation = birthLocation,
            birthLatitude = birthLatitude,
            birthLongitude = birthLongitude,
            birthTimeZone = birthTimeZone,
            notes = notes,
            isFavorite = isFavorite
        )
    }
}

/**
 * Sort options for person list
 */
enum class PersonSortOption {
    NAME_ASC,         // Alphabetical A-Z
    NAME_DESC,        // Alphabetical Z-A
    BIRTH_DATE_ASC,   // Oldest first
    BIRTH_DATE_DESC,  // Youngest first
    RECENTLY_VIEWED,  // Most recently viewed first
    CREATED_RECENT,   // Recently added first
    FAVORITES_FIRST   // Favorites first, then alphabetical
}

/**
 * Filter options for person list
 */
data class PersonFilter(
    val query: String? = null,                    // Search query
    val relationships: List<RelationshipType>? = null, // Filter by relationship type
    val favoritesOnly: Boolean = false,           // Show only favorites
    val hasBirthInfo: Boolean? = null              // Filter by birth info completeness
)
