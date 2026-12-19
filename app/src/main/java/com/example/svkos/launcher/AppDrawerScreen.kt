package com.example.svkos.launcher

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.Drawable
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.svkos.ui.components.Header
import com.example.svkos.ui.components.ScreenContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDrawerScreen(
    background: Color,
    cardColor: Color,
    primaryText: Color,
    secondary: Color,
    accentColor: Color,
    gridDensity: String = "4x4",
    iconScale: Float = 1.0f,
    showLabels: Boolean = true,
    viewModel: LauncherViewModel = remember { LauncherViewModel() }
) {
    val context = LocalContext.current
    val appList by viewModel.appList.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadInstalledApps(context)
    }

    val columnsCount = remember(gridDensity) {
        when (gridDensity) {
            "5x5", "5x6" -> 5
            "6x6" -> 6
            else -> 4
        }
    }

    val filteredApps = remember(appList, searchQuery) {
        if (searchQuery.isBlank()) {
            appList
        } else {
            appList.filter { it.appName.contains(searchQuery, ignoreCase = true) }
        }
    }

    ScreenContainer(background) {
        Column(modifier = Modifier.fillMaxSize()) {
            Header(secondary, accentColor)
            Spacer(Modifier.height(18.dp))

            Text(
                "APPLICATIONS (${filteredApps.size})",
                color = primaryText,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.updateSearchQuery(it) },
                placeholder = { Text("Search apps...") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = accentColor,
                    unfocusedBorderColor = secondary,
                    focusedTextColor = primaryText,
                    unfocusedTextColor = primaryText
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            if (filteredApps.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        if (appList.isEmpty()) "Loading installed applications..." else "No apps found.",
                        color = secondary,
                        fontSize = 14.sp
                    )
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(columnsCount),
                    contentPadding = PaddingValues(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(filteredApps, key = { it.packageName }) { app ->
                        AppGridItem(
                            app = app,
                            textColor = primaryText,
                            iconScale = iconScale,
                            showLabel = showLabels,
                            onClick = {
                                viewModel.launchApp(context, app.packageName)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AppGridItem(
    app: AppInfo,
    textColor: Color,
    iconScale: Float,
    showLabel: Boolean,
    onClick: () -> Unit
) {
    val bitmap = remember(app.icon) {
        drawableToBitmap(app.icon)
    }

    val iconSize = (48 * iconScale).dp

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable { onClick() }
            .padding(4.dp)
    ) {
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = app.appName,
            modifier = Modifier.size(iconSize)
        )

        if (showLabel) {
            Spacer(Modifier.height(4.dp))

            Text(
                text = app.appName,
                color = textColor,
                fontSize = 10.sp,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

private fun drawableToBitmap(drawable: Drawable): Bitmap {
    if (drawable is android.graphics.drawable.BitmapDrawable && drawable.bitmap != null) {
        return drawable.bitmap
    }

    val width = if (drawable.intrinsicWidth > 0) drawable.intrinsicWidth else 96
    val height = if (drawable.intrinsicHeight > 0) drawable.intrinsicHeight else 96

    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    drawable.setBounds(0, 0, canvas.width, canvas.height)
    drawable.draw(canvas)
    return bitmap
}
