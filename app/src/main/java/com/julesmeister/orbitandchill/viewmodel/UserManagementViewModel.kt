package com.julesmeister.orbitandchill.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.model.User
import com.julesmeister.orbitandchill.data.model.UserRole
import com.julesmeister.orbitandchill.data.repository.UserRepository
import com.julesmeister.orbitandchill.data.repository.UserRepositoryLocal
import com.julesmeister.orbitandchill.data.repository.UserRepositoryTurso
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.temporal.ChronoUnit

sealed class UserManagementUiState {
    object Loading : UserManagementUiState()
    data class Success(val users: List<User>) : UserManagementUiState()
    data class Error(val message: String) : UserManagementUiState()
}

class UserManagementViewModel : ViewModel() {
    private val userRepository: UserRepository = UserRepositoryTurso(com.julesmeister.orbitandchill.data.turso.TursoHttpClient())

    private val _users = MutableStateFlow<List<User>>(emptyList())
    private val _searchQuery = MutableStateFlow("")
    private val _isLoading = MutableStateFlow(true)
    private val _error = MutableStateFlow<String?>(null)
    private val _currentUser = MutableStateFlow<User?>(null)

    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    val uiState: StateFlow<UserManagementUiState> = combine(_users, _searchQuery, _isLoading, _error) { users, query, loading, error ->
        when {
            error != null -> UserManagementUiState.Error(error)
            loading -> UserManagementUiState.Loading
            else -> {
                val filtered = if (query.isBlank()) users
                else users.filter { 
                    it.displayName.contains(query, ignoreCase = true) || 
                    it.email.contains(query, ignoreCase = true) 
                }
                UserManagementUiState.Success(filtered)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserManagementUiState.Loading)

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            userRepository.getAllUsers().onSuccess { users ->
                _users.value = users
                _isLoading.value = false
            }.onFailure { e ->
                _error.value = e.message ?: "Failed to load users"
                _isLoading.value = false
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateUserRole(userId: String, newRole: UserRole) {
        viewModelScope.launch {
            userRepository.updateUserRole(userId, newRole).onSuccess {
                loadUsers()
            }
        }
    }

    fun toggleUserActiveStatus(userId: String, currentStatus: Boolean) {
        viewModelScope.launch {
            userRepository.setUserActiveStatus(userId, !currentStatus).onSuccess {
                loadUsers()
            }
        }
    }

    fun grantPremium(userId: String, days: Long = 30) {
        viewModelScope.launch {
            val expiry = Instant.now().plus(days, ChronoUnit.DAYS)
            userRepository.grantPremium(userId, expiry).onSuccess {
                loadUsers()
            }
        }
    }

    fun revokePremium(userId: String) {
        viewModelScope.launch {
            userRepository.revokePremium(userId).onSuccess {
                loadUsers()
            }
        }
    }
}
