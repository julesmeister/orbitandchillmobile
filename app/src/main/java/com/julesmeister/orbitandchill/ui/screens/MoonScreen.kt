package com.julesmeister.orbitandchill.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.julesmeister.orbitandchill.data.MoonDay
import com.julesmeister.orbitandchill.data.MoonPhase
import com.julesmeister.orbitandchill.data.MoonTransit
import com.julesmeister.orbitandchill.data.getMoonSignCorrespondences
import com.julesmeister.orbitandchill.viewmodel.MoonTransitUiState
import com.julesmeister.orbitandchill.viewmodel.MoonTransitViewModel
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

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
                    CircularProgressIndicator()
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

@Composable
fun CurrentMoonPhaseCard(phase: MoonPhase, sign: String) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = phase.emoji,
                style = MaterialTheme.typography.displayLarge,
                modifier = Modifier.padding(16.dp)
            )

            Text(
                text = phase.phaseName,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Moon in ${sign.replaceFirstChar { it.uppercase() }}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = LocalDateTime.now().format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy")),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = phase.illumination.toFloat(),
                modifier = Modifier.fillMaxWidth(0.7f),
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                trackColor = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.3f)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "${(phase.illumination * 100).toInt()}% Illuminated",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
fun MoonTransitsContent(transits: List<MoonTransit>, calendar: List<MoonDay>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Upcoming Moon Sign Transits",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        items(transits) { transit ->
            MoonTransitCard(transit)
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Daily Moon Calendar",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        items(calendar) { moonDay ->
            MoonDayCard(moonDay)
        }
    }
}

