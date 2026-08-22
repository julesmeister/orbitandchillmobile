package com.julesmeister.orbitandchill.repository

import android.util.Log
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.PersonDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

/**
 * Local data source for Person CRUD operations and local deduplication.
 * All operations are backed by Room via [PersonDao].
 */
class PersonLocalRepository(private val personDao: PersonDao) {

    val allPersons: Flow<List<Person>> = personDao.getAllPersons()

    suspend fun getPersonById(id: String): Person? {
        return personDao.getPersonById(id)
    }

    /**
     * Insert a single person. Fails if a duplicate (same normalized name + birth date/time)
     * already exists locally.
     */
    suspend fun insertPerson(person: Person): Result<String> {
        return try {
            if (hasDuplicate(person)) {
                return Result.failure(
                    Exception("A person with the same name, date, and time already exists")
                )
            }
            personDao.insertPerson(person)
            Result.success(person.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Bulk insert persons, ignoring conflicts. Returns count of newly inserted rows.
     */
    suspend fun insertPersons(persons: List<Person>): Result<Int> {
        return try {
            val before = personDao.getAllPersons().first().size
            personDao.insertPersons(persons)
            val after = personDao.getAllPersons().first().size
            Result.success(after - before)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updatePerson(person: Person): Result<Unit> {
        return try {
            personDao.updatePerson(person)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deletePerson(person: Person): Result<Unit> {
        return try {
            personDao.deletePerson(person)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deletePersonById(personId: String): Result<Unit> {
        return try {
            personDao.deletePersonById(personId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Remove duplicate persons where normalized name + birth date + birth time all match.
     * Keeps the first occurrence and deletes the rest. Returns number deleted.
     */
    suspend fun deduplicatePersons(): Int {
        return try {
            val persons = allPersons.first()
            val seen = mutableSetOf<String>()
            val duplicateIds = mutableListOf<String>()

            persons.forEach { person ->
                val key = person.duplicateKey()
                if (key in seen) {
                    duplicateIds.add(person.id)
                } else {
                    seen.add(key)
                }
            }

            if (duplicateIds.isNotEmpty()) {
                personDao.deletePersonsByIds(duplicateIds)
                Log.d(TAG, "Removed ${duplicateIds.size} duplicate person(s)")
            }
            duplicateIds.size
        } catch (e: Exception) {
            Log.e(TAG, "Failed to deduplicate persons", e)
            0
        }
    }

    /**
     * Check whether a person with the same normalized name and birth date/time already exists.
     */
    private suspend fun hasDuplicate(person: Person): Boolean {
        val normalizedName = person.name.trim().lowercase()
        return personDao.getPersonsByBirthDateTime(person.birthDateTime).any {
            it.name.trim().lowercase() == normalizedName
        }
    }

    private companion object {
        private const val TAG = "PersonLocalRepository"
    }
}

/**
 * Unique key for duplicate detection based on normalized name + birth date/time.
 */
internal fun Person.duplicateKey(): String {
    return "${name.trim().lowercase()}|${birthDateTime}"
}

/**
 * Check if another person is a duplicate of this one (same normalized name + date + time).
 */
internal fun Person.isDuplicateOf(other: Person): Boolean {
    return duplicateKey() == other.duplicateKey()
}
