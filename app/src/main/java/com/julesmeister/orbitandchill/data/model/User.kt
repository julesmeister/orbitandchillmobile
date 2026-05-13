package com.julesmeister.orbitandchill.data.model

import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime

/**
 * User data model for Turbo DB
 * Represents a user in the authentication system
 */
data class User(
    val id: String,                    // Unique user ID (from Google or generated)
    val email: String,                 // User's email address
    val displayName: String,           // Display name (from Google profile)
    val photoUrl: String?,             // Profile photo URL (optional)
    val role: UserRole = UserRole.USER, // User role (USER, ADMIN, SUPER_ADMIN)
    val isPremium: Boolean = false,    // Premium subscription status
    val premiumExpiry: Instant?,       // Premium subscription expiry date
    val createdAt: Instant,            // Account creation timestamp
    val lastLoginAt: Instant,          // Last login timestamp
    val isActive: Boolean = true,     // Account active status
    
    // Birth information for calculations
    val birthDate: LocalDate? = null,        // User's birth date
    val birthTime: LocalTime? = null,        // User's birth time (optional, for accurate chart)
    val birthLocation: String? = null,       // Birth city/location
    val birthLatitude: Double? = null,     // Birth location latitude
    val birthLongitude: Double? = null     // Birth location longitude
)

/**
 * User roles for access control
 */
enum class UserRole {
    USER,           // Regular user
    ADMIN,          // Admin with elevated permissions
    SUPER_ADMIN     // Super admin with full access
}

/**
 * Extension function to check if user has admin privileges
 */
fun User.isAdmin(): Boolean = role == UserRole.ADMIN || role == UserRole.SUPER_ADMIN

/**
 * Extension function to check if user has super admin privileges
 */
fun User.isSuperAdmin(): Boolean = role == UserRole.SUPER_ADMIN

/**
 * Extension function to check if user has complete birth info
 */
fun User.hasCompleteBirthInfo(): Boolean {
    return birthDate != null && birthLocation != null && 
           birthLatitude != null && birthLongitude != null
}
