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

@Composable
fun AnimationStudio(
    currentPreset: String,
    cardColor: Color,
    primaryText: Color,
    secondary: Color,
    accentColor: Color,
    onPresetChange: (String) -> Unit
) {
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
                "MOTION & ANIMATION PRESETS",
                color = secondary,
                fontSize = 10.sp,
                letterSpacing = 1.sp
            )
            Spacer(Modifier.height(14.dp))

            val presets = listOf(
                "Cyber" to "Futuristic neon glows & fast Cyber transitions",
                "Smooth" to "Fluid 60fps spring transitions",
                "Minimal" to "Clean & instant micro-interactions",
                "Dynamic" to "Bouncy spring effects & energetic motion",
                "Reduced Motion" to "Disables motion for maximum battery saving"
            )

            presets.forEach { (name, description) ->
                val isSelected = currentPreset == name
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    onClick = { onPresetChange(name) },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) accentColor.copy(alpha = 0.15f) else Color.Transparent
                    )
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            name,
                            color = if (isSelected) accentColor else primaryText,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            description,
                            color = secondary,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}
