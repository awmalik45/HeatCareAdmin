package com.heat.care.admin.feature.patients

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PatientRegistrationUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)

class PatientViewModel(
    private val repository: PatientRepository = PatientRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(PatientRegistrationUiState())
    val uiState: StateFlow<PatientRegistrationUiState> =
        _uiState.asStateFlow()

    fun invitePatient(patient: NewPatient) {
        if (_uiState.value.isLoading) return

        _uiState.value = PatientRegistrationUiState(isLoading = true)

        viewModelScope.launch {
            repository.invitePatient(patient).fold(
                onSuccess = {
                    _uiState.value = PatientRegistrationUiState(
                        successMessage = "Patient registered and invitation sent successfully."
                    )
                },
                onFailure = { error ->
                    _uiState.value = PatientRegistrationUiState(
                        errorMessage = error.message
                            ?: "Unable to register patient. Please try again."
                    )
                }
            )
        }
    }

    fun clearMessages() {
        _uiState.value = PatientRegistrationUiState()
    }
}