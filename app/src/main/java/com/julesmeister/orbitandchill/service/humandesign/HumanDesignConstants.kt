package com.julesmeister.orbitandchill.service.humandesign

/**
 * Human Design Constants
 *
 * Gate-to-zodiac mapping, channels, and center definitions.
 * Each gate spans 5.625° of the zodiac (360° / 64 gates).
 * Each line within a gate spans 0.9375° (5.625° / 6 lines).
 */
object HumanDesignConstants {

    /**
     * Tropical longitude where the Rave Mandala begins: Gate 41 starts at 2°00' Aquarius.
     * The wheel does NOT start at 0° Aries — Gate 25 spans 28°15' Pisces → 3°52'30" Aries.
     */
    const val GATE_WHEEL_START = 302.0

    /** Gates in zodiac order starting from [GATE_WHEEL_START] (2° Aquarius). */
    val GATE_SEQUENCE = intArrayOf(
        41, 19, 13, 49, 30, 55, 37, 63, 22, 36, 25, 17, 21, 51, 42,  3,
        27, 24,  2, 23,  8, 20, 16, 35, 45, 12, 15, 52, 39, 53, 62, 56,
        31, 33,  7,  4, 29, 59, 40, 64, 47,  6, 46, 18, 48, 57, 32, 50,
        28, 44,  1, 43, 14, 34,  9,  5, 26, 11, 10, 58, 38, 54, 61, 60
    )

    const val DESIGN_SOLAR_ARC = 88.0

    const val DEGREES_PER_GATE = 5.625
    const val DEGREES_PER_LINE = 0.9375

    // ── Centers and their gates ──────────────────────────────────────────

    enum class Center(val displayName: String, val gates: Set<Int>) {
        HEAD("Head", setOf(64, 61, 63)),
        AJNA("Ajna", setOf(47, 24, 4, 17, 43, 11)),
        THROAT("Throat", setOf(62, 23, 56, 35, 12, 45, 33, 8, 31, 20, 16)),
        G("G (Identity)", setOf(1, 13, 25, 46, 2, 15, 10, 7)),
        HEART("Heart (Will)", setOf(21, 51, 26, 40)),
        SACRAL("Sacral", setOf(5, 14, 29, 59, 9, 3, 42, 27, 34)),
        SPLEEN("Spleen", setOf(48, 57, 44, 50, 32, 28, 18)),
        SOLAR_PLEXUS("Solar Plexus", setOf(6, 37, 22, 36, 30, 55, 49)),
        ROOT("Root", setOf(53, 60, 52, 19, 39, 41, 58, 38, 54));

        val isMotor: Boolean get() = this in setOf(SACRAL, HEART, SOLAR_PLEXUS, ROOT)
    }

    // ── Channels (gate pairs connecting two centers) ─────────────────────

    data class Channel(
        val gate1: Int,
        val gate2: Int,
        val center1: Center,
        val center2: Center,
        val name: String
    )

    val CHANNELS = listOf(
        Channel(1, 8, Center.G, Center.THROAT, "Inspiration"),
        Channel(2, 14, Center.G, Center.SACRAL, "The Beat"),
        Channel(3, 60, Center.SACRAL, Center.ROOT, "Mutation"),
        Channel(4, 63, Center.AJNA, Center.HEAD, "Logic"),
        Channel(5, 15, Center.SACRAL, Center.G, "Rhythm"),
        Channel(6, 59, Center.SOLAR_PLEXUS, Center.SACRAL, "Intimacy"),
        Channel(7, 31, Center.G, Center.THROAT, "The Alpha"),
        Channel(9, 52, Center.SACRAL, Center.ROOT, "Concentration"),
        Channel(10, 20, Center.G, Center.THROAT, "Awakening"),
        Channel(10, 34, Center.G, Center.SACRAL, "Exploration"),
        Channel(10, 57, Center.G, Center.SPLEEN, "Perfected Form"),
        Channel(11, 56, Center.AJNA, Center.THROAT, "Curiosity"),
        Channel(12, 22, Center.THROAT, Center.SOLAR_PLEXUS, "Openness"),
        Channel(13, 33, Center.G, Center.THROAT, "The Prodigal"),
        Channel(16, 48, Center.THROAT, Center.SPLEEN, "The Wavelength"),
        Channel(17, 62, Center.AJNA, Center.THROAT, "Acceptance"),
        Channel(18, 58, Center.SPLEEN, Center.ROOT, "Judgment"),
        Channel(19, 49, Center.ROOT, Center.SOLAR_PLEXUS, "Synthesis"),
        Channel(20, 34, Center.THROAT, Center.SACRAL, "Charisma"),
        Channel(20, 57, Center.THROAT, Center.SPLEEN, "The Brainwave"),
        Channel(21, 45, Center.HEART, Center.THROAT, "Money"),
        Channel(23, 43, Center.THROAT, Center.AJNA, "Structuring"),
        Channel(24, 61, Center.AJNA, Center.HEAD, "Awareness"),
        Channel(25, 51, Center.G, Center.HEART, "Initiation"),
        Channel(26, 44, Center.HEART, Center.SPLEEN, "Surrender"),
        Channel(27, 50, Center.SACRAL, Center.SPLEEN, "Preservation"),
        Channel(28, 38, Center.SPLEEN, Center.ROOT, "Struggle"),
        Channel(29, 46, Center.SACRAL, Center.G, "Discovery"),
        Channel(30, 41, Center.SOLAR_PLEXUS, Center.ROOT, "Recognition"),
        Channel(32, 54, Center.SPLEEN, Center.ROOT, "Transformation"),
        Channel(34, 57, Center.SACRAL, Center.SPLEEN, "Power"),
        Channel(35, 36, Center.THROAT, Center.SOLAR_PLEXUS, "Transitoriness"),
        Channel(37, 40, Center.SOLAR_PLEXUS, Center.HEART, "Community"),
        Channel(39, 55, Center.ROOT, Center.SOLAR_PLEXUS, "Emoting"),
        Channel(42, 53, Center.SACRAL, Center.ROOT, "Maturation"),
        Channel(47, 64, Center.AJNA, Center.HEAD, "Abstraction")
    )

    /** Quick lookup: gate → which center it belongs to */
    val GATE_TO_CENTER: Map<Int, Center> by lazy {
        val map = mutableMapOf<Int, Center>()
        Center.entries.forEach { center ->
            center.gates.forEach { gate -> map[gate] = center }
        }
        map
    }
}
