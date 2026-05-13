package com.julesmeister.orbitandchill.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.julesmeister.orbitandchill.data.repository.UserRepository

/**
 * ViewModelFactory for creating ViewModels with dependencies
 * Prepares for dependency injection when Hilt/Koin is added
 */
@Suppress("UNCHECKED_CAST")
class ViewModelFactory(
    private val userRepository: UserRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(SettingsViewModel::class.java) -> {
                SettingsViewModel(userRepository) as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }

    companion object {
        @Volatile
        private var instance: ViewModelFactory? = null

        /**
         * Get singleton instance of ViewModelFactory
         * Replace with proper DI when ready
         */
        fun getInstance(userRepository: UserRepository): ViewModelFactory {
            return instance ?: synchronized(this) {
                instance ?: ViewModelFactory(userRepository).also {
                    instance = it
                }
            }
        }
    }
}
