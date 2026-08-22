package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.nestedScroll

@Composable
fun OrbitScreenScaffold(
    nestedScrollConnection: NestedScrollConnection,
    snackbarHostState: SnackbarHostState,
    topBar: @Composable () -> Unit,
    bottomBar: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(nestedScrollConnection),
        topBar = topBar,
        bottomBar = bottomBar,
        snackbarHost = { androidx.compose.material3.SnackbarHost(snackbarHostState) },
        content = content,
    )
}
