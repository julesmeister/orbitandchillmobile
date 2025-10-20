package com.julesmeister.orbitandchill.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

@Dao
interface HealthForecastDao {
    @Query("SELECT * FROM health_forecasts WHERE personId = :personId ORDER BY startDate ASC")
    fun getForecastsForPerson(personId: String): Flow<List<HealthForecast>>

    @Query("SELECT * FROM health_forecasts WHERE personId = :personId AND startDate >= :fromDate AND endDate <= :toDate ORDER BY startDate ASC")
    fun getForecastsInRange(personId: String, fromDate: LocalDateTime, toDate: LocalDateTime): Flow<List<HealthForecast>>

    @Query("SELECT * FROM health_forecasts WHERE personId = :personId AND severityLevel IN ('High', 'Critical') ORDER BY exactDate ASC")
    fun getCriticalForecasts(personId: String): Flow<List<HealthForecast>>

    @Query("SELECT * FROM health_forecasts WHERE id = :id")
    suspend fun getForecastById(id: Int): HealthForecast?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(forecast: HealthForecast): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(forecasts: List<HealthForecast>)

    @Update
    suspend fun update(forecast: HealthForecast)

    @Delete
    suspend fun delete(forecast: HealthForecast)

    @Query("DELETE FROM health_forecasts WHERE personId = :personId")
    suspend fun deleteAllForPerson(personId: String)

    @Query("DELETE FROM health_forecasts WHERE personId = :personId AND endDate < :beforeDate")
    suspend fun deletePastForecasts(personId: String, beforeDate: LocalDateTime)
}