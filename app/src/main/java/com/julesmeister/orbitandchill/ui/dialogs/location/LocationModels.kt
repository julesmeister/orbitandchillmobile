package com.julesmeister.orbitandchill.ui.dialogs.location

import com.julesmeister.orbitandchill.data.Location

/**
 * Data models for location picker
 */

data class LocationSelection(
    val country: Location? = null,
    val region: Location? = null,
    val city: Location? = null
) {
    fun getDisplayName(): String {
        return when {
            city != null && region != null -> "${city.name}, ${region.name}, ${country?.name}"
            city != null -> "${city.name}, ${country?.name}"
            region != null -> "${region.name}, ${country?.name}"
            country != null -> country.name
            else -> ""
        }
    }

    fun getLatitude(): Double = city?.latitude ?: region?.latitude ?: country?.latitude ?: 0.0
    fun getLongitude(): Double = city?.longitude ?: region?.longitude ?: country?.longitude ?: 0.0
}

data class CitySearchResult(
    val city: Location,
    val region: Location?,
    val country: Location
)
