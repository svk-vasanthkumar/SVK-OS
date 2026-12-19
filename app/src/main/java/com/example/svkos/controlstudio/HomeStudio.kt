package com.example.svkos.controlstudio

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeStudio(
    gridDensity: String,
    iconScale: Float,
    showLabels: Boolean,
    cardColor: Color,
    primaryText: Color,
    secondary: Color,
    accentColor: Color,
    onGridDensityChange: (String) -> Unit,
    onIconScaleChange: (Float) -> Unit,
    onShowLabelsChange: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        // Grid Density Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(cardColor, RoundedCornerShape(18.dp))
                .padding(18.dp)
        ) {
            Text(
                "GRID DENSITY",
                color = secondary,
                fontSize = 10.sp,
                letterSpacing = 1.sp
            )
            Spacer(Modifier.height(12.dp))

            val densities = listOf("4x4", "5x5", "5x6", "6x6")

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                densities.forEach { density ->
                    val isSelected = gridDensity == density
                    Button(
                        onClick = { onGridDensityChange(density) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSelected) accentColor else Color.DarkGray,
                            contentColor = if (isSelected) Color.Black else Color.White
                        )
                    ) {
                        Text(density, fontSize = 12.sp)
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Icon Scaling Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(cardColor, RoundedCornerShape(18.dp))
                .padding(18.dp)
        ) {
            Text(
                "ICON SCALE (${(iconScale * 100).toInt()}%)",
                color = secondary,
                fontSize = 10.sp,
                letterSpacing = 1.sp
            )
            Spacer(Modifier.height(12.dp))

            val scales = listOf(0.8f, 1.0f, 1.2f)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                scales.forEach { scale ->
                    val label = when (scale) {
                        0.8f -> "Small"
                        1.0f -> "Normal"
                        else -> "Large"
                    }
                    val isSelected = iconScale == scale

                    Button(
                        onClick = { onIconScaleChange(scale) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSelected) accentColor else Color.DarkGray,
                            contentColor = if (isSelected) Color.Black else Color.White
                        )
                    ) {
                        Text(label, fontSize = 12.sp)
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Label Visibility Switch
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(cardColor, RoundedCornerShape(18.dp))
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "SHOW APP LABELS",
                        color = primaryText,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Display names under icons",
                        color = secondary,
                        fontSize = 11.sp
                    )
                }

                Switch(
                    checked = showLabels,
                    onCheckedChange = { onShowLabelsChange(it) },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.Black,
                        checkedTrackColor = accentColor
                    )
                )
            }
        }
    }
}
