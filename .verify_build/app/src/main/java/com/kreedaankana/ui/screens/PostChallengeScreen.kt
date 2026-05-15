package com.kreedaankana.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun PostChallengeScreen(
    paddingValues: PaddingValues,
    today: String,
    onBack: () -> Unit,
    onPost: (String, String) -> Unit
) {
    var sport by remember { mutableStateOf("Volleyball") }
    var targetDate by remember { mutableStateOf(today) }

    ScreenColumn(
        paddingValues = paddingValues,
        title = "Post Challenge",
        subtitle = "Invite nearby teams to negotiate a friendly match",
        onBack = onBack
    ) {
        KreedaTextField(
            value = sport,
            onValueChange = { sport = it },
            label = "Sport",
            placeholder = "Volleyball",
            icon = Icons.Default.SportsSoccer
        )
        KreedaTextField(
            value = targetDate,
            onValueChange = { targetDate = it },
            label = "Target date",
            placeholder = today,
            icon = Icons.Default.CalendarMonth
        )
        PrimaryButton("Publish open challenge") {
            onPost(sport, targetDate)
        }
    }
}
