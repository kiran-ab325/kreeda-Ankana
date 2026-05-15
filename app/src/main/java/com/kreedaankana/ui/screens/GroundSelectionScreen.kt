package com.kreedaankana.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kreedaankana.domain.model.Ground
import com.kreedaankana.ui.theme.MutedText

@Composable
fun GroundSelectionScreen(
    paddingValues: PaddingValues,
    grounds: List<Ground>,
    onBack: () -> Unit,
    onGroundSelected: (String) -> Unit
) {
    ScreenColumn(
        paddingValues = paddingValues,
        title = "Select Ground",
        subtitle = "Choose a field to inspect the daily calendar",
        onBack = onBack
    ) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(grounds, key = { it.id }) { ground ->
                InfoCard(accented = true) {
                    Text(
                        text = ground.name.uppercase(),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black
                    )
                    Text("${ground.village} - ${ground.openHour}:00 to ${ground.closeHour}:00", color = MutedText)
                    Text(ground.sports.joinToString("  |  ").uppercase(), color = MutedText)
                    SecondaryButton(
                        text = "Open calendar",
                        onClick = { onGroundSelected(ground.id) },
                        modifier = Modifier.clickable { onGroundSelected(ground.id) }
                    )
                }
            }
        }
    }
}
