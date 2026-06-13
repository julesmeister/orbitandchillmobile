package com.julesmeister.orbitandchill.service

import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import com.julesmeister.orbitandchill.data.AppConfig
import com.julesmeister.orbitandchill.data.WorldCity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.net.URLEncoder
import java.util.concurrent.TimeUnit

data class GeocodingResult(
    val name: String,
    val country: String,
    val region: String?,
    val latitude: Double,
    val longitude: Double,
    val displayName: String
)

private data class NominatimResponse(
    val lat: String? = null,
    val lon: String? = null,
    @SerializedName("display_name")
    val displayName: String? = null,
    val address: NominatimAddress? = null
) {
    fun toResult(): GeocodingResult? {
        val lat = lat?.toDoubleOrNull() ?: return null
        val lon = lon?.toDoubleOrNull() ?: return null
        val addr = address
        val city = addr?.city ?: addr?.town ?: addr?.village ?: ""
        val country = addr?.country ?: ""
        return GeocodingResult(
            name = city.ifEmpty { displayName?.split(",")?.firstOrNull()?.trim() ?: "Unknown" },
            country = country.ifEmpty { "Unknown" },
            region = addr?.state ?: addr?.county,
            latitude = lat,
            longitude = lon,
            displayName = displayName ?: "$city, $country"
        )
    }
}

private data class NominatimAddress(
    val city: String? = null,
    val town: String? = null,
    val village: String? = null,
    val state: String? = null,
    val county: String? = null,
    val country: String? = null
)

object GeocodingService {

    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()

    private val gson = Gson()

    suspend fun searchLocations(query: String, limit: Int = 5): List<GeocodingResult> {
        return withContext(Dispatchers.IO) {
            queryProxy(query, limit).ifEmpty { queryNominatim(query, limit) }
        }
    }

    private fun queryProxy(query: String, limit: Int): List<GeocodingResult> {
        val q = URLEncoder.encode(query, "UTF-8")
        return fetch("${AppConfig.BACKEND_BASE_URL}/api/geocode?q=$q&limit=$limit")
    }

    private fun queryNominatim(query: String, limit: Int): List<GeocodingResult> {
        val q = URLEncoder.encode(query, "UTF-8")
        return fetch(
            "https://nominatim.openstreetmap.org/search?format=json&q=$q&limit=$limit&addressdetails=1",
            "User-Agent" to "OrbitAndChill/1.0 (https://orbitandchill.com)"
        )
    }

    private fun fetch(url: String, vararg extraHeaders: Pair<String, String>): List<GeocodingResult> {
        return try {
            val request = Request.Builder().url(url).apply {
                header("Accept", "application/json")
                extraHeaders.forEach { (k, v) -> header(k, v) }
            }.get().build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return emptyList()
                val json = response.body?.string() ?: return emptyList()
                gson.fromJson(json, Array<NominatimResponse>::class.java)
                    ?.mapNotNull { it.toResult() }
                    ?: emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}

fun GeocodingResult.toWorldCity(): WorldCity? {
    if (latitude.isNaN() || longitude.isNaN()) return null
    return WorldCity(
        name = name,
        country = country,
        region = region ?: country,
        latitude = latitude,
        longitude = longitude,
        timezone = null
    )
}
