package com.example.svkos.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.svkos.data.SettingsRepository
import com.example.svkos.launcher.AppDrawerScreen
import com.example.svkos.ui.components.SVKBottomNavigation
import com.example.svkos.ui.screens.*
import com.example.svkos.ui.theme.*

@Composable
fun AppNavigation() {
    val context = LocalContext.current
    val repository = remember { SettingsRepository(context) }

    var isDark by remember { mutableStateOf(repository.isDarkMode) }
    var accentHex by remember { mutableStateOf(repository.accentColorHex) }
    var greeting by remember { mutableStateOf(repository.userGreeting) }
    var use24HourClock by remember { mutableStateOf(repository.use24HourClock) }

    var gridDensity by remember { mutableStateOf(repository.gridDensity) }
    var iconScale by remember { mutableFloatStateOf(repository.iconScale) }
    var showLabels by remember { mutableStateOf(repository.showIconLabels) }
    var animationPreset by remember { mutableStateOf(repository.animationPreset) }
    var currentProfile by remember { mutableStateOf(repository.currentProfileName) }

    val accentColor = remember(accentHex) { parseAccentColor(accentHex) }
    val background = if (isDark) DeepBlack else LightBackground
    val cardColor = if (isDark) DarkSurface else LightCardColor
    val primaryText = if (isDark) PrimaryText else LightPrimaryText
    val secondary = if (isDark) SecondaryText else SteelGrey

    var selectedTab by remember { mutableIntStateOf(0) }

    SVKOSTheme(darkTheme = isDark, accentColor = accentColor) {
        Scaffold(
            containerColor = background,
            bottomBar = {
                SVKBottomNavigation(
                    selectedTab = selectedTab,
                    onTabSelected = { selectedTab = it },
                    containerColor = cardColor,
                    secondaryColor = secondary,
                    accentColor = accentColor
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(background)
                    .padding(padding)
            ) {
                when (selectedTab) {
                    0 -> HomeScreen(
                        background = background,
                        cardColor = cardColor,
                        primaryText = primaryText,
                        secondary = secondary,
                        accentColor = accentColor,
                        userGreeting = greeting,
                        use24HourClock = use24HourClock
                    )
                    1 -> ControlStudioScreen(
                        background = background,
                        cardColor = cardColor,
                        primaryText = primaryText,
                        secondary = secondary,
                        accentColor = accentColor,
                        isDark = isDark,
                        gridDensity = gridDensity,
                        iconScale = iconScale,
                        showLabels = showLabels,
                        animationPreset = animationPreset,
                        currentProfile = currentProfile,
                        onAccentChange = { hex ->
                            accentHex = hex
                            repository.accentColorHex = hex
                        },
                        onThemeChange = { dark ->
                            isDark = dark
                            repository.isDarkMode = dark
                        },
                        onGridDensityChange = { density ->
                            gridDensity = density
                            repository.gridDensity = density
                        },
                        onIconScaleChange = { scale ->
                            iconScale = scale
                            repository.iconScale = scale
                        },
                        onShowLabelsChange = { show ->
                            showLabels = show
                            repository.showIconLabels = show
                        },
                        onAnimationPresetChange = { preset ->
                            animationPreset = preset
                            repository.animationPreset = preset
                        },
                        onApplyProfile = { profile ->
                            currentProfile = profile.name
                            repository.currentProfileName = profile.name

                            accentHex = profile.hexAccent
                            repository.accentColorHex = profile.hexAccent

                            isDark = profile.isDark
                            repository.isDarkMode = profile.isDark

                            gridDensity = profile.gridDensity
                            repository.gridDensity = profile.gridDensity

                            animationPreset = profile.animPreset
                            repository.animationPreset = profile.animPreset
                        }
                    )
                    2 -> AppDrawerScreen(
                        background = background,
                        cardColor = cardColor,
                        primaryText = primaryText,
                        secondary = secondary,
                        accentColor = accentColor,
                        gridDensity = gridDensity,
                        iconScale = iconScale,
                        showLabels = showLabels
                    )
                    3 -> SystemScreen(
                        background = background,
                        cardColor = cardColor,
                        primaryText = primaryText,
                        secondary = secondary
                    )
                    4 -> SecurityScreen(
                        background = background,
                        cardColor = cardColor,
                        primaryText = primaryText,
                        secondary = secondary,
                        accentColor = accentColor
                    )
                    5 -> SettingsScreen(
                        background = background,
                        cardColor = cardColor,
                        primaryText = primaryText,
                        secondary = secondary,
                        accentColor = accentColor
                    )
                }
            }
        }
    }
}
