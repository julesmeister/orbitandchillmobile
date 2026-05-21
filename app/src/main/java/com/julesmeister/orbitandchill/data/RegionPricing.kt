package com.julesmeister.orbitandchill.data

import android.content.Context
import java.util.Locale

/**
 * Region-based subscription pricing configuration.
 *
 * @param regionName Display name, e.g. "Philippines", "Europe", "Global Default"
 * @param basePrice Price for the first person in the given [currency]
 * @param additionalPrice Price per extra person beyond the first
 * @param currency ISO 4217 currency code, e.g. "PHP", "USD", "EUR"
 * @param isDefault When true this tier is the fallback when no region matches
 */
data class RegionPricing(
    val regionName: String,
    val basePrice: Int,
    val additionalPrice: Int,
    val currency: String,
    val isDefault: Boolean = false
) {
    fun calculatePrice(personCount: Int): Int {
        val additionalPersons = maxOf(0, personCount - 1)
        return basePrice + (additionalPersons * additionalPrice)
    }
}

/** Pre-populated list of common currencies for the admin picker. */
val COMMON_CURRENCIES = listOf(
    "PHP", "USD", "EUR", "GBP", "JPY", "AUD",
    "CAD", "SGD", "THB", "INR", "CNY", "KRW",
    "VND", "IDR", "MYR", "BRL", "MXN", "ZAR",
    "NGN", "EGP", "AED", "SAR", "TRY", "RUB"
)

/** Mapping from ISO country code to continent name. */
val COUNTRY_TO_CONTINENT = mapOf(
    // Asia
    "PH" to "Asia", "JP" to "Asia", "KR" to "Asia", "IN" to "Asia",
    "CN" to "Asia", "SG" to "Asia", "TH" to "Asia", "VN" to "Asia",
    "ID" to "Asia", "MY" to "Asia", "SA" to "Asia", "AE" to "Asia",
    "TW" to "Asia", "HK" to "Asia",
    // Europe
    "GB" to "Europe", "DE" to "Europe", "FR" to "Europe", "IT" to "Europe",
    "ES" to "Europe", "NL" to "Europe", "BE" to "Europe", "CH" to "Europe",
    "AT" to "Europe", "SE" to "Europe", "NO" to "Europe", "DK" to "Europe",
    "FI" to "Europe", "PL" to "Europe", "RU" to "Europe", "TR" to "Europe",
    "PT" to "Europe", "IE" to "Europe", "GR" to "Europe", "CZ" to "Europe",
    // North America
    "US" to "North America", "CA" to "North America", "MX" to "North America",
    // South America
    "BR" to "South America", "AR" to "South America", "CL" to "South America",
    "CO" to "South America", "PE" to "South America", "VE" to "South America",
    // Oceania
    "AU" to "Oceania", "NZ" to "Oceania", "PG" to "Oceania", "FJ" to "Oceania",
    // Africa
    "ZA" to "Africa", "NG" to "Africa", "EG" to "Africa", "KE" to "Africa",
    "GH" to "Africa", "ET" to "Africa", "TZ" to "Africa", "UG" to "Africa",
    "DZ" to "Africa", "MA" to "Africa", "SN" to "Africa"
)

/** Continents that can be chosen in the admin dialog. */
val CONTINENTS = listOf(
    "Asia", "Europe", "North America", "South America", "Africa", "Oceania"
)

/**
 * Detect the user's region name based on device locale country code.
 * Falls back to the continent if the specific country is not in our map.
 */
fun detectUserRegion(context: Context): String {
    val countryCode = Locale.getDefault().country.uppercase()
    return COUNTRY_TO_CONTINENT[countryCode] ?: "Global Default"
}
