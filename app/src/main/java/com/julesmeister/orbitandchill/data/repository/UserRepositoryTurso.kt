package com.julesmeister.orbitandchill.data.repository

import com.julesmeister.orbitandchill.data.model.User
import com.julesmeister.orbitandchill.data.model.UserRole
import com.julesmeister.orbitandchill.data.turso.TursoHttpClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime

/**
 * Turso implementation of UserRepository
 * Connects to the remote Turso database via HTTP
 */
class UserRepositoryTurso(private val tursoClient: TursoHttpClient) : UserRepository {

    private val _currentUser = MutableStateFlow<User?>(null)

    private val ADMIN_EMAIL = "orbitandchill@gmail.com"

    override suspend fun signInWithGoogle(
        idToken: String,
        email: String,
        displayName: String,
        photoUrl: String?
    ): Result<User> {
        return try {
            val normalizedEmail = email.lowercase()
            val role = if (normalizedEmail == ADMIN_EMAIL) UserRole.SUPER_ADMIN else UserRole.USER

            val fetchSql = "SELECT * FROM users WHERE LOWER(email) = LOWER(?) AND email IS NOT NULL AND email != ''"
            val response = tursoClient.executeQuery(fetchSql, listOf(normalizedEmail))

            val existingUser = parseUsersFromResponse(response).firstOrNull()

            val user = if (existingUser != null) {
                val updateSql = "UPDATE users SET last_login_at = CURRENT_TIMESTAMP, role = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?"
                tursoClient.executeQuery(updateSql, listOf(role.name, existingUser.id))
                existingUser.copy(lastLoginAt = Instant.now(), role = role)
            } else {
                val userId = "user_${System.currentTimeMillis()}"
                val insertSql = """
                    INSERT INTO users (
                        id, email, display_name, photo_url, role, is_premium, 
                        created_at, last_login_at, is_active
                    ) VALUES (?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1)
                """.trimIndent()

                tursoClient.executeQuery(insertSql, listOf(
                    userId, normalizedEmail, displayName, photoUrl ?: "", role.name, 0
                ))

                User(
                    id = userId,
                    email = normalizedEmail,
                    displayName = displayName,
                    photoUrl = photoUrl,
                    role = role,
                    isPremium = false,
                    premiumExpiry = null,
                    createdAt = Instant.now(),
                    lastLoginAt = Instant.now(),
                    isActive = true
                )
            }

            _currentUser.value = user
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signOut(): Result<Unit> {
        _currentUser.value = null
        return Result.success(Unit)
    }

    override fun getCurrentUser(): Flow<User?> = _currentUser.asStateFlow()

    override fun isSignedIn(): Flow<Boolean> = MutableStateFlow(_currentUser.value != null).asStateFlow()

    override suspend fun getAllUsers(): Result<List<User>> {
        return try {
            // Auto-promote admin only if currently USER (won't undo deliberate role changes)
            val promoteSql = "UPDATE users SET role = 'SUPER_ADMIN', updated_at = CURRENT_TIMESTAMP WHERE LOWER(email) = LOWER(?) AND role = 'USER'"
            tursoClient.executeQuery(promoteSql, listOf(ADMIN_EMAIL))

            val sql = "SELECT * FROM users WHERE email IS NOT NULL AND email != '' ORDER BY created_at DESC"
            val response = tursoClient.executeQuery(sql)
            val users = parseUsersFromResponse(response).distinctBy { it.email }
            Result.success(users)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getUserById(userId: String): Result<User?> {
        return try {
            val sql = "SELECT * FROM users WHERE id = ?"
            val response = tursoClient.executeQuery(sql, listOf(userId))
            Result.success(parseUsersFromResponse(response).firstOrNull())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateUserRole(userId: String, newRole: UserRole): Result<Unit> {
        return try {
            val sql = "UPDATE users SET role = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?"
            val response = tursoClient.executeQuery(sql, listOf(newRole.name.lowercase(), userId))
            val result = response.results.firstOrNull()
            if (result?.type == "error") {
                Result.failure(Exception(result.response?.result?.cols?.firstOrNull()?.name ?: "Failed to update role"))
            } else {
                Result.success(Unit)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun setUserActiveStatus(userId: String, isActive: Boolean): Result<Unit> {
        return try {
            val sql = "UPDATE users SET is_active = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?"
            tursoClient.executeQuery(sql, listOf(if (isActive) 1 else 0, userId))
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun grantPremium(userId: String, expiryDate: Instant): Result<Unit> {
        return try {
            val sql = "UPDATE users SET is_premium = 1, premium_expiry = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?"
            tursoClient.executeQuery(sql, listOf(expiryDate.toString(), userId))
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun revokePremium(userId: String): Result<Unit> {
        return try {
            val sql = "UPDATE users SET is_premium = 0, premium_expiry = NULL, updated_at = CURRENT_TIMESTAMP WHERE id = ?"
            tursoClient.executeQuery(sql, listOf(userId))
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPremiumUsers(): Result<List<User>> {
        return try {
            val promoteSql = "UPDATE users SET role = 'SUPER_ADMIN', updated_at = CURRENT_TIMESTAMP WHERE LOWER(email) = LOWER(?) AND role = 'USER'"
            tursoClient.executeQuery(promoteSql, listOf(ADMIN_EMAIL))

            val sql = "SELECT * FROM users WHERE is_premium = 1 AND email IS NOT NULL AND email != '' ORDER BY premium_expiry ASC"
            val response = tursoClient.executeQuery(sql)
            Result.success(parseUsersFromResponse(response))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun syncUserData(): Result<Unit> = Result.success(Unit)

    override suspend fun clearLocalData(): Result<Unit> {
        _currentUser.value = null
        return Result.success(Unit)
    }

    override suspend fun deleteUser(userId: String): Result<Unit> {
        return try {
            val sql = "DELETE FROM users WHERE id = ?"
            tursoClient.executeQuery(sql, listOf(userId))
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Helper to parse User objects from Turso response
     */
    private fun parseUsersFromResponse(response: com.julesmeister.orbitandchill.data.turso.PipelineResponse): List<User> {
        val users = mutableListOf<User>()
        response.results.firstOrNull()?.let { result ->
            if (result.type == "ok") {
                result.response?.result?.let { queryResult ->
                    val columns = queryResult.cols.map { it.name }
                    val rows = queryResult.rows

                    rows.forEach { row ->
                        val data = columns.mapIndexed { index, column ->
                            column to (row.getOrNull(index)?.value)
                        }.toMap()

                        val user = User(
                            id = data["id"] as? String ?: "",
                            email = data["email"] as? String ?: "",
                            displayName = data["display_name"] as? String ?: "",
                            photoUrl = data["photo_url"] as? String,
                            role = try { UserRole.valueOf((data["role"] as? String)?.uppercase() ?: "USER") } catch (e: Exception) { UserRole.USER },
                            isPremium = (data["is_premium"] as? String)?.toIntOrNull() == 1,
                            premiumExpiry = (data["premium_expiry"] as? String)?.let { Instant.parse(it) },
                            createdAt = (data["created_at"] as? String)?.let { parseInstant(it) } ?: Instant.now(),
                            lastLoginAt = (data["last_login_at"] as? String)?.let { parseInstant(it) } ?: Instant.now(),
                            isActive = (data["is_active"] as? String)?.toIntOrNull() == 1,
                            birthDate = (data["birth_date"] as? String)?.let { LocalDate.parse(it) },
                            birthTime = (data["birth_time"] as? String)?.let { LocalTime.parse(it) },
                            birthLocation = data["birth_location"] as? String,
                            birthLatitude = (data["birth_latitude"] as? String)?.toDoubleOrNull(),
                            birthLongitude = (data["birth_longitude"] as? String)?.toDoubleOrNull()
                        )
                        users.add(user)
                    }
                }
            }
        }
        return users
    }

    private fun parseInstant(dateStr: String): Instant {
        return try {
            Instant.parse(dateStr)
        } catch (e: Exception) {
            // SQLite CURRENT_TIMESTAMP format is "YYYY-MM-DD HH:MM:SS"
            // We might need a custom formatter if it's not ISO
            Instant.now() 
        }
    }
}
