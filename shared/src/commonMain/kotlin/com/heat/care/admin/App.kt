package com.heat.care.admin

import androidx.compose.runtime.*
import com.heat.care.admin.feature.auth.*
import com.heat.care.admin.core.theme.*

@Composable
fun App() {
    HeatGuardTheme {
        LoginScreen()
    }
}