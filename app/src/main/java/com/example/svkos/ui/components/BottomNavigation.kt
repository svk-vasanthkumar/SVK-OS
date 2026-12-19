package com.example.svkos.ui.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.example.svkos.ui.theme.CyberOrange

@Composable
fun SVKBottomNavigation(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    containerColor: Color,
    secondaryColor: Color,
    accentColor: Color = CyberOrange
) {
    NavigationBar(containerColor = containerColor) {
        val tabs = listOf("Home", "Studio", "Apps", "System", "Security", "Settings")
        val icons = listOf("⌂", "⚡", "⊞", "◈", "🛡", "⚙")

        tabs.forEachIndexed { index, title ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = { onTabSelected(index) },
                icon = {
                    Text(icons[index], fontSize = 18.sp)
                },
                label = { Text(title, fontSize = 9.sp) },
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
