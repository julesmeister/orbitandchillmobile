package com.julesmeister.orbitandchill

import com.julesmeister.orbitandchill.util.determineTimezoneFromCoordinates
import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {

    @Test
    fun testTimezoneHelper() {
        val testCases = listOf(
            // City, Lat, Lon, Expected Timezone
            Triple("New York, NY", 40.7128, -74.0060) to "America/New_York",
            Triple("Miami, FL", 25.7617, -80.1918) to "America/New_York",
            Triple("Key West, FL", 24.5557, -81.7826) to "America/New_York",
            Triple("Phoenix, AZ", 33.4484, -112.0740) to "America/Phoenix",
            Triple("Seattle, WA", 47.6062, -122.3321) to "America/Los_Angeles",
            Triple("Lisbon, Portugal", 38.7223, -9.1393) to "Europe/Lisbon",
            Triple("London, UK", 51.5074, -0.1278) to "Europe/London",
            Triple("Dublin, Ireland", 53.3498, -6.2603) to "Europe/Dublin"
        )

        for ((coords, expectedTimezone) in testCases) {
            val (city, lat, lon) = coords
            val actualTimezone = determineTimezoneFromCoordinates(lat, lon)
            println("$city ($lat, $lon) -> $actualTimezone (Expected: $expectedTimezone)")
            assertEquals("Failed for $city", expectedTimezone, actualTimezone)
        }
    }
}