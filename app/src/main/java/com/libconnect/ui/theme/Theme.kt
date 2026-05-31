package com.libconnect.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LibConnectColorScheme = lightColorScheme(
    primary        = DeepTeal,
    onPrimary      = White,
    secondary      = MidGreen,
    onSecondary    = White,
    background     = LightSage,
    onBackground   = TextDark,
    surface        = White,
    onSurface      = TextDark,
    surfaceVariant = LightSage,
)

@Composable
fun LibConnectTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LibConnectColorScheme,
        typography  = LibConnectTypography,
        content     = content
    )
}
