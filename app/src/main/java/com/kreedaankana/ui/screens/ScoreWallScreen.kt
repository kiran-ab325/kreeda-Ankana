package com.kreedaankana.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Numbers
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
import com.kreedaankana.domain.model.MatchResult
import com.kreedaankana.ui.theme.MutedText

@Composable
fun ScoreWallScreen(
    paddingValues: PaddingValues,
    scores: List<MatchResult>,
    onBack: () -> Unit,
    onAddResult: (String, String, String, String, String) -> Unit
) {
    var sport by remember { mutableStateOf("Volleyball") }
    var teamA by remember { mutableStateOf("") }
    var teamB by remember { mutableStateOf("") }
    var scoreA by remember { mutableStateOf("") }
    var scoreB by remember { mutableStateOf("") }

    ScreenColumn(
        paddingValues = paddingValues,
        title = "Score Wall",
        subtitle = "Verified community match ledger",
        onBack = onBack
    ) {
        InfoCard {
            KreedaTextField(sport, { sport = it }, label = "Sport", icon = Icons.Default.SportsSoccer)
            KreedaTextField(teamA, { teamA = it }, label = "Team A", placeholder = "Home team", icon = Icons.Default.Groups)
            KreedaTextField(teamB, { teamB = it }, label = "Team B", placeholder = "Away team", icon = Icons.Default.Groups)
            KreedaTextField(scoreA, { scoreA = it }, label = "Score A", placeholder = "0", icon = Icons.Default.Numbers)
            KreedaTextField(scoreB, { scoreB = it }, label = "Score B", placeholder = "0", icon = Icons.Default.Numbers)
            PrimaryButton("Add verified score") {
                onAddResult(sport, teamA, teamB, scoreA, scoreB)
            }
        }
        SectionLabel("Scoreboard")
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(scores, key = { it.id }) { result ->
                InfoCard(accented = true) {
                    Text(result.sport.uppercase(), style = MaterialTheme.typography.labelLarge, color = MutedText)
                    Text(
                        "${result.teamA} ${result.scoreA} - ${result.scoreB} ${result.teamB}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black
                    )
                    Text("${result.playedOn} - verified by both captains".uppercase(), color = MutedText)
                }
            }
        }
    }
}
