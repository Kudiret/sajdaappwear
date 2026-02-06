package com.example.sajdaappwear.storage

import android.content.Context
import android.content.SharedPreferences

/**
 * Persists the user's selected location for the prayer times Tile and app.
 * Uses SharedPreferences. Defaults to Astana if no location was ever set.
 */
class LocationStorage(context: Context) {

    private val prefs: SharedPreferences = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getLatitude(): Double =
        prefs.getFloat(KEY_LATITUDE, DEFAULT_LATITUDE.toFloat()).toDouble()

    fun getLongitude(): Double =
        prefs.getFloat(KEY_LONGITUDE, DEFAULT_LONGITUDE.toFloat()).toDouble()

    fun getCityName(): String =
        prefs.getString(KEY_CITY_NAME, DEFAULT_CITY_NAME) ?: DEFAULT_CITY_NAME

    /**
     * Saves latitude, longitude, and display name (e.g. city or "Lat: x, Lon: y").
     */
    fun setLocation(latitude: Double, longitude: Double, cityName: String) {
        prefs.edit()
            .putFloat(KEY_LATITUDE, latitude.toFloat())
            .putFloat(KEY_LONGITUDE, longitude.toFloat())
            .putString(KEY_CITY_NAME, cityName)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "sajda_location"
        private const val KEY_LATITUDE = "latitude"
        private const val KEY_LONGITUDE = "longitude"
        private const val KEY_CITY_NAME = "city_name"

        private const val DEFAULT_LATITUDE = 51.1694
        private const val DEFAULT_LONGITUDE = 71.4491
        private const val DEFAULT_CITY_NAME = "Астана"
    }
}
