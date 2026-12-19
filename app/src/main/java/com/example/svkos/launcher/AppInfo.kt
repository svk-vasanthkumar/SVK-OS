package com.example.svkos.launcher

import android.graphics.drawable.Drawable

data class AppInfo(
    val appName: String,
    val packageName: String,
    val icon: Drawable,
    val isFavorite: Boolean = false
)
