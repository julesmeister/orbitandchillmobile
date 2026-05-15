package com.julesmeister.orbitandchill.data.turso

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.julesmeister.orbitandchill.data.Person
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException
import java.time.LocalDateTime
import java.util.concurrent.TimeUnit

/**
 * HTTP client for Turso database operations
 * Uses libSQL over HTTP protocol
 */
class TursoHttpClient {

    private val client: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(TursoConfig.CONNECT_TIMEOUT_MS, TimeUnit.MILLISECONDS)
            .readTimeout(TursoConfig.READ_TIMEOUT_MS, TimeUnit.MILLISECONDS)
            .retryOnConnectionFailure(true)
            .build()
    }

    private val gson: Gson by lazy {
        GsonBuilder()
            .registerTypeAdapter(LocalDateTime::class.java, com.google.gson.JsonSerializer<LocalDateTime> { src, _, _ ->
                com.google.gson.JsonPrimitive(src.toString())
            })
            .registerTypeAdapter(LocalDateTime::class.java, com.google.gson.JsonDeserializer { json, _, _ ->
                LocalDateTime.parse(json.asString)
            })
            .create()
    }

    /**
     * Execute a SQL query on Turso
     */
    suspend fun executeQuery(sql: String, args: List<Any> = emptyList()): TursoResponse {
        return withContext(Dispatchers.IO) {
            try {
                if (!TursoConfig.isConfigured()) {
                    throw IllegalStateException("Turso is not configured. Please set TURSO_DATABASE_URL and TURSO_AUTH_TOKEN")
                }

                 val requestBody = TursoRequest(
                     statements = listOf(
                         Statement(
                             q = sql,
                             params = args.map { Param(type = getParamType(it), value = it.toString()) }
                         )
                     )
                 )

                val json = gson.toJson(requestBody)
                val body = json.toRequestBody("application/json".toMediaType())

                val request = Request.Builder()
                    .url("${TursoConfig.DATABASE_URL}/v2/pipeline")
                    .post(body)
                    .header("Authorization", TursoConfig.getAuthorizationHeader())
                    .header("Content-Type", "application/json")
                    .build()

                client.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) {
                        throw IOException("Turso request failed: ${response.code} - ${response.body?.string()}")
                    }

                    val responseBody = response.body?.string()
                        ?: throw IOException("Empty response from Turso")

                    return@use gson.fromJson(responseBody, TursoResponse::class.java)
                }
            } catch (e: Exception) {
                throw TursoException("Failed to execute Turso query: ${e.message}", e)
            }
        }
    }

    /**
     * Get the SQL parameter type for a value
     */
    private fun getParamType(value: Any): String {
        return when (value) {
            is String -> "text"
            is Int, is Long -> "integer"
            is Double, is Float -> "float"
            is Boolean -> "integer" // SQLite stores booleans as 0/1
            else -> "text"
        }
    }

    /**
     * Sync persons to Turso
     */
    suspend fun syncPersons(userId: String, persons: List<Person>): SyncResult {
        return withContext(Dispatchers.IO) {
            try {
                // Create users table if not exists
                val createUsersTableSql = """
                    CREATE TABLE IF NOT EXISTS users (
                        id TEXT PRIMARY KEY,
                        email TEXT NOT NULL UNIQUE,
                        display_name TEXT NOT NULL,
                        photo_url TEXT,
                        role TEXT NOT NULL DEFAULT 'USER',
                        is_premium INTEGER DEFAULT 0,
                        premium_expiry TEXT,
                        birth_date TEXT,
                        birth_time TEXT,
                        birth_location TEXT,
                        birth_latitude REAL,
                        birth_longitude REAL,
                        is_active INTEGER DEFAULT 1,
                        created_at TEXT DEFAULT CURRENT_TIMESTAMP,
                        last_login_at TEXT DEFAULT CURRENT_TIMESTAMP,
                        updated_at TEXT DEFAULT CURRENT_TIMESTAMP
                    )
                """.trimIndent()

                executeQuery(createUsersTableSql)

                // Create persons table if not exists
                val createTableSql = """
                    CREATE TABLE IF NOT EXISTS persons (
                        id TEXT PRIMARY KEY,
                        user_id TEXT NOT NULL,
                        name TEXT NOT NULL,
                        birth_date_time TEXT NOT NULL,
                        birth_place TEXT NOT NULL,
                        latitude REAL NOT NULL,
                        longitude REAL NOT NULL,
                        timezone TEXT NOT NULL DEFAULT 'UTC',
                        cached_planets TEXT,
                        cached_houses TEXT,
                        cached_aspects TEXT,
                        cached_ascendant REAL,
                        cached_midheaven REAL,
                        chart_calculated_at INTEGER,
                        selected_transit_date_time TEXT,
                        selected_transit_time_span TEXT,
                        created_at TEXT DEFAULT CURRENT_TIMESTAMP,
                        updated_at TEXT DEFAULT CURRENT_TIMESTAMP,
                        FOREIGN KEY (user_id) REFERENCES users(id)
                    )
                """.trimIndent()

                executeQuery(createTableSql)

                // Insert/update persons
                var syncedCount = 0
                persons.forEach { person ->
                    val sql = """
                        INSERT INTO persons (
                            id, user_id, name, birth_date_time, birth_place, latitude, longitude, timezone,
                            cached_planets, cached_houses, cached_aspects, cached_ascendant, cached_midheaven,
                            chart_calculated_at, selected_transit_date_time, selected_transit_time_span
                        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                        ON CONFLICT(id) DO UPDATE SET
                            name = excluded.name,
                            birth_date_time = excluded.birth_date_time,
                            birth_place = excluded.birth_place,
                            latitude = excluded.latitude,
                            longitude = excluded.longitude,
                            timezone = excluded.timezone,
                            updated_at = CURRENT_TIMESTAMP
                    """.trimIndent()

                    val args = listOf(
                        person.id,
                        userId,
                        person.name,
                        person.birthDateTime.toString(),
                        person.birthPlace,
                        person.latitude,
                        person.longitude,
                        person.timezone,
                        person.cachedPlanets,
                        person.cachedHouses,
                        person.cachedAspects,
                        person.cachedAscendant,
                        person.cachedMidheaven,
                        person.chartCalculatedAt,
                        person.selectedTransitDateTime?.toString(),
                        person.selectedTransitTimeSpan
                    )

                    executeQuery(sql, args as List<Any>)
                    syncedCount++
                }

                SyncResult(success = true, syncedCount = syncedCount)
            } catch (e: Exception) {
                SyncResult(success = false, error = e.message)
            }
        }
    }

    /**
     * Fetch persons from Turso for a user
     */
    suspend fun fetchPersons(userId: String): FetchResult {
        return withContext(Dispatchers.IO) {
            try {
                val sql = "SELECT * FROM persons WHERE user_id = ? ORDER BY updated_at DESC"
                val response = executeQuery(sql, listOf(userId))

                // Parse response and create Person objects
                val persons = mutableListOf<Person>()

                response.results.firstOrNull()?.let { result ->
                    if (result.type == "ok") {
                        result.response?.let { resp ->
                            (resp as? Map<*, *>)?.let { responseMap ->
                                val columns = (responseMap["columns"] as? List<*>) ?: emptyList<String>()
                                val rows = (responseMap["rows"] as? List<*>) ?: emptyList<List<*>>()

                                rows.forEach { row ->
                                    (row as? List<*>)?.let { values ->
                                        val person = parsePersonFromRow(columns, values)
                                        persons.add(person)
                                    }
                                }
                            }
                        }
                    }
                }

                FetchResult(success = true, persons = persons)
            } catch (e: Exception) {
                FetchResult(success = false, error = e.message)
            }
        }
    }

    /**
     * Parse a Person from Turso row data
     */
    private fun parsePersonFromRow(columns: List<*>, values: List<*>): Person {
        val data = columns.mapIndexed { index, column ->
            (column as? String) to values.getOrNull(index)
        }.toMap()

        return Person(
            id = data["id"] as? String ?: "",
            name = data["name"] as? String ?: "",
            birthDateTime = LocalDateTime.parse(data["birth_date_time"] as? String ?: LocalDateTime.now().toString()),
            birthPlace = data["birth_place"] as? String ?: "",
            latitude = (data["latitude"] as? Number)?.toDouble() ?: 0.0,
            longitude = (data["longitude"] as? Number)?.toDouble() ?: 0.0,
            timezone = data["timezone"] as? String ?: "UTC",
            cachedPlanets = data["cached_planets"] as? String,
            cachedHouses = data["cached_houses"] as? String,
            cachedAspects = data["cached_aspects"] as? String,
            cachedAscendant = (data["cached_ascendant"] as? Number)?.toDouble(),
            cachedMidheaven = (data["cached_midheaven"] as? Number)?.toDouble(),
            chartCalculatedAt = (data["chart_calculated_at"] as? Number)?.toLong(),
            selectedTransitDateTime = (data["selected_transit_date_time"] as? String)?.let { LocalDateTime.parse(it) },
            selectedTransitTimeSpan = data["selected_transit_time_span"] as? String
        )
    }
}

// Data classes for Turso API

data class TursoRequest(
    val statements: List<Statement>
)

data class Statement(
    val q: String,
    val params: List<Param> = emptyList()
)

data class Param(
    val type: String,
    val value: String
)

data class TursoResponse(
    val results: List<Result>
)

data class Result(
    val type: String,
    val response: Any? = null
)

class TursoException(message: String, cause: Throwable? = null) : Exception(message, cause)

data class SyncResult(
    val success: Boolean,
    val syncedCount: Int = 0,
    val deletedCount: Int = 0,
    val error: String? = null
)

data class FetchResult(
    val success: Boolean,
    val persons: List<Person> = emptyList(),
    val error: String? = null
)
