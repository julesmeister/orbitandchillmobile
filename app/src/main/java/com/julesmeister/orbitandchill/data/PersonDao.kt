package com.julesmeister.orbitandchill.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonDao {
    @Query("SELECT * FROM persons ORDER BY name ASC")
    fun getAllPersons(): Flow<List<Person>>

    @Query("SELECT * FROM persons WHERE id = :id")
    suspend fun getPersonById(id: String): Person?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPerson(person: Person)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPersons(persons: List<Person>)

    @Query("SELECT * FROM persons WHERE birthDateTime = :birthDateTime")
    suspend fun getPersonsByBirthDateTime(birthDateTime: java.time.LocalDateTime): List<Person>

    @Update
    suspend fun updatePerson(person: Person)

    @Delete
    suspend fun deletePerson(person: Person)

    @Query("DELETE FROM persons WHERE id = :id")
    suspend fun deletePersonById(id: String)

    @Query("DELETE FROM persons WHERE id IN (:ids)")
    suspend fun deletePersonsByIds(ids: List<String>)
}
