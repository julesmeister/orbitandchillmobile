package com.julesmeister.orbitandchill.service.love

import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * Timing Analyses - Venus/Mars returns and relationship timing
 */
internal object LoveTimingCalculator {

    fun calculateVenusReturnStatus(personAge: Double): VenusReturnStatus {
        val venusCycle = 8.0 // Venus returns roughly every 8 years
        val lastReturn = ((personAge / venusCycle).toInt() * venusCycle).toInt()
        val nextReturn = lastReturn + venusCycle.toInt()
        val yearsUntil = nextReturn - personAge

        return VenusReturnStatus(
            lastReturnAge = lastReturn,
            nextReturnAge = nextReturn,
            yearsUntilNext = yearsUntil,
            interpretation = "Your Venus Return at age $nextReturn brings a major love life theme shift.",
            loveTheme = getVenusReturnTheme(nextReturn)
        )
    }

    fun calculateMarsReturnStatus(personAge: Double): MarsReturnStatus {
        val marsCycle = 2.0 // Mars returns roughly every 2 years
        val lastReturn = ((personAge / marsCycle).toInt() * marsCycle).toInt()
        val nextReturn = lastReturn + marsCycle.toInt()
        val yearsUntil = nextReturn - personAge

        return MarsReturnStatus(
            lastReturnAge = lastReturn,
            nextReturnAge = nextReturn,
            yearsUntilNext = yearsUntil,
            interpretation = "Your Mars Return at age $nextReturn energizes your drive and desire expression.",
            actionTheme = getMarsReturnTheme(nextReturn)
        )
    }

    fun calculateRelationshipTiming(
        chartData: NatalChartData,
        personAge: Double
    ): RelationshipTiming {
        val venusStatus = calculateVenusReturnStatus(personAge)
        val marsStatus = calculateMarsReturnStatus(personAge)

        return RelationshipTiming(
            bestTimingForLove = getBestTimingForLove(venusStatus, marsStatus),
            currentPhase = getCurrentLovePhase(personAge),
            opportunityWindows = generateOpportunityWindows(chartData, personAge),
            longTermForecast = getLongTermForecast(personAge, venusStatus, marsStatus)
        )
    }

    private fun getVenusReturnTheme(age: Int): String {
        return when (age % 24) {
            in 0..7 -> "Love and values renewal"
            in 8..15 -> "Relationship deepening"
            in 16..23 -> "Value system transformation"
            else -> "Love life evolution"
        }
    }

    private fun getMarsReturnTheme(age: Int): String {
        return when (age % 4) {
            0 -> "New initiative and drive"
            2 -> "Desire expression and action"
            else -> "Energy and motivation shifts"
        }
    }

    private fun getBestTimingForLove(venus: VenusReturnStatus, mars: MarsReturnStatus): String {
        return if (venus.yearsUntilNext < 1) {
            "Major love themes shifting soon with your Venus Return"
        } else if (mars.yearsUntilNext < 1) {
            "New passion and initiative energy coming with Mars Return"
        } else {
            "Steady growth period - work with current love patterns"
        }
    }

    private fun getCurrentLovePhase(personAge: Double): String {
        return when {
            personAge < 25 -> "Exploration and discovery phase"
            personAge < 35 -> "Commitment and partnership building"
            personAge < 50 -> "Deepening and maturing relationships"
            else -> "Legacy and wisdom in love"
        }
    }

    private fun generateOpportunityWindows(chartData: NatalChartData, personAge: Double): List<LoveTransitWindow> {
        val windows = mutableListOf<LoveTransitWindow>()

        // Generate some example windows based on age
        if (personAge < 30) {
            windows.add(LoveTransitWindow(
                planet = "Venus",
                aspect = "conjunction",
                timing = "Annual Venus return periods",
                opportunity = "Review and refresh your love life values",
                action = "Set intentions for the kind of relationship you want"
            ))
        }

        windows.add(LoveTransitWindow(
            planet = "Jupiter",
            aspect = "trine",
            timing = "Every 3-4 years",
            opportunity = "Expansion and growth in relationships",
            action = "Be open to meeting new people and new experiences"
        ))

        return windows
    }

    private fun getLongTermForecast(personAge: Double, venus: VenusReturnStatus, mars: MarsReturnStatus): String {
        return "Your love life evolves through ${venus.loveTheme} themes, with active periods at ages ${venus.nextReturnAge} and ${venus.nextReturnAge + 8}. Passion cycles activate every 2 years with Mars returns."
    }
}
