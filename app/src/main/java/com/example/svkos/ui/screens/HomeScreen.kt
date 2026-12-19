package com.example.svkos.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.svkos.lockscreen.LockScreenCompanionCard
import com.example.svkos.system.NetworkManager
import com.example.svkos.system.StorageManager
import com.example.svkos.ui.components.Header
import com.example.svkos.ui.components.InfoCard
import com.example.svkos.ui.components.ScreenContainer
import com.example.svkos.ui.theme.BrightAmber
import com.example.svkos.ui.theme.SecondaryText
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HomeScreen(
    background: Color,
    cardColor: Color,
    primaryText: Color,
    secondary: Color,
    accentColor: Color,
    userGreeting: String,
    use24HourClock: Boolean
) {
    val context = LocalContext.current
    var currentTime by remember { mutableStateOf(Date()) }
    val storageInfo = remember { StorageManager.getStorageDetails() }
    val networkStatus = remember { NetworkManager.getNetworkStatus(context) }

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = Date()
            delay(1000)
        }
    }

    val pattern = if (use24HourClock) "HH:mm" else "hh:mm a"
    val time = SimpleDateFormat(pattern, Locale.getDefault()).format(currentTime)
    val date = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault()).format(currentTime)

    ScreenContainer(background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Header(secondary, accentColor)

            Spacer(Modifier.height(25.dp))

            Text(
                "WELCOME BACK,",
                color = secondary,
                fontSize = 11.sp,
                letterSpacing = 3.sp
            )

            Spacer(Modifier.height(4.dp))

            Text(
                "$userGreeting.",
                color = primaryText,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            // Lock Screen Companion Card
            LockScreenCompanionCard(
                cardColor = cardColor,
                primaryText = primaryText,
                secondary = secondary,
                accentColor = accentColor
            )

            Spacer(Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            listOf(
                                Color(0xFF1E140E),
                                Color(0xFF140F0B),
                                Color(0xFF1E1711)
                            )
                        ),
                        RoundedCornerShape(25.dp)
                    )
                    .border(
                        1.dp,
                        accentColor.copy(alpha = 0.2f),
                        RoundedCornerShape(25.dp)
                    )
                    .padding(23.dp)
            ) {
                Column {
                    Text(
                        "CYBER TIME",
                        color = SecondaryText,
                        fontSize = 10.sp,
                        letterSpacing = 3.sp
                    )

                    Spacer(Modifier.height(10.dp))

                    Text(
                        time,
                        color = accentColor,
                        fontSize = 52.sp,
                        fontWeight = FontWeight.Light
                    )

                    Spacer(Modifier.height(6.dp))

                    Text(
                        date,
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(
                "YOUR PERSONAL DASHBOARD",
                color = secondary,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(12.dp))

            InfoCard(
                "STORAGE USAGE",
                storageInfo.formattedSummary,
                accentColor,
                cardColor,
                secondary
            )

            Spacer(Modifier.height(12.dp))

            InfoCard(
                "NETWORK STATUS",
                networkStatus.displayText,
                BrightAmber,
                cardColor,
                secondary
            )

            Spacer(Modifier.height(12.dp))

            InfoCard(
                "CYBER SYSTEM STATUS",
                "SVK OS Operational",
                accentColor,
                cardColor,
                secondary
            )

            Spacer(Modifier.height(24.dp))
        }
    }
}
