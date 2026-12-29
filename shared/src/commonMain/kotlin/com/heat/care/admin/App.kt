package com.heat.care.admin

import androidx.compose.runtime.*
import com.heat.care.admin.feature.auth.*
import com.heat.care.admin.core.theme.*
import androidx.compose.runtime.Composable
import com.heat.care.admin.core.navigation.AppNavigation

@Composable
fun App() {
    HeatGuardTheme {
        AppNavigation()
    }
}