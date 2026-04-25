package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignChart
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignInterpretations
import com.julesmeister.orbitandchill.ui.utils.ScreenSpacing

/**
 * Human Design Content — Card-based layout matching Career tab design.
 *
 * Layout structure:
 * - BODYGRAPH: Visual bodygraph is first and prominent (full width)
 * - CORE DESIGN: Overview, Type, Authority
 * - PROFILE: Profile interpretation and life themes
 * - DEFINITION: Definition type and center connectivity
 * - CHANNELS: Defined channels
 * - CENTERS: Defined and open centers
 * - PLANETARY: Planetary gate activations
 *
 * Tablet: Bodygraph at top (full width), content below in two columns
 * Phone: Single column with Bodygraph at top, all content scrollable
 */
@Composable
fun HumanDesignContent(chart: HumanDesignChart) {
    val screenWidthDp = LocalConfiguration.current.screenWidthDp
    val isTablet = screenWidthDp >= 600

    val typeInterp = remember(chart) {
        HumanDesignInterpretations.getTypeInterpretation(chart.type)
    }

    if (isTablet) {
        // Tablet: Two-column layout
        TabletLayout(chart, typeInterp)
    } else {
        // Phone: Single column with scroll
        PhoneLayout(chart, typeInterp)
    }
}

@Composable
private fun PhoneLayout(chart: HumanDesignChart, typeInterp: HumanDesignInterpretations.TypeInterpretation) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenSpacing.horizontal()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        // BODYGRAPH SECTION - First and prominent
        CategoryHeader("Your Bodygraph", Color(0xFF64748B))
        HumanDesignBodygraphCard(chart = chart)

        // CORE DESIGN SECTION
        CategoryHeader("Core Design", getTypeColor(chart.type))
        HumanDesignOverviewCard(
            type = chart.type,
            authority = chart.authority,
            profile = chart.profile,
            definition = chart.definition,
            strategy = chart.strategy,
            signature = chart.signature,
            notSelfTheme = chart.notSelfTheme
        )

        HumanDesignTypeCard(
            type = chart.type,
            strategy = chart.strategy,
            description = typeInterp.description,
            strengths = typeInterp.strengths,
            challenges = typeInterp.challenges,
            lifeAdvice = typeInterp.lifeAdvice,
            auraDescription = getAuraDescription(chart.type)
        )

        HumanDesignAuthorityCard(
            authority = chart.authority,
            interpretation = HumanDesignInterpretations.getAuthorityInterpretation(chart.authority),
            timing = getAuthorityTiming(chart.authority),
            isEmotional = chart.authority == com.julesmeister.orbitandchill.service.humandesign.Authority.EMOTIONAL
        )

        // PROFILE SECTION
        CategoryHeader("Profile", Color(0xFFF59E0B))
        HumanDesignProfileCard(
            profile = chart.profile,
            profileLine1 = chart.profileLine1,
            profileLine2 = chart.profileLine2,
            interpretation = HumanDesignInterpretations.getProfileInterpretation(chart.profile)
        )

        // DEFINITION & CHANNELS SECTION
        CategoryHeader("Definition & Channels", Color(0xFF0891B2))
        HumanDesignDefinitionCard(
            definition = chart.definition,
            definedCentersCount = chart.definedCenters.size,
            undefinedCentersCount = chart.undefinedCenters.size,
            interpretation = getDefinitionInterpretation(chart.definition)
        )

        if (chart.definedChannels.isNotEmpty()) {
            HumanDesignChannelsCard(channels = chart.definedChannels)
        }

        // CENTERS SECTION
        CategoryHeader("Energy Centers", Color(0xFF6366F1))
        HumanDesignCentersCard(
            definedCenters = chart.definedCenters,
            undefinedCenters = chart.undefinedCenters,
            getCenterInterpretation = { center ->
                val interp = HumanDesignInterpretations.getCenterInterpretation(center)
                interp.defined to interp.undefined
            }
        )

        // PLANETARY IMPRINT SECTION
        CategoryHeader("Planetary Imprint", Color(0xFF8B5CF6))
        HumanDesignPlanetaryCard(
            designGates = chart.designGates,
            personalityGates = chart.personalityGates
        )

        // ADVANCED FEATURES
        AdvancedFeaturesSection(chart)
    }
}

