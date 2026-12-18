package com.julesmeister.orbitandchill.service.humandesign

/**
 * Advanced Human Design data models
 * Incarnation Cross, Variables, Circuitry, Hanging Gates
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
    ALT("Alternating", "Your body tends to feel best with variety in meals and routine"),
    C("Consecutive", "Your body tends to feel best with regular, predictable mealtimes"),
    N("Nervous System", "You tend to feel better with light, frequent meals than big heavy ones"),
    S("Stomach", "You tend to feel better with a few proper meals than constant snacking"),
    P("Pore", "Your surroundings while you eat affect you as much as the food"),
    T("Throat", "Taste and texture matter a lot to how food sits with you"),
    L("Lower Intestine", "Warm, cooked food tends to agree with you"),
    R("Right Eye", "How food looks affects your appetite"),
    LEFT("Left Eye", "How food looks affects your appetite"),
    UP("Upper Intestine", "You tend to digest quickly and enjoy a varied diet"),
    DOWN("Down Intestine", "Simple foods tend to agree with you"),
    J("Jaw", "Texture and taking your time while eating matter to you"),
    K("Kidney", "Staying hydrated makes a noticeable difference for you")
}

enum class Environment(val displayName: String, val description: String) {
    CAVES("Caves", "You feel safest in quiet, cozy spaces with your back covered"),
    KITCHENS("Kitchens", "You feel at home in warm, busy places where people gather and create"),
    MOUNTAINS("Mountains", "You feel good up high, with a wide view of what's around you"),
    VALLEYS("Valleys", "You feel settled in sheltered, grounded places"),
    SHORES("Shores", "You feel good near edges: water, the edge of town, places between two worlds"),
    CITIES("Cities", "You come alive around lots of people and activity"),
    MARKETS("Markets", "You do well in busy places full of exchange and conversation"),
    ISOLATION("Isolation", "You do well with plenty of time and space to yourself"),
    LEFT("Left", "You feel comfortable where things are organized and clear"),
    RIGHT("Right", "You feel comfortable where things are loose and open")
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
