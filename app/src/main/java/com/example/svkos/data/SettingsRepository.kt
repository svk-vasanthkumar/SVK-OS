package com.example.svkos.data

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class SettingsRepository(context: Context) {
    private val preferences: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var isDarkMode: Boolean
        get() = preferences.getBoolean(KEY_DARK_MODE, true)
        set(value) {
            preferences.edit { putBoolean(KEY_DARK_MODE, value) }
        }

    var accentColorHex: String
        get() = preferences.getString(KEY_ACCENT_COLOR, "B7FF45") ?: "B7FF45"
        set(value) {
            preferences.edit { putString(KEY_ACCENT_COLOR, value) }
        }

    var use24HourClock: Boolean
        get() = preferences.getBoolean(KEY_24_HOUR_CLOCK, true)
        set(value) {
            preferences.edit { putBoolean(KEY_24_HOUR_CLOCK, value) }
        }

    var userGreeting: String
        get() = preferences.getString(KEY_USER_GREETING, "Vasanth") ?: "Vasanth"
        set(value) {
            preferences.edit { putString(KEY_USER_GREETING, value) }
        }

    companion object {
        private const val PREFS_NAME = "svk_settings"
        private const val KEY_DARK_MODE = "dark_mode"
        private const val KEY_ACCENT_COLOR = "accent_color"
        private const val KEY_24_HOUR_CLOCK = "use_24_hour_clock"
        private const val KEY_USER_GREETING = "user_greeting"
    }
}