@Composable
private fun TabletLayout(chart: HumanDesignChart, typeInterp: HumanDesignInterpretations.TypeInterpretation) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenSpacing.horizontal()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        // Bodygraph at top (full width)
        CategoryHeader("Your Bodygraph", Color(0xFF64748B))
        HumanDesignBodygraphCard(chart = chart)

        // Core Design - full width
        CategoryHeader("Core Design", getTypeColor(chart.type))
        HumanDesignOverviewCard(
            type = chart.type,
            authority = chart.authority,
            profile = chart.profile,
            definition = chart.definition,
            strategy = chart.strategy,
            signature = chart.signature,
            notSelfTheme = chart.notSelfTheme
        )

        // Type - full width
        HumanDesignTypeCard(
            type = chart.type,
            strategy = chart.strategy,
            description = typeInterp.description,
            strengths = typeInterp.strengths,
            challenges = typeInterp.challenges,
            lifeAdvice = typeInterp.lifeAdvice,
            auraDescription = getAuraDescription(chart.type)
        )

        // Split row: Profile (left) + Authority (right)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CategoryHeader("Profile", Color(0xFFF59E0B))
                HumanDesignProfileCard(
                    profile = chart.profile,
                    profileLine1 = chart.profileLine1,
                    profileLine2 = chart.profileLine2,
                    interpretation = HumanDesignInterpretations.getProfileInterpretation(chart.profile)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CategoryHeader("Your Authority", Color(0xFFEC4899))
                HumanDesignAuthorityCard(
                    authority = chart.authority,
                    interpretation = HumanDesignInterpretations.getAuthorityInterpretation(chart.authority),
                    timing = getAuthorityTiming(chart.authority),
                    isEmotional = chart.authority == com.julesmeister.orbitandchill.service.humandesign.Authority.EMOTIONAL
                )
            }
        }

        // Split row: Definition & Channels (left) + Energy Centers (right)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CategoryHeader("Definition & Channels", Color(0xFF0891B2))
                HumanDesignDefinitionCard(
                    definition = chart.definition,
                    definedCentersCount = chart.definedCenters.size,
                    undefinedCentersCount = chart.undefinedCenters.size,
                    interpretation = getDefinitionInterpretation(chart.definition)
                )

                if (chart.definedChannels.isNotEmpty()) {
                    HumanDesignChannelsCard(channels = chart.definedChannels)
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CategoryHeader("Energy Centers", Color(0xFF6366F1))
                HumanDesignCentersCard(
                    definedCenters = chart.definedCenters,
                    undefinedCenters = chart.undefinedCenters,
                    getCenterInterpretation = { center ->
                        val interp = HumanDesignInterpretations.getCenterInterpretation(center)
                        interp.defined to interp.undefined
                    }
                )
            }
        }

        // Planetary Imprint - full width
        CategoryHeader("Planetary Imprint", Color(0xFF8B5CF6))
        HumanDesignPlanetaryCard(
            designGates = chart.designGates,
            personalityGates = chart.personalityGates
        )

        // Advanced Features - full width
        AdvancedFeaturesSection(chart)

        Spacer(modifier = Modifier.height(8.dp))
    }
}

// ── Helper Functions ─────────────────────────────────────────────────────

private fun getAuthorityTiming(authority: com.julesmeister.orbitandchill.service.humandesign.Authority): String = when (authority) {
    com.julesmeister.orbitandchill.service.humandesign.Authority.EMOTIONAL -> "Wait for emotional clarity — neither highs nor lows"
    com.julesmeister.orbitandchill.service.humandesign.Authority.SACRAL -> "Listen for gut response: uh-huh (yes) or uh-uh (no)"
    com.julesmeister.orbitandchill.service.humandesign.Authority.SPLENIC -> "Trust that first instinctive hit — it speaks once"
    com.julesmeister.orbitandchill.service.humandesign.Authority.EGO_MANIFESTED -> "Listen to what you spontaneously commit to"
    com.julesmeister.orbitandchill.service.humandesign.Authority.EGO_PROJECTED -> "Let others recognize your value first"
    com.julesmeister.orbitandchill.service.humandesign.Authority.SELF_PROJECTED -> "Talk through decisions with trusted others"
    com.julesmeister.orbitandchill.service.humandesign.Authority.MENTAL -> "Discuss with others — your clarity comes from environment"
    com.julesmeister.orbitandchill.service.humandesign.Authority.LUNAR -> "Wait 28 days — one full lunar cycle"
}

private fun getDefinitionInterpretation(def: String): String = when (def) {
    "Single Definition" -> "All your defined centers are connected in one continuous flow. You process information and energy quickly within yourself."
    "Split Definition" -> "Your defined centers form two separate groups. You naturally seek out people who bridge the gap between your two areas of definition."
    "Triple Split Definition" -> "Your definition forms three separate areas. You need time and multiple connections to bring all parts of yourself together."
    "Quadruple Split Definition" -> "Your four areas of definition make you complex. Major decisions require patience as each part of you weighs in separately."
    else -> "With no definition, you are a pure mirror of your environment. Every center is open, making you extraordinarily sensitive."
}
