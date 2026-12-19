package com.example.svkos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.svkos.controlstudio.*
import com.example.svkos.ui.components.Header
import com.example.svkos.ui.components.ScreenContainer

@Composable
fun ControlStudioScreen(
    background: Color,
    cardColor: Color,
    primaryText: Color,
    secondary: Color,
    accentColor: Color,
    isDark: Boolean,
    gridDensity: String,
    iconScale: Float,
    showLabels: Boolean,
    animationPreset: String,
    currentProfile: String,
    onAccentChange: (String) -> Unit,
    onThemeChange: (Boolean) -> Unit,
    onGridDensityChange: (String) -> Unit,
    onIconScaleChange: (Float) -> Unit,
    onShowLabelsChange: (Boolean) -> Unit,
    onAnimationPresetChange: (String) -> Unit,
    onApplyProfile: (ProfilePreset) -> Unit
) {
    var selectedStudioTab by remember { mutableIntStateOf(0) }
    val studioTabs = listOf("Appearance", "Home Layout", "Animation", "Profiles")

    ScreenContainer(background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Header(secondary, accentColor)
            Spacer(Modifier.height(20.dp))

            Text(
                "SVK CONTROL STUDIO",
                color = primaryText,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(14.dp))

            // Sub-Studio Tab Selector
            TabRow(
                selectedTabIndex = selectedStudioTab,
                containerColor = cardColor,
                contentColor = accentColor
            ) {
                studioTabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedStudioTab == index,
                        onClick = { selectedStudioTab = index },
                        text = {
                            Text(
                                title,
                                fontSize = 11.sp,
                                maxLines = 1
                            )
                        }
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            when (selectedStudioTab) {
                0 -> AppearanceStudio(
                    accentColor = accentColor,
                    isDark = isDark,
                    cardColor = cardColor,
                    primaryText = primaryText,
                    secondary = secondary,
                    onAccentChange = onAccentChange,
                    onThemeChange = onThemeChange
                )
                1 -> HomeStudio(
                    gridDensity = gridDensity,
                    iconScale = iconScale,
                    showLabels = showLabels,
                    cardColor = cardColor,
                    primaryText = primaryText,
                    secondary = secondary,
                    accentColor = accentColor,
                    onGridDensityChange = onGridDensityChange,
                    onIconScaleChange = onIconScaleChange,
                    onShowLabelsChange = onShowLabelsChange
                )
                2 -> AnimationStudio(
                    currentPreset = animationPreset,
                    cardColor = cardColor,
                    primaryText = primaryText,
                    secondary = secondary,
                    accentColor = accentColor,
                    onPresetChange = onAnimationPresetChange
                )
                3 -> ProfileStudio(
                    currentProfile = currentProfile,
                    cardColor = cardColor,
                    primaryText = primaryText,
                    secondary = secondary,
                    accentColor = accentColor,
                    onApplyProfile = onApplyProfile
                )
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}
