package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll

@Stable
class HideableAppBarState {
    var heightOffset by mutableFloatStateOf(0f)
        private set

    val nestedScrollConnection: NestedScrollConnection = object : NestedScrollConnection {
        override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
            val delta = available.y
            if (delta < 0f && source == NestedScrollSource.Drag) {
                val newOffset = (heightOffset + delta).coerceAtMost(0f)
                val consumed = newOffset - heightOffset
                heightOffset = newOffset
                if (consumed != 0f) return Offset(0f, consumed)
            }
            return Offset.Zero
        }

        override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
            val delta = available.y
            if (delta > 0f && source == NestedScrollSource.Drag) {
                val newOffset = (heightOffset + delta).coerceAtLeast(0f)
                val unconsumed = delta - (newOffset - heightOffset)
                heightOffset = newOffset
                return Offset(0f, unconsumed)
            }
            return Offset.Zero
        }
    }

    fun reset() {
        heightOffset = 0f
    }
}

@Composable
fun rememberHideableAppBarState(): HideableAppBarState {
    return remember { HideableAppBarState() }
}

@OptIn(ExperimentalMaterial3Api::class)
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
