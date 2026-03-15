package com.julesmeister.orbitandchill.service.humandesign

import com.julesmeister.orbitandchill.constants.ASTRONOMY_BODIES
import com.julesmeister.orbitandchill.constants.PLANETS
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import io.github.cosinekitty.astronomy.*
import java.time.ZoneId
import java.time.ZoneOffset

/**
 * Calculates the Design (unconscious) planetary gate activations.
 * The Design date is the moment when the Sun was 88° behind its natal position,
 * approximately 88 days before birth.
 */
object DesignDateCalculator {

    fun calculateDesignGates(
        person: Person,
        natalChart: NatalChartData,
        longitudeToGateLine: (Double) -> Pair<Int, Int>
    ): List<GateActivation> {
        val natalSunLon = natalChart.planets.find { it.name == "sun" }?.longitude ?: return emptyList()
        val targetLon = ((natalSunLon - 88.0) % 360.0 + 360.0) % 360.0

        val bdt = person.birthDateTime
        val zone = ZoneId.of(person.timezone)
        val utc = bdt.atZone(zone).withZoneSameInstant(ZoneOffset.UTC).toLocalDateTime()
        val birthTime = Time(utc.year, utc.monthValue, utc.dayOfMonth,
            utc.hour, utc.minute, utc.second.toDouble())

        val designTime = findSunAtLongitude(birthTime, targetLon)
        val activations = mutableListOf<GateActivation>()

        // Standard 10 planets at design time
        PLANETS.forEach { planetName ->
            val body = ASTRONOMY_BODIES[planetName] ?: return@forEach
            val geoVec = geoVector(body, designTime, Aberration.Corrected)
            val ecliptic = equatorialToEcliptic(geoVec)
            val (gate, line) = longitudeToGateLine(ecliptic.elon)
            activations.add(GateActivation(gate, line, planetName, isDesign = true))
        }

        // Earth at design time = design Sun + 180°
        val designSunLon = getSunLongitude(designTime)
        val earthLon = (designSunLon + 180.0) % 360.0
        val (eGate, eLine) = longitudeToGateLine(earthLon)
        activations.add(GateActivation(eGate, eLine, "earth", isDesign = true))

        // North Node at design time (mean node approximation)
        val nn = natalChart.planets.find { it.name.lowercase().replace(" ", "") == "northnode" }
        if (nn != null) {
            val daysDiff = (birthTime.ut - designTime.ut)
            val designNnLon = ((nn.longitude + 0.053 * daysDiff) % 360.0 + 360.0) % 360.0
            val (nGate, nLine) = longitudeToGateLine(designNnLon)
            activations.add(GateActivation(nGate, nLine, "northnode", isDesign = true))
            val designSnLon = (designNnLon + 180.0) % 360.0
            val (sGate, sLine) = longitudeToGateLine(designSnLon)
            activations.add(GateActivation(sGate, sLine, "southnode", isDesign = true))
        }

        return activations
    }

    // ── Sun longitude search ─────────────────────────────────────────────

    private fun findSunAtLongitude(birthTime: Time, targetLon: Double): Time {
        var t = birthTime.addDays(-92.0)
        val end = birthTime

        var bestTime = t
        var bestDiff = 999.0
        while (t.ut < end.ut) {
            val diff = angleDiff(getSunLongitude(t), targetLon)
            if (diff < bestDiff) { bestDiff = diff; bestTime = t }
            t = t.addDays(1.0)
        }

        var lo = bestTime.addDays(-1.0)
        var hi = bestTime.addDays(1.0)
        repeat(40) {
            val mid = lo.addDays((hi.ut - lo.ut) / 2.0)
            if (signedAngleDiff(getSunLongitude(mid), targetLon) < 0) lo = mid else hi = mid
        }
        return lo.addDays((hi.ut - lo.ut) / 2.0)
    }

    private fun getSunLongitude(time: Time): Double =
        equatorialToEcliptic(geoVector(Body.Sun, time, Aberration.Corrected)).elon

    private fun angleDiff(a: Double, b: Double): Double {
        val d = ((a - b) % 360.0 + 360.0) % 360.0
        return if (d > 180.0) 360.0 - d else d
    }

    private fun signedAngleDiff(a: Double, b: Double): Double {
        val d = ((a - b) % 360.0 + 360.0) % 360.0
        return if (d > 180.0) d - 360.0 else d
    }
}
