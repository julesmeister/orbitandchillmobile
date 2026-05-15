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

    override suspend fun signInWithGoogle(
        idToken: String,
        email: String,
        displayName: String,
        photoUrl: String?
    ): Result<User> {
        return try {
            // Check if user exists
            val fetchSql = "SELECT * FROM users WHERE email = ?"
            val response = tursoClient.executeQuery(fetchSql, listOf(email))
            
            val existingUser = parseUsersFromResponse(response).firstOrNull()

            val user = if (existingUser != null) {
                // Update last login
                val updateSql = "UPDATE users SET last_login_at = CURRENT_TIMESTAMP WHERE id = ?"
                tursoClient.executeQuery(updateSql, listOf(existingUser.id))
                existingUser.copy(lastLoginAt = Instant.now())
            } else {
                // Create new user
                val userId = "user_${System.currentTimeMillis()}"
                val insertSql = """
                    INSERT INTO users (
                        id, email, display_name, photo_url, role, is_premium, 
                        created_at, last_login_at, is_active
                    ) VALUES (?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1)
                """.trimIndent()
                
                tursoClient.executeQuery(insertSql, listOf(
                    userId, email, displayName, photoUrl ?: "", UserRole.USER.name, 0
                ))
                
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
            val sql = "SELECT * FROM users ORDER BY created_at DESC"
            val response = tursoClient.executeQuery(sql)
            Result.success(parseUsersFromResponse(response))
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
            tursoClient.executeQuery(sql, listOf(newRole.name, userId))
            Result.success(Unit)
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
            val sql = "SELECT * FROM users WHERE is_premium = 1 ORDER BY premium_expiry ASC"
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

    /**
     * Helper to parse User objects from Turso response
     */
    private fun parseUsersFromResponse(response: com.julesmeister.orbitandchill.data.turso.TursoResponse): List<User> {
        val users = mutableListOf<User>()
        response.results.firstOrNull()?.let { result ->
            if (result.type == "ok") {
                result.response?.let { resp ->
                    (resp as? Map<*, *>)?.let { responseMap ->
                        val columns = (responseMap["columns"] as? List<*>) ?: emptyList<String>()
                        val rows = (responseMap["rows"] as? List<*>) ?: emptyList<List<*>>()

                        rows.forEach { row ->
                            (row as? List<*>)?.let { values ->
                                val data = columns.mapIndexed { index, column ->
                                    (column as? String) to values.getOrNull(index)
                                }.toMap()

                                val user = User(
                                    id = data["id"] as? String ?: "",
                                    email = data["email"] as? String ?: "",
                                    displayName = data["display_name"] as? String ?: "",
                                    photoUrl = data["photo_url"] as? String,
                                    role = try { UserRole.valueOf(data["role"] as? String ?: "USER") } catch (e: Exception) { UserRole.USER },
                                    isPremium = (data["is_premium"] as? Number)?.toInt() == 1,
                                    premiumExpiry = (data["premium_expiry"] as? String)?.let { Instant.parse(it) },
                                    createdAt = (data["created_at"] as? String)?.let { parseInstant(it) } ?: Instant.now(),
                                    lastLoginAt = (data["last_login_at"] as? String)?.let { parseInstant(it) } ?: Instant.now(),
                                    isActive = (data["is_active"] as? Number)?.toInt() == 1,
                                    birthDate = (data["birth_date"] as? String)?.let { LocalDate.parse(it) },
                                    birthTime = (data["birth_time"] as? String)?.let { LocalTime.parse(it) },
                                    birthLocation = data["birth_location"] as? String,
                                    birthLatitude = (data["birth_latitude"] as? Number)?.toDouble(),
                                    birthLongitude = (data["birth_longitude"] as? Number)?.toDouble()
                                )
                                users.add(user)
                            }
                        }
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
