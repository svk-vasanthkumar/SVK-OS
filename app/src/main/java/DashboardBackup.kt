
package com.example.svkos

import android.os.Bundle
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Background = Color(0xFF080B0A)
private val CardColor = Color(0xFF111714)
private val NeonGreen = Color(0xFFB7FF45)
private val NeonOrange = Color(0xFFFF8A35)
private val SecondaryText = Color(0xFF8B9690)

class DashboardBackupActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DashboardScreen()
        }
    }
}

@Composable
fun DashboardScreen() {

    var currentTime by remember { mutableStateOf(Date()) }
    var battery by remember { mutableIntStateOf(0) }

    val context = androidx.compose.ui.platform.LocalContext.current

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = Date()
            battery = getBatteryLevelBackup(context)
            delay(1000)
        }
    }

    val time = SimpleDateFormat(
        "HH:mm",
        Locale.getDefault()
    ).format(currentTime)

    val date = SimpleDateFormat(
        "EEEE, dd MMMM yyyy",
        Locale.getDefault()
    ).format(currentTime)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(
                rememberScrollState()
            )
            .padding(horizontal = 22.dp)
    ) {

        Spacer(modifier = Modifier.height(22.dp))

        // HEADER

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column {
                Text(
                    text = "SVK",
                    color = NeonGreen,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 3.sp
                )

                Text(
                    text = "PERSONAL SYSTEM",
                    color = SecondaryText,
                    fontSize = 9.sp,
                    letterSpacing = 2.sp
                )
            }

            Box(
                modifier = Modifier
                    .border(
                        1.dp,
                        NeonGreen.copy(alpha = 0.5f),
                        RoundedCornerShape(30.dp)
                    )
                    .padding(
                        horizontal = 13.dp,
                        vertical = 7.dp
                    )
            ) {
                Text(
                    text = "SYSTEM ONLINE",
                    color = NeonGreen,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(55.dp))

        // GREETING

        Text(
            text = "WELCOME BACK,",
            color = SecondaryText,
            fontSize = 11.sp,
            letterSpacing = 3.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Vasanth.",
            color = Color.White,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        // CLOCK

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        listOf(
                            Color(0xFF172319),
                            Color(0xFF101713),
                            Color(0xFF17120D)
                        )
                    ),
                    shape = RoundedCornerShape(25.dp)
                )
                .border(
                    1.dp,
                    Color.White.copy(alpha = 0.08f),
                    RoundedCornerShape(25.dp)
                )
                .padding(23.dp)
        ) {

            Column {

                Text(
                    text = "CURRENT TIME",
                    color = SecondaryText,
                    fontSize = 10.sp,
                    letterSpacing = 3.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = time,
                    color = NeonGreen,
                    fontSize = 65.sp,
                    fontWeight = FontWeight.Light,
                    letterSpacing = (-2).sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = date,
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(27.dp))

        // SECTION TITLE

        Text(
            text = "DEVICE OVERVIEW",
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(15.dp))

        // BATTERY CARD

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Column(
                modifier = Modifier
                    .weight(1f)
                    .background(
                        CardColor,
                        RoundedCornerShape(20.dp)
                    )
                    .padding(18.dp)
            ) {

                Text(
                    text = "BATTERY",
                    color = SecondaryText,
                    fontSize = 10.sp,
                    letterSpacing = 1.sp
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "$battery%",
                    color = NeonGreen,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                LinearProgressIndicator(
                    progress = { battery / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp),
                    color = NeonGreen,
                    trackColor = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Battery level",
                    color = SecondaryText,
                    fontSize = 10.sp
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .background(
                        CardColor,
                        RoundedCornerShape(20.dp)
                    )
                    .padding(18.dp)
            ) {

                Text(
                    text = "PLATFORM",
                    color = SecondaryText,
                    fontSize = 10.sp,
                    letterSpacing = 1.sp
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "ANDROID",
                    color = NeonOrange,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Version 16",
                    color = Color.White,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(13.dp))

                Text(
                    text = "SVK OS v1.0",
                    color = SecondaryText,
                    fontSize = 10.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // FOOTER

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.DarkGray)
        )

        Spacer(modifier = Modifier.height(17.dp))

        Text(
            text = "DESIGNED & BUILT BY SVK",
            color = SecondaryText,
            fontSize = 10.sp,
            letterSpacing = 2.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}

private fun getBatteryLevelBackup(context: Context): Int {

    val intent = context.registerReceiver(
        null,
        IntentFilter(Intent.ACTION_BATTERY_CHANGED)
    )

    val level = intent?.getIntExtra(
        "level",
        -1
    ) ?: -1

    val scale = intent?.getIntExtra(
        "scale",
        -1
    ) ?: -1

    return if (level >= 0 && scale > 0) {
        (level * 100) / scale
    } else {
        0
    }
}
