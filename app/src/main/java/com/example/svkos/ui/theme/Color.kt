package com.example.svkos.ui.theme

import androidx.compose.ui.graphics.Color

// SVK OS Brand Colors
val NeonGreen = Color(0xFFB7FF45)
val NeonOrange = Color(0xFFFF8A35)
val CyberCyan = Color(0xFF00E5FF)
val ElectricPurple = Color(0xFFD0BCFF)

// Theme Backgrounds & Surfaces
val DarkBackground = Color(0xFF080B0A)
val LightBackground = Color(0xFFF3F5F2)

val DarkCardColor = Color(0xFF111714)
val LightCardColor = Color(0xFFFFFFFF)

val DarkPrimaryText = Color(0xFFFFFFFF)
val LightPrimaryText = Color(0xFF151A16)

val SecondaryTextDark = Color(0xFF8B9690)
val SecondaryTextLight = Color(0xFF657069)

fun parseAccentColor(hex: String): Color {
    return when (hex.uppercase()) {
        "FF8A35" -> NeonOrange
        "00E5FF" -> CyberCyan
        "D0BCFF" -> ElectricPurple
        else -> NeonGreen
    }
}
