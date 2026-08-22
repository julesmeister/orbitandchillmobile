package com.julesmeister.orbitandchill.repository

import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.PersonDao
import com.julesmeister.orbitandchill.data.turso.TursoHttpClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

/**
 * Orchestrator for Person operations with Turso sync support.
 * Delegates local persistence to [PersonLocalRepository] and cloud calls to
 * [PersonRemoteRepository]. Tracks pending sync and deletion state in memory.
 */
class PersonSyncRepository(
    private val localRepository: PersonLocalRepository,
    private val remoteRepository: PersonRemoteRepository
) {

    /**
     * Convenience constructor that matches the previous signature so existing
     * call sites (e.g. ViewModel) do not need to change.
     */
    constructor(personDao: PersonDao, tursoClient: TursoHttpClient? = null) : this(
        PersonLocalRepository(personDao),
        PersonRemoteRepository(tursoClient)
    )

    val allPersons: Flow<List<Person>> = localRepository.allPersons

    suspend fun getPersonById(id: String): Person? {
        return localRepository.getPersonById(id)
    }

    suspend fun insertPerson(person: Person, userId: String? = null): Result<String> {
        return localRepository.insertPerson(person).also { result ->
            if (result.isSuccess && userId != null) {
                markForSync(person.id)
            }
        }
    }

    suspend fun insertPersons(persons: List<Person>, userId: String? = null): Result<Int> {
        return localRepository.insertPersons(persons).also { result ->
            if (result.isSuccess && userId != null) {
                persons.forEach { markForSync(it.id) }
            }
        }
    }

    suspend fun updatePerson(person: Person): Result<Unit> {
        return localRepository.updatePerson(person).also { result ->
            if (result.isSuccess) {
                markForSync(person.id)
            }
        }
    }

    suspend fun deletePerson(person: Person): Result<Unit> {
        return localRepository.deletePerson(person).also { result ->
            if (result.isSuccess) {
                markForDeletionSync(person.id)
            }
        }
    }

    suspend fun deletePersonById(personId: String): Result<Unit> {
        return localRepository.deletePersonById(personId).also { result ->
            if (result.isSuccess) {
                markForDeletionSync(personId)
            }
        }
    }

    suspend fun deduplicatePersons(): Int {
        return localRepository.deduplicatePersons()
    }

    private val pendingSyncIds = mutableSetOf<String>()
    private val pendingDeletionIds = mutableSetOf<String>()

    private fun markForSync(personId: String) {
        pendingSyncIds.add(personId)
    }

    private fun markForDeletionSync(personId: String) {
        pendingDeletionIds.add(personId)
    }

    suspend fun getPendingSyncPersons(): List<Person> {
        return pendingSyncIds.mapNotNull { getPersonById(it) }
    }

    fun getPendingDeletionIds(): Set<String> {
        return pendingDeletionIds.toSet()
    }

    fun markSyncCompleted(personId: String) {
        pendingSyncIds.remove(personId)
    }

    fun markDeletionSyncCompleted(personId: String) {
        pendingDeletionIds.remove(personId)
    }

    suspend fun syncToTurso(userId: String): SyncResult {
        if (!remoteRepository.isConfigured) {
            return SyncResult(success = false, error = "Turso client not configured")
        }

        return try {
            val allPersons = allPersons.first()
            val pendingDeletions = getPendingDeletionIds()

            val tursoResult = remoteRepository.syncPersons(userId, allPersons)

            var deletedCount = 0
            if (pendingDeletions.isNotEmpty()) {
                val deleteResult = remoteRepository.deletePersons(userId, pendingDeletions.toList())
                if (deleteResult.success) {
                    pendingDeletions.forEach { markDeletionSyncCompleted(it) }
                    deletedCount = deleteResult.deletedCount
                }
            }

            if (tursoResult.success) {
                pendingSyncIds.clear()
                SyncResult(
                    success = true,
                    syncedCount = tursoResult.syncedCount,
                    deletedCount = deletedCount
                )
            } else {
                SyncResult(
                    success = false,
                    error = tursoResult.error ?: "Unknown error during sync"
                )
            }
        } catch (e: Exception) {
            SyncResult(success = false, error = e.message)
        }
    }

    suspend fun pullFromTurso(userId: String): SyncResult {
        if (!remoteRepository.isConfigured) {
            return SyncResult(success = false, error = "Turso client not configured")
        }

        return try {
            val fetchResult = remoteRepository.fetchPersons(userId)

            if (fetchResult.success) {
                fetchResult.persons.forEach { person ->
                    val existingPerson = getPersonById(person.id)
                    if (existingPerson == null) {
                        localRepository.insertPerson(person)
                    } else {
                        localRepository.updatePerson(person)
                    }
                }

                val duplicatesRemoved = deduplicatePersons()

                SyncResult(
                    success = true,
                    syncedCount = fetchResult.persons.size,
                    deletedCount = duplicatesRemoved
                )
            } else {
                SyncResult(
                    success = false,
                    error = fetchResult.error ?: "Unknown error during fetch"
                )
            }
        } catch (e: Exception) {
            SyncResult(success = false, error = e.message)
        }
    }

    suspend fun fullSync(userId: String): SyncResult {
        return try {
            val pushResult = syncToTurso(userId)
            if (!pushResult.success) {
                return pushResult
            }

            val pullResult = pullFromTurso(userId)
            if (!pullResult.success) {
                return pullResult
            }

            val localDuplicatesRemoved = deduplicatePersons()

            SyncResult(
                success = true,
                syncedCount = pushResult.syncedCount + pullResult.syncedCount,
                deletedCount = pushResult.deletedCount + pullResult.deletedCount + localDuplicatesRemoved
            )
        } catch (e: Exception) {
            SyncResult(success = false, error = e.message)
        }
    }
}

data class SyncResult(
    val success: Boolean,
    val syncedCount: Int = 0,
    val deletedCount: Int = 0,
    val error: String? = null
)
