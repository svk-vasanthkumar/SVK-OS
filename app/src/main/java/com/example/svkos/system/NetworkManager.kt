package com.example.svkos.system

import android.annotation.SuppressLint
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

enum class NetworkType {
    WIFI,
    CELLULAR,
    ETHERNET,
    DISCONNECTED
}

data class NetworkStatusDetails(
    val type: NetworkType,
    val isConnected: Boolean,
    val displayText: String
)

object NetworkManager {
    @SuppressLint("MissingPermission")
    fun getNetworkStatus(context: Context): NetworkStatusDetails {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
                ?: return NetworkStatusDetails(NetworkType.DISCONNECTED, false, "Disconnected")

        val activeNetwork = connectivityManager.activeNetwork
            ?: return NetworkStatusDetails(NetworkType.DISCONNECTED, false, "Disconnected")

        val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
            ?: return NetworkStatusDetails(NetworkType.DISCONNECTED, false, "Disconnected")

        return when {
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> {
                NetworkStatusDetails(NetworkType.WIFI, true, "Wi-Fi Connected")
            }
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> {
                NetworkStatusDetails(NetworkType.CELLULAR, true, "Mobile Data Connected")
            }
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> {
                NetworkStatusDetails(NetworkType.ETHERNET, true, "Ethernet Connected")
            }
            else -> {
                NetworkStatusDetails(NetworkType.DISCONNECTED, false, "Offline")
            }
        }
    }
}
