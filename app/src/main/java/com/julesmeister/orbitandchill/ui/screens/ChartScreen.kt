package com.julesmeister.orbitandchill.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Build
import androidx.core.content.FileProvider
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.ui.components.*
import com.julesmeister.orbitandchill.ui.components.BannerAdView
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarZone
import com.julesmeister.orbitandchill.ui.components.OrbitAppBarTitle
import com.julesmeister.orbitandchill.ui.screens.chart.*
import com.julesmeister.orbitandchill.ui.dialogs.SubscriptionDialog
import com.julesmeister.orbitandchill.ui.dialogs.PrivacyPolicyDialog
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.data.HiddenStem
import com.julesmeister.orbitandchill.data.LuckPillar
import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.ui.screens.bazi.HiddenStemInfoScreen
import com.julesmeister.orbitandchill.ui.screens.bazi.LuckPillarInfoScreen
import com.julesmeister.orbitandchill.ui.screens.bazi.PillarInfoScreen
import com.julesmeister.orbitandchill.ui.screens.qimen.MainPalaceInfoScreen
import com.julesmeister.orbitandchill.ui.screens.qimen.NinePalacesInfoScreen
import com.julesmeister.orbitandchill.viewmodel.ChartUiState
import com.julesmeister.orbitandchill.viewmodel.ChartViewModel
import com.julesmeister.orbitandchill.viewmodel.PersonsViewModel
import kotlinx.coroutines.launch
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChartScreen(
    onNavigateToPersons: () -> Unit,
    preselectedPersonId: String? = null,
    onNavigateToSettings: () -> Unit = {}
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
    val isCurrentDayChartMode by chartViewModel.isCurrentDayChartMode.collectAsState()
    val chartSystem by chartViewModel.chartSystem.collectAsState()

    val coroutineScope = rememberCoroutineScope()

    // Adaptive layout detection
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    val snackbarHostState = remember { SnackbarHostState() }
    val appBarState = rememberHideableAppBarState()

    var expanded by remember { mutableStateOf(false) }
    var moreMenuExpanded by remember { mutableStateOf(false) }
    var showHealthForecast by remember { mutableStateOf(false) }
    var showPillarInfoScreen by remember { mutableStateOf<com.julesmeister.orbitandchill.data.BaziChart?>(null) }
    var showLuckPillarInfoScreen by remember { mutableStateOf<List<LuckPillar>?>(null) }
    var showHiddenStemInfoScreen by remember { mutableStateOf<List<HiddenStem>?>(null) }
    var showNinePalacesInfoScreen by remember { mutableStateOf<QimenChart?>(null) }
    var showMainPalaceInfoScreen by remember { mutableStateOf(false) }
    var captureChartForPdf by remember { mutableStateOf(false) }
    var pdfExportState by remember { mutableStateOf<com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState>(com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Hidden) }
    var showSubscriptionDialog by remember { mutableStateOf(false) }
    var showPrivacyPolicyDialog by remember { mutableStateOf(false) }

    // Track if initial preselection has been handled to prevent reverting when persons list updates
    var initialPreselectionHandled by remember { mutableStateOf(false) }

    // Career export states
    var isExportingCareerPdf by remember { mutableStateOf(false) }
    var isExportingCareerImage by remember { mutableStateOf(false) }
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
        if (!isGranted) {
            pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Error("Storage permission denied. Cannot export PDF.")
        }
    }

    // Handle preselected person from navigation (only on initial load)
    // Also refresh when person data changes (e.g. edited birth time, location)
    LaunchedEffect(preselectedPersonId, persons) {
        // Only apply preselectedPersonId on initial load, not when persons list updates
        // from transit preferences being saved (which would revert manual person selection)
        if (!initialPreselectionHandled && preselectedPersonId != null && persons.isNotEmpty()) {
            val person = persons.find { it.id == preselectedPersonId }
            if (person != null) {
                val current = selectedPerson
                if (current == null || current.id != preselectedPersonId) {
                    // Different person selected
                    chartViewModel.selectPerson(person)
                } else if (current.name != person.name ||
                    current.birthDateTime != person.birthDateTime ||
                    current.birthPlace != person.birthPlace ||
                    current.latitude != person.latitude ||
                    current.longitude != person.longitude ||
                    current.timezone != person.timezone
                ) {
                    // Same person but data was edited — force recalculate
                    chartViewModel.selectPerson(person)
                }
            }
            initialPreselectionHandled = true
        }
    }

    Scaffold(
        modifier = Modifier.nestedScroll(appBarState.nestedScrollConnection),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            OrbitAppBarZone(hideableState = appBarState) {
                TopAppBar(
                    title = {
                        val personName = selectedPerson?.name
                        OrbitAppBarTitle(
                            "Natal Chart",
                            when {
                                isCurrentDayChartMode -> "Current"
                                personName != null -> personName
                                else -> "Select a person"
                            }
                        )
                    },
                    actions = {
                        ChartAppBarActionsMobile(
                            chartUiState = chartUiState,
                            persons = persons,
                            selectedPerson = selectedPerson,
                            personSelectorExpanded = expanded,
                            onPersonSelectorExpandChange = { expanded = it },
                            onPersonSelected = { person -> chartViewModel.selectPerson(person) },
                            moreMenuExpanded = moreMenuExpanded,
                            onMoreMenuExpandChange = { moreMenuExpanded = it },
                            onRefreshChart = { chartViewModel.refreshChart() },
                            onDisabledMenuTap = {
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar("Select a person first to view chart options")
                                }
                            },
                            onExportPdf = {
                                if (hasStoragePermission) {
                                    pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Exporting
                                    captureChartForPdf = true
                                } else {
                                    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
                                        permissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
                                    } else {
                                        pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Exporting
                                        captureChartForPdf = true
                                    }
                                }
                            },
                            onExportCareerPdf = {
                                if (hasStoragePermission) {
                                    pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Exporting
                                    isExportingCareerPdf = true
                                } else if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
                                    permissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
                                } else {
                                    pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Exporting
                                    isExportingCareerPdf = true
                                }
                            },
                            onExportCareerImage = {
                                if (hasStoragePermission) {
                                    pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Exporting
                                    isExportingCareerImage = true
                                } else if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
                                    permissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
                                } else {
                                    pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Exporting
                                    isExportingCareerImage = true
                                }
                            },
                            isCurrentDayChartMode = isCurrentDayChartMode,
                            onToggleCurrentDayChart = { chartViewModel.toggleCurrentDayChartMode() },
                            onShowSubscription = { showSubscriptionDialog = true },
                            onShowPrivacyPolicy = { showPrivacyPolicyDialog = true },
                            onShowSettings = onNavigateToSettings
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White,
                        actionIconContentColor = Color.White,
                    ),
                    windowInsets = WindowInsets(0),
                )
                Spacer(Modifier.height(8.dp))
            }
        },
        bottomBar = {
            BannerAdView()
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
                // For current day chart mode, person can be null
                // Otherwise, require a selected person
                val displayPerson = selectedPerson ?: if (isCurrentDayChartMode) {
                    null
                } else {
                    return@Scaffold
                }
                ChartContentView(
                    person = displayPerson,
                    paddingValues = paddingValues,
                    chartData = state.chartData,
                    chartSystem = chartSystem,
                    onSystemChanged = { chartViewModel.setChartSystem(it) },
                    onHealthForecastClick = { showHealthForecast = true },
                    onPillarsInfoClick = { chart -> showPillarInfoScreen = chart },
                    onLuckPillarInfoClick = { pillars -> showLuckPillarInfoScreen = pillars },
                    onHiddenStemInfoClick = { stems -> showHiddenStemInfoScreen = stems },
                    onNinePalacesInfoClick = { chart -> showNinePalacesInfoScreen = chart },
                    onMainPalaceInfoClick = { showMainPalaceInfoScreen = true },
                    captureChartForPdf = captureChartForPdf,
                    onChartCaptured = { headerBitmap, chartBitmap, qualitiesBitmap, housesBitmap, aspectsBitmaps, matrixBitmap ->
                        captureChartForPdf = false
                        // Export to PDF with all captured screenshots
                        val exportPerson = selectedPerson
                        if (exportPerson == null) {
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("Cannot export: no person selected")
                            }
                            return@ChartContentView
                        }
                        chartViewModel.exportToPdf(
                            context = context,
                            person = exportPerson,
                            chartData = state.chartData,
                            headerBitmap = headerBitmap,
                            chartBitmap = chartBitmap,
                            qualitiesBitmap = qualitiesBitmap,
                            housesBitmap = housesBitmap,
                            aspectsBitmaps = aspectsBitmaps,
                            matrixBitmap = matrixBitmap,
                            onSuccess = { path ->
                                pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Success(path, isImage = false)
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar("PDF exported successfully!")
                                }
                            },
                            onError = { error ->
                                pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Error(error)
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar("Export failed: $error")
                                }
                            }
                        )
                    },
                    isExportingCareerPdf = isExportingCareerPdf,
                    isExportingCareerImage = isExportingCareerImage,
                    onCareerExportComplete = { path, isImage ->
                        isExportingCareerPdf = false
                        isExportingCareerImage = false
                        pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Success(path, isImage = isImage)
                        coroutineScope.launch {
                            val message = if (isImage) "Image exported successfully!" else "PDF exported successfully!"
                            snackbarHostState.showSnackbar(message)
                        }
                    },
                    onCareerExportError = { error ->
                        isExportingCareerPdf = false
                        isExportingCareerImage = false
                        pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Error(error)
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Export failed: $error")
                        }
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
        androidx.activity.compose.BackHandler { showHealthForecast = false }
        HealthForecastScreen(
            person = selectedPerson,
            onBack = { showHealthForecast = false }
        )
    }

    // Pillar Info Screen overlay
    showPillarInfoScreen?.let { chart ->
        androidx.activity.compose.BackHandler { showPillarInfoScreen = null }
        PillarInfoScreen(
            baziChart = chart,
            onNavigateBack = { showPillarInfoScreen = null }
        )
    }

    // Luck Pillar Info Screen overlay
    showLuckPillarInfoScreen?.let { pillars ->
        androidx.activity.compose.BackHandler { showLuckPillarInfoScreen = null }
        LuckPillarInfoScreen(
            luckPillars = pillars,
            onNavigateBack = { showLuckPillarInfoScreen = null }
        )
    }

    // Hidden Stem Info Screen overlay
    showHiddenStemInfoScreen?.let { stems ->
        androidx.activity.compose.BackHandler { showHiddenStemInfoScreen = null }
        HiddenStemInfoScreen(
            hiddenStems = stems,
            onNavigateBack = { showHiddenStemInfoScreen = null }
        )
    }

    // Nine Palaces Info Screen overlay
    showNinePalacesInfoScreen?.let { qimenChart ->
        androidx.activity.compose.BackHandler { showNinePalacesInfoScreen = null }
        NinePalacesInfoScreen(
            qimenChart = qimenChart,
            onNavigateBack = { showNinePalacesInfoScreen = null }
        )
    }

    // Main Palace Info Screen overlay
    if (showMainPalaceInfoScreen) {
        androidx.activity.compose.BackHandler { showMainPalaceInfoScreen = false }
        MainPalaceInfoScreen(
            onNavigateBack = { showMainPalaceInfoScreen = false }
        )
    }

    // PDF export modal with wavy design
    ChartPdfExportHandler(
        pdfExportState = pdfExportState,
        context = context,
        onDismiss = {
            pdfExportState = com.julesmeister.orbitandchill.ui.components.pdfexport.PdfExportState.Hidden
        }
    )

    if (showSubscriptionDialog) {
        SubscriptionDialog(
            onDismiss = { showSubscriptionDialog = false },
            onSubscribeClick = {
                coroutineScope.launch {
                    snackbarHostState.showSnackbar("Subscription flow would start here")
                }
            },
            onShowPrivacyPolicy = { showPrivacyPolicyDialog = true }
        )
    }

    if (showPrivacyPolicyDialog) {
        PrivacyPolicyDialog(
            onDismiss = { showPrivacyPolicyDialog = false }
        )
    }
}
