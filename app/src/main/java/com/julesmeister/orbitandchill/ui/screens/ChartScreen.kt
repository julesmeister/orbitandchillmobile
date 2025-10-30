package com.julesmeister.orbitandchill.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.viewmodel.ChartUiState
import com.julesmeister.orbitandchill.viewmodel.ChartViewModel
import com.julesmeister.orbitandchill.viewmodel.PersonsViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChartScreen(
    onNavigateToPersons: () -> Unit,
    preselectedPersonId: String? = null
) {
    val context = LocalContext.current

    // Get PersonsViewModel to access list of persons
    val personsViewModel: PersonsViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return PersonsViewModel(context.applicationContext as android.app.Application) as T
            }
        }
    )

    val chartViewModel: ChartViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                return ChartViewModel(context.applicationContext as android.app.Application) as T
            }
        }
    )

    val persons by personsViewModel.persons.collectAsState()
    val selectedPerson by chartViewModel.selectedPerson.collectAsState()
    val chartUiState by chartViewModel.chartUiState.collectAsState()

    val coroutineScope = rememberCoroutineScope()

    var expanded by remember { mutableStateOf(false) }
    var showHealthForecast by remember { mutableStateOf(false) }
    var showPdfExportDialog by remember { mutableStateOf(false) }
    var pdfExportMessage by remember { mutableStateOf<String?>(null) }
    var captureChartForPdf by remember { mutableStateOf(false) }
    var hasStoragePermission by remember {
        mutableStateOf(
            // Android 13+ doesn't need WRITE_EXTERNAL_STORAGE for public Documents directory
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    // Permission launcher for storage access
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasStoragePermission = isGranted
        if (isGranted && chartUiState is ChartUiState.Success) {
            // Permission granted, trigger chart capture
            captureChartForPdf = true
        } else if (!isGranted) {
            pdfExportMessage = "Storage permission denied. Cannot export PDF."
            showPdfExportDialog = true
        }
    }

    // Handle preselected person from navigation
    LaunchedEffect(preselectedPersonId, persons) {
        if (preselectedPersonId != null && persons.isNotEmpty()) {
            val person = persons.find { it.id == preselectedPersonId }
            if (person != null && selectedPerson?.id != preselectedPersonId) {
                chartViewModel.selectPerson(person)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Natal Chart")

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // PDF export button - only show when chart is loaded
                            if (chartUiState is ChartUiState.Success) {
                                IconButton(
                                    onClick = {
                                        if (hasStoragePermission) {
                                            // Permission already granted, trigger chart capture
                                            captureChartForPdf = true
                                        } else {
                                            // Request permission on Android 12 and below
                                            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
                                                permissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
                                            } else {
                                                // Android 13+, no permission needed
                                                captureChartForPdf = true
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.PictureAsPdf,
                                        contentDescription = "Export to PDF",
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            // Refresh button - only show when chart is loaded
                            if (chartUiState is ChartUiState.Success) {
                                IconButton(
                                    onClick = { chartViewModel.refreshChart() }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Refresh,
                                        contentDescription = "Refresh chart",
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            // Person selector dropdown
                            PersonSelector(
                                persons = persons,
                                selectedPerson = selectedPerson,
                                expanded = expanded,
                                onExpandChange = { expanded = it },
                                onPersonSelected = { person ->
                                    chartViewModel.selectPerson(person)
                                }
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        when (val state = chartUiState) {
            is ChartUiState.Empty -> {
                if (persons.isEmpty()) {
                    EmptyChartState(
                        onNavigateToPersons = onNavigateToPersons,
                        modifier = Modifier.padding(paddingValues)
                    )
                } else {
                    EmptySelectionState(modifier = Modifier.padding(paddingValues))
                }
            }
            is ChartUiState.Loading -> {
                LoadingState(modifier = Modifier.padding(paddingValues))
            }
            is ChartUiState.Success -> {
                ChartContentView(
                    person = selectedPerson!!,
                    paddingValues = paddingValues,
                    chartData = state.chartData,
                    onHealthForecastClick = { showHealthForecast = true },
                    captureChartForPdf = captureChartForPdf,
                    onChartCaptured = { headerBitmap, chartBitmap, qualitiesBitmap, aspectsBitmap ->
                        captureChartForPdf = false
                        // Export to PDF with all captured screenshots
                        chartViewModel.exportToPdf(
                            context = context,
                            person = selectedPerson!!,
                            chartData = state.chartData,
                            headerBitmap = headerBitmap,
                            chartBitmap = chartBitmap,
                            qualitiesBitmap = qualitiesBitmap,
                            aspectsBitmap = aspectsBitmap,
                            onSuccess = { path ->
                                pdfExportMessage = "PDF saved to:\n$path"
                                showPdfExportDialog = true
                            },
                            onError = { error ->
                                pdfExportMessage = "Error: $error"
                                showPdfExportDialog = true
                            }
                        )
                    }
                )
            }
            is ChartUiState.Error -> {
                ErrorState(
                    message = state.message,
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
    }

    // Health Forecast Screen overlay
    if (showHealthForecast && selectedPerson != null) {
        HealthForecastScreen(
            person = selectedPerson,
            onBack = { showHealthForecast = false }
        )
    }

    // PDF export result dialog
    if (showPdfExportDialog && pdfExportMessage != null) {
        AlertDialog(
            onDismissRequest = {
                showPdfExportDialog = false
                pdfExportMessage = null
            },
            title = {
                Text(
                    text = if (pdfExportMessage!!.startsWith("Error")) "Export Failed" else "Export Successful"
                )
            },
            text = {
                Text(text = pdfExportMessage!!)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showPdfExportDialog = false
                        pdfExportMessage = null
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}
