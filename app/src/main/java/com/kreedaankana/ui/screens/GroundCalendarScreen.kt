package com.kreedaankana.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kreedaankana.domain.model.Booking
import com.kreedaankana.domain.model.Ground
import com.kreedaankana.ui.theme.ElectricLime
import com.kreedaankana.ui.theme.Outline
import com.kreedaankana.ui.theme.PanelAlt
import com.kreedaankana.ui.theme.WarningCrimson

@Composable
fun GroundCalendarScreen(
    paddingValues: PaddingValues,
    ground: Ground?,
    bookings: List<Booking>,
    today: String,
    onBack: () -> Unit,
    onSlotSelected: (Int) -> Unit
) {
    val hours = ground?.let { (it.openHour until it.closeHour).toList() }.orEmpty()
    val groundBookings = bookings.filter { it.groundId == ground?.id && it.date == today }

    ScreenColumn(
        paddingValues = paddingValues,
        title = ground?.name ?: "Ground Calendar",
        subtitle = "$today - tap an available hour",
        onBack = onBack
    ) {
        SectionLabel("Availability matrix")
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(hours, key = { it }) { hour ->
                val booking = groundBookings.firstOrNull { it.startHour == hour }
                val available = booking == null
                Box(
                    modifier = Modifier
                        .aspectRatio(1.45f)
                        .background(
                            color = if (available) ElectricLime else PanelAlt,
                            shape = MaterialTheme.shapes.medium
                        )
                        .border(1.dp, if (available) ElectricLime else Outline, MaterialTheme.shapes.medium)
                        .clickable(enabled = available) { onSlotSelected(hour) }
                        .padding(10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (available) "$hour:00" else "${booking?.teamName}\n$hour:00",
                        color = if (available) Color.Black else WarningCrimson,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        if (hours.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(PanelAlt),
                contentAlignment = Alignment.Center
            ) {
                Text("Ground not found.")
            }
        }
    }
}
