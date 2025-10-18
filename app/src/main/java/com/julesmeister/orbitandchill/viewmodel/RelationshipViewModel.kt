package com.julesmeister.orbitandchill.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.AppDatabase
import com.julesmeister.orbitandchill.data.Relationship
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime

class RelationshipViewModel(application: Application) : AndroidViewModel(application) {
    private val relationshipDao = AppDatabase.getDatabase(application).relationshipDao()

    private val _currentRelationship = MutableStateFlow<Relationship?>(null)
    val currentRelationship: StateFlow<Relationship?> = _currentRelationship

    fun loadRelationship(person1Id: String, person2Id: String) {
        viewModelScope.launch {
            _currentRelationship.value = relationshipDao.getRelationshipByPersons(person1Id, person2Id)
        }
    }

    fun saveRelationship(
        person1Id: String,
        person2Id: String,
        meetingDateTime: LocalDateTime?,
        meetingPlace: String?,
        meetingLatitude: Double?,
        meetingLongitude: Double?,
        meetingTimezone: String?,
        notes: String? = null
    ) {
        viewModelScope.launch {
            val relationshipId = "${person1Id}-${person2Id}"
            val relationship = Relationship(
                id = relationshipId,
                person1Id = person1Id,
                person2Id = person2Id,
                meetingDateTime = meetingDateTime,
                meetingPlace = meetingPlace,
                meetingLatitude = meetingLatitude,
                meetingLongitude = meetingLongitude,
                meetingTimezone = meetingTimezone,
                notes = notes,
                updatedAt = System.currentTimeMillis()
            )
            relationshipDao.insertRelationship(relationship)
            _currentRelationship.value = relationship
        }
    }
}
