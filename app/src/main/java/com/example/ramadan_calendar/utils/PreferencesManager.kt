package com.example.ramadan_calendar.utils

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS_NAME = "ramadan_prefs"
        private const val KEY_SELECTED_CITY = "selected_city"
        private const val DEFAULT_CITY = "Душанбе"
    }

    fun saveSelectedCity(cityName: String) {
        prefs.edit().putString(KEY_SELECTED_CITY, cityName).apply()
    }

    fun getSelectedCity(): String {
        return prefs.getString(KEY_SELECTED_CITY, DEFAULT_CITY) ?: DEFAULT_CITY
    }
}
