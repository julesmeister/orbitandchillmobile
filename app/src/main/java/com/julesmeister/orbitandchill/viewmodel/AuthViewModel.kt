package com.julesmeister.orbitandchill.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.julesmeister.orbitandchill.service.AuthService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * UI state for authentication screen
 */
data class AuthUiState(
    val code: String = "",
    val isLoading: Boolean = false,
    val isError: Boolean = false
)

/**
 * ViewModel for authentication with Google Authenticator TOTP
 */
class AuthViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    /**
     * Update the entered code
     */
    fun updateCode(newCode: String) {
        _uiState.value = _uiState.value.copy(
            code = newCode,
            isError = false
        )
    }

    /**
     * Check if user has existing valid session
     */
    fun checkExistingSession(context: Context): Boolean {
        return AuthService.isAuthenticated(context)
    }

    /**
     * Verify the entered TOTP code
     */
    fun verifyCode(context: Context, onResult: (Boolean) -> Unit) {
        val code = _uiState.value.code

        if (code.length != 6) {
            _uiState.value = _uiState.value.copy(isError = true)
            onResult(false)
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, isError = false)

            // Small delay to show loading state
            kotlinx.coroutines.delay(300)

            val isValid = AuthService.verifyCode(code)

            if (isValid) {
                AuthService.saveAuthSession(context)
                _uiState.value = AuthUiState() // Reset state
                onResult(true)
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isError = true,
                    code = "" // Clear invalid code
                )
                onResult(false)
            }
        }
    }

    /**
     * Logout and clear session
     */
    fun logout(context: Context) {
        AuthService.clearAuthSession(context)
        _uiState.value = AuthUiState()
    }
}
