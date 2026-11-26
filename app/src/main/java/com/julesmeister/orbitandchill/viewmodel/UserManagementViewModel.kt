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
import com.julesmeister.orbitandchill.auth.UserSession
import com.julesmeister.orbitandchill.OrbitAndChillApplication
import com.julesmeister.orbitandchill.util.UserPreferences
import java.time.Instant
import java.time.temporal.ChronoUnit

data class UserStats(
    val total: Int = 0,
    val active: Int = 0,
    val banned: Int = 0,
    val premium: Int = 0,
    val admins: Int = 0,
    val last7Days: Int = 0,
    val last30Days: Int = 0
)

sealed class UserManagementUiState {
    object Loading : UserManagementUiState()
    data class Success(val users: List<User>) : UserManagementUiState()
    data class Error(val message: String) : UserManagementUiState()
}

data class PremiumActionEvent(
    val message: String,
    val wasGrant: Boolean
)

class UserManagementViewModel : ViewModel() {
    private val userRepository: UserRepository = UserRepositoryTurso(com.julesmeister.orbitandchill.data.turso.TursoHttpClient())

    private val _users = MutableStateFlow<List<User>>(emptyList())
    private val _searchQuery = MutableStateFlow("")
    private val _isLoading = MutableStateFlow(true)
    private val _error = MutableStateFlow<String?>(null)
    private val _currentUser = MutableStateFlow<User?>(null)
    private val _actionError = MutableSharedFlow<String?>(replay = 0, extraBufferCapacity = 1)
    private val _actionSuccess = MutableSharedFlow<PremiumActionEvent?>(replay = 0, extraBufferCapacity = 1)

    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()
    val actionError: SharedFlow<String?> = _actionError.asSharedFlow()
    val actionSuccess: SharedFlow<PremiumActionEvent?> = _actionSuccess.asSharedFlow()

    init {
        // Restore current user from UserSession if repository doesn't have one
        // (UserRepositoryTurso's _sharedCurrentUser is runtime-only and resets on app restart)
        val ctx = OrbitAndChillApplication.appContext
        if (ctx != null && _currentUser.value == null && UserSession.isSignedIn(ctx)) {
            val userId = UserSession.getUserId(ctx) ?: ""
            val email = UserSession.getEmail(ctx) ?: ""
            val displayName = UserSession.getDisplayName(ctx) ?: email
            val photoUrl = UserSession.getPhotoUrl(ctx)
            val isAdmin = email.equals("orbitandchill@gmail.com", ignoreCase = true)
            _currentUser.value = User(
                id = userId,
                email = email,
                displayName = displayName,
                photoUrl = photoUrl,
                role = if (isAdmin) UserRole.SUPER_ADMIN else UserRole.USER,
                isPremium = isAdmin || UserPreferences.isSubscriptionActive(ctx),
                premiumExpiry = null,
                createdAt = Instant.now(),
                lastLoginAt = Instant.now(),
                isActive = true
            )
        }

        viewModelScope.launch {
            userRepository.getCurrentUser().collect { user ->
                _currentUser.value = user
            }
        }
    }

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
            }.onFailure { e ->
                _actionError.tryEmit(e.message ?: "Failed to update role")
            }
        }
    }

    fun toggleUserActiveStatus(userId: String, currentStatus: Boolean) {
        viewModelScope.launch {
            userRepository.setUserActiveStatus(userId, !currentStatus).onSuccess {
                loadUsers()
            }.onFailure { e ->
                _actionError.tryEmit(e.message ?: "Failed to update status")
            }
        }
    }

    fun grantPremium(userId: String, days: Long = 30) {
        viewModelScope.launch {
            val user = _users.value.find { it.id == userId }
                ?: run {
                    _actionError.tryEmit("User no longer in list")
                    return@launch
                }
            val name = user.displayName.ifBlank { user.email }
            val expiry = Instant.now().plus(days, ChronoUnit.DAYS)
            userRepository.grantPremium(user.email, expiry).onSuccess {
                loadUsers()
                _actionSuccess.tryEmit(PremiumActionEvent("Granted $days days of premium to $name", wasGrant = true))
            }.onFailure { e ->
                _actionError.tryEmit(e.message ?: "Failed to grant premium")
            }
        }
    }

    fun revokePremium(userId: String) {
        viewModelScope.launch {
            val user = _users.value.find { it.id == userId }
                ?: run {
                    _actionError.tryEmit("User no longer in list")
                    return@launch
                }
            val name = user.displayName.ifBlank { user.email }
            userRepository.revokePremium(user.email).onSuccess {
                loadUsers()
                _actionSuccess.tryEmit(PremiumActionEvent("Premium revoked from $name", wasGrant = false))
            }.onFailure { e ->
                _actionError.tryEmit(e.message ?: "Failed to revoke premium")
            }
        }
    }

    fun deleteUser(userId: String) {
        viewModelScope.launch {
            userRepository.deleteUser(userId).onSuccess {
                loadUsers()
            }.onFailure { e ->
                _actionError.tryEmit(e.message ?: "Failed to delete user")
            }
        }
    }

    fun getStats(): UserStats {
        val users = _users.value
        val now = Instant.now()
        return UserStats(
            total = users.size,
            active = users.count { it.isActive },
            banned = users.count { !it.isActive },
            premium = users.count { it.isPremium },
            admins = users.count { it.role == UserRole.ADMIN || it.role == UserRole.SUPER_ADMIN },
            last7Days = users.count { it.lastLoginAt?.isAfter(now.minus(7, ChronoUnit.DAYS)) == true },
            last30Days = users.count { it.lastLoginAt?.isAfter(now.minus(30, ChronoUnit.DAYS)) == true }
        )
    }
}
