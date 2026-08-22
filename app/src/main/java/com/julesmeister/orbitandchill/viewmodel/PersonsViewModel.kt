package com.julesmeister.orbitandchill.viewmodel

import android.app.Application
import android.content.Context
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.AppDatabase
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.SyncLogEntry
import com.julesmeister.orbitandchill.data.SyncLogManager
import com.julesmeister.orbitandchill.data.SyncStatus
import com.julesmeister.orbitandchill.data.SyncType
import com.julesmeister.orbitandchill.data.turso.TursoHttpClient
import com.julesmeister.orbitandchill.repository.PersonLocalRepository
import com.julesmeister.orbitandchill.repository.PersonSyncRepository
import com.julesmeister.orbitandchill.service.backup.PersonBackupManager
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed class SyncState {
    object Idle : SyncState()
    object Syncing : SyncState()
    object Synced : SyncState()
    data class Success(val syncedCount: Int) : SyncState()
    data class Error(val message: String) : SyncState()
}

class PersonsViewModel(application: Application) : AndroidViewModel(application) {
    private val localRepository: PersonLocalRepository
    private val repository: PersonSyncRepository
    private val backupManager: PersonBackupManager
    val persons: StateFlow<List<Person>>

    private val _syncState = MutableStateFlow<SyncState>(SyncState.Idle)
    val syncState: StateFlow<SyncState> = _syncState.asStateFlow()

    private var syncUserId: String? = null
    private var isPremium: Boolean = false
    private var autoSyncJob: Job? = null
    private var lastAutoSyncTime: Long = 0L
    private var pendingChangeCount: Int = 0

    init {
        val personDao = AppDatabase.getDatabase(application).personDao()
        localRepository = PersonLocalRepository(personDao)
        repository = PersonSyncRepository(
            personDao = personDao,
            tursoClient = TursoHttpClient()
        )
        backupManager = PersonBackupManager(localRepository)
        persons = repository.allPersons.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
        if (UserPreferences.isCloudSynced(application)) {
            _syncState.value = SyncState.Synced
        }

        viewModelScope.launch {
            repository.deduplicatePersons()
        }
    }

    fun setSyncConfig(userId: String?, isPremium: Boolean) {
        this.syncUserId = userId
        this.isPremium = isPremium
        if (userId == null || !isPremium) {
            _syncState.value = SyncState.Idle
            lastAutoSyncTime = 0L
        } else {
            val app = getApplication<android.app.Application>()
            if (UserPreferences.isCloudSynced(app)) {
                _syncState.value = SyncState.Synced
                if (pendingChangeCount > 0) {
                    scheduleAutoSync(initialDelay = 2000L)
                }
            } else {
                scheduleAutoSync(initialDelay = 500L)
            }
        }
    }

    private fun scheduleAutoSync(initialDelay: Long = 2000L) {
        val userId = syncUserId ?: return
        if (!isPremium) return
        val now = System.currentTimeMillis()
        val minInterval = 30_000L
        val timeSinceLastSync = now - lastAutoSyncTime

        autoSyncJob?.cancel()
        val effectiveDelay = if (timeSinceLastSync < minInterval) {
            minInterval - timeSinceLastSync
        } else {
            initialDelay
        }

        autoSyncJob = viewModelScope.launch {
            delay(effectiveDelay)
            performSyncInternal(userId)
        }
    }

    fun addPerson(person: Person) {
        viewModelScope.launch {
            repository.insertPerson(person)
            pendingChangeCount++
            scheduleAutoSync()
        }
    }

    fun updatePerson(person: Person) {
        viewModelScope.launch {
            repository.updatePerson(person)
            pendingChangeCount++
            scheduleAutoSync()
        }
    }

    fun removePerson(person: Person) {
        viewModelScope.launch {
            repository.deletePerson(person)
            pendingChangeCount++
            scheduleAutoSync()
        }
    }

    fun removePersonById(personId: String) {
        viewModelScope.launch {
            repository.deletePersonById(personId)
            pendingChangeCount++
            scheduleAutoSync()
        }
    }

    fun performSync(userId: String) {
        viewModelScope.launch {
            lastAutoSyncTime = System.currentTimeMillis()
            pendingChangeCount = 0
            performSyncInternal(userId, manual = true)
        }
    }

    fun pullToRefresh(): Boolean {
        val userId = syncUserId
        if (userId == null || !isPremium) return false
        viewModelScope.launch {
            lastAutoSyncTime = System.currentTimeMillis()
            pendingChangeCount = 0
            performSyncInternal(userId, manual = true)
        }
        return true
    }

    private suspend fun performSyncInternal(userId: String, manual: Boolean = false) {
        val startTime = System.currentTimeMillis()
        val syncType = if (manual) SyncType.MANUAL else SyncType.AUTO_PUSH
        _syncState.value = SyncState.Syncing
        val result = repository.fullSync(userId)
        val duration = System.currentTimeMillis() - startTime
        val context = getApplication<android.app.Application>()

        if (result.success) {
            // Remove any duplicates created by cloud merge (same name + date + time)
            repository.deduplicatePersons()

            UserPreferences.setCloudSynced(context, true)
            lastAutoSyncTime = System.currentTimeMillis()
            pendingChangeCount = 0
            if (manual) {
                _syncState.value = SyncState.Success(result.syncedCount)
                delay(3000)
            }
            _syncState.value = SyncState.Synced
            SyncLogManager.addLog(context, SyncLogEntry(
                id = java.util.UUID.randomUUID().toString(),
                timestamp = System.currentTimeMillis(),
                type = syncType,
                status = SyncStatus.SUCCESS,
                syncedCount = result.syncedCount,
                deletedCount = result.deletedCount,
                durationMs = duration
            ))
        } else {
            val errorMsg = result.error ?: "Unknown error"
            _syncState.value = SyncState.Error(errorMsg)
            SyncLogManager.addLog(context, SyncLogEntry(
                id = java.util.UUID.randomUUID().toString(),
                timestamp = System.currentTimeMillis(),
                type = syncType,
                status = SyncStatus.FAILED,
                errorMessage = errorMsg,
                durationMs = duration
            ))
        }
    }

    /**
     * Export persons to a timestamped JSON file in the Downloads folder.
     */
    fun exportPersons(context: Context) {
        viewModelScope.launch {
            backupManager.exportToDownloads(context, persons.value)
            pendingChangeCount++
            scheduleAutoSync()
        }
    }

    /**
     * Import persons from a JSON file selected via the Storage Access Framework.
     */
    fun importPersonsFromUri(context: Context, uri: Uri) {
        viewModelScope.launch {
            backupManager.importFromUri(context, uri)
            pendingChangeCount++
            scheduleAutoSync()
        }
    }

    /**
     * Import persons from the most recent export file in the Downloads folder.
     */
    fun importPersons(context: Context) {
        viewModelScope.launch {
            backupManager.importFromDownloads(context)
            pendingChangeCount++
            scheduleAutoSync()
        }
    }
}
