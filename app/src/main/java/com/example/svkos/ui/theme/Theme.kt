package com.example.svkos.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun SVKOSTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    accentColor: Color = CyberOrange,
    content: @Composable () -> Unit
) {
    val darkScheme = darkColorScheme(
        primary = accentColor,
        secondary = BrightAmber,
        background = DeepBlack,
        surface = DarkSurface,
        onBackground = PrimaryText,
        onSurface = PrimaryText
    )

    val lightScheme = lightColorScheme(
        primary = accentColor,
        secondary = BrightAmber,
        background = LightBackground,
        surface = LightCardColor,
        onBackground = LightPrimaryText,
        onSurface = LightPrimaryText
    )

    val colorScheme = if (darkTheme) darkScheme else lightScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
