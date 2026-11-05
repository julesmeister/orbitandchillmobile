package com.julesmeister.orbitandchill.service.humandesign

import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.Center
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.CHANNELS
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.DEGREES_PER_GATE
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.DEGREES_PER_LINE
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.GATE_SEQUENCE
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.GATE_WHEEL_START
import io.github.cosinekitty.astronomy.Time
import kotlin.math.floor

/**
 * Human Design Calculation Service
 *
 * Computes the full Human Design chart from birth data:
 * - Personality (conscious): planetary positions at birth
 * - Design (unconscious): positions when Sun was 88° of arc before natal Sun
 * - Type, Authority, Profile, defined Centers & Channels
 */
object HumanDesignCalculationService {

    fun calculateChart(person: Person): HumanDesignChart =
        calculateChart(HumanDesignEphemeris.birthTimeUtc(person))

    fun calculateChart(birthUtc: Time): HumanDesignChart {
        val personalityGates = HumanDesignEphemeris.activationsAt(birthUtc, isDesign = false)
        val designGates = HumanDesignEphemeris.activationsAt(
            HumanDesignEphemeris.designTime(birthUtc), isDesign = true
        )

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

    // ── Gate / Line from longitude ───────────────────────────────────────

    fun longitudeToGateLine(longitude: Double): Pair<Int, Int> {
        val offset = HumanDesignEphemeris.normalize(longitude - GATE_WHEEL_START)
        val gateIndex = floor(offset / DEGREES_PER_GATE).toInt().coerceIn(0, 63)
        val gate = GATE_SEQUENCE[gateIndex]
        val offsetInGate = offset - gateIndex * DEGREES_PER_GATE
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

    private fun hasMotorToThroatConnection(channels: List<DefinedChannel>): Boolean =
        centersConnectedTo(Center.THROAT, channels).any { it != Center.THROAT && it.isMotor }

    /** All centers reachable from [start] through defined channels (including [start]). */
    private fun centersConnectedTo(start: Center, channels: List<DefinedChannel>): Set<Center> {
        val adj = mutableMapOf<Center, MutableSet<Center>>()
        channels.forEach { dc ->
            adj.getOrPut(dc.channel.center1) { mutableSetOf() }.add(dc.channel.center2)
            adj.getOrPut(dc.channel.center2) { mutableSetOf() }.add(dc.channel.center1)
        }
        val visited = mutableSetOf(start)
        val queue = ArrayDeque<Center>()
        queue.add(start)
        while (queue.isNotEmpty()) {
            adj[queue.removeFirst()]?.forEach { n -> if (visited.add(n)) queue.add(n) }
        }
        return visited
    }

    // ── Authority ────────────────────────────────────────────────────────

    private fun determineAuthority(
        type: HumanDesignType, definedCenters: Set<Center>, definedChannels: List<DefinedChannel>
    ): Authority {
        if (type == HumanDesignType.REFLECTOR) return Authority.LUNAR
        if (Center.SOLAR_PLEXUS in definedCenters) return Authority.EMOTIONAL
        if (Center.SACRAL in definedCenters) return Authority.SACRAL
        if (Center.SPLEEN in definedCenters) return Authority.SPLENIC
        val throatConnected = centersConnectedTo(Center.THROAT, definedChannels)
        if (Center.HEART in definedCenters) {
            return if (Center.HEART in throatConnected) Authority.EGO_MANIFESTED else Authority.EGO_PROJECTED
        }
        if (Center.G in definedCenters && Center.G in throatConnected) return Authority.SELF_PROJECTED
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
