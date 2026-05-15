package com.kreedaankana.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kreedaankana.domain.model.Team
import com.kreedaankana.ui.theme.MutedText

@Composable
fun TeamManagementScreen(
    paddingValues: PaddingValues,
    teams: List<Team>,
    onBack: () -> Unit,
    onSaveTeam: (String, String, String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var village by remember { mutableStateOf("") }
    var captain by remember { mutableStateOf("") }
    var sport by remember { mutableStateOf("") }

    ScreenColumn(
        paddingValues = paddingValues,
        title = "Team Roster",
        subtitle = "Maintain local teams for scheduling and score records",
        onBack = onBack
    ) {
        InfoCard {
            KreedaTextField(name, { name = it }, label = "Team name", placeholder = "Titan squad", icon = Icons.Default.Groups)
            KreedaTextField(village, { village = it }, label = "Village", placeholder = "Janapura", icon = Icons.Default.LocationCity)
            KreedaTextField(captain, { captain = it }, label = "Captain", placeholder = "Ravi", icon = Icons.Default.Person)
            KreedaTextField(sport, { sport = it }, label = "Primary sport", placeholder = "Football", icon = Icons.Default.SportsSoccer)
            PrimaryButton("Save team") {
                onSaveTeam(name, village, captain, sport)
            }
        }
        SectionLabel("Registered teams")
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(teams, key = { it.id }) { team ->
                InfoCard(accented = true) {
                    Text(team.name.uppercase(), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black)
                    Text("${team.village} - ${team.primarySport}".uppercase(), color = MutedText)
                    Text("CAPTAIN: ${team.captainName}".uppercase(), color = MutedText)
                }
            }
        }
    }
}
