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
import com.julesmeister.orbitandchill.repository.PersonRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class PersonsViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: PersonRepository
    val persons: StateFlow<List<Person>>

    init {
        val personDao = AppDatabase.getDatabase(application).personDao()
        repository = PersonRepository(personDao)
        persons = repository.allPersons.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun addPerson(person: Person) {
        viewModelScope.launch {
            repository.insertPerson(person)
        }
    }

    fun updatePerson(person: Person) {
        viewModelScope.launch {
            repository.updatePerson(person)
        }
    }

    fun removePerson(person: Person) {
        viewModelScope.launch {
            repository.deletePerson(person)
        }
    }

    fun removePersonById(personId: String) {
        viewModelScope.launch {
            repository.deletePersonById(personId)
        }
    }

    /**
     * Export persons to JSON file in Downloads folder
     */
    fun exportPersons(context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                // Create Gson with LocalDateTime adapter
                val gson = GsonBuilder()
                    .registerTypeAdapter(LocalDateTime::class.java, JsonSerializer<LocalDateTime> { src, _, _ ->
                        com.google.gson.JsonPrimitive(src.toString())
                    })
                    .registerTypeAdapter(LocalDateTime::class.java, JsonDeserializer { json, _, _ ->
                        LocalDateTime.parse(json.asString)
                    })
                    .setPrettyPrinting()
                    .create()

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
                val gson = GsonBuilder()
                    .registerTypeAdapter(LocalDateTime::class.java, JsonSerializer<LocalDateTime> { src, _, _ ->
                        com.google.gson.JsonPrimitive(src.toString())
                    })
                    .registerTypeAdapter(LocalDateTime::class.java, JsonDeserializer { json, _, _ ->
                        LocalDateTime.parse(json.asString)
                    })
                    .create()

                val type = object : TypeToken<List<Person>>() {}.type
                val importedPersons: List<Person> = gson.fromJson(json, type)

                // Insert all persons (skip duplicates based on name+birthDateTime)
                var imported = 0
                var skipped = 0
                importedPersons.forEach { person ->
                    val exists = persons.value.any {
                        it.name == person.name && it.birthDateTime == person.birthDateTime
                    }
                    if (!exists) {
                        // Generate new UUID for imported person
                        val newId = java.util.UUID.randomUUID().toString()
                        repository.insertPerson(person.copy(id = newId))
                        imported++
                    } else {
                        skipped++
                    }
                }

                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        context,
                        "Imported $imported persons (skipped $skipped duplicates)",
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
                val gson = GsonBuilder()
                    .registerTypeAdapter(LocalDateTime::class.java, JsonSerializer<LocalDateTime> { src, _, _ ->
                        com.google.gson.JsonPrimitive(src.toString())
                    })
                    .registerTypeAdapter(LocalDateTime::class.java, JsonDeserializer { json, _, _ ->
                        LocalDateTime.parse(json.asString)
                    })
                    .create()

                val type = object : TypeToken<List<Person>>() {}.type
                val importedPersons: List<Person> = gson.fromJson(json, type)

                // Insert all persons (skip duplicates based on name+birthDateTime)
                var imported = 0
                var skipped = 0
                importedPersons.forEach { person ->
                    val exists = persons.value.any {
                        it.name == person.name && it.birthDateTime == person.birthDateTime
                    }
                    if (!exists) {
                        // Generate new UUID for imported person
                        val newId = java.util.UUID.randomUUID().toString()
                        repository.insertPerson(person.copy(id = newId))
                        imported++
                    } else {
                        skipped++
                    }
                }

                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        context,
                        "Imported $imported persons (skipped $skipped duplicates) from ${file.name}",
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
