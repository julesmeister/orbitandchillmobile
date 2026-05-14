package com.julesmeister.orbitandchill.service.chartsystem

import kotlin.math.*

/**
 * Ayanamsa Calculator
 *
 * Calculates the ayanamsa (precession of the equinoxes offset) for converting
 * tropical zodiac longitudes to sidereal (Vedic) longitudes.
 *
 * Formula: siderealLongitude = tropicalLongitude - ayanamsa
 *
 * Multiple ayanamsa systems are supported. Lahiri is the most widely used
 * in modern Vedic astrology and is the default.
 *
 * References:
 * - Lahiri (Chitra Paksha): Official Indian standard, ~23.85° in 2000 CE
 * - Raman: Based on 399 CE as year 0 of ayanamsa
 * - Krishnamurti (KP): Slightly different from Lahiri, used in KP system
 * - Fagan-Bradley: Western sidereal standard
 * - Djwhal Khool: Theosophical system
 */
object AyanamsaCalculator {

    /**
     * Supported ayanamsa systems
     */
    enum class AyanamsaType(val displayName: String) {
        LAHIRI("Lahiri (Chitra Paksha)"),
        RAMAN("Raman"),
        KRISHNAMURTI("Krishnamurti (KP)"),
        FAGAN_BRADLEY("Fagan-Bradley"),
        DJWHAL_KHOOL("Djwhal Khool")
    }

    /**
     * Julian Day Number for J2000.0 epoch (January 1.5, 2000 TT)
     */
    private const val J2000 = 2451545.0

    /**
     * Calculate ayanamsa for a given Julian Day Number
     *
     * @param jd Julian Day Number
     * @param type Ayanamsa system to use (default: Lahiri)
     * @return Ayanamsa in degrees (0-360)
     */
    fun calculateAyanamsa(jd: Double, type: AyanamsaType = AyanamsaType.LAHIRI): Double {
        return when (type) {
            AyanamsaType.LAHIRI -> calculateLahiriAyanamsa(jd)
            AyanamsaType.RAMAN -> calculateRamanAyanamsa(jd)
            AyanamsaType.KRISHNAMURTI -> calculateKrishnamurtiAyanamsa(jd)
            AyanamsaType.FAGAN_BRADLEY -> calculateFaganBradleyAyanamsa(jd)
            AyanamsaType.DJWHAL_KHOOL -> calculateDjwhalKhoolAyanamsa(jd)
        }
    }

    /**
     * Calculate ayanamsa for a given year (approximate)
     *
     * @param year Calendar year (e.g., 2024.5 for mid-year)
     * @param type Ayanamsa system to use (default: Lahiri)
     * @return Ayanamsa in degrees (0-360)
     */
    fun calculateAyanamsaForYear(year: Double, type: AyanamsaType = AyanamsaType.LAHIRI): Double {
        val jd = yearToJulianDay(year)
        return calculateAyanamsa(jd, type)
    }

    /**
     * Lahiri Ayanamsa (Chitra Paksha)
     *
     * Official standard in India. Based on the position of Spica (Chitra nakshatra).
     * Sanctioned by the Government of India.
     *
     * Parameters (from authoritative sources):
     * - Precession rate: 50.2719 arcseconds/year
     * - Zero ayanamsa year: 285 CE
     *
     * At J2000: ~23.85°
     * At 2026: ~24.2°
     */
    private fun calculateLahiriAyanamsa(jd: Double): Double {
        // Linear model: years since zero point * precession rate
        // Zero point: 285 CE (JD ≈ 1825131.5)
        val yearsSinceZero = (jd - 1825131.5) / 365.25

        // 50.2719 arcseconds per year (IAU standard rate for Lahiri)
        val ayanamsaArcsec = yearsSinceZero * 50.2719
        val ayanamsaDeg = ayanamsaArcsec / 3600.0

        return normalizeAngle(ayanamsaDeg)
    }

