package com.julesmeister.orbitandchill.data

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.UUID

/**
 * Extended Person model with user ownership and sync capabilities
 * This extends the existing Person entity without modifying it
 */
data class ExtendedPerson(
    val person: Person,
    val userId: String,                    // Owner user ID (who saved this person)
    val relationship: RelationshipType? = null, // Relationship to user
    val isFavorite: Boolean = false,            // Mark as favorite
    val notes: String? = null,              // User notes about this person
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val lastViewedAt: LocalDateTime? = null,    // Last time user viewed this person's chart
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val lastSyncAt: LocalDateTime? = null
)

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
 * Sync status for Turso integration
 */
enum class SyncStatus {
    SYNCED,           // Successfully synced with Turso
    PENDING,          // Pending sync
    FAILED,           // Sync failed
    MODIFIED,         // Local changes pending sync
    SUCCESS,          // Sync completed successfully (event)
    SYNCING           // Sync in progress
}

/**
 * Data class for creating a new person with user ownership
 */
data class PersonWithUserInput(
    val name: String,
    val birthDateTime: LocalDateTime,
    val birthPlace: String,
    val latitude: Double,
    val longitude: Double,
    val timezone: String = "UTC",
    val userId: String,
    val relationship: RelationshipType? = null,
    val isFavorite: Boolean = false,
    val notes: String? = null
) {
    fun toPerson(): Person {
        return Person(
            id = UUID.randomUUID().toString(),
            name = name,
            birthDateTime = birthDateTime,
            birthPlace = birthPlace,
            latitude = latitude,
            longitude = longitude,
            timezone = timezone
        )
    }

    fun toExtendedPerson(): ExtendedPerson {
        return ExtendedPerson(
            person = toPerson(),
            userId = userId,
            relationship = relationship,
            isFavorite = isFavorite,
            notes = notes
        )
    }
}

/**
 * Extension to convert existing Person to ExtendedPerson
 */
fun Person.toExtendedPerson(
    userId: String,
    relationship: RelationshipType? = null,
    isFavorite: Boolean = false,
    notes: String? = null
): ExtendedPerson {
    return ExtendedPerson(
        person = this,
        userId = userId,
        relationship = relationship,
        isFavorite = isFavorite,
        notes = notes
    )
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
    val userId: String? = null                    // Filter by user ID
)

/**
 * Sync result for Turso operations
 */
data class SyncResult(
    val success: Boolean,
    val syncedCount: Int = 0,
    val failedCount: Int = 0,
    val errorMessage: String? = null
)
