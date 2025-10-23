package com.julesmeister.orbitandchill.ui.screens.moon

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.getMoonSignCorrespondences

/**
 * Components for moon magical correspondences
 */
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
        // Pre-calculate correspondences to avoid repeated function calls during recomposition
        val zodiacCorrespondences = remember {
            listOf(
                Triple("♈︎", "Aries", getMoonSignCorrespondences("aries")),
                Triple("♉︎", "Taurus", getMoonSignCorrespondences("taurus")),
                Triple("♊︎", "Gemini", getMoonSignCorrespondences("gemini")),
                Triple("♋︎", "Cancer", getMoonSignCorrespondences("cancer")),
                Triple("♌︎", "Leo", getMoonSignCorrespondences("leo")),
                Triple("♍︎", "Virgo", getMoonSignCorrespondences("virgo")),
                Triple("♎︎", "Libra", getMoonSignCorrespondences("libra")),
                Triple("♏︎", "Scorpio", getMoonSignCorrespondences("scorpio")),
                Triple("♐︎", "Sagittarius", getMoonSignCorrespondences("sagittarius")),
                Triple("♑︎", "Capricorn", getMoonSignCorrespondences("capricorn")),
                Triple("♒︎", "Aquarius", getMoonSignCorrespondences("aquarius")),
                Triple("♓︎", "Pisces", getMoonSignCorrespondences("pisces"))
            )
        }

        CollapsibleSection(
            title = "✦ Moon Sign Correspondences",
            isExpanded = expandedSigns,
            onToggle = { expandedSigns = !expandedSigns },
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        ) {
            zodiacCorrespondences.forEach { (symbol, name, correspondences) ->
                ZodiacSignSection(symbol, name, correspondences)
            }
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
