package com.kreedaankana.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.kreedaankana.domain.model.Ground
import com.kreedaankana.domain.model.Team
import com.kreedaankana.ui.theme.DisabledInk

@Composable
fun BookSlotScreen(
    paddingValues: PaddingValues,
    ground: Ground?,
    hour: Int,
    teams: List<Team>,
    onBack: () -> Unit,
    onBook: (String) -> Unit
) {
    val visibleTeams = remember(teams) {
        if (teams.isNotEmpty()) teams else listOf(
            Team("sample_1", "Titan Squad", "Janapura", "Ravi", "Football"),
            Team("sample_2", "Strike Team Zero", "Hosahalli", "Arjun", "Cricket"),
            Team("sample_3", "Phantom Elite", "Mallige", "Kiran", "Kabaddi")
        )
    }
    var sport by remember(ground) { mutableStateOf(ground?.sports?.firstOrNull().orEmpty()) }
    var selectedTeamId by remember(visibleTeams) { mutableStateOf(visibleTeams.firstOrNull()?.id.orEmpty()) }

    ScreenColumn(
        paddingValues = paddingValues,
        title = "Confirm Reservation",
        subtitle = "Transaction will be finalized on confirmation",
        onBack = onBack
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            TargetCard(
                label = "Target field node",
                value = ground?.name ?: "Unknown Arena",
                icon = stadiumIcon()
            )
            TargetCard(
                label = "Target chrono segment",
                value = "%02d:00 - %02d:00 HRS".format(hour, hour + 1),
                icon = scheduleIcon()
            )
        }

        VenuePreview()

        KreedaTextField(
            value = sport,
            onValueChange = { sport = it },
            label = "Target sport activity",
            placeholder = "e.g. 5-a-side football",
            icon = Icons.Default.SportsSoccer,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done)
        )

        SectionLabel("Select core register group")
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            visibleTeams.forEachIndexed { index, team ->
                TeamOptionCard(
                    name = team.name,
                    detail = "${team.primarySport} - ${team.village}",
                    selected = selectedTeamId == team.id,
                    icon = teamIcon(index),
                    onClick = { selectedTeamId = team.id }
                )
            }
        }

        Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
            PrimaryButton("Process atomic allocation") {
                onBook(sport)
            }
        }
        Text(
            text = "Room saves offline first. Firebase transaction confirms the slot when connected.",
            style = MaterialTheme.typography.labelSmall,
            color = DisabledInk,
            fontWeight = FontWeight.Bold
        )
    }
}