    /**
     * Raman Ayanamsa
     *
     * Based on V. K. Raman's system.
     *
     * Parameters:
     * - Precession rate: 50.33 arcseconds/year
     * - Zero ayanamsa year: 397 CE
     */
    private fun calculateRamanAyanamsa(jd: Double): Double {
        val yearsSinceZero = (jd - 1866894.0) / 365.25
        val ayanamsaArcsec = yearsSinceZero * 50.33
        val ayanamsaDeg = ayanamsaArcsec / 3600.0
        return normalizeAngle(ayanamsaDeg)
    }

    /**
     * Krishnamurti (KP) Ayanamsa
     *
     * Used in the Krishnamurti Paddhati (KP) system.
     * Very close to Lahiri but with slightly different parameters.
     *
     * Parameters:
     * - Precession rate: 50.2388475 arcseconds/year
     * - Zero ayanamsa year: 291 CE
     */
    private fun calculateKrishnamurtiAyanamsa(jd: Double): Double {
        val yearsSinceZero = (jd - 1827307.5) / 365.25
        val ayanamsaArcsec = yearsSinceZero * 50.2388475
        val ayanamsaDeg = ayanamsaArcsec / 3600.0
        return normalizeAngle(ayanamsaDeg)
    }

    /**
     * Fagan-Bradley Ayanamsa
     *
     * The most common Western sidereal standard.
     *
     * Parameters:
     * - Precession rate: 50.25 arcseconds/year
     * - Zero ayanamsa year: 221 CE
     */
    private fun calculateFaganBradleyAyanamsa(jd: Double): Double {
        val yearsSinceZero = (jd - 1802567.5) / 365.25
        val ayanamsaArcsec = yearsSinceZero * 50.25
        val ayanamsaDeg = ayanamsaArcsec / 3600.0
        return normalizeAngle(ayanamsaDeg)
    }

    /**
     * Djwhal Khool Ayanamsa
     *
     * Theosophical system based on the teachings of Alice Bailey.
     * Zero ayanamsa year: approximately 232 CE (per Indrasena model).
     */
    private fun calculateDjwhalKhoolAyanamsa(jd: Double): Double {
        val yearsSinceZero = (jd - 1806243.5) / 365.25
        val ayanamsaArcsec = yearsSinceZero * 50.302748
        val ayanamsaDeg = ayanamsaArcsec / 3600.0
        return normalizeAngle(ayanamsaDeg)
    }

    /**
     * Convert a decimal year to Julian Day Number
     */
    private fun yearToJulianDay(year: Double): Double {
        val y = year.toInt()
        val m = 1
        val d = 1.0 + (year - y) * 365.25
        return dateToJulianDay(y, m, d)
    }

    /**
     * Convert date to Julian Day Number
     */
    private fun dateToJulianDay(year: Int, month: Int, day: Double): Double {
        val y = if (month <= 2) year - 1 else year
        val m = if (month <= 2) month + 12 else month
        val b = if (y * 10000 + m * 100 + day.toInt() >= 15821015) {
            2 - y / 100 + y / 400
        } else {
            0
        }
        return floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524.5
    }

    /**
     * Normalize angle to 0-360 range
     */
    private fun normalizeAngle(angle: Double): Double {
        var result = angle % 360.0
        if (result < 0) result += 360.0
        return result
    }

    /**
     * Convert tropical longitude to sidereal longitude
     *
     * @param tropicalLongitude Longitude in tropical zodiac (0-360)
     * @param ayanamsa Ayanamsa value in degrees
     * @return Sidereal longitude (0-360)
     */
    fun tropicalToSidereal(tropicalLongitude: Double, ayanamsa: Double): Double {
        var result = (tropicalLongitude - ayanamsa) % 360.0
        if (result < 0) result += 360.0
        return result
    }

    /**
     * Convert sidereal longitude to tropical longitude
     *
     * @param siderealLongitude Longitude in sidereal zodiac (0-360)
     * @param ayanamsa Ayanamsa value in degrees
     * @return Tropical longitude (0-360)
     */
    fun siderealToTropical(siderealLongitude: Double, ayanamsa: Double): Double {
        var result = (siderealLongitude + ayanamsa) % 360.0
        if (result >= 360.0) result -= 360.0
        return result
    }
}
