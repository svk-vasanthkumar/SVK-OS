package com.example.svkos.ui.screens

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.svkos.system.PermissionManager
import com.example.svkos.ui.components.Header
import com.example.svkos.ui.components.InfoCard
import com.example.svkos.ui.components.ScreenContainer
import com.example.svkos.ui.theme.NeonGreen
import com.example.svkos.ui.theme.NeonOrange

@Composable
fun SecurityScreen(
    background: Color,
    cardColor: Color,
    primaryText: Color,
    secondary: Color,
    accentColor: Color
) {
    val context = LocalContext.current
    val permissions = remember { PermissionManager.getPermissionOverview(context) }

    ScreenContainer(background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Header(secondary)
            Spacer(Modifier.height(25.dp))

            Text(
                "SECURITY & PRIVACY CENTER",
                color = primaryText,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(18.dp))

            // Permission Overview Card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cardColor, RoundedCornerShape(18.dp))
                    .padding(18.dp)
            ) {
                Text(
                    "APPLICATION PERMISSIONS",
                    color = secondary,
                    fontSize = 10.sp,
                    letterSpacing = 1.sp
                )
                Spacer(Modifier.height(12.dp))

                permissions.forEach { status ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            status.permissionName,
                            color = primaryText,
                            fontSize = 14.sp
                        )

                        Text(
                            if (status.isGranted) "Granted" else "Restricted",
                            color = if (status.isGranted) NeonGreen else NeonOrange,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // System Quick Actions Card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cardColor, RoundedCornerShape(18.dp))
                    .padding(18.dp)
            ) {
                Text(
                    "SYSTEM PRIVACY SHORTCUTS",
                    color = secondary,
                    fontSize = 10.sp,
                    letterSpacing = 1.sp
                )
                Spacer(Modifier.height(12.dp))

                Button(
                    onClick = {
                        context.startActivity(Intent(Settings.ACTION_PRIVACY_SETTINGS))
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accentColor,
                        contentColor = Color.Black
                    )
                ) {
                    Text("Open Android Privacy Settings")
                }

                Spacer(Modifier.height(8.dp))

                Button(
                    onClick = {
                        context.startActivity(Intent(Settings.ACTION_SECURITY_SETTINGS))
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accentColor,
                        contentColor = Color.Black
                    )
                ) {
                    Text("Open Security & Lock Screen Settings")
                }
            }

            Spacer(Modifier.height(16.dp))

            InfoCard(
                "DATA PRIVACY POLICY",
                "100% Local Storage — No Cloud Telemetry",
                accentColor,
                cardColor,
                secondary
            )

            Spacer(Modifier.height(24.dp))
        }
    }
}
