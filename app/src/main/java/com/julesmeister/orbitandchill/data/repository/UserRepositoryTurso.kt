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

    companion object {
        private val _sharedCurrentUser = MutableStateFlow<User?>(null)
    }

    private val _currentUser get() = _sharedCurrentUser

    private val ADMIN_EMAIL = "orbitandchill@gmail.com"

    override suspend fun signInWithGoogle(
        idToken: String,
        email: String,
        displayName: String,
        photoUrl: String?
    ): Result<User> {
        return try {
            tursoClient.ensureTables()
            val normalizedEmail = email.lowercase()
            val role = if (normalizedEmail == ADMIN_EMAIL) UserRole.SUPER_ADMIN else UserRole.USER

            val fetchSql = "SELECT * FROM users WHERE LOWER(email) = LOWER(?) AND email IS NOT NULL AND email != ''"
            val response = tursoClient.executeQuery(fetchSql, listOf(normalizedEmail))

            val existingUser = parseUsersFromResponse(response).firstOrNull()

            val isAdminUser = normalizedEmail == ADMIN_EMAIL
            val user = if (existingUser != null) {
                val updateSql = if (isAdminUser) {
                    "UPDATE users SET updated_at = CURRENT_TIMESTAMP, role = ?, subscription_tier = 'premium', is_premium = 1, premium_expiry = NULL WHERE id = ?"
                } else {
                    "UPDATE users SET updated_at = CURRENT_TIMESTAMP, role = ? WHERE id = ?"
                }
                tursoClient.executeQuery(updateSql, listOf(role.name.lowercase(), existingUser.id))
                existingUser.copy(lastLoginAt = Instant.now(), role = role, isPremium = isAdminUser || existingUser.isPremium)
            } else {
                val userId = "user_${System.currentTimeMillis()}"
                if (isAdminUser) {
                    val insertSql = """
                        INSERT INTO users (
                            id, email, username, profile_picture_url, role, is_premium, subscription_tier,
                            created_at, updated_at, is_active
                        ) VALUES (?, ?, ?, ?, ?, 1, 'premium', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1)
                    """.trimIndent()
                    tursoClient.executeQuery(insertSql, listOf(
                        userId, normalizedEmail, displayName, photoUrl ?: "", role.name.lowercase()
                    ))
                } else {
                    val insertSql = """
                        INSERT INTO users (
                            id, email, username, profile_picture_url, role,
                            created_at, updated_at, is_active
                        ) VALUES (?, ?, ?, ?, ?, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 1)
                    """.trimIndent()
                    tursoClient.executeQuery(insertSql, listOf(
                        userId, normalizedEmail, displayName, photoUrl ?: "", role.name.lowercase()
                    ))
                }

                User(
                    id = userId,
                    email = normalizedEmail,
                    displayName = displayName,
                    photoUrl = photoUrl,
                    role = role,
                    isPremium = isAdminUser,
                    premiumExpiry = null,
                    createdAt = Instant.now(),
                    lastLoginAt = Instant.now(),
                    isActive = true
                )
            }

            _currentUser.value = user
            syncLocalSubscriptionPrefs(user)
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun syncLocalSubscriptionPrefs(user: User) {
        val ctx = com.julesmeister.orbitandchill.OrbitAndChillApplication.appContext ?: return
        val isActive = user.isPremium
        com.julesmeister.orbitandchill.util.UserPreferences.setSubscriptionActive(ctx, isActive)
        val expiryEpoch = user.premiumExpiry?.toEpochMilli() ?: 0L
        if (isActive && expiryEpoch > 0L) {
            com.julesmeister.orbitandchill.util.UserPreferences.setSubscriptionExpiry(ctx, expiryEpoch)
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
            val promoteSql = "UPDATE users SET role = 'super_admin', updated_at = CURRENT_TIMESTAMP WHERE LOWER(email) = LOWER(?) AND role = 'user'"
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

    override suspend fun grantPremium(userEmail: String, expiryDate: Instant): Result<Unit> {
        return try {
            val sql = "UPDATE users SET subscription_tier = 'premium', is_premium = 1, premium_expiry = ?, updated_at = CURRENT_TIMESTAMP WHERE LOWER(TRIM(email)) = LOWER(TRIM(?))"
            val response = tursoClient.executeQuery(sql, listOf(expiryDate.toString(), userEmail))
            val affected = response.results.firstOrNull()
                ?.response?.result?.affected_row_count ?: 0
            if (affected == 0) {
                return Result.failure(Exception("No user found with email '$userEmail'. ${diagnoseEmails()}"))
            }
            applyLocalSubscriptionForEmail(userEmail, isActive = true)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun revokePremium(userEmail: String): Result<Unit> {
        return try {
            val sql = "UPDATE users SET subscription_tier = 'free', is_premium = 0, premium_expiry = NULL, updated_at = CURRENT_TIMESTAMP WHERE LOWER(TRIM(email)) = LOWER(TRIM(?))"
            val response = tursoClient.executeQuery(sql, listOf(userEmail))
            val affected = response.results.firstOrNull()
                ?.response?.result?.affected_row_count ?: 0
            if (affected == 0) {
                return Result.failure(Exception("No user found with email '$userEmail'. ${diagnoseEmails()}"))
            }
            applyLocalSubscriptionForEmail(userEmail, isActive = false)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private suspend fun applyLocalSubscriptionForEmail(userEmail: String, isActive: Boolean) {
        refreshCurrentUserIfMatches(userEmail)
        val ctx = com.julesmeister.orbitandchill.OrbitAndChillApplication.appContext ?: return
        com.julesmeister.orbitandchill.util.UserPreferences.setSubscriptionActive(ctx, isActive)
        if (!isActive) {
            com.julesmeister.orbitandchill.util.UserPreferences.setSubscriptionExpiry(ctx, 0L)
        }
    }

    private suspend fun refreshCurrentUserIfMatches(userEmail: String) {
        val current = _currentUser.value ?: return
        if (!current.email.equals(userEmail, ignoreCase = true)) return
        val refreshed = getUserById(current.id).getOrNull() ?: return
        _currentUser.value = refreshed
        syncLocalSubscriptionPrefs(refreshed)
    }

    private suspend fun diagnoseEmails(): String {
        return try {
            val response = tursoClient.executeQuery("SELECT * FROM users")
            val firstResult = response.results.firstOrNull()
            if (firstResult?.type == "error") {
                val errMsg = firstResult.response?.result?.cols?.joinToString { it.name } ?: "?"
                return "Turso error: $errMsg"
            }
            val rows = firstResult?.response?.result?.rows ?: emptyList()
            if (rows.isEmpty()) {
                "DB has no users (query returned 0 rows)"
            } else {
                rows.take(5).joinToString(" || ") { row ->
                    val id = row.getOrNull(0)?.value ?: "null"
                    val email = row.getOrNull(1)?.value ?: "null"
                    val name = row.getOrNull(2)?.value ?: "null"
                    val prem = row.getOrNull(3)?.value ?: "null"
                    "id='$id' email='$email' name='$name' prem='$prem'"
                } + " (total ${rows.size} rows)"
            }
        } catch (e: Exception) {
            "Diagnostic query failed: ${e.message}"
        }
    }

    override suspend fun getPremiumUsers(): Result<List<User>> {
        return try {
            val promoteSql = "UPDATE users SET role = 'super_admin', updated_at = CURRENT_TIMESTAMP WHERE LOWER(email) = LOWER(?) AND role = 'user'"
            tursoClient.executeQuery(promoteSql, listOf(ADMIN_EMAIL))

            val sql = "SELECT * FROM users WHERE subscription_tier IN ('premium', 'pro') AND email IS NOT NULL AND email != '' ORDER BY username ASC"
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
                            column.lowercase() to (row.getOrNull(index)?.value)
                        }.toMap()

                        val tier = (data["subscription_tier"] as? String)?.lowercase()
                        val roleStr = (data["role"] as? String)?.uppercase()

                        val user = User(
                            id = data["id"] as? String ?: "",
                            email = data["email"] as? String ?: "",
                            displayName = (data["username"] as? String)
                                ?: (data["display_name"] as? String)
                                ?: (data["email"] as? String)
                                ?: "",
                            photoUrl = (data["profile_picture_url"] as? String)
                                ?: (data["photo_url"] as? String),
                            role = try { UserRole.valueOf(roleStr ?: "USER") } catch (e: Exception) { UserRole.USER },
                            isPremium = tier != null && tier != "free" && tier != "",
                            premiumExpiry = (data["premium_expiry"] as? String)?.let { safeParseInstant(it) },
                            createdAt = (data["created_at"] as? String)?.let { safeParseInstant(it) } ?: Instant.now(),
                            lastLoginAt = (data["last_login_at"] as? String)?.let { safeParseInstant(it) } ?: Instant.now(),
                            isActive = (data["is_active"] as? String)?.toIntOrNull() != 0,
                            birthDate = safeParseDate(data["date_of_birth"] as? String)
                                ?: safeParseDate(data["birth_date"] as? String),
                            birthTime = safeParseTime(data["time_of_birth"] as? String)
                                ?: safeParseTime(data["birth_time"] as? String),
                            birthLocation = (data["location_of_birth"] as? String)
                                ?: (data["birth_location"] as? String),
                            birthLatitude = (data["latitude"] as? String)?.toDoubleOrNull()
                                ?: (data["birth_latitude"] as? String)?.toDoubleOrNull(),
                            birthLongitude = (data["longitude"] as? String)?.toDoubleOrNull()
                                ?: (data["birth_longitude"] as? String)?.toDoubleOrNull()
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

    private fun safeParseInstant(s: String?): Instant? {
        if (s.isNullOrBlank()) return null
        return try { Instant.parse(s) } catch (e: Exception) { null }
    }

    private fun safeParseDate(s: String?): LocalDate? {
        if (s.isNullOrBlank()) return null
        return try { LocalDate.parse(s) } catch (e: Exception) { null }
    }

    private fun safeParseTime(s: String?): LocalTime? {
        if (s.isNullOrBlank()) return null
        return try { LocalTime.parse(s) } catch (e: Exception) { null }
    }
}
