package com.kreedaankana.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.ImeAction

@Composable
fun AuthScreen(
    paddingValues: PaddingValues,
    onSignIn: (String, String, String) -> Unit
) {
    var teamName by remember { mutableStateOf("") }
    var village by remember { mutableStateOf("") }
    var captain by remember { mutableStateOf("") }

    ScreenColumn(
        paddingValues = paddingValues,
        title = "Kreeda-Ankana",
        subtitle = "Community ground and match organizer"
    ) {
        VenuePreview()
        KreedaTextField(
            value = teamName,
            onValueChange = { teamName = it },
            label = "Team name",
            placeholder = "Titan squad",
            icon = Icons.Default.Groups
        )
        KreedaTextField(
            value = village,
            onValueChange = { village = it },
            label = "Village",
            placeholder = "Janapura",
            icon = Icons.Default.LocationCity
        )
        KreedaTextField(
            value = captain,
            onValueChange = { captain = it },
            label = "Captain name",
            placeholder = "Ravi",
            icon = Icons.Default.Person,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done)
        )
        PrimaryButton(
            text = "Enter command center",
            onClick = { onSignIn(teamName, village, captain) }
        )
    }
}
