package com.example.svkos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.svkos.system.BatteryManager
import com.example.svkos.system.DeviceInfo
import com.example.svkos.ui.components.Header
import com.example.svkos.ui.components.InfoCard
import com.example.svkos.ui.components.ScreenContainer
import com.example.svkos.ui.theme.NeonGreen
import com.example.svkos.ui.theme.NeonOrange
import kotlinx.coroutines.delay

@Composable
fun SystemScreen(
    background: Color,
    cardColor: Color,
    primaryText: Color,
    secondary: Color
) {
    val context = LocalContext.current
    var battery by remember { mutableIntStateOf(0) }
    val deviceInfo = remember { DeviceInfo.getDetails() }

    LaunchedEffect(Unit) {
        while (true) {
            battery = BatteryManager.getBatteryLevel(context)
            delay(5000)
        }
    }

    ScreenContainer(background) {
        Header(secondary)

        Spacer(Modifier.height(35.dp))

        Text(
            "SYSTEM OVERVIEW",
            color = primaryText,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(20.dp))

        InfoCard(
            "BATTERY",
            "$battery% remaining",
            NeonGreen,
            cardColor,
            secondary
        )

        Spacer(Modifier.height(12.dp))

        InfoCard(
            "DEVICE",
            deviceInfo.model,
            NeonOrange,
            cardColor,
            secondary
        )

        Spacer(Modifier.height(12.dp))

        InfoCard(
            "MANUFACTURER",
            deviceInfo.manufacturer,
            NeonGreen,
            cardColor,
            secondary
        )

        Spacer(Modifier.height(12.dp))

        InfoCard(
            "ANDROID VERSION",
            deviceInfo.androidRelease,
            NeonOrange,
            cardColor,
            secondary
        )

        Spacer(Modifier.height(12.dp))

        InfoCard(
            "SDK VERSION",
            deviceInfo.sdkVersion.toString(),
            NeonGreen,
            cardColor,
            secondary
        )
    }
}
