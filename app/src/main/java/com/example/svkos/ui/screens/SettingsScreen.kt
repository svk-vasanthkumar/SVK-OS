package com.example.svkos.ui.screens

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.svkos.ui.components.Header
import com.example.svkos.ui.components.InfoCard
import com.example.svkos.ui.components.ScreenContainer
import com.example.svkos.ui.theme.NeonOrange

@Composable
fun SettingsScreen(
    background: Color,
    cardColor: Color,
    primaryText: Color,
    secondary: Color,
    accentColor: Color
) {
    val context = LocalContext.current

    ScreenContainer(background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Header(secondary)
            Spacer(Modifier.height(25.dp))

            Text(
                "SETTINGS & CONFIGURATION",
                color = primaryText,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(18.dp))

            // Launcher Config Button
            Button(
                onClick = {
                    val intent = Intent(Settings.ACTION_HOME_SETTINGS)
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = accentColor,
                    contentColor = Color.Black
                )
            ) {
                Text("Set SVK OS as Default Home Launcher")
            }

            Spacer(Modifier.height(12.dp))

            // App Settings Button
            Button(
                onClick = {
                    val intent = Intent(Settings.ACTION_SETTINGS)
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = cardColor,
                    contentColor = primaryText
                )
            ) {
                Text("Open Device System Settings")
            }

            Spacer(Modifier.height(16.dp))

            InfoCard(
                "APPLICATION VERSION",
                "SVK OS v1.0 (Build 2026)",
                accentColor,
                cardColor,
                secondary
            )

            Spacer(Modifier.height(12.dp))

            InfoCard(
                "DEVELOPER CREDIT",
                "DESIGNED & BUILT BY SVK",
                NeonOrange,
                cardColor,
                secondary
            )

            Spacer(Modifier.height(12.dp))

            InfoCard(
                "TARGET DEVICE",
                "Realme P1 — Android 16",
                accentColor,
                cardColor,
                secondary
            )

            Spacer(Modifier.height(24.dp))
        }
    }
}
