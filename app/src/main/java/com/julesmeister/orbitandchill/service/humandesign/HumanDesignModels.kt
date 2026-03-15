package com.julesmeister.orbitandchill.service.humandesign

import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.Center

/**
 * Human Design data models
 */

data class GateActivation(
    val gate: Int,
    val line: Int,
    val planet: String,
    val isDesign: Boolean // true = unconscious/design, false = personality
)

data class DefinedChannel(
    val channel: HumanDesignConstants.Channel,
    val gate1Activation: GateActivation,
    val gate2Activation: GateActivation
)

data class HumanDesignChart(
    val type: HumanDesignType,
    val authority: Authority,
    val profile: String,        // e.g. "4/6"
    val profileLine1: Int,
    val profileLine2: Int,
    val strategy: String,
    val notSelfTheme: String,
    val signature: String,
    val definedCenters: Set<Center>,
    val undefinedCenters: Set<Center>,
    val definedChannels: List<DefinedChannel>,
    val personalityGates: List<GateActivation>,
    val designGates: List<GateActivation>,
    val allActivatedGates: Set<Int>,
    val definition: String      // Single, Split, Triple Split, Quadruple Split, None
)

enum class HumanDesignType(val displayName: String) {
    MANIFESTOR("Manifestor"),
    GENERATOR("Generator"),
    MANIFESTING_GENERATOR("Manifesting Generator"),
    PROJECTOR("Projector"),
    REFLECTOR("Reflector");

    fun strategy() = when (this) {
        MANIFESTOR -> "Inform before you act"
        GENERATOR -> "Wait to respond"
        MANIFESTING_GENERATOR -> "Wait to respond, then inform"
        PROJECTOR -> "Wait for the invitation"
        REFLECTOR -> "Wait a lunar cycle (28 days)"
    }

    fun notSelfTheme() = when (this) {
        MANIFESTOR -> "Anger"
        GENERATOR -> "Frustration"
        MANIFESTING_GENERATOR -> "Frustration & Anger"
        PROJECTOR -> "Bitterness"
        REFLECTOR -> "Disappointment"
    }

    fun signature() = when (this) {
        MANIFESTOR -> "Peace"
        GENERATOR -> "Satisfaction"
        MANIFESTING_GENERATOR -> "Satisfaction"
        PROJECTOR -> "Success"
        REFLECTOR -> "Surprise"
    }
}

enum class Authority(val displayName: String) {
    EMOTIONAL("Emotional (Solar Plexus)"),
    SACRAL("Sacral"),
    SPLENIC("Splenic"),
    EGO_MANIFESTED("Ego Manifested"),
    EGO_PROJECTED("Ego Projected"),
    SELF_PROJECTED("Self-Projected"),
    MENTAL("Mental / Environmental"),
    LUNAR("Lunar (Moon Cycle)")
}
