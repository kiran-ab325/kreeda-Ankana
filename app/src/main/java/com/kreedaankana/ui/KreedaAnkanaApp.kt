package com.kreedaankana.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost

import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kreedaankana.ui.navigation.KreedaNavGraph
import com.kreedaankana.ui.theme.KreedaAnkanaTheme

@Composable
fun KreedaAnkanaApp(container: KreedaAppContainer) {
    val viewModel: KreedaViewModel = viewModel(
        factory = KreedaViewModelFactory(container)
    )
    val snackbarHostState = remember { SnackbarHostState() }

    KreedaAnkanaTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            KreedaNavGraph(
                viewModel = viewModel,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                showSnackbar = { message ->
                    LaunchedEffect(message) {
                        snackbarHostState.showSnackbar(message)
                        viewModel.clearMessage()
                    }
                }
            )
        }
    }
}
