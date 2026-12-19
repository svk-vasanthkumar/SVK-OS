package com.example.svkos.ui.theme

import androidx.compose.ui.graphics.Color

// SVK OS — Official Orange Cyber Palette
val CyberOrange = Color(0xFFFF7626)
val BrightAmber = Color(0xFFFF9B45)

val DeepBlack = Color(0xFF090909)
val Graphite = Color(0xFF171717)
val DarkSurface = Color(0xFF111111)
val SteelGrey = Color(0xFF777777)

val PrimaryText = Color(0xFFFFFFFF)
val SecondaryText = Color(0xFFA7A7A7)

// Secondary Accent Options
val CyberCyan = Color(0xFF00E5FF)
val ElectricPurple = Color(0xFFD0BCFF)
val NeonGreen = Color(0xFFB7FF45)
val NeonOrange = BrightAmber

// Legacy compatibility aliases
val DarkBackground = DeepBlack
val LightBackground = Color(0xFFF3F5F2)
val DarkCardColor = DarkSurface
val LightCardColor = Color(0xFFFFFFFF)
val DarkPrimaryText = PrimaryText
val LightPrimaryText = Color(0xFF151A16)
val SecondaryTextDark = SecondaryText
val SecondaryTextLight = SteelGrey

fun parseAccentColor(hex: String): Color {
    return when (hex.uppercase()) {
        "FF7626" -> CyberOrange
        "FF9B45" -> BrightAmber
        "00E5FF" -> CyberCyan
        "D0BCFF" -> ElectricPurple
        "B7FF45" -> NeonGreen
        else -> CyberOrange
    }
}
