package com.heat.care.admin.feature.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun signIn(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = AuthUiState(
                errorMessage = "Please enter your email and password."
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            val result = repository.signIn(email, password)

            _uiState.value = result.fold(
                onSuccess = {
                    AuthUiState(isLoggedIn = true)
                },
                onFailure = { error ->
                    val message = when {
                        error.message?.contains(
                            "invalid login credentials",
                            ignoreCase = true
                        ) == true ->
                            "Incorrect email or password."

                        error.message?.contains(
                            "network",
                            ignoreCase = true
                        ) == true ->
                            "Network error. Please check your internet connection."

                        else ->
                            "Unable to sign in. Please try again."
                    }

                    AuthUiState(
                        errorMessage = message
                    )
                }
            )
        }
    }

    fun signOut() {
        viewModelScope.launch {
            repository.signOut()
            _uiState.value = AuthUiState()
        }
    }
}