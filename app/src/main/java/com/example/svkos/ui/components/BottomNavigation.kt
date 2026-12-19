package com.example.svkos.ui.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun SVKBottomNavigation(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    containerColor: Color,
    secondaryColor: Color,
    accentColor: Color
) {
    NavigationBar(containerColor = containerColor) {
        val tabs = listOf("Home", "System", "Apps", "Security", "Theme", "Settings")
        val icons = listOf("⌂", "◈", "⊞", "🛡", "🎨", "⚙")

        tabs.forEachIndexed { index, title ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = { onTabSelected(index) },
                icon = {
                    Text(icons[index], fontSize = 18.sp)
                },
                label = { Text(title, fontSize = 10.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = accentColor,
                    selectedTextColor = accentColor,
                    indicatorColor = accentColor.copy(alpha = 0.15f),
                    unselectedIconColor = secondaryColor,
                    unselectedTextColor = secondaryColor
                )
            )
        }
    }
}
