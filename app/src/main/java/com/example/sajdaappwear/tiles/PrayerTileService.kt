package com.example.sajdaappwear.tiles

import android.content.Context
import androidx.wear.tiles.RequestBuilders
import androidx.wear.tiles.TileBuilders
import androidx.wear.tiles.TileService
import androidx.wear.protolayout.ColorBuilders
import androidx.wear.protolayout.DeviceParametersBuilders
import androidx.wear.protolayout.DimensionBuilders
import androidx.wear.protolayout.LayoutElementBuilders
import androidx.wear.protolayout.ModifiersBuilders
import androidx.wear.protolayout.ResourceBuilders
import androidx.wear.protolayout.TimelineBuilders
import androidx.wear.protolayout.material.Text
import androidx.wear.protolayout.material.Typography
import androidx.wear.protolayout.material.layouts.PrimaryLayout
import com.example.sajdaappwear.prayer.PrayerTimeHelper
import com.example.sajdaappwear.storage.LocationStorage
import com.google.common.util.concurrent.Futures
import com.google.common.util.concurrent.ListenableFuture
import java.util.concurrent.TimeUnit

/**
 * Wear OS Tile: premium prayer times for the location in [LocationStorage].
 * - Header: city name (Emerald/Gold, CAPTION1).
 * - Divider spacer below header.
 * - List: 5 prayer rows (name left #AAAAAA, time right #FFFFFF bold).
 * - Responsive inset for circular screens.
 */
class PrayerTileService : TileService() {

    companion object {
        private const val RESOURCES_VERSION = "1"
        private const val TILE_FRESHNESS_INTERVAL_MINUTES = 15L

        // Premium Black/Emerald theme
        private const val COLOR_HEADER = 0xFF0D7377.toInt()       // Emerald (secondary)
        private const val COLOR_PRAYER_NAME = 0xFFAAAAAA.toInt()  // Light gray
        private const val COLOR_TIME = 0xFFFFFFFF.toInt()         // Pure white
    }

    override fun onTileRequest(
        requestParams: RequestBuilders.TileRequest
    ): ListenableFuture<TileBuilders.Tile> {
        val deviceParameters: DeviceParametersBuilders.DeviceParameters =
            requestParams.deviceConfiguration

        val layoutRoot = buildLayout(this, deviceParameters)

        val timeline = TimelineBuilders.Timeline.fromLayoutElement(layoutRoot)

        val tile = TileBuilders.Tile.Builder()
            .setResourcesVersion(RESOURCES_VERSION)
            .setFreshnessIntervalMillis(
                TimeUnit.MINUTES.toMillis(TILE_FRESHNESS_INTERVAL_MINUTES)
            )
            .setTileTimeline(timeline)
            .build()

        return Futures.immediateFuture(tile)
    }

    override fun onTileResourcesRequest(
        requestParams: RequestBuilders.ResourcesRequest
    ): ListenableFuture<ResourceBuilders.Resources> {
        val resources = ResourceBuilders.Resources.Builder()
            .setVersion(RESOURCES_VERSION)
            .build()

        return Futures.immediateFuture(resources)
    }

    private fun buildLayout(
        context: Context,
        deviceParameters: DeviceParametersBuilders.DeviceParameters
    ): LayoutElementBuilders.LayoutElement {
        val storage = LocationStorage(context)
        val lat = storage.getLatitude()
        val lon = storage.getLongitude()
        val cityName = storage.getCityName()

        val prayers = PrayerTimeHelper.getTodayPrayerTimes(latitude = lat, longitude = lon)

        // ---- 1. Header: City name (secondary color, CAPTION1) ----
        val headerText = Text.Builder(context, cityName)
            .setTypography(Typography.TYPOGRAPHY_CAPTION1)
            .setColor(ColorBuilders.argb(COLOR_HEADER))
            .build()

        val headerPadding = ModifiersBuilders.Padding.Builder()
            .setStart(DimensionBuilders.dp(12f))
            .setEnd(DimensionBuilders.dp(12f))
            .setTop(DimensionBuilders.dp(6f))
            .setBottom(DimensionBuilders.dp(2f))
            .build()

        val headerRow = LayoutElementBuilders.Row.Builder()
            .setWidth(DimensionBuilders.expand())
            .setHeight(DimensionBuilders.wrap())
            .setModifiers(
                ModifiersBuilders.Modifiers.Builder()
                    .setPadding(headerPadding)
                    .build()
            )
            .addContent(headerText)
            .build()

        // ---- 2. Divider: small spacer below city name ----
        val dividerSpacer = LayoutElementBuilders.Spacer.Builder()
            .setWidth(DimensionBuilders.expand())
            .setHeight(DimensionBuilders.dp(4f))
            .build()

        // ---- 3. List: 5 prayer rows (name left, time right) ----
        val rowPadding = ModifiersBuilders.Padding.Builder()
            .setStart(DimensionBuilders.dp(12f))
            .setEnd(DimensionBuilders.dp(12f))
            .setTop(DimensionBuilders.dp(3f))
            .setBottom(DimensionBuilders.dp(3f))
            .build()

        val column = LayoutElementBuilders.Column.Builder()
            .setWidth(DimensionBuilders.expand())
            .setHeight(DimensionBuilders.wrap())
            .addContent(headerRow)
            .addContent(dividerSpacer)

        for (prayer in prayers) {
            val nameText = Text.Builder(context, prayer.name)
                .setTypography(Typography.TYPOGRAPHY_BODY2)
                .setColor(ColorBuilders.argb(COLOR_PRAYER_NAME))
                .build()

            val timeText = Text.Builder(context, prayer.time)
                .setTypography(Typography.TYPOGRAPHY_TITLE3)
                .setColor(ColorBuilders.argb(COLOR_TIME))
                .build()

            // Spacer between name and time so time aligns right
            val rowSpacer = LayoutElementBuilders.Spacer.Builder()
                .setWidth(DimensionBuilders.expand())
                .setHeight(DimensionBuilders.dp(1f))
                .build()

            val prayerRow = LayoutElementBuilders.Row.Builder()
                .setWidth(DimensionBuilders.expand())
                .setHeight(DimensionBuilders.wrap())
                .setModifiers(
                    ModifiersBuilders.Modifiers.Builder()
                        .setPadding(rowPadding)
                        .build()
                )
                .addContent(nameText)
                .addContent(rowSpacer)
                .addContent(timeText)
                .build()

            column.addContent(prayerRow)
        }

        return PrimaryLayout.Builder(deviceParameters)
            .setResponsiveContentInsetEnabled(true)
            .setContent(column.build())
            .build()
    }
}
