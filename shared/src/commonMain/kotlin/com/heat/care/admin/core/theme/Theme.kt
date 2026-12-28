package com.heat.care.admin.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val HeatGuardColorScheme = lightColorScheme(
    primary = HeatPrimary,
    onPrimary = HeatSurface,

    primaryContainer = HeatSurfaceVariant,
    onPrimaryContainer = HeatPrimaryDark,

    secondary = HeatAccent,
    onSecondary = HeatSurface,

    tertiary = HeatWarning,
    onTertiary = HeatTextPrimary,

    background = HeatBackground,
    onBackground = HeatTextPrimary,

    surface = HeatSurface,
    onSurface = HeatTextPrimary,

    surfaceVariant = HeatSurfaceVariant,
    onSurfaceVariant = HeatTextSecondary,

    outline = HeatBorder,

    error = HeatError,
    onError = HeatSurface
)

@Composable
fun HeatGuardTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = HeatGuardColorScheme,
        content = content
    )
}
