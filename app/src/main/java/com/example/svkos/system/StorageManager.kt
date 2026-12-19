package com.example.svkos.system

import android.os.Environment
import android.os.StatFs
import java.util.Locale

data class StorageInfoDetails(
    val totalGB: Double,
    val availableGB: Double,
    val usedGB: Double,
    val usedPercentage: Int,
    val formattedSummary: String
)

object StorageManager {
    fun getStorageDetails(): StorageInfoDetails {
        val path = Environment.getDataDirectory()
        val stat = StatFs(path.path)

        val blockSize = stat.blockSizeLong
        val totalBlocks = stat.blockCountLong
        val availableBlocks = stat.availableBlocksLong

        val totalBytes = totalBlocks * blockSize
        val availableBytes = availableBlocks * blockSize
        val usedBytes = totalBytes - availableBytes

        val totalGB = totalBytes.toDouble() / (1024 * 1024 * 1024)
        val availableGB = availableBytes.toDouble() / (1024 * 1024 * 1024)
        val usedGB = usedBytes.toDouble() / (1024 * 1024 * 1024)

        val usedPercentage = if (totalBytes > 0) {
            ((usedBytes * 100) / totalBytes).toInt()
        } else {
            0
        }

        val formattedSummary = String.format(
            Locale.getDefault(),
            "%.1f GB / %.1f GB (%d%% used)",
            usedGB,
            totalGB,
            usedPercentage
        )

        return StorageInfoDetails(
            totalGB = totalGB,
            availableGB = availableGB,
            usedGB = usedGB,
            usedPercentage = usedPercentage,
            formattedSummary = formattedSummary
        )
    }
}
