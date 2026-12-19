package com.example.svkos.system

import android.os.Build

data class DeviceInfoDetails(
    val model: String,
    val manufacturer: String,
    val androidRelease: String,
    val sdkVersion: Int
)

object DeviceInfo {
    fun getDetails(): DeviceInfoDetails {
        return DeviceInfoDetails(
            model = Build.MODEL ?: "Unknown",
            manufacturer = Build.MANUFACTURER ?: "Unknown",
            androidRelease = Build.VERSION.RELEASE ?: "Unknown",
            sdkVersion = Build.VERSION.SDK_INT
        )
    }
}
