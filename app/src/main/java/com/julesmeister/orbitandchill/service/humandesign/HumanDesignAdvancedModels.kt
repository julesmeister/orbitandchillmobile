package com.julesmeister.orbitandchill.service.humandesign

/**
 * Advanced Human Design data models
 * Incarnation Cross, Variables, Circuitry, Hanging Gates, Transits
 */

// ── Incarnation Cross ───────────────────────────────────────────────────────

data class IncarnationCross(
    val name: String,
    val theme: String,
    val lifePurpose: String,
    val personalitySunGate: Int,
    val personalitySunLine: Int,
    val personalityEarthGate: Int,
    val personalityEarthLine: Int,
    val designSunGate: Int,
    val designSunLine: Int,
    val designEarthGate: Int,
    val designEarthLine: Int
)

// ── Variables (The 4 Arrows) ───────────────────────────────────────────────

data class Variables(
    val digestion: Digestion,
    val environment: Environment,
    val perspective: Perspective,
    val awareness: Awareness
)

enum class Digestion(val displayName: String, val description: String) {
    ALT("Alternating", "Vary your diet and routine regularly"),
    C("Consecutive", "Eat at regular intervals, consistent routine"),
    N("Nervous System", "Light, frequent meals; avoid heavy foods"),
    S("Stomach", "Three meals a day; avoid snacking"),
    P("Pore", "Absorb through skin; focus on environment"),
    T("Throat", "Focus on taste and texture; mindful eating"),
    L("Lower Intestine", "Slow digestion; warm, cooked foods"),
    R("Right Eye", "Visual processing; eat when you see food"),
    LEFT("Left Eye", "Visual processing; eat when you see food"),
    UP("Upper Intestine", "Quick digestion; varied diet"),
    DOWN("Down Intestine", "Slow digestion; simple foods"),
    J("Jaw", "Chew thoroughly; focus on texture"),
    K("Kidney", "Hydration-focused; clear fluids")
}

enum class Environment(val displayName: String, val description: String) {
    CAVES("Caves", "Quiet, enclosed spaces; minimal stimulation"),
    KITCHENS("Kitchens", "Warm, nurturing environments; homey feel"),
    MOUNTAINS("Mountains", "High places; clear views, fresh air"),
    VALLEYS("Valleys", "Low places; protected, grounded spaces"),
    SHORES("Shores", "Water edges; transitional spaces"),
    CITIES("Cities", "Urban environments; social connectivity"),
    MARKETS("Markets", "Busy, social places; interaction-focused"),
    ISOLATION("Isolation", "Solitary spaces; minimal contact"),
    LEFT("Left", "Structured environments; clear boundaries"),
    RIGHT("Right", "Flexible environments; open spaces")
}

enum class Perspective(val displayName: String, val description: String) {
    SURVIVAL("Survival", "Focus on basic needs and security"),
    LACK("Lack", "Aware of what's missing; resource-focused"),
    FEAR("Fear", "Cautious approach; risk-aware"),
    HOPE("Hope", "Optimistic outlook; future-focused"),
    DESIRE("Desire", "Driven by wants; motivation-focused"),
    GUILT("Guilt", "Responsibility-aware; duty-focused"),
    OPPORTUNITY("Opportunity", "Sees possibilities; growth-focused"),
    NEED("Need", "Aware of requirements; practical"),
    ANXIETY("Anxiety", "Concerned about outcomes; planning"),
    IMPATIENCE("Impatience", "Quick to act; action-oriented"),
    DESPAIR("Despair", "Realistic about challenges; resilient"),
    INDIFFERENCE("Indifference", "Detached observation; objective")
}

enum class Awareness(val displayName: String, val description: String) {
    FOCUS("Focus", "Concentrated attention; single-tasking"),
    SURPRISE("Surprise", "Open to unexpected; adaptable"),
    ANTICIPATION("Anticipation", "Planning ahead; prepared"),
    DISTRACTION("Distraction", "Easily diverted; multitasking"),
    TERROR("Terror", "High alert; survival mode"),
    IMPULSE("Impulse", "Quick reactions; spontaneous"),
    PENETRATION("Penetration", "Deep insight; sees through"),
    DETACHMENT("Detachment", "Objective observer; neutral"),
    SAMENESS("Sameness", "Pattern recognition; consistency"),
    DIFFERENTIATION("Differentiation", "Notices differences; unique"),
    FEAR("Fear", "Cautious awareness; protective"),
    HOPE("Hope", "Optimistic awareness; positive")
}

// ── Circuitry ─────────────────────────────────────────────────────────────

data class CircuitryAnalysis(
    val individualCircuit: CircuitInfo,
    val tribalCircuit: CircuitInfo,
    val collectiveCircuit: CircuitInfo
)

data class CircuitInfo(
    val circuitType: CircuitType,
    val channels: List<String>,
    val theme: String,
    val description: String
)

enum class CircuitType(val displayName: String) {
    INDIVIDUAL("Individual Circuit"),
    TRIBAL("Tribal Circuit"),
    COLLECTIVE("Collective Circuit")
}

// ── Hanging Gates ─────────────────────────────────────────────────────────

data class HangingGate(
    val gate: Int,
    val line: Int,
    val center: HumanDesignConstants.Center,
    val meaning: String,
    val attracts: String
)

// ── Transit Overlay ───────────────────────────────────────────────────────

data class TransitOverlay(
    val transitingGates: List<TransitingGate>,
    val activatingChannels: List<String>,
    val deactivatingChannels: List<String>,
    val transitDate: String
)

data class TransitingGate(
    val gate: Int,
    val line: Int,
    val planet: String,
    val activatingCenter: HumanDesignConstants.Center?
)
