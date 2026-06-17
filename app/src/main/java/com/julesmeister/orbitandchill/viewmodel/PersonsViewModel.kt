package com.julesmeister.orbitandchill.viewmodel

import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonDeserializer
import com.google.gson.JsonSerializer
import com.google.gson.reflect.TypeToken
import com.julesmeister.orbitandchill.data.AppDatabase
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.PersonDao
import com.julesmeister.orbitandchill.data.SyncLogEntry
import com.julesmeister.orbitandchill.data.SyncLogManager
import com.julesmeister.orbitandchill.data.SyncStatus
import com.julesmeister.orbitandchill.data.SyncType
import com.julesmeister.orbitandchill.data.turso.TursoHttpClient
import com.julesmeister.orbitandchill.repository.PersonSyncRepository
import com.julesmeister.orbitandchill.util.UserPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

sealed class SyncState {
    object Idle : SyncState()
    object Syncing : SyncState()
    object Synced : SyncState()
    data class Success(val syncedCount: Int) : SyncState()
    data class Error(val message: String) : SyncState()
}

class PersonsViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: PersonSyncRepository
    val persons: StateFlow<List<Person>>
    
    private val _syncState = MutableStateFlow<SyncState>(SyncState.Idle)
    val syncState: StateFlow<SyncState> = _syncState.asStateFlow()

    private var syncUserId: String? = null
    private var isPremium: Boolean = false
    private var autoSyncJob: Job? = null
    private var lastAutoSyncTime: Long = 0L
    private var pendingChangeCount: Int = 0

    private val gson: Gson by lazy {
        GsonBuilder()
            .registerTypeAdapter(LocalDateTime::class.java, JsonSerializer<LocalDateTime> { src, _, _ ->
                com.google.gson.JsonPrimitive(src.toString())
            })
            .registerTypeAdapter(LocalDateTime::class.java, JsonDeserializer { json, _, _ ->
                LocalDateTime.parse(json.asString)
            })
            .setPrettyPrinting()
            .create()
    }

    init {
        val personDao = AppDatabase.getDatabase(application).personDao()
        repository = PersonSyncRepository(
            personDao = personDao,
            tursoClient = TursoHttpClient()
        )
        persons = repository.allPersons.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
        if (UserPreferences.isCloudSynced(application)) {
            _syncState.value = SyncState.Synced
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
     * Export persons to JSON file in Downloads folder
     */
    fun exportPersons(context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                // Create Gson with LocalDateTime adapter

                val personsJson = gson.toJson(persons.value)

                // Create filename with timestamp
                val timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"))
                val filename = "orbit_and_chill_persons_$timestamp.json"

                // Save to Downloads folder
                val downloadsDir = android.os.Environment.getExternalStoragePublicDirectory(
                    android.os.Environment.DIRECTORY_DOWNLOADS
                )
                val file = File(downloadsDir, filename)
                file.writeText(personsJson)

                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        context,
                        "Exported ${persons.value.size} persons to Downloads/$filename",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        context,
                        "Export failed: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    /**
     * Import persons from selected JSON file using Uri
     */
    fun importPersonsFromUri(context: Context, uri: Uri) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val json = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }

                if (json.isNullOrEmpty()) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, "Failed to read file", Toast.LENGTH_LONG).show()
                    }
                    return@launch
                }

                // Create Gson with LocalDateTime adapter

                val type = object : TypeToken<List<Person>>() {}.type
                val importedPersons: List<Person> = gson.fromJson(json, type)

                // Build HashSet of existing keys for O(1) duplicate detection
                val existingKeys = persons.value
                    .map { "${it.name}|${it.birthDateTime}" }
                    .toHashSet()

                // Batch: collect non-duplicate persons first
                val toInsert = importedPersons.filter { person ->
                    "${person.name}|${person.birthDateTime}" !in existingKeys
                }
                val skipped = importedPersons.size - toInsert.size

                // Insert all at once
                toInsert.forEach { person ->
                    val newId = java.util.UUID.randomUUID().toString()
                    repository.insertPerson(person.copy(id = newId))
                }

                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        context,
                        "Imported ${toInsert.size} persons (skipped $skipped duplicates)",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        context,
                        "Import failed: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    /**
     * Import persons from JSON file (legacy - searches Downloads folder)
     */
    fun importPersons(context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                // Open file picker
                val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = "application/json"
                }

                // Note: This needs to be handled in the Activity/Fragment
                // For now, we'll try to read from a known file
                val downloadsDir = android.os.Environment.getExternalStoragePublicDirectory(
                    android.os.Environment.DIRECTORY_DOWNLOADS
                )

                // Find most recent export file
                val files = downloadsDir.listFiles { _, name ->
                    name.startsWith("orbit_and_chill_persons_") && name.endsWith(".json")
                }?.sortedByDescending { it.lastModified() }

                if (files.isNullOrEmpty()) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(
                            context,
                            "No export files found in Downloads",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                    return@launch
                }

                val file = files.first()
                val json = file.readText()

                // Create Gson with LocalDateTime adapter

                val type = object : TypeToken<List<Person>>() {}.type
                val importedPersons: List<Person> = gson.fromJson(json, type)

                // Build HashSet of existing keys for O(1) duplicate detection
                val existingKeys = persons.value
                    .map { "${it.name}|${it.birthDateTime}" }
                    .toHashSet()

                val toInsert = importedPersons.filter { person ->
                    "${person.name}|${person.birthDateTime}" !in existingKeys
                }
                val skipped = importedPersons.size - toInsert.size

                toInsert.forEach { person ->
                    val newId = java.util.UUID.randomUUID().toString()
                    repository.insertPerson(person.copy(id = newId))
                }

                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        context,
                        "Imported ${toInsert.size} persons (skipped $skipped duplicates) from ${file.name}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        context,
                        "Import failed: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}
