package com.julesmeister.orbitandchill.service.backup

import android.content.Context
import android.net.Uri
import android.os.Environment
import android.widget.Toast
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.JsonDeserializer
import com.google.gson.JsonSerializer
import com.google.gson.reflect.TypeToken
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.repository.PersonLocalRepository
import com.julesmeister.orbitandchill.repository.duplicateKey
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.UUID

class PersonBackupManager(
    private val localRepository: PersonLocalRepository,
    private val gson: Gson = defaultGson()
) {

    companion object {
        private val FILENAME_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")
        private const val BACKUP_FILENAME_PREFIX = "orbit_and_chill_persons_"
        private const val BACKUP_FILENAME_SUFFIX = ".json"

        fun defaultGson(): Gson {
            return GsonBuilder()
                .registerTypeAdapter(
                    LocalDateTime::class.java,
                    JsonSerializer<LocalDateTime> { src, _, _ ->
                        com.google.gson.JsonPrimitive(src.toString())
                    }
                )
                .registerTypeAdapter(
                    LocalDateTime::class.java,
                    JsonDeserializer { json, _, _ ->
                        LocalDateTime.parse(json.asString)
                    }
                )
                .setPrettyPrinting()
                .create()
        }
    }

    suspend fun exportToDownloads(context: Context, persons: List<Person>): File? {
        return withContext(Dispatchers.IO) {
            try {
                val personsJson = gson.toJson(persons)
                val timestamp = LocalDateTime.now().format(FILENAME_DATE_FORMAT)
                val filename = BACKUP_FILENAME_PREFIX + timestamp + BACKUP_FILENAME_SUFFIX
                val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                val file = File(downloadsDir, filename)
                file.writeText(personsJson)

                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        context,
                        "Exported ${persons.size} persons to Downloads/$filename",
                        Toast.LENGTH_LONG
                    ).show()
                }
                file
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Export failed: ${e.message}", Toast.LENGTH_LONG).show()
                }
                null
            }
        }
    }

    suspend fun importFromJson(context: Context, json: String, sourceName: String? = null): Pair<Int, Int> {
        return withContext(Dispatchers.IO) {
            try {
                val type = object : TypeToken<List<Person>>() {}.type
                val importedPersons: List<Person> = gson.fromJson(json, type)

                val existingKeys = localRepository.allPersons.first()
                    .map { it.duplicateKey() }
                    .toHashSet()

                val toInsert = importedPersons
                    .filter { it.duplicateKey() !in existingKeys }
                    .map { it.copy(id = UUID.randomUUID().toString()) }

                val insertedCount = if (toInsert.isNotEmpty()) {
                    localRepository.insertPersons(toInsert).getOrDefault(0)
                } else {
                    0
                }
                val skippedCount = importedPersons.size - toInsert.size

                val message = if (sourceName != null) {
                    "Imported $insertedCount persons (skipped $skippedCount duplicates) from $sourceName"
                } else {
                    "Imported $insertedCount persons (skipped $skippedCount duplicates)"
                }

                withContext(Dispatchers.Main) {
                    Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                }
                Pair(insertedCount, skippedCount)
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Import failed: ${e.message}", Toast.LENGTH_LONG).show()
                }
                Pair(0, 0)
            }
        }
    }

    suspend fun importFromUri(context: Context, uri: Uri): Pair<Int, Int> {
        val json = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
        return if (json.isNullOrEmpty()) {
            withContext(Dispatchers.Main) {
                Toast.makeText(context, "Failed to read file", Toast.LENGTH_LONG).show()
            }
            Pair(0, 0)
        } else {
            importFromJson(context, json)
        }
    }

    suspend fun importFromDownloads(context: Context): Pair<Int, Int> {
        return withContext(Dispatchers.IO) {
            try {
                val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                val file = downloadsDir.listFiles { _, name ->
                    name.startsWith(BACKUP_FILENAME_PREFIX) && name.endsWith(BACKUP_FILENAME_SUFFIX)
                }?.sortedByDescending { it.lastModified() }?.firstOrNull()

                if (file == null) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, "No export files found in Downloads", Toast.LENGTH_LONG).show()
                    }
                    return@withContext Pair(0, 0)
                }

                importFromJson(context, file.readText(), file.name)
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Import failed: ${e.message}", Toast.LENGTH_LONG).show()
                }
                Pair(0, 0)
            }
        }
    }
}
