package com.example.svkos.system

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat

data class PermissionStatus(
    val permissionName: String,
    val isGranted: Boolean
)

object PermissionManager {
    fun getPermissionOverview(context: Context): List<PermissionStatus> {
        val list = mutableListOf<PermissionStatus>()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED

            list.add(PermissionStatus("Notifications", granted))
        }

        val cameraGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
        list.add(PermissionStatus("Camera Access", cameraGranted))

        val locationGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        list.add(PermissionStatus("Location Access", locationGranted))

        val networkGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_NETWORK_STATE
        ) == PackageManager.PERMISSION_GRANTED
        list.add(PermissionStatus("Network State", networkGranted))

        return list
    }
}
