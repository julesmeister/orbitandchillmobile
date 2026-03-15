package com.julesmeister.orbitandchill.service.humandesign

import com.julesmeister.orbitandchill.constants.PLANETS
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.Center
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.CHANNELS
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.DEGREES_PER_GATE
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.DEGREES_PER_LINE
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.GATE_SEQUENCE
import kotlin.math.floor

/**
 * Human Design Calculation Service
 *
 * Computes the full Human Design chart from birth data:
 * - Personality (conscious): planetary positions at birth
 * - Design (unconscious): positions when Sun was 88° behind natal Sun
 * - Type, Authority, Profile, defined Centers & Channels
 */
object HumanDesignCalculationService {

    fun calculateChart(person: Person, natalChart: NatalChartData): HumanDesignChart {
        val personalityGates = getHdActivations(natalChart, isDesign = false)
        val designGates = DesignDateCalculator.calculateDesignGates(person, natalChart, ::longitudeToGateLine)

        val allGates = (personalityGates + designGates).map { it.gate }.toSet()
        val definedChannels = findDefinedChannels(personalityGates + designGates)

        val definedCenters = definedChannels.flatMap {
            listOf(it.channel.center1, it.channel.center2)
        }.toSet()
        val undefinedCenters = Center.entries.toSet() - definedCenters

        val type = determineType(definedCenters, definedChannels)
        val authority = determineAuthority(type, definedCenters, definedChannels)

        val pSunLine = personalityGates.find { it.planet == "sun" }?.line ?: 1
        val dSunLine = designGates.find { it.planet == "sun" }?.line ?: 1

        return HumanDesignChart(
            type = type, authority = authority,
            profile = "$pSunLine/$dSunLine", profileLine1 = pSunLine, profileLine2 = dSunLine,
            strategy = type.strategy(), notSelfTheme = type.notSelfTheme(), signature = type.signature(),
            definedCenters = definedCenters, undefinedCenters = undefinedCenters,
            definedChannels = definedChannels, personalityGates = personalityGates,
            designGates = designGates, allActivatedGates = allGates,
            definition = determineDefinition(definedCenters, definedChannels)
        )
    }

    // ── Build all 13 HD activations from chart data ──────────────────────

    private fun getHdActivations(chart: NatalChartData, isDesign: Boolean): List<GateActivation> {
        val activations = mutableListOf<GateActivation>()

        chart.planets.filter { it.name in PLANETS }.forEach { planet ->
            val (gate, line) = longitudeToGateLine(planet.longitude)
            activations.add(GateActivation(gate, line, planet.name, isDesign))
        }

        // Earth = Sun + 180°
        val sun = chart.planets.find { it.name == "sun" }
        if (sun != null) {
            val earthLon = (sun.longitude + 180.0) % 360.0
            val (gate, line) = longitudeToGateLine(earthLon)
            activations.add(GateActivation(gate, line, "earth", isDesign))
        }

        // North Node
        val nn = chart.planets.find { it.name.lowercase().replace(" ", "") == "northnode" }
        if (nn != null) {
            val (gate, line) = longitudeToGateLine(nn.longitude)
            activations.add(GateActivation(gate, line, "northnode", isDesign))
            val snLon = (nn.longitude + 180.0) % 360.0
            val (sGate, sLine) = longitudeToGateLine(snLon)
            activations.add(GateActivation(sGate, sLine, "southnode", isDesign))
        }

        return activations
    }

    // ── Gate / Line from longitude ───────────────────────────────────────

    fun longitudeToGateLine(longitude: Double): Pair<Int, Int> {
        val normalised = ((longitude % 360.0) + 360.0) % 360.0
        val gateIndex = floor(normalised / DEGREES_PER_GATE).toInt().coerceIn(0, 63)
        val gate = GATE_SEQUENCE[gateIndex]
        val offsetInGate = normalised - gateIndex * DEGREES_PER_GATE
        val line = (floor(offsetInGate / DEGREES_PER_LINE).toInt() + 1).coerceIn(1, 6)
        return gate to line
    }

    // ── Channel detection ────────────────────────────────────────────────

