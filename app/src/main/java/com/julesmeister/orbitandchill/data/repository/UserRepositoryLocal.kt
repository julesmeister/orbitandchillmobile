package com.julesmeister.orbitandchill.data.repository

import com.julesmeister.orbitandchill.data.model.User
import com.julesmeister.orbitandchill.data.model.UserRole
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import java.time.Instant

/**
 * Local implementation of UserRepository for development/testing
 * This will be replaced with Turbo DB implementation when ready
 */
class UserRepositoryLocal : UserRepository {

    // In-memory storage for testing
    private val users = mutableMapOf<String, User>()
    private val currentUserFlow = MutableStateFlow<User?>(null)

    override suspend fun signInWithGoogle(
        idToken: String,
        email: String,
        displayName: String,
        photoUrl: String?
    ): Result<User> {
        return try {
            // Check if user exists
            val existingUser = users.values.find { it.email == email }

            val user = if (existingUser != null) {
                // Update last login
                existingUser.copy(lastLoginAt = Instant.now())
            } else {
                // Create new user
                val userId = "user_${System.currentTimeMillis()}"
                User(
                    id = userId,
                    email = email,
                    displayName = displayName,
                    photoUrl = photoUrl,
                    role = UserRole.USER,
                    isPremium = false,
                    premiumExpiry = null,
                    createdAt = Instant.now(),
                    lastLoginAt = Instant.now(),
                    isActive = true
                )
            }

            // Save user
            users[user.id] = user
            currentUserFlow.value = user

            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signOut(): Result<Unit> {
        return try {
            currentUserFlow.value = null
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getCurrentUser(): Flow<User?> {
        return currentUserFlow.asStateFlow()
    }

    override fun isSignedIn(): Flow<Boolean> {
        return currentUserFlow.map { it != null }
    }

    // ===== Admin Operations =====

    override suspend fun getAllUsers(): Result<List<User>> {
        return try {
            Result.success(users.values.toList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getUserById(userId: String): Result<User?> {
        return try {
            Result.success(users[userId])
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateUserRole(
        userId: String,
        newRole: UserRole
    ): Result<Unit> {
        return try {
            val user = users[userId]
                ?: return Result.failure(IllegalArgumentException("User not found"))

            users[userId] = user.copy(role = newRole)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun setUserActiveStatus(
        userId: String,
        isActive: Boolean
    ): Result<Unit> {
        return try {
            val user = users[userId]
                ?: return Result.failure(IllegalArgumentException("User not found"))

            users[userId] = user.copy(isActive = isActive)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ===== Premium Management =====

    override suspend fun grantPremium(
        userId: String,
        expiryDate: Instant
    ): Result<Unit> {
        return try {
            val user = users[userId]
                ?: return Result.failure(IllegalArgumentException("User not found"))

            users[userId] = user.copy(
                isPremium = true,
                premiumExpiry = expiryDate
            )
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun revokePremium(userId: String): Result<Unit> {
        return try {
            val user = users[userId]
                ?: return Result.failure(IllegalArgumentException("User not found"))

            users[userId] = user.copy(
                isPremium = false,
                premiumExpiry = null
            )
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPremiumUsers(): Result<List<User>> {
        return try {
            val premiumUsers = users.values.filter { it.isPremium }
            Result.success(premiumUsers)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ===== Sync & Cache =====

    override suspend fun syncUserData(): Result<Unit> {
        // For local implementation, nothing to sync
        return Result.success(Unit)
    }

    override suspend fun clearLocalData(): Result<Unit> {
        return try {
            users.clear()
            currentUserFlow.value = null
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
