package com.julesmeister.orbitandchill.service.housesystem

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.HousePosition
import io.github.cosinekitty.astronomy.Time
import io.github.cosinekitty.astronomy.siderealTime
import kotlin.math.*

/**
 * Placidus house system calculation
 * Most commonly used house system in Western astrology
 */

fun calculatePlacidusHouses(astroTime: Time, latitude: Double, longitude: Double): HousesData {
    val gst = siderealTime(astroTime)
    val lst = (gst + longitude / 15) % 24
    val lstDegrees = lst * 15

    val T = astroTime.tt / 36525.0
    val obliquity = 23.439291111 - 0.01300416667 * T - 1.6388889e-7 * T * T + 5.0361111e-7 * T * T * T

    val ramc = lstDegrees % 360
    val ramcRad = Math.toRadians(ramc)
    val oblRad = Math.toRadians(obliquity)
    val mcRad = atan2(sin(ramcRad), cos(ramcRad) * cos(oblRad))
    var mc = Math.toDegrees(mcRad)
    if (mc < 0) mc += 360

    val latRad = Math.toRadians(latitude)
    val ascRad = atan2(
        cos(ramcRad),
        -sin(ramcRad) * cos(oblRad) - tan(latRad) * sin(oblRad)
    )
    var asc = Math.toDegrees(ascRad)
    if (asc < 0) asc += 360

    val ic = (mc + 180) % 360
    val dc = (asc + 180) % 360

    val houseCusps = DoubleArray(12)
    houseCusps[0] = asc
    houseCusps[3] = ic
    houseCusps[6] = dc
    houseCusps[9] = mc

    houseCusps[10] = calculatePlacidusIntermediateCusp(mc, asc, latitude, obliquity, 1.0/3.0)
    houseCusps[11] = calculatePlacidusIntermediateCusp(mc, asc, latitude, obliquity, 2.0/3.0)

    houseCusps[1] = calculatePlacidusIntermediateCusp(asc, ic, latitude, obliquity, 1.0/3.0)
    houseCusps[2] = calculatePlacidusIntermediateCusp(asc, ic, latitude, obliquity, 2.0/3.0)

    houseCusps[4] = calculatePlacidusIntermediateCusp(ic, dc, latitude, obliquity, 1.0/3.0)
    houseCusps[5] = calculatePlacidusIntermediateCusp(ic, dc, latitude, obliquity, 2.0/3.0)

    houseCusps[7] = calculatePlacidusIntermediateCusp(dc, mc, latitude, obliquity, 1.0/3.0)
    houseCusps[8] = calculatePlacidusIntermediateCusp(dc, mc, latitude, obliquity, 2.0/3.0)

    val houses = houseCusps.mapIndexed { index, cusp ->
        HousePosition(
            number = index + 1,
            cusp = cusp,
            sign = SIGNS[floor(cusp / 30).toInt()]
        )
    }

    return HousesData(
        houses = houses,
        ascendant = asc,
        midheaven = mc
    )
}
