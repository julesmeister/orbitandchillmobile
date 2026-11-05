package com.julesmeister.orbitandchill.service.humandesign

import com.julesmeister.orbitandchill.constants.ASTRONOMY_BODIES
import com.julesmeister.orbitandchill.constants.PLANETS
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.DESIGN_SOLAR_ARC
import io.github.cosinekitty.astronomy.Aberration
import io.github.cosinekitty.astronomy.Body
import io.github.cosinekitty.astronomy.Time
import io.github.cosinekitty.astronomy.geoMoonState
import io.github.cosinekitty.astronomy.geoVector
import io.github.cosinekitty.astronomy.rotationEqjEct
import io.github.cosinekitty.astronomy.sunPosition
import java.time.ZoneId
import java.time.ZoneOffset
import kotlin.math.abs
import kotlin.math.atan2

/**
 * Planetary positions for Human Design, computed directly from the birth instant.
 *
 * Uses apparent geocentric longitude on the TRUE ECLIPTIC OF DATE — the frame professional
 * HD software (Swiss Ephemeris based) uses. The general natal chart uses J2000 ecliptic
 * coordinates, which drift ~0.014°/year from of-date positions; that is enough to flip an
 * HD line (0.9375° wide). Computing here also keeps HD tropical even when the chart view is
 * switched to Draconic/Vedic.
 */
internal object HumanDesignEphemeris {

    private const val MEAN_SUN_RATE = 0.9856473 // degrees per day

    fun birthTimeUtc(person: Person): Time {
        val utc = person.birthDateTime
            .atZone(ZoneId.of(person.timezone))
            .withZoneSameInstant(ZoneOffset.UTC)
        val seconds = utc.second + utc.nano / 1e9
        return Time(utc.year, utc.monthValue, utc.dayOfMonth, utc.hour, utc.minute, seconds)
    }

    fun sunLongitude(time: Time): Double = normalize(sunPosition(time).elon)

    fun bodyLongitude(body: Body, time: Time): Double {
        if (body == Body.Sun) return sunLongitude(time)
        val eqj = geoVector(body, time, Aberration.Corrected)
        return normalize(rotationEqjEct(time).rotate(eqj).toSpherical().lon)
    }

    /**
     * True (osculating) lunar North Node: the ascending node of the Moon's instantaneous
     * geocentric orbit on the ecliptic of date — the node HD charts conventionally use.
     */
    fun trueNorthNodeLongitude(time: Time): Double {
        val s = rotationEqjEct(time).rotate(geoMoonState(time))
        // Angular momentum h = r × v; ascending node direction = ẑ × h = (-h_y, h_x, 0)
        val hx = s.y * s.vz - s.z * s.vy
        val hy = s.z * s.vx - s.x * s.vz
        return normalize(Math.toDegrees(atan2(hx, -hy)))
    }

    /** The Design instant: when the Sun was exactly 88° of arc before its birth position. */
    fun designTime(birth: Time): Time {
        val target = normalize(sunLongitude(birth) - DESIGN_SOLAR_ARC)
        var t = birth.addDays(-DESIGN_SOLAR_ARC / MEAN_SUN_RATE)
        repeat(50) {
            val diff = signedDiff(target, sunLongitude(t))
            if (abs(diff) < 1e-8) return t
            t = t.addDays(diff / MEAN_SUN_RATE)
        }
        return t
    }

    /** All 13 HD activations at [time]: 10 planets + Earth + North/South Node. */
    fun activationsAt(time: Time, isDesign: Boolean): List<GateActivation> {
        val out = mutableListOf<GateActivation>()
        fun add(name: String, lon: Double) {
            val (gate, line) = HumanDesignCalculationService.longitudeToGateLine(lon)
            out += GateActivation(gate, line, name, isDesign)
        }

        PLANETS.forEach { name ->
            val body = ASTRONOMY_BODIES[name] ?: return@forEach
            add(name, bodyLongitude(body, time))
        }
        add("earth", sunLongitude(time) + 180.0)
        val northNode = trueNorthNodeLongitude(time)
        add("northnode", northNode)
        add("southnode", northNode + 180.0)
        return out
    }

    fun normalize(deg: Double): Double = ((deg % 360.0) + 360.0) % 360.0

    private fun signedDiff(a: Double, b: Double): Double {
        val d = normalize(a - b)
        return if (d > 180.0) d - 360.0 else d
    }
}
