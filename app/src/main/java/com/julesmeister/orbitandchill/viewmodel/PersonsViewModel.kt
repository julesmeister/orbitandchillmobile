package com.julesmeister.orbitandchill.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.AppDatabase
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.repository.PersonRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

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
}
