package com.example.svkos.controlstudio

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ProfilePreset(
    val name: String,
    val hexAccent: String,
    val isDark: Boolean,
    val gridDensity: String,
    val animPreset: String,
    val description: String
)

@Composable
fun ProfileStudio(
    currentProfile: String,
    cardColor: Color,
    primaryText: Color,
    secondary: Color,
    accentColor: Color,
    onApplyProfile: (ProfilePreset) -> Unit
) {
    val profiles = listOf(
        ProfilePreset(
            name = "Cyber Orange",
            hexAccent = "FF7626",
            isDark = true,
            gridDensity = "4x4",
            animPreset = "Cyber",
            description = "Official SVK OS Cyber Edition experience"
        ),
        ProfilePreset(
            name = "Work & Focus",
            hexAccent = "00E5FF",
            isDark = true,
            gridDensity = "5x6",
            animPreset = "Smooth",
            description = "High-density layout for maximum productivity"
        ),
        ProfilePreset(
            name = "Gaming Mode",
            hexAccent = "B7FF45",
            isDark = true,
            gridDensity = "4x4",
            animPreset = "Dynamic",
            description = "High contrast & energetic animations"
        ),
        ProfilePreset(
            name = "Night Cyber",
            hexAccent = "FF9B45",
            isDark = true,
            gridDensity = "4x4",
            animPreset = "Reduced Motion",
            description = "Warm tones & reduced motion for low light"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(cardColor, RoundedCornerShape(18.dp))
                .padding(18.dp)
        ) {
            Text(
                "PRESET SYSTEM PROFILES",
                color = secondary,
                fontSize = 10.sp,
                letterSpacing = 1.sp
            )
            Spacer(Modifier.height(14.dp))

            profiles.forEach { profile ->
                val isSelected = currentProfile == profile.name
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    onClick = { onApplyProfile(profile) },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) accentColor.copy(alpha = 0.15f) else Color.Transparent
                    )
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                profile.name,
                                color = if (isSelected) accentColor else primaryText,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )

                            if (isSelected) {
                                Text(
                                    "ACTIVE",
                                    color = accentColor,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(Modifier.height(4.dp))

                        Text(
                            profile.description,
                            color = secondary,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}