    private fun findDefinedChannels(allActivations: List<GateActivation>): List<DefinedChannel> {
        val gateMap = mutableMapOf<Int, MutableList<GateActivation>>()
        allActivations.forEach { gateMap.getOrPut(it.gate) { mutableListOf() }.add(it) }

        return CHANNELS.mapNotNull { channel ->
            val act1 = gateMap[channel.gate1]?.firstOrNull()
            val act2 = gateMap[channel.gate2]?.firstOrNull()
            if (act1 != null && act2 != null) DefinedChannel(channel, act1, act2) else null
        }
    }

    // ── Type determination ───────────────────────────────────────────────

    private fun determineType(
        definedCenters: Set<Center>, definedChannels: List<DefinedChannel>
    ): HumanDesignType {
        if (definedCenters.isEmpty()) return HumanDesignType.REFLECTOR
        val sacralDefined = Center.SACRAL in definedCenters
        val motorToThroat = hasMotorToThroatConnection(definedChannels)
        return when {
            sacralDefined && motorToThroat -> HumanDesignType.MANIFESTING_GENERATOR
            sacralDefined -> HumanDesignType.GENERATOR
            motorToThroat -> HumanDesignType.MANIFESTOR
            else -> HumanDesignType.PROJECTOR
        }
    }

    private fun hasMotorToThroatConnection(channels: List<DefinedChannel>): Boolean {
        val adj = mutableMapOf<Center, MutableSet<Center>>()
        channels.forEach { dc ->
            adj.getOrPut(dc.channel.center1) { mutableSetOf() }.add(dc.channel.center2)
            adj.getOrPut(dc.channel.center2) { mutableSetOf() }.add(dc.channel.center1)
        }
        val visited = mutableSetOf(Center.THROAT)
        val queue = ArrayDeque<Center>()
        queue.add(Center.THROAT)
        while (queue.isNotEmpty()) {
            val c = queue.removeFirst()
            if (c != Center.THROAT && c.isMotor) return true
            adj[c]?.forEach { n -> if (n !in visited) { visited.add(n); queue.add(n) } }
        }
        return false
    }

    // ── Authority ────────────────────────────────────────────────────────

    private fun determineAuthority(
        type: HumanDesignType, definedCenters: Set<Center>, definedChannels: List<DefinedChannel>
    ): Authority {
        if (type == HumanDesignType.REFLECTOR) return Authority.LUNAR
        if (Center.SOLAR_PLEXUS in definedCenters) return Authority.EMOTIONAL
        if (Center.SACRAL in definedCenters) return Authority.SACRAL
        if (Center.SPLEEN in definedCenters) return Authority.SPLENIC
        val heartToThroat = definedChannels.any {
            (it.channel.center1 == Center.HEART && it.channel.center2 == Center.THROAT) ||
            (it.channel.center1 == Center.THROAT && it.channel.center2 == Center.HEART)
        }
        if (Center.HEART in definedCenters && heartToThroat) return Authority.EGO_MANIFESTED
        if (Center.HEART in definedCenters) return Authority.EGO_PROJECTED
        val gToThroat = definedChannels.any {
            (it.channel.center1 == Center.G && it.channel.center2 == Center.THROAT) ||
            (it.channel.center1 == Center.THROAT && it.channel.center2 == Center.G)
        }
        if (gToThroat) return Authority.SELF_PROJECTED
        return Authority.MENTAL
    }

    // ── Definition ───────────────────────────────────────────────────────

    private fun determineDefinition(
        definedCenters: Set<Center>, definedChannels: List<DefinedChannel>
    ): String {
        if (definedCenters.isEmpty()) return "None"
        val adj = mutableMapOf<Center, MutableSet<Center>>()
        definedChannels.forEach { dc ->
            adj.getOrPut(dc.channel.center1) { mutableSetOf() }.add(dc.channel.center2)
            adj.getOrPut(dc.channel.center2) { mutableSetOf() }.add(dc.channel.center1)
        }
        var components = 0
        val visited = mutableSetOf<Center>()
        for (center in definedCenters) {
            if (center in visited) continue
            components++
            val queue = ArrayDeque<Center>()
            queue.add(center); visited.add(center)
            while (queue.isNotEmpty()) {
                val c = queue.removeFirst()
                adj[c]?.forEach { n ->
                    if (n in definedCenters && n !in visited) { visited.add(n); queue.add(n) }
                }
            }
        }
        return when (components) {
            1 -> "Single Definition"; 2 -> "Split Definition"
            3 -> "Triple Split Definition"; else -> "Quadruple Split Definition"
        }
    }
}
