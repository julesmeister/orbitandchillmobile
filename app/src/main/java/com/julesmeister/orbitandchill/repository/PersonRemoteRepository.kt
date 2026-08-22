package com.julesmeister.orbitandchill.repository

import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.turso.FetchResult
import com.julesmeister.orbitandchill.data.turso.SyncResult
import com.julesmeister.orbitandchill.data.turso.TursoHttpClient

/**
 * Remote data source for Person cloud operations via Turso.
 */
class PersonRemoteRepository(private val tursoClient: TursoHttpClient? = null) {

    val isConfigured: Boolean
        get() = tursoClient != null

    suspend fun syncPersons(userId: String, persons: List<Person>): SyncResult {
        val client = tursoClient
            ?: return SyncResult(success = false, error = "Turso client not configured")
        return client.syncPersons(userId, persons)
    }

    suspend fun deletePersons(userId: String, personIds: List<String>): SyncResult {
        val client = tursoClient
            ?: return SyncResult(success = false, error = "Turso client not configured")
        return client.deletePersons(userId, personIds)
    }

    suspend fun fetchPersons(userId: String): FetchResult {
        val client = tursoClient
            ?: return FetchResult(success = false, error = "Turso client not configured")
        return client.fetchPersons(userId)
    }
}
