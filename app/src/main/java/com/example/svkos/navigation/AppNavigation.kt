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
import com.example.svkos.ui.screens.HomeScreen
import com.example.svkos.ui.screens.PersonalizationScreen
import com.example.svkos.ui.screens.SecurityScreen
import com.example.svkos.ui.screens.SettingsScreen
import com.example.svkos.ui.screens.SystemScreen
import com.example.svkos.ui.theme.*

@Composable
fun AppNavigation() {
    val context = LocalContext.current
    val repository = remember { SettingsRepository(context) }

    var isDark by remember { mutableStateOf(repository.isDarkMode) }
    var accentHex by remember { mutableStateOf(repository.accentColorHex) }
    var greeting by remember { mutableStateOf(repository.userGreeting) }
    var use24HourClock by remember { mutableStateOf(repository.use24HourClock) }

    val accentColor = remember(accentHex) { parseAccentColor(accentHex) }
    val background = if (isDark) DarkBackground else LightBackground
    val cardColor = if (isDark) DarkCardColor else LightCardColor
    val primaryText = if (isDark) DarkPrimaryText else LightPrimaryText
    val secondary = if (isDark) SecondaryTextDark else SecondaryTextLight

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
                    1 -> SystemScreen(
                        background = background,
                        cardColor = cardColor,
                        primaryText = primaryText,
                        secondary = secondary
                    )
                    2 -> AppDrawerScreen(
                        background = background,
                        cardColor = cardColor,
                        primaryText = primaryText,
                        secondary = secondary,
                        accentColor = accentColor
                    )
                    3 -> SecurityScreen(
                        background = background,
                        cardColor = cardColor,
                        primaryText = primaryText,
                        secondary = secondary,
                        accentColor = accentColor
                    )
                    4 -> PersonalizationScreen(
                        background = background,
                        cardColor = cardColor,
                        primaryText = primaryText,
                        secondary = secondary,
                        accentColor = accentColor,
                        isDark = isDark,
                        userGreeting = greeting,
                        use24HourClock = use24HourClock,
                        onThemeChange = { dark ->
                            isDark = dark
                            repository.isDarkMode = dark
                        },
                        onAccentChange = { hex ->
                            accentHex = hex
                            repository.accentColorHex = hex
                        },
                        onGreetingChange = { newGreeting ->
                            greeting = newGreeting
                            repository.userGreeting = newGreeting
                        },
                        onClockFormatChange = { is24 ->
                            use24HourClock = is24
                            repository.use24HourClock = is24
                        }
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