@Composable
fun MoonTransitCard(transit: MoonTransit) {
    val dateFormatter = DateTimeFormatter.ofPattern("MMM d, h:mm a")
    val correspondences = getMoonSignCorrespondences(transit.sign)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "Moon in ${transit.sign.replaceFirstChar { it.uppercase() }}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Enters",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                    )
                    Text(
                        text = transit.startTime.format(dateFormatter),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Exits",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                    )
                    Text(
                        text = transit.endTime.format(dateFormatter),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Magical correspondences
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Best for:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                )
                correspondences.forEach { correspondence ->
                    Text(
                        text = correspondence,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}

@Composable
fun MoonDayCard(moonDay: MoonDay) {
    val dateFormatter = DateTimeFormatter.ofPattern("EEE, MMM d")

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = if (moonDay.isVoidOfCourse)
            MaterialTheme.colorScheme.tertiaryContainer
        else
            MaterialTheme.colorScheme.surfaceContainerHigh,
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = moonDay.date.format(dateFormatter),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${moonDay.phase} • ${moonDay.sign.replaceFirstChar { it.uppercase() }}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    // Void of Course indicator
                    if (moonDay.isVoidOfCourse) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "⚠️ Void of Course",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }

                Text(
                    text = "${(moonDay.illumination * 100).toInt()}%",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (moonDay.magicalCorrespondences.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Column(
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    moonDay.magicalCorrespondences.take(3).forEach { correspondence ->
                        Text(
                            text = correspondence,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MoonCorrespondencesContent() {
    var expandedPhases by remember { mutableStateOf(true) }
    var expandedSigns by remember { mutableStateOf(false) }
    var expandedMonday by remember { mutableStateOf(false) }
    var expandedTools by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Magical Correspondences",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        // Moon Phase Magic - Purple/Violet theme
        CollapsibleSection(
            title = "🌙 Moon Phase Magic",
            isExpanded = expandedPhases,
            onToggle = { expandedPhases = !expandedPhases },
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ) {
            MiniCorrespondenceBox("🌑 New Moon", "New beginnings, setting intentions, planting seeds", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌒 Waxing Crescent", "Building energy, taking action, attracting desires", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌓 First Quarter", "Overcoming obstacles, making decisions, taking action", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌔 Waxing Gibbous", "Refining plans, adjusting course, preparation", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌕 Full Moon", "Peak power, manifestation, celebration, releasing", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌖 Waning Gibbous", "Gratitude, sharing wisdom, teaching", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌗 Last Quarter", "Letting go, breaking habits, clearing space", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌘 Waning Crescent", "Rest, reflection, meditation, preparing for new cycle", MaterialTheme.colorScheme.surface)
        }

        // Moon Sign Correspondences - Secondary color theme
        CollapsibleSection(
            title = "✦ Moon Sign Correspondences",
            isExpanded = expandedSigns,
            onToggle = { expandedSigns = !expandedSigns },
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        ) {
            ZodiacSignSection("♈︎", "Aries", getMoonSignCorrespondences("aries"))
            ZodiacSignSection("♉︎", "Taurus", getMoonSignCorrespondences("taurus"))
            ZodiacSignSection("♊︎", "Gemini", getMoonSignCorrespondences("gemini"))
            ZodiacSignSection("♋︎", "Cancer", getMoonSignCorrespondences("cancer"))
            ZodiacSignSection("♌︎", "Leo", getMoonSignCorrespondences("leo"))
            ZodiacSignSection("♍︎", "Virgo", getMoonSignCorrespondences("virgo"))
            ZodiacSignSection("♎︎", "Libra", getMoonSignCorrespondences("libra"))
            ZodiacSignSection("♏︎", "Scorpio", getMoonSignCorrespondences("scorpio"))
            ZodiacSignSection("♐︎", "Sagittarius", getMoonSignCorrespondences("sagittarius"))
            ZodiacSignSection("♑︎", "Capricorn", getMoonSignCorrespondences("capricorn"))
            ZodiacSignSection("♒︎", "Aquarius", getMoonSignCorrespondences("aquarius"))
            ZodiacSignSection("♓︎", "Pisces", getMoonSignCorrespondences("pisces"))
        }

        // Monday Correspondences - Tertiary color theme
        CollapsibleSection(
            title = "📅 Lunar Day (Monday)",
            isExpanded = expandedMonday,
            onToggle = { expandedMonday = !expandedMonday },
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
        ) {
            MiniCorrespondenceBox("🔮 Divination", "Psychic work and future sight", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("💭 Dream Magic", "Lucid dreaming and dream interpretation", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("💙 Emotional Healing", "Processing feelings and inner work", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌊 Water Magic", "Cleansing, purification, flow", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌸 Feminine Mysteries", "Goddess work and divine feminine", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌱 Fertility Rituals", "Growth, abundance, creation", MaterialTheme.colorScheme.surface)
        }

        // Lunar Tools - Error/accent color theme
        CollapsibleSection(
            title = "🔮 Lunar Herbs & Crystals",
            isExpanded = expandedTools,
            onToggle = { expandedTools = !expandedTools },
            containerColor = MaterialTheme.colorScheme.errorContainer,
            contentColor = MaterialTheme.colorScheme.onErrorContainer
        ) {
            Text(
                text = "Herbs",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onErrorContainer,
                modifier = Modifier.padding(vertical = 4.dp)
            )
            MiniCorrespondenceBox("🌸 Jasmine", "Moon magic, love, dreams", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌼 Moonflower", "Lunar energy, night magic", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌿 Mugwort", "Psychic visions, protection", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌹 White Rose", "Purity, lunar blessings", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌳 Willow", "Moon magic, wishes, healing", MaterialTheme.colorScheme.surface)

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Crystals",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onErrorContainer,
                modifier = Modifier.padding(vertical = 4.dp)
            )
            MiniCorrespondenceBox("🤍 Moonstone", "Intuition, emotional balance", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("⚪ Selenite", "Cleansing, moon connection", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🦪 Pearl", "Wisdom, purity, lunar power", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("💎 Clear Quartz", "Amplification, clarity", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🔮 Labradorite", "Magic, transformation, moon energy", MaterialTheme.colorScheme.surface)

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Colors & Elements",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onErrorContainer,
                modifier = Modifier.padding(vertical = 4.dp)
            )
            MiniCorrespondenceBox("🤍 Silver", "Lunar energy, feminine power", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("⚪ White", "Purity, new beginnings", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("💙 Light Blue", "Intuition, peace, dreams", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("💜 Lavender", "Spiritual connection, calm", MaterialTheme.colorScheme.surface)
            MiniCorrespondenceBox("🌊 Water", "Emotions, intuition, cleansing", MaterialTheme.colorScheme.surface)
        }
    }
}

@Composable
fun CollapsibleSection(
    title: String,
    isExpanded: Boolean,
    onToggle: () -> Unit,
    containerColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onPrimaryContainer,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = containerColor,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = contentColor
                )
                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = contentColor
                )
            }

            if (isExpanded) {
                Spacer(modifier = Modifier.height(12.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    content()
                }
            }
        }
    }
}

@Composable
fun MiniCorrespondenceBox(
    label: String,
    description: String,
    containerColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.surfaceContainerHighest
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = containerColor,
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun ZodiacSignSection(
    symbol: String,
    signName: String,
    correspondences: List<String>
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Header with sign name only (no symbol due to emoji background issues)
            Text(
                text = signName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            // List of correspondences
            Column(
                modifier = Modifier.padding(start = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                correspondences.forEach { correspondence ->
                    Text(
                        text = correspondence,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun InfoCard(title: String, description: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodyMedium.fontSize * 1.5
            )
        }
    }
}
