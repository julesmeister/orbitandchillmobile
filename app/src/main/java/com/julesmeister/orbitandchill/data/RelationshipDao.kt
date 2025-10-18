package com.julesmeister.orbitandchill.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface RelationshipDao {
    @Query("SELECT * FROM relationships WHERE id = :id")
    suspend fun getRelationshipById(id: String): Relationship?

    @Query("SELECT * FROM relationships WHERE (person1Id = :person1Id AND person2Id = :person2Id) OR (person1Id = :person2Id AND person2Id = :person1Id)")
    suspend fun getRelationshipByPersons(person1Id: String, person2Id: String): Relationship?

    @Query("SELECT * FROM relationships WHERE (person1Id = :person1Id AND person2Id = :person2Id) OR (person1Id = :person2Id AND person2Id = :person1Id)")
    fun getRelationshipByPersonsFlow(person1Id: String, person2Id: String): Flow<Relationship?>

    @Query("SELECT * FROM relationships")
    fun getAllRelationships(): Flow<List<Relationship>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRelationship(relationship: Relationship)

    @Update
    suspend fun updateRelationship(relationship: Relationship)

    @Delete
    suspend fun deleteRelationship(relationship: Relationship)
}
