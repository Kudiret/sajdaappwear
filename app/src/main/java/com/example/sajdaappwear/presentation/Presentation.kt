package com.example.sajdaappwear.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.ButtonDefaults
import androidx.wear.compose.material.Card
import androidx.wear.compose.material.CardDefaults
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.ChipDefaults
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.dialog.Alert
import androidx.wear.compose.material.dialog.Dialog
import com.example.sajdaappwear.prayer.PrayerTimeHelper

// ---- Home Screen (Dashboard) ----

@Composable
fun HomeScreen(
    onSelectLocationClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colors.background,
                        MaterialTheme.colors.surface.copy(alpha = 0.6f)
                    )
                )
            )
            .padding(horizontal = 12.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Header: placeholder icon + title
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        MaterialTheme.colors.primary.copy(alpha = 0.3f),
                        shape = MaterialTheme.shapes.medium
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "۞",
                    style = MaterialTheme.typography.title1,
                    color = MaterialTheme.colors.secondary
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Sajda",
                style = MaterialTheme.typography.title1,
                color = MaterialTheme.colors.onBackground,
                textAlign = TextAlign.Center
            )
        }

        // Action: wide chip "Выбрать локацию"
        Chip(
            onClick = onSelectLocationClick,
            label = {
                Text(
                    text = "Выбрать локацию",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.body1
                )
            },
            icon = {
                Text(
                    text = "📍",
                    style = MaterialTheme.typography.body1
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(min = 48.dp),
            colors = ChipDefaults.primaryChipColors(
                backgroundColor = MaterialTheme.colors.primary,
                contentColor = MaterialTheme.colors.onPrimary
            )
        )

        // Footer
        Text(
            text = "Prayer Times for Wear OS",
            style = MaterialTheme.typography.caption2,
            color = MaterialTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 8.dp)
        )
    }
}

// ---- Prayer Times List (for dialog) ----

@Composable
fun PrayerTimesList(
    prayerTimes: List<PrayerTimeHelper.PrayerTime>,
    nextPrayerIndex: Int,
    modifier: Modifier = Modifier
) {
    val listState = rememberScalingLazyListState()
    ScalingLazyColumn(
        state = listState,
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(prayerTimes.size) { index ->
            PrayerTimeRow(
                name = prayerTimes[index].name,
                time = prayerTimes[index].time,
                isNext = index == nextPrayerIndex
            )
        }
    }
}

@Composable
private fun PrayerTimeRow(
    name: String,
    time: String,
    isNext: Boolean,
    modifier: Modifier = Modifier
) {
    val bgColor = if (isNext) {
        MaterialTheme.colors.secondary.copy(alpha = 0.25f)
    } else {
        MaterialTheme.colors.surface
    }
    val textColor = if (isNext) MaterialTheme.colors.secondary else MaterialTheme.colors.onSurface
    Card(
        onClick = { },
        modifier = modifier.fillMaxWidth(),
        contentColor = textColor
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(bgColor)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = name,
                style = MaterialTheme.typography.body1,
                color = textColor
            )
            Text(
                text = time,
                style = MaterialTheme.typography.title3,
                color = textColor
            )
        }
    }
}

/** Returns index of the next upcoming prayer (0-based), or 0 if all passed. */
fun nextPrayerIndex(prayerTimes: List<PrayerTimeHelper.PrayerTime>): Int {
    if (prayerTimes.isEmpty()) return 0
    val now = java.util.Calendar.getInstance()
    val currentMinutes = now.get(java.util.Calendar.HOUR_OF_DAY) * 60 + now.get(java.util.Calendar.MINUTE)
    for (i in prayerTimes.indices) {
        val (h, m) = prayerTimes[i].time.split(":").map { it.toIntOrNull() ?: 0 }
        val prayerMinutes = h * 60 + m
        if (prayerMinutes > currentMinutes) return i
    }
    return 0
}

// ---- Prayer Times Result Dialog (full-screen style) ----

@Composable
fun PrayerTimesDialog(
    prayerTimes: List<PrayerTimeHelper.PrayerTime>,
    coordinatesText: String,
    onDismiss: () -> Unit
) {
    val nextIndex = nextPrayerIndex(prayerTimes)
    Dialog(
        showDialog = true,
        onDismissRequest = onDismiss
    ) {
        Alert(
            modifier = Modifier.padding(8.dp),
            backgroundColor = MaterialTheme.colors.surface,
            title = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Время Намаза",
                        style = MaterialTheme.typography.title2,
                        color = MaterialTheme.colors.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = coordinatesText,
                        style = MaterialTheme.typography.caption2,
                        color = MaterialTheme.colors.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            },
            negativeButton = {
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.size(ButtonDefaults.DefaultButtonSize),
                    colors = ButtonDefaults.primaryButtonColors(
                        backgroundColor = MaterialTheme.colors.surface,
                        contentColor = MaterialTheme.colors.onSurface
                    )
                ) {
                    Text("Закрыть")
                }
            },
            positiveButton = {
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.size(ButtonDefaults.DefaultButtonSize),
                    colors = ButtonDefaults.primaryButtonColors(
                        backgroundColor = MaterialTheme.colors.primary,
                        contentColor = MaterialTheme.colors.onPrimary
                    )
                ) {
                    Text("OK")
                }
            },
            content = {
                PrayerTimesList(
                    prayerTimes = prayerTimes,
                    nextPrayerIndex = nextIndex,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 180.dp)
                )
            }
        )
    }
}
