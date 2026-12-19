package com.example.svkos.controlstudio

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.svkos.ui.theme.*

@Composable
fun AppearanceStudio(
    accentColor: Color,
    isDark: Boolean,
    cardColor: Color,
    primaryText: Color,
    secondary: Color,
    onAccentChange: (String) -> Unit,
    onThemeChange: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        // Live Preview Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(cardColor, RoundedCornerShape(18.dp))
                .border(1.dp, accentColor.copy(alpha = 0.3f), RoundedCornerShape(18.dp))
                .padding(18.dp)
        ) {
            Text(
                "LIVE PREVIEW",
                color = secondary,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "SVK OS Cyber Interface",
                color = primaryText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(6.dp))
            Text(
                "Accent Highlight",
                color = accentColor,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(Modifier.height(16.dp))

        // Accent Color Selection
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(cardColor, RoundedCornerShape(18.dp))
                .padding(18.dp)
        ) {
            Text(
                "ACCENT PALETTE",
                color = secondary,
                fontSize = 10.sp,
                letterSpacing = 1.sp
            )
            Spacer(Modifier.height(12.dp))

            val palette = listOf(
                "FF7626" to CyberOrange,
                "FF9B45" to BrightAmber,
                "00E5FF" to CyberCyan,
                "D0BCFF" to ElectricPurple,
                "B7FF45" to NeonGreen
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                palette.forEach { (hex, color) ->
                    val isSelected = accentColor == color
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(color)
                            .border(
                                width = if (isSelected) 3.dp else 0.dp,
                                color = if (isSelected) primaryText else Color.Transparent,
                                shape = CircleShape
                            )
                            .clickable { onAccentChange(hex) }
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Dark/Light Mode Switcher
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(cardColor, RoundedCornerShape(18.dp))
                .padding(18.dp)
        ) {
            Text(
                "THEME MODE",
                color = secondary,
                fontSize = 10.sp,
                letterSpacing = 1.sp
            )
            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { onThemeChange(true) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isDark) accentColor else Color.DarkGray,
                        contentColor = if (isDark) Color.Black else Color.White
                    )
                ) {
                    Text("Dark Cyber")
                }

                Button(
                    onClick = { onThemeChange(false) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (!isDark) accentColor else Color.DarkGray,
                        contentColor = if (!isDark) Color.Black else Color.White
                    )
                ) {
                    Text("Light Cyber")
                }
            }
        }
    }
}
