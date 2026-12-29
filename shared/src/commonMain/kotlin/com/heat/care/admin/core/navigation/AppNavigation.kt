
package com.heat.care.admin.core.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.heat.care.admin.feature.auth.AuthViewModel
import com.heat.care.admin.feature.auth.LoginScreen
import com.heat.care.admin.feature.dashboard.DashboardScreen
import com.heat.care.admin.feature.patients.AddPatientScreen
import com.heat.care.admin.feature.patients.PatientViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val authViewModel = remember { AuthViewModel() }
    val patientViewModel = remember { PatientViewModel() }

    val uiState by authViewModel.uiState.collectAsState()
    val patientUiState by patientViewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isLoggedIn) {
        if (uiState.isLoggedIn) {
            navController.navigate(Routes.DASHBOARD) {
                popUpTo(Routes.LOGIN) {
                    inclusive = true
                }
                launchSingleTop = true
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {

        composable(Routes.LOGIN) {
            LoginScreen(
                onSignIn = { email, password ->
                    authViewModel.signIn(email, password)
                },
                isLoading = uiState.isLoading,
                supabaseError = uiState.errorMessage
            )
        }

        composable(Routes.DASHBOARD) {
            DashboardScreen(
                onAddPatient = {
                    navController.navigate(Routes.ADD_PATIENT)
                },
                onLogout = {
                    authViewModel.signOut()

                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.DASHBOARD) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Routes.ADD_PATIENT) {

            LaunchedEffect(Unit) {
                patientViewModel.clearMessages()
            }

            LaunchedEffect(patientUiState.successMessage) {
                if (patientUiState.successMessage != null) {
                    kotlinx.coroutines.delay(1500)

                    navController.popBackStack(
                        Routes.DASHBOARD,
                        inclusive = false
                    )
                }
            }

            AddPatientScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSave = { patient ->
                    patientViewModel.invitePatient(patient)
                },
                isSaving = patientUiState.isLoading,
                registrationError = patientUiState.errorMessage,
                registrationSuccess = patientUiState.successMessage
            )
        }
    }
}
