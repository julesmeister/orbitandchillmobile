package com.julesmeister.orbitandchill.service.humandesign

import com.julesmeister.orbitandchill.data.Person
import io.github.cosinekitty.astronomy.Time
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDateTime
import kotlin.math.abs

class HumanDesignCalculationServiceTest {

    private fun gateLine(lon: Double) = HumanDesignCalculationService.longitudeToGateLine(lon)

    // ── Rave Mandala anchoring ──────────────────────────────────────────

    @Test
    fun gate41_startsAt2DegreesAquarius() {
        assertEquals(41 to 1, gateLine(302.0001))
        assertEquals(60 to 6, gateLine(301.9999))
    }

    @Test
    fun gate25_spansLatePiscesIntoEarlyAries() {
        assertEquals(25 to 1, gateLine(358.2501)) // 28°15' Pisces
        assertEquals(25 to 6, gateLine(3.87))      // just before 3°52'30" Aries
        assertEquals(17 to 1, gateLine(3.8751))
    }

    @Test
    fun gate1_startsAt13Degrees15MinutesScorpio() {
        assertEquals(1 to 1, gateLine(223.2501))
        assertEquals(44 to 6, gateLine(223.2499))
    }

    // ── Reference chart: Ra Uru Hu (published 5/1 Manifestor, LAX Clarion 51/57 | 61/62) ──

    private val raUruHu = Person(
        id = "ra", name = "Ra Uru Hu",
        birthDateTime = LocalDateTime.of(1948, 4, 9, 0, 1),
        birthPlace = "Montreal", latitude = 45.5017, longitude = -73.5673,
        timezone = "America/Montreal"
    )

    @Test
    fun raUruHu_crossAndProfile() {
        val chart = HumanDesignCalculationService.calculateChart(raUruHu)
        fun p(name: String) = chart.personalityGates.first { it.planet == name }
        fun d(name: String) = chart.designGates.first { it.planet == name }

        assertEquals(51 to 5, p("sun").let { it.gate to it.line })
        assertEquals(57, p("earth").gate)
        assertEquals(61 to 1, d("sun").let { it.gate to it.line })
        assertEquals(62, d("earth").gate)
        assertEquals("5/1", chart.profile)
        assertEquals(HumanDesignType.MANIFESTOR, chart.type)
    }

    // ── Ephemeris sanity ────────────────────────────────────────────────

    @Test
    fun designTime_isExactly88DegreesOfSolarArcBeforeBirth() {
        val birth = HumanDesignEphemeris.birthTimeUtc(raUruHu)
        val design = HumanDesignEphemeris.designTime(birth)
        val arc = HumanDesignEphemeris.normalize(
            HumanDesignEphemeris.sunLongitude(birth) - HumanDesignEphemeris.sunLongitude(design)
        )
        assertEquals(88.0, arc, 1e-6)
        val days = birth.ut - design.ut
        assertTrue("design should be ~85–93 days before birth, was $days", days in 85.0..93.0)
    }

    @Test
    fun trueNode_staysWithinTwoDegreesOfMeanNode() {
        // True node oscillates around the mean node by at most ~1.7°
        val t = Time(2000, 1, 1, 12, 0, 0.0)
        val meanNode = 125.0445479 // mean node at J2000.0
        val trueNode = HumanDesignEphemeris.trueNorthNodeLongitude(t)
        val diff = abs(HumanDesignEphemeris.normalize(trueNode - meanNode + 180.0) - 180.0)
        assertTrue("true node $trueNode too far from mean $meanNode", diff < 2.0)
    }
}
