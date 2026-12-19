package com.example.svkos.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.svkos.ui.components.Header
import com.example.svkos.ui.components.ScreenContainer
import com.example.svkos.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonalizationScreen(
    background: Color,
    cardColor: Color,
    primaryText: Color,
    secondary: Color,
    accentColor: Color,
    isDark: Boolean,
    userGreeting: String,
    use24HourClock: Boolean,
    onThemeChange: (Boolean) -> Unit,
    onAccentChange: (String) -> Unit,
    onGreetingChange: (String) -> Unit,
    onClockFormatChange: (Boolean) -> Unit
) {
    var greetingText by remember(userGreeting) { mutableStateOf(userGreeting) }

    ScreenContainer(background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Header(secondary)
            Spacer(Modifier.height(25.dp))

            Text(
                "PERSONALIZATION CENTER",
                color = primaryText,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(18.dp))

            // Greeting Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cardColor, RoundedCornerShape(18.dp))
                    .padding(18.dp)
            ) {
                Text(
                    "USER GREETING",
                    color = secondary,
                    fontSize = 10.sp,
                    letterSpacing = 1.sp
                )
                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = greetingText,
                    onValueChange = {
                        greetingText = it
                        onGreetingChange(it)
                    },
                    label = { Text("Display Name") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = accentColor,
                        unfocusedBorderColor = secondary,
                        focusedLabelColor = accentColor,
                        focusedTextColor = primaryText,
                        unfocusedTextColor = primaryText
                    ),
                    modifier = Modifier.fillMaxWidth()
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
                    "ACCENT COLOR",
                    color = secondary,
                    fontSize = 10.sp,
                    letterSpacing = 1.sp
                )
                Spacer(Modifier.height(12.dp))

                val colorsList = listOf(
                    "B7FF45" to NeonGreen,
                    "FF8A35" to NeonOrange,
                    "00E5FF" to CyberCyan,
                    "D0BCFF" to ElectricPurple
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    colorsList.forEach { (hex, color) ->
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

            // Time Format Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cardColor, RoundedCornerShape(18.dp))
                    .padding(18.dp)
            ) {
                Text(
                    "CLOCK FORMAT",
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
                        onClick = { onClockFormatChange(true) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (use24HourClock) accentColor else Color.DarkGray,
                            contentColor = if (use24HourClock) Color.Black else Color.White
                        )
                    ) {
                        Text("24-Hour (14:30)")
                    }

                    Button(
                        onClick = { onClockFormatChange(false) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (!use24HourClock) accentColor else Color.DarkGray,
                            contentColor = if (!use24HourClock) Color.Black else Color.White
                        )
                    ) {
                        Text("12-Hour (02:30 PM)")
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Theme Mode Section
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
                        Text("Dark Mode")
                    }

                    Button(
                        onClick = { onThemeChange(false) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (!isDark) accentColor else Color.DarkGray,
                            contentColor = if (!isDark) Color.Black else Color.White
                        )
                    ) {
                        Text("Light Mode")
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}
