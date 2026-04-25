package com.julesmeister.orbitandchill.service.humandesign

/**
 * Advanced Human Design calculations - Part 2
 * Variables, Circuitry, Hanging Gates, Transits
 */

// ── Variables Calculator ────────────────────────────────────────────────────

fun calculateVariables(
    sunGate: Int,
    sunLine: Int,
    earthGate: Int,
    earthLine: Int
): Variables {
    // Simplified calculation based on gate/line combinations
    // In a full implementation, this would use the precise hexagram structure
    
    val digestion = calculateDigestion(sunGate, sunLine)
    val environment = calculateEnvironment(earthGate, earthLine)
    val perspective = calculatePerspective(sunLine)
    val awareness = calculateAwareness(earthLine)
    
    return Variables(digestion, environment, perspective, awareness)
}

private fun calculateDigestion(gate: Int, line: Int): Digestion {
    // Simplified mapping - in full HD, this uses hexagram structure
    val index = (gate + line) % 12
    return Digestion.entries[index]
}

private fun calculateEnvironment(gate: Int, line: Int): Environment {
    val index = (gate + line) % 10
    return Environment.entries[index]
}

private fun calculatePerspective(line: Int): Perspective {
    // Line determines perspective
    return when (line) {
        1 -> Perspective.SURVIVAL
        2 -> Perspective.LACK
        3 -> Perspective.FEAR
        4 -> Perspective.HOPE
        5 -> Perspective.DESIRE
        6 -> Perspective.GUILT
        else -> Perspective.OPPORTUNITY
    }
}

private fun calculateAwareness(line: Int): Awareness {
    // Line determines awareness
    return when (line) {
        1 -> Awareness.FOCUS
        2 -> Awareness.SURPRISE
        3 -> Awareness.ANTICIPATION
        4 -> Awareness.DISTRACTION
        5 -> Awareness.IMPULSE
        6 -> Awareness.PENETRATION
        else -> Awareness.DETACHMENT
    }
}

// ── Circuitry Calculator ────────────────────────────────────────────────────

fun calculateCircuitry(definedChannels: List<DefinedChannel>): CircuitryAnalysis {
    val individualChannels = mutableListOf<String>()
    val tribalChannels = mutableListOf<String>()
    val collectiveChannels = mutableListOf<String>()
    
    definedChannels.forEach { channel ->
        val circuitType = getChannelCircuit(channel.channel.gate1)
        when (circuitType) {
            CircuitType.INDIVIDUAL -> individualChannels.add(channel.channel.name)
            CircuitType.TRIBAL -> tribalChannels.add(channel.channel.name)
            CircuitType.COLLECTIVE -> collectiveChannels.add(channel.channel.name)
        }
    }
    
    return CircuitryAnalysis(
        individualCircuit = CircuitInfo(
            circuitType = CircuitType.INDIVIDUAL,
            channels = individualChannels,
            theme = if (individualChannels.isNotEmpty()) "Personal empowerment" else "Not defined",
            description = if (individualChannels.isNotEmpty()) 
                "You have strong individual circuitry - you march to your own beat and are here for self-discovery and personal empowerment."
            else "No individual circuitry defined"
        ),
        tribalCircuit = CircuitInfo(
            circuitType = CircuitType.TRIBAL,
            channels = tribalChannels,
            theme = if (tribalChannels.isNotEmpty()) "Community and support" else "Not defined",
            description = if (tribalChannels.isNotEmpty())
                "You have strong tribal circuitry - you value close relationships, family, and material prosperity."
            else "No tribal circuitry defined"
        ),
        collectiveCircuit = CircuitInfo(
            circuitType = CircuitType.COLLECTIVE,
            channels = collectiveChannels,
            theme = if (collectiveChannels.isNotEmpty()) "Sharing knowledge" else "Not defined",
            description = if (collectiveChannels.isNotEmpty())
                "You have strong collective circuitry - you're here to share knowledge and experiences for the betterment of society."
            else "No collective circuitry defined"
        )
    )
}

private fun getChannelCircuit(gate: Int): CircuitType {
    // Simplified circuit assignment based on gate
    // Individual circuit gates: 1, 7, 13, 25, 43, 44, etc.
    val individualGates = setOf(1, 7, 13, 25, 43, 44, 38, 39, 41, 52, 53, 58)
    // Tribal circuit gates: 2, 14, 15, 25, 37, 40, 46, 50, 54, 59
    val tribalGates = setOf(2, 14, 15, 25, 37, 40, 46, 50, 54, 59, 19, 49, 27, 28, 44, 57)
    
    return when {
        gate in individualGates -> CircuitType.INDIVIDUAL
        gate in tribalGates -> CircuitType.TRIBAL
        else -> CircuitType.COLLECTIVE
    }
}

// ── Hanging Gates Calculator ────────────────────────────────────────────────

fun calculateHangingGates(
    allActivatedGates: Set<Int>,
    definedChannels: List<DefinedChannel>
): List<HangingGate> {
    val hangingGates = mutableListOf<HangingGate>()
    
    // Get all gates that are part of defined channels
    val channelGates = mutableSetOf<Int>()
    definedChannels.forEach { channel ->
        channelGates.add(channel.channel.gate1)
        channelGates.add(channel.channel.gate2)
    }
    
    // Gates that are activated but not in a complete channel
    val hangingGateNumbers = allActivatedGates - channelGates
    
    hangingGateNumbers.forEach { gate ->
        val center = HumanDesignConstants.GATE_TO_CENTER[gate]
        if (center != null) {
            hangingGates.add(
                HangingGate(
                    gate = gate,
                    line = 1, // Simplified - would need actual line data
                    center = center,
                    meaning = getHangingGateMeaning(gate),
                    attracts = getHangingGateAttraction(gate)
                )
            )
        }
    }
    
    return hangingGates
}

private fun getHangingGateMeaning(gate: Int): String {
    return "Gate $gate is activated but not fully connected in a channel. " +
            "This represents potential energy that can be activated by others."
}

private fun getHangingGateAttraction(gate: Int): String {
    return "You naturally attract people who have the complementary gate to complete this channel."
}

// ── Transit Overlay Calculator ─────────────────────────────────────────────

fun calculateTransitOverlay(
    currentPlanetaryPositions: Map<String, Pair<Int, Int>>, // planet to (gate, line)
    chart: HumanDesignChart
): TransitOverlay {
    val transitingGates = mutableListOf<TransitingGate>()
    val activatingChannels = mutableListOf<String>()
    val deactivatingChannels = mutableListOf<String>()
    
    currentPlanetaryPositions.forEach { (planet, position) ->
        val (gate, line) = position
        val center = HumanDesignConstants.GATE_TO_CENTER[gate]
        
        transitingGates.add(
            TransitingGate(
                gate = gate,
                line = line,
                planet = planet,
                activatingCenter = center
            )
        )
    }
    
    // Check for channel activations/deactivations
    // This would require more complex logic to compare with natal chart
    
    return TransitOverlay(
        transitingGates = transitingGates,
        activatingChannels = activatingChannels,
        deactivatingChannels = deactivatingChannels,
        transitDate = java.time.LocalDate.now().toString()
    )
}
