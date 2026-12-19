package com.example.svkos.personalization

import com.example.svkos.data.SettingsRepository
import org.json.JSONObject

data class ThemeConfigJson(
    val hexAccent: String,
    val isDark: Boolean,
    val gridDensity: String,
    val animPreset: String,
    val profileName: String
)

object ThemeStorage {
    fun exportThemeToJson(repository: SettingsRepository): String {
        val json = JSONObject().apply {
            put("version", 1)
            put("hexAccent", repository.accentColorHex)
            put("isDark", repository.isDarkMode)
            put("gridDensity", repository.gridDensity)
            put("animPreset", repository.animationPreset)
            put("profileName", repository.currentProfileName)
        }
        return json.toString(2)
    }

    fun importThemeFromJson(jsonString: String, repository: SettingsRepository): Boolean {
        return try {
            val json = JSONObject(jsonString)
            if (json.has("hexAccent")) {
                repository.accentColorHex = json.getString("hexAccent")
            }
            if (json.has("isDark")) {
                repository.isDarkMode = json.getBoolean("isDark")
            }
            if (json.has("gridDensity")) {
                repository.gridDensity = json.getString("gridDensity")
            }
            if (json.has("animPreset")) {
                repository.animationPreset = json.getString("animPreset")
            }
            if (json.has("profileName")) {
                repository.currentProfileName = json.getString("profileName")
            }
            true
        } catch (e: Exception) {
            false
        }
    }
}
