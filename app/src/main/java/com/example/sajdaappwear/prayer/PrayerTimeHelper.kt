package com.example.sajdaappwear.prayer

import com.batoulapps.adhan.CalculationMethod
import com.batoulapps.adhan.Coordinates
import com.batoulapps.adhan.PrayerTimes
import com.batoulapps.adhan.data.DateComponents
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.Locale
import java.util.TimeZone

object PrayerTimeHelper {

    private const val DEFAULT_TIMEZONE_ID = "Asia/Almaty" // Fallback

    data class PrayerTime(
        val name: String,
        val time: String
    )

    /**
     * Returns today's prayer times for the given coordinates as a list of (Russian name, HH:mm).
     */
    fun getTodayPrayerTimes(
        latitude: Double,
        longitude: Double,
        timeZoneId: String = DEFAULT_TIMEZONE_ID
    ): List<PrayerTime> {
        val coordinates = Coordinates(latitude, longitude)

        val today = LocalDate.now()
        val dateComponents = DateComponents(
            today.year,
            today.monthValue,
            today.dayOfMonth
        )

        val params = CalculationMethod.MUSLIM_WORLD_LEAGUE.parameters

        val prayerTimes = PrayerTimes(
            coordinates,
            dateComponents,
            params
        )

        val formatter = SimpleDateFormat("HH:mm", Locale("ru")).apply {
            timeZone = TimeZone.getTimeZone(timeZoneId)
        }

        return listOf(
            PrayerTime("Фаджр", formatter.format(prayerTimes.fajr)),
            PrayerTime("Зухр", formatter.format(prayerTimes.dhuhr)),
            PrayerTime("Аср", formatter.format(prayerTimes.asr)),
            PrayerTime("Магриб", formatter.format(prayerTimes.maghrib)),
            PrayerTime("Иша", formatter.format(prayerTimes.isha))
        )
    }
}

