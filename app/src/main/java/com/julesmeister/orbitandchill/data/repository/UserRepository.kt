package com.julesmeister.orbitandchill.data.repository

import com.julesmeister.orbitandchill.data.model.User
import com.julesmeister.orbitandchill.data.model.UserRole
import kotlinx.coroutines.flow.Flow
import java.time.Instant

/**
 * Repository interface for User operations
 * Prepared for Turbo DB integration
 */
interface UserRepository {
    
    // ===== Authentication =====
    
    /**
     * Sign in with Google credential
     * Creates new user if doesn't exist, updates last login if exists
     */
    suspend fun signInWithGoogle(
        idToken: String,
        email: String,
        displayName: String,
        photoUrl: String?
    ): Result<User>
    
    /**
     * Sign out current user
     */
    suspend fun signOut(): Result<Unit>
    
    /**
     * Get current signed-in user
     */
    fun getCurrentUser(): Flow<User?>
    
    /**
     * Check if user is signed in
     */
    fun isSignedIn(): Flow<Boolean>
    
    // ===== User Management (Admin) =====
    
    /**
     * Get all users (Admin only)
     */
    suspend fun getAllUsers(): Result<List<User>>
    
    /**
     * Get user by ID (Admin only)
     */
    suspend fun getUserById(userId: String): Result<User?>
    
    /**
     * Update user role (Admin only)
     */
    suspend fun updateUserRole(
        userId: String, 
        newRole: UserRole
    ): Result<Unit>
    
    /**
     * Activate/deactivate user account (Admin only)
     */
    suspend fun setUserActiveStatus(
        userId: String,
        isActive: Boolean
    ): Result<Unit>

    /**
     * Delete user permanently (Admin only)
     */
    suspend fun deleteUser(userId: String): Result<Unit>
    
    // ===== Premium Management (Admin) =====

    /**
     * Grant premium access to user (Admin only)
     * Uses email as the identifier because user.id may not round-trip
     * cleanly through the Turso JSON response in all cases.
     */
    suspend fun grantPremium(
        userEmail: String,
        expiryDate: Instant
    ): Result<Unit>

    /**
     * Remove premium access (Admin only)
     */
    suspend fun revokePremium(userEmail: String): Result<Unit>
    
    /**
     * Get all premium subscribers (Admin only)
     */
    suspend fun getPremiumUsers(): Result<List<User>>
    
    // ===== Local Cache / Offline Support =====
    
    /**
     * Sync user data with remote (when online)
     */
    suspend fun syncUserData(): Result<Unit>
    
    /**
     * Clear all local user data (logout cleanup)
     */
    suspend fun clearLocalData(): Result<Unit>
}

/**
 * Data class for user creation/update operations
 */
data class UserData(
    val email: String,
    val displayName: String,
    val photoUrl: String? = null,
    val role: UserRole = UserRole.USER
)

/**
 * Sealed class for authentication results
 */
sealed class AuthResult {
    data class Success(val user: User) : AuthResult()
    data class Error(val message: String, val exception: Exception? = null) : AuthResult()
    object Loading : AuthResult()
}
