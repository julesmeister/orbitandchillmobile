package com.julesmeister.orbitandchill.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.data.model.User
import com.julesmeister.orbitandchill.data.model.UserRole
import com.julesmeister.orbitandchill.data.model.isAdmin
import com.julesmeister.orbitandchill.data.repository.AuthResult
import com.julesmeister.orbitandchill.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Instant

/**
 * ViewModel for Settings Screen
 * Manages user authentication, preferences, and admin operations
 */
class SettingsViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    // ===== UI State =====
    data class SettingsUiState(
        val isLoading: Boolean = false,
        val currentUser: User? = null,
        val isSignedIn: Boolean = false,
        val isAdmin: Boolean = false,
        val errorMessage: String? = null,
        val successMessage: String? = null,
        // Admin state
        val allUsers: List<User> = emptyList(),
        val isLoadingUsers: Boolean = false
    )

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    // ===== Auth State Management =====

    init {
        observeCurrentUser()
    }

    private fun observeCurrentUser() {
        viewModelScope.launch {
            userRepository.getCurrentUser().collect { user ->
                _uiState.update { state ->
                    state.copy(
                        currentUser = user,
                        isSignedIn = user != null,
                        isAdmin = user?.isAdmin() ?: false
                    )
                }
            }
        }
    }

    // ===== Google Sign-In =====

    /**
     * Sign in with Google credential
     * Call this from Activity after getting Google ID token
     * Triggers sync after successful login
     */
    fun signInWithGoogle(
        idToken: String,
        email: String,
        displayName: String,
        photoUrl: String?
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            userRepository.signInWithGoogle(idToken, email, displayName, photoUrl)
                .onSuccess { user ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = "Welcome, ${user.displayName}!",
                            currentUser = user
                        )
                    }
                    // Trigger sync after successful login
                    syncUserData()
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Sign in failed: ${error.message}"
                        )
                    }
                }
        }
    }

    /**
     * Sync user data with remote (Turso)
     * Called automatically after login
     */
    fun syncUserData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            userRepository.syncUserData()
                .onSuccess {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            successMessage = "Data synced successfully"
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Sync failed: ${error.message}"
                        )
                    }
                }
        }
    }

    /**
     * Sign out current user
     */
    fun signOut() {
        viewModelScope.launch {
            userRepository.signOut()
                .onSuccess {
                    _uiState.update {
                        it.copy(
                            successMessage = "Signed out successfully",
                            currentUser = null,
                            isSignedIn = false,
                            isAdmin = false
                        )
                    }
                }
        }
    }

    // ===== Admin Operations =====

    /**
     * Load all users (Admin only)
     */
    fun loadAllUsers() {
        if (!_uiState.value.isAdmin) {
            _uiState.update { it.copy(errorMessage = "Admin access required") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingUsers = true) }

            userRepository.getAllUsers()
                .onSuccess { users ->
                    _uiState.update {
                        it.copy(
                            allUsers = users,
                            isLoadingUsers = false
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            errorMessage = "Failed to load users: ${error.message}",
                            isLoadingUsers = false
                        )
                    }
                }
        }
    }

    /**
     * Update user role (Admin only)
     */
    fun updateUserRole(userId: String, newRole: UserRole) {
        if (!_uiState.value.isAdmin) return

        viewModelScope.launch {
            userRepository.updateUserRole(userId, newRole)
                .onSuccess {
                    _uiState.update {
                        it.copy(successMessage = "User role updated")
                    }
                    loadAllUsers() // Refresh list
                }
        }
    }

    /**
     * Grant premium to user (Admin only)
     */
    fun grantPremium(userEmail: String, months: Int) {
        if (!_uiState.value.isAdmin) return

        viewModelScope.launch {
            val expiryDate = Instant.now().plusSeconds(months * 30L * 24 * 60 * 60)
            userRepository.grantPremium(userEmail, expiryDate)
                .onSuccess {
                    _uiState.update {
                        it.copy(successMessage = "Premium granted for $months months")
                    }
                    loadAllUsers()
                }
        }
    }

    /**
     * Revoke premium from user (Admin only)
     */
    fun revokePremium(userEmail: String) {
        if (!_uiState.value.isAdmin) return

        viewModelScope.launch {
            userRepository.revokePremium(userEmail)
                .onSuccess {
                    _uiState.update {
                        it.copy(successMessage = "Premium revoked")
                    }
                    loadAllUsers()
                }
        }
    }

    /**
     * Clear any error/success messages
     */
    fun clearMessages() {
        _uiState.update {
            it.copy(errorMessage = null, successMessage = null)
        }
    }
}
