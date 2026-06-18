package com.julesmeister.orbitandchill.ui.screens.moon

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.derivedStateOf
import kotlinx.coroutines.launch
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.getMoonSignCorrespondences
import com.julesmeister.orbitandchill.ui.components.BackToTopButton
import com.julesmeister.orbitandchill.ui.components.OrbitListCard
import com.julesmeister.orbitandchill.ui.components.OrbitListDivider
import com.julesmeister.orbitandchill.ui.components.OrbitListRow
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurface
import com.julesmeister.orbitandchill.ui.components.OrbitOnSurfaceVariant
import com.julesmeister.orbitandchill.ui.components.OrbitSectionLabel
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Components for moon magical correspondences
 */
@Composable
fun MoonCorrespondencesContent(modifier: Modifier = Modifier) {
    var expandedPhases by remember { mutableStateOf(true) }
    var expandedSigns by remember { mutableStateOf(false) }
    var expandedMonday by remember { mutableStateOf(false) }
    var expandedTools by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()
    val showBackToTop by remember {
        derivedStateOf { scrollState.value > 500 }
    }
    val coroutineScope = rememberCoroutineScope()

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
        // Moon Phase Magic
        CollapsibleGroupedSection(
            icon = Icons.Default.DarkMode,
            title = "Moon Phase Magic",
            isExpanded = expandedPhases,
            onToggle = { expandedPhases = !expandedPhases },
            animationDelay = 0,
        ) {
            val phases = listOf(
                "🌑 New Moon" to "New beginnings, setting intentions, planting seeds",
                "🌒 Waxing Crescent" to "Building energy, taking action, attracting desires",
                "🌓 First Quarter" to "Overcoming obstacles, making decisions, taking action",
                "🌔 Waxing Gibbous" to "Refining plans, adjusting course, preparation",
                "🌕 Full Moon" to "Peak power, manifestation, celebration, releasing",
                "🌖 Waning Gibbous" to "Gratitude, sharing wisdom, teaching",
                "🌗 Last Quarter" to "Letting go, breaking habits, clearing space",
                "🌘 Waning Crescent" to "Rest, reflection, meditation, preparing for new cycle",
            )
            phases.forEachIndexed { index, (label, desc) ->
                CorrespondenceRow(label = label, description = desc)
                if (index < phases.lastIndex) OrbitListDivider()
            }
        }

        // Moon Sign Correspondences
        val zodiacCorrespondences = remember {
            listOf(
                "Aries" to getMoonSignCorrespondences("aries"),
                "Taurus" to getMoonSignCorrespondences("taurus"),
                "Gemini" to getMoonSignCorrespondences("gemini"),
                "Cancer" to getMoonSignCorrespondences("cancer"),
                "Leo" to getMoonSignCorrespondences("leo"),
                "Virgo" to getMoonSignCorrespondences("virgo"),
                "Libra" to getMoonSignCorrespondences("libra"),
                "Scorpio" to getMoonSignCorrespondences("scorpio"),
                "Sagittarius" to getMoonSignCorrespondences("sagittarius"),
                "Capricorn" to getMoonSignCorrespondences("capricorn"),
                "Aquarius" to getMoonSignCorrespondences("aquarius"),
                "Pisces" to getMoonSignCorrespondences("pisces"),
            )
        }

        CollapsibleGroupedSection(
            icon = Icons.Default.AutoAwesome,
            title = "Moon Sign Correspondences",
            isExpanded = expandedSigns,
            onToggle = { expandedSigns = !expandedSigns },
            animationDelay = 50,
        ) {
            zodiacCorrespondences.forEachIndexed { index, (name, correspondences) ->
                ZodiacSignRow(signName = name, correspondences = correspondences)
                if (index < zodiacCorrespondences.lastIndex) OrbitListDivider()
            }
        }

        // Monday Correspondences
        CollapsibleGroupedSection(
            icon = Icons.Default.DateRange,
            title = "Lunar Day (Monday)",
            isExpanded = expandedMonday,
            onToggle = { expandedMonday = !expandedMonday },
            animationDelay = 100,
        ) {
            val mondayItems = listOf(
                "🔮 Divination" to "Psychic work and future sight",
                "💭 Dream Magic" to "Lucid dreaming and dream interpretation",
                "💙 Emotional Healing" to "Processing feelings and inner work",
                "🌊 Water Magic" to "Cleansing, purification, flow",
                "🌸 Feminine Mysteries" to "Goddess work and divine feminine",
                "🌱 Fertility Rituals" to "Growth, abundance, creation",
            )
            mondayItems.forEachIndexed { index, (label, desc) ->
                CorrespondenceRow(label = label, description = desc)
                if (index < mondayItems.lastIndex) OrbitListDivider()
            }
        }

        // Lunar Herbs & Crystals
        CollapsibleGroupedSection(
            icon = Icons.Default.Spa,
            title = "Lunar Herbs & Crystals",
            isExpanded = expandedTools,
            onToggle = { expandedTools = !expandedTools },
            animationDelay = 150,
        ) {
            // Herbs subsection
            SubsectionLabel("Herbs")
            val herbs = listOf(
                "🌸 Jasmine" to "Moon magic, love, dreams",
                "🌼 Moonflower" to "Lunar energy, night magic",
                "🌿 Mugwort" to "Psychic visions, protection",
                "🌹 White Rose" to "Purity, lunar blessings",
                "🌳 Willow" to "Moon magic, wishes, healing",
            )
            herbs.forEachIndexed { index, (label, desc) ->
                CorrespondenceRow(label = label, description = desc)
                if (index < herbs.lastIndex) OrbitListDivider()
            }

            OrbitListDivider()

            // Crystals subsection
            SubsectionLabel("Crystals")
            val crystals = listOf(
                "🤍 Moonstone" to "Intuition, emotional balance",
                "⚪ Selenite" to "Cleansing, moon connection",
                "🦪 Pearl" to "Wisdom, purity, lunar power",
                "💎 Clear Quartz" to "Amplification, clarity",
                "🔮 Labradorite" to "Magic, transformation, moon energy",
            )
            crystals.forEachIndexed { index, (label, desc) ->
                CorrespondenceRow(label = label, description = desc)
                if (index < crystals.lastIndex) OrbitListDivider()
            }

            OrbitListDivider()

            // Colors & Elements subsection
            SubsectionLabel("Colors & Elements")
            val colors = listOf(
                "🤍 Silver" to "Lunar energy, feminine power",
                "⚪ White" to "Purity, new beginnings",
                "💙 Light Blue" to "Intuition, peace, dreams",
                "💜 Lavender" to "Spiritual connection, calm",
                "🌊 Water" to "Emotions, intuition, cleansing",
            )
            colors.forEachIndexed { index, (label, desc) ->
                CorrespondenceRow(label = label, description = desc)
                if (index < colors.lastIndex) OrbitListDivider()
            }
        }
    }
    BackToTopButton(
        visible = showBackToTop,
        onClick = {
            coroutineScope.launch {
                scrollState.animateScrollTo(0)
            }
        },
        modifier = Modifier
            .align(Alignment.BottomEnd)
                .padding(bottom = 16.dp, end = 16.dp)
    )
    }
}

