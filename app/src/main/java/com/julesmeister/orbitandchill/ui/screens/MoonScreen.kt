package com.julesmeister.orbitandchill.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.ui.screens.moon.CurrentMoonPhaseCard
import com.julesmeister.orbitandchill.ui.screens.moon.MoonTransitsContent
import com.julesmeister.orbitandchill.ui.screens.moon.MoonCorrespondencesContent
import com.julesmeister.orbitandchill.viewmodel.MoonTransitUiState
import com.julesmeister.orbitandchill.viewmodel.MoonTransitViewModel

/**
 * Main Moon Screen with transits and magical correspondences
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoonScreen(viewModel: MoonTransitViewModel = viewModel()) {
    var selectedTabIndex by remember { mutableStateOf(0) }
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Moon Magic") },
                actions = {
                    IconButton(onClick = { viewModel.refresh() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                    }
                }
            )
        }
    ) { paddingValues ->
        when (uiState) {
            is MoonTransitUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        com.julesmeister.orbitandchill.ui.components.WavyCircularProgressIndicator()
                        Text(
                            text = "Loading moon transits...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            is MoonTransitUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = (uiState as MoonTransitUiState.Error).message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
            is MoonTransitUiState.Success -> {
                val successState = uiState as MoonTransitUiState.Success
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    // Current Moon Phase Card
                    CurrentMoonPhaseCard(
                        phase = successState.currentPhase,
                        sign = successState.currentSign
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Split button tabs for Transits and Correspondences
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .height(48.dp),
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        // Transits tab
                        Surface(
                            onClick = { selectedTabIndex = 0 },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            shape = RoundedCornerShape(
                                topStart = 16.dp,
                                bottomStart = 16.dp,
                                topEnd = 4.dp,
                                bottomEnd = 4.dp
                            ),
                            color = if (selectedTabIndex == 0)
                                MaterialTheme.colorScheme.primaryContainer
                            else
                                MaterialTheme.colorScheme.surfaceContainerHigh,
                            tonalElevation = if (selectedTabIndex == 0) 3.dp else 1.dp
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Transits",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = if (selectedTabIndex == 0)
                                        MaterialTheme.colorScheme.onPrimaryContainer
                                    else
                                        MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        // Correspondences tab
                        Surface(
                            onClick = { selectedTabIndex = 1 },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            shape = RoundedCornerShape(
                                topStart = 4.dp,
                                bottomStart = 4.dp,
                                topEnd = 16.dp,
                                bottomEnd = 16.dp
                            ),
                            color = if (selectedTabIndex == 1)
                                MaterialTheme.colorScheme.primaryContainer
                            else
                                MaterialTheme.colorScheme.surfaceContainerHigh,
                            tonalElevation = if (selectedTabIndex == 1) 3.dp else 1.dp
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Correspondences",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = if (selectedTabIndex == 1)
                                        MaterialTheme.colorScheme.onPrimaryContainer
                                    else
                                        MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Tab content
                    when (selectedTabIndex) {
                        0 -> MoonTransitsContent(
                            transits = successState.transits,
                            calendar = successState.calendar
                        )
                        1 -> MoonCorrespondencesContent()
                    }
                }
            }
        }
    }
}
