package com.julesmeister.orbitandchill.repository

import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.PersonDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.time.LocalDateTime

/**
 * Repository for Person operations with Turso sync support
 * Works with existing Room database and adds sync capabilities
 */
class PersonSyncRepository(
    private val personDao: PersonDao
) {
    
    // ===== Local Database Operations =====
    
    val allPersons: Flow<List<Person>> = personDao.getAllPersons()
    
    suspend fun getPersonById(id: String): Person? {
        return personDao.getPersonById(id)
    }
    
    suspend fun insertPerson(person: Person): Result<String> {
        return try {
            personDao.insertPerson(person)
            // Mark as pending sync if user is logged in
            markForSync(person.id)
            Result.success(person.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun updatePerson(person: Person): Result<Unit> {
        return try {
            personDao.updatePerson(person)
            // Mark as pending sync
            markForSync(person.id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun deletePerson(person: Person): Result<Unit> {
        return try {
            personDao.deletePerson(person)
            // Mark for deletion sync
            markForDeletionSync(person.id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun deletePersonById(personId: String): Result<Unit> {
        return try {
            personDao.deletePersonById(personId)
            markForDeletionSync(personId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // ===== Sync Operations (for Turso integration) =====
    
    private val pendingSyncIds = mutableSetOf<String>()
    private val pendingDeletionIds = mutableSetOf<String>()
    
    /**
     * Mark a person for sync to Turso
     */
    private fun markForSync(personId: String) {
        pendingSyncIds.add(personId)
    }
    
    /**
     * Mark a person for deletion sync to Turso
     */
    private fun markForDeletionSync(personId: String) {
        pendingDeletionIds.add(personId)
    }
    
    /**
     * Get all persons pending sync
     */
    suspend fun getPendingSyncPersons(): List<Person> {
        return pendingSyncIds.mapNotNull { getPersonById(it) }
    }
    
    /**
     * Get all persons pending deletion sync
     */
    fun getPendingDeletionIds(): Set<String> {
        return pendingDeletionIds.toSet()
    }
    
    /**
     * Mark sync as completed for a person
     */
    fun markSyncCompleted(personId: String) {
        pendingSyncIds.remove(personId)
    }
    
    /**
     * Mark deletion sync as completed
     */
    fun markDeletionSyncCompleted(personId: String) {
        pendingDeletionIds.remove(personId)
    }
    
    /**
     * Sync all pending changes to Turso
     * Call this after successful login
     */
    suspend fun syncToTurso(userId: String): SyncResult {
        return try {
            // Get all pending sync items
            val pendingSync = getPendingSyncPersons()
            val pendingDeletions = getPendingDeletionIds()
            
            // TODO: Implement actual Turso sync here
            // For now, just mark as completed
            pendingSync.forEach { markSyncCompleted(it.id) }
            pendingDeletions.forEach { markDeletionSyncCompleted(it) }
            
            SyncResult(
                success = true,
                syncedCount = pendingSync.size,
                deletedCount = pendingDeletions.size
            )
        } catch (e: Exception) {
            SyncResult(
                success = false,
                error = e.message
            )
        }
    }
    
    /**
     * Pull all persons from Turso for a user
     * Call this after login to get cloud data
     */
    suspend fun pullFromTurso(userId: String): SyncResult {
        return try {
            // TODO: Implement actual Turso pull here
            // For now, return success
            SyncResult(success = true)
        } catch (e: Exception) {
            SyncResult(success = false, error = e.message)
        }
    }
    
    /**
     * Full two-way sync with Turso
     * 1. Push local changes
     * 2. Pull remote changes
     * 3. Resolve conflicts (local wins for now)
     */
    suspend fun fullSync(userId: String): SyncResult {
        return try {
            // First, push local changes
            val pushResult = syncToTurso(userId)
            if (!pushResult.success) {
                return pushResult
            }
            
            // Then, pull remote changes
            val pullResult = pullFromTurso(userId)
            if (!pullResult.success) {
                return pullResult
            }
            
            // Return combined result
            SyncResult(
                success = true,
                syncedCount = pushResult.syncedCount + pullResult.syncedCount,
                deletedCount = pushResult.deletedCount + pullResult.deletedCount
            )
        } catch (e: Exception) {
            SyncResult(success = false, error = e.message)
        }
    }
}

/**
 * Result of a sync operation
 */
data class SyncResult(
    val success: Boolean,
    val syncedCount: Int = 0,
    val deletedCount: Int = 0,
    val error: String? = null
)
