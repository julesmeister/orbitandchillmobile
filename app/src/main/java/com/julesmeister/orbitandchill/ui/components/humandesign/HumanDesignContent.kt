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
        CategoryHeader("Profile", Color(0xFFB45309))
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
        CategoryHeader("Energy Centers", Color(0xFF4F46E5))
        HumanDesignCentersCard(
            definedCenters = chart.definedCenters,
            undefinedCenters = chart.undefinedCenters,
            getCenterInterpretation = { center ->
                val interp = HumanDesignInterpretations.getCenterInterpretation(center)
                interp.defined to interp.undefined
            }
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
                CategoryHeader("Profile", Color(0xFFB45309))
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
                CategoryHeader("Energy Centers", Color(0xFF4F46E5))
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

        // Advanced Features - full width
        AdvancedFeaturesSection(chart)

        Spacer(modifier = Modifier.height(8.dp))
    }
}

// ── Helper Functions ─────────────────────────────────────────────────────

private fun getAuthorityTiming(authority: com.julesmeister.orbitandchill.service.humandesign.Authority): String = when (authority) {
    com.julesmeister.orbitandchill.service.humandesign.Authority.EMOTIONAL -> "Clarity comes after the emotional wave settles"
    com.julesmeister.orbitandchill.service.humandesign.Authority.SACRAL -> "Your gut answers first, with a yes or no feeling"
    com.julesmeister.orbitandchill.service.humandesign.Authority.SPLENIC -> "A quick hunch in the moment, and it only comes once"
    com.julesmeister.orbitandchill.service.humandesign.Authority.EGO_MANIFESTED -> "What you spontaneously say you'll do"
    com.julesmeister.orbitandchill.service.humandesign.Authority.EGO_PROJECTED -> "What your heart keeps coming back to"
    com.julesmeister.orbitandchill.service.humandesign.Authority.SELF_PROJECTED -> "Hearing yourself talk it through"
    com.julesmeister.orbitandchill.service.humandesign.Authority.MENTAL -> "Conversations and the right surroundings"
    com.julesmeister.orbitandchill.service.humandesign.Authority.LUNAR -> "About a month, one Moon cycle"
}

private fun getDefinitionInterpretation(def: String): String = when (def) {
    "Single Definition" -> "All your consistent parts are linked together, so you tend to work things out on your own and reach conclusions fairly quickly."
    "Split Definition" -> "Your consistent parts form two separate groups that don't directly connect. Certain people make you feel more \"whole\" or clear-headed, because they link those two parts for you. You may notice you think more clearly around them."
    "Triple Split Definition" -> "Your consistent parts form three separate groups. It can take you a while to feel settled on something, and being around different people and places helps all the parts of you catch up."
    "Quadruple Split Definition" -> "Your consistent parts form four separate groups. Different sides of you may want different things, so big decisions can take time while each side has its say."
    else -> "None of your centers are fixed, so you take on the energy of the people and places around you. You're extremely sensitive to your surroundings."
}
