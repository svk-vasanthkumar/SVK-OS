package com.example.svkos.lockscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.svkos.system.BatteryManager
import com.example.svkos.ui.theme.CyberOrange
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun LockScreenCompanionCard(
    cardColor: Color,
    primaryText: Color,
    secondary: Color,
    accentColor: Color = CyberOrange
) {
    val context = LocalContext.current
    var currentTime by remember { mutableStateOf(Date()) }
    val batteryLevel = remember { BatteryManager.getBatteryLevel(context) }

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = Date()
            kotlinx.coroutines.delay(1000)
        }
    }

    val timeStr = SimpleDateFormat("HH:mm", Locale.getDefault()).format(currentTime)
    val dateStr = SimpleDateFormat("EEEE, dd MMMM", Locale.getDefault()).format(currentTime)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(cardColor, RoundedCornerShape(20.dp))
            .border(1.dp, accentColor.copy(alpha = 0.4f), RoundedCornerShape(20.dp))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "LOCK COMPANION",
            color = secondary,
            fontSize = 9.sp,
            letterSpacing = 2.sp
        )

        Spacer(Modifier.height(8.dp))

        Text(
            timeStr,
            color = accentColor,
            fontSize = 44.sp,
            fontWeight = FontWeight.Light
        )

        Text(
            dateStr,
            color = primaryText,
            fontSize = 12.sp
        )

        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Text(
                "⚡ Battery: $batteryLevel%",
                color = secondary,
                fontSize = 11.sp
            )

            Text(
                "🛡 Security Active",
                color = accentColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
