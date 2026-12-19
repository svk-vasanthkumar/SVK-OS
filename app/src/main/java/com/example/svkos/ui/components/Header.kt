package com.example.svkos.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.svkos.ui.theme.CyberOrange
import com.example.svkos.ui.theme.SecondaryText

@Composable
fun Header(secondary: Color = SecondaryText, accent: Color = CyberOrange) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                "SVK OS",
                color = accent,
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 3.sp
            )

            Text(
                "CYBER EDITION",
                color = secondary,
                fontSize = 9.sp,
                letterSpacing = 2.sp
            )
        }

        Text(
            "CYBER ONLINE",
            color = accent,
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .border(
                    1.dp,
                    accent.copy(alpha = 0.5f),
                    RoundedCornerShape(30.dp)
                )
                .padding(horizontal = 13.dp, vertical = 7.dp)
        )
    }
}