/**
 * Collapsible section that wraps content in OrbitListCard
 */
@Composable
fun CollapsibleGroupedSection(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    isExpanded: Boolean,
    onToggle: () -> Unit,
    animationDelay: Int = 0,
    content: @Composable ColumnScope.() -> Unit
) {
    Column {
        // Section header as clickable label
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onToggle)
                .padding(horizontal = 4.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OrbitSectionLabel(icon = icon, title = title)
            Icon(
                imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                contentDescription = if (isExpanded) "Collapse" else "Expand",
                tint = OrbitOnSurfaceVariant,
                modifier = Modifier.padding(end = 16.dp)
            )
        }

        // Animated grouped card
        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            OrbitListCard(animationDelay = animationDelay) {
                content()
            }
        }
    }
}

/**
 * Simple row for correspondence items inside OrbitListCard
 */
@Composable
fun CorrespondenceRow(label: String, description: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = label,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = OrbitOnSurface
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = description,
            fontSize = 13.sp,
            color = OrbitOnSurfaceVariant
        )
    }
}

/**
 * Zodiac sign row with correspondences list
 */
@Composable
fun ZodiacSignRow(signName: String, correspondences: List<String>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = signName,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = OrbitOnSurface
        )
        correspondences.forEach { correspondence ->
            Text(
                text = correspondence,
                fontSize = 13.sp,
                color = OrbitOnSurfaceVariant,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

/**
 * Small subsection label inside a grouped card
 */
@Composable
fun SubsectionLabel(title: String) {
    Text(
        text = title,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        color = OrbitOnSurfaceVariant,
        letterSpacing = 0.8.sp,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

/**
 * Legacy CollapsibleSection - kept for backward compatibility
 */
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
            Text(
                text = signName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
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
        color = OrbitCardBg,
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
