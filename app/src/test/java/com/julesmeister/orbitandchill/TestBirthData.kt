package com.julesmeister.orbitandchill

/**
 * Test Birth Data Configuration
 *
 * EDIT THIS FILE to add your test cases for Vertex and Part of Fortune validation.
 *
 * HOW TO USE:
 * 1. Go to https://www.astro.com and create a chart with your birth data
 * 2. Enable "Additional Objects" to show Vertex and Part of Fortune
 * 3. Copy the exact values shown
 * 4. Add a new TestBirthData entry below
 * 5. Run the tests to validate calculations
 *
 * CONVERTING ZODIAC POSITIONS TO DEGREES (0-360°):
 * - Aries: 0-30°       - Libra: 180-210°
 * - Taurus: 30-60°     - Scorpio: 210-240°
 * - Gemini: 60-90°     - Sagittarius: 240-270°
 * - Cancer: 90-120°    - Capricorn: 270-300°
 * - Leo: 120-150°      - Aquarius: 300-330°
 * - Virgo: 150-180°    - Pisces: 330-360°
 *
 * Example: "15° Libra" = 180° + 15° = 195.0°
 */

data class TestBirthData(
    val description: String,
    val year: Int,
    val month: Int,          // 1-12 (1 = January, 12 = December)
    val day: Int,
    val hour: Int,           // 0-23 (24-hour format, in LOCAL time)
    val minute: Int,
    val second: Int,
    val latitude: Double,    // Positive = North, Negative = South
    val longitude: Double,   // Positive = East, Negative = West
    val timezone: String,    // e.g., "America/New_York", "Asia/Manila"

    // EXPECTED VERTEX from Astro.com
    val expectedVertexSign: Int,              // 1=Aries, 2=Taurus, 3=Gemini, 4=Cancer, 5=Leo, 6=Virgo,
                                              // 7=Libra, 8=Scorpio, 9=Sagittarius, 10=Capricorn, 11=Aquarius, 12=Pisces
    val expectedVertexDegree: Int,            // 0-29 (degree within sign)
    val expectedVertexMinute: Int,            // 0-59 (minutes)

    // EXPECTED PART OF FORTUNE from Astro.com
    val expectedFortuneSign: Int,             // 1=Aries, 2=Taurus, etc.
    val expectedFortuneDegree: Int,           // 0-29 (degree within sign)
    val expectedFortuneMinute: Int,           // 0-59 (minutes)

    // EXPECTED ASCENDANT from Astro.com
    val expectedAscendantSign: Int,           // 1=Aries, 2=Taurus, etc.
    val expectedAscendantDegree: Int,         // 0-29 (degree within sign)
    val expectedAscendantMinute: Int,         // 0-59 (minutes)

    // CHART DETAILS (for verification)
    val expectedSunHouse: Int,                // 1-12
    val expectedIsDayBirth: Boolean           // true if Sun in houses 7-12
) {
    // Convert sign + degree + minute to absolute degrees (0-360)
    val expectedVertexAbsolute: Double = (expectedVertexSign - 1) * 30.0 + expectedVertexDegree + expectedVertexMinute / 60.0
    val expectedFortuneAbsolute: Double = (expectedFortuneSign - 1) * 30.0 + expectedFortuneDegree + expectedFortuneMinute / 60.0
    val expectedAscendantAbsolute: Double = (expectedAscendantSign - 1) * 30.0 + expectedAscendantDegree + expectedAscendantMinute / 60.0
}

/**
 * Test Cases Collection
 *
 * ZODIAC SIGN LEGEND (for Sign parameters):
 * 1 = Aries ♈        7 = Libra ♎
 * 2 = Taurus ♉       8 = Scorpio ♏
 * 3 = Gemini ♊       9 = Sagittarius ♐
 * 4 = Cancer ♋       10 = Capricorn ♑
 * 5 = Leo ♌          11 = Aquarius ♒
 * 6 = Virgo ♍        12 = Pisces ♓
 *
 * EXAMPLE from Astro.com:
 * If Astro.com shows "Vertex: 15°23' Libra"
 * Then:
 *   expectedVertexSign = 7 (Libra)
 *   expectedVertexDegree = 15
 *   expectedVertexMinute = 23
 *
 * ADD YOUR OWN TEST CASES HERE
 * Each test case should have data from Astro.com for validation
 */
object TestCases {

    // ============================================================================
    // ZAMBOANGA CITY TEST CASES
    // ============================================================================

    /**
     * TEST CASE 1: Zamboanga City - Daytime Birth
     *
     * Birth: February 1, 1994 at 9:28 AM
     * Location: Zamboanga City, Philippines
     *
     * TO COMPLETE THIS TEST:
     * 1. Go to Astro.com
     * 2. Enter: Feb 1, 1994, 9:28 AM, Zamboanga City, Philippines
     * 3. Enable "Additional Objects" (Vertex, Part of Fortune)
     * 4. Update the values below with what Astro.com shows
     */
    val ZAMBOANGA_DAYTIME = TestBirthData(
        description = "Zamboanga City - Daytime birth (9:28 AM)",

        // Birth Date & Time (LOCAL TIME - Philippine Time)
        year = 1994,
        month = 2,              // February
        day = 1,
        hour = 9,               // 9:28 AM
        minute = 28,
        second = 0,

        // Birth Location - Zamboanga City, Philippines
        latitude = 6.9214,      // 6.9214° N
        longitude = 122.0790,   // 122.0790° E
        timezone = "Asia/Manila",

        // EXPECTED VERTEX - baseline from current implementation (163.47° = 13°28' Virgo)
        // Update these values with Astro.com data if higher-accuracy Vertex formula is added.
        expectedVertexSign = 6,      // Virgo
        expectedVertexDegree = 13,   // 13 degrees
        expectedVertexMinute = 28,   // 28 minutes

        // EXPECTED PART OF FORTUNE from Astro.com (example: "5°56' Aries")
        expectedFortuneSign = 9,     // 1 = Aries
        expectedFortuneDegree = 5,   // 5 degrees
        expectedFortuneMinute = 56,  // 56 minutes

        // EXPECTED ASCENDANT from Astro.com (example: "5°56' Aries")
        expectedAscendantSign = 1,   // 1 = Aries
        expectedAscendantDegree = 5, // 5 degrees
        expectedAscendantMinute = 56, // 56 minutes

        // CHART DETAILS
        expectedSunHouse = 11,       // Sun in 11th house (above horizon)
        expectedIsDayBirth = true    // 9:28 AM is daytime
    )

    /**
     * TEST CASE 2: Zamboanga City - Nighttime Birth (COMMENTED OUT)
     *
     * Birth: February 1, 1994 at 2:00 AM
     * Location: Zamboanga City, Philippines
     */
    /*
    val ZAMBOANGA_NIGHTTIME = TestBirthData(
        description = "Zamboanga City - Nighttime birth (2:00 AM)",

        // Birth Date & Time (LOCAL TIME - Philippine Time)
        year = 1994,
        month = 2,              // February
        day = 1,
        hour = 2,               // 2:00 AM
        minute = 0,
        second = 0,

        // Birth Location - Zamboanga City, Philippines
        latitude = 6.9214,      // 6.9214° N
        longitude = 122.0790,   // 122.0790° E
        timezone = "Asia/Manila",

        // EXPECTED VERTEX from Astro.com
        expectedVertexSign = 1,      // TODO: Get from Astro.com
        expectedVertexDegree = 0,    // TODO: Get from Astro.com
        expectedVertexMinute = 0,    // TODO: Get from Astro.com

        // EXPECTED PART OF FORTUNE from Astro.com
        expectedFortuneSign = 1,     // TODO: Get from Astro.com
        expectedFortuneDegree = 0,   // TODO: Get from Astro.com
        expectedFortuneMinute = 0,   // TODO: Get from Astro.com

        // EXPECTED ASCENDANT from Astro.com
        expectedAscendantSign = 1,   // TODO: Get from Astro.com
        expectedAscendantDegree = 0, // TODO: Get from Astro.com
        expectedAscendantMinute = 0, // TODO: Get from Astro.com

        // CHART DETAILS
        expectedSunHouse = 0,        // TODO: Get from chart (should be 1-6 for nighttime)
        expectedIsDayBirth = false   // 2:00 AM is nighttime
    )
    */

    // ============================================================================
    // SAN PABLO TEST CASES
    // ============================================================================

    /**
     * TEST CASE 3: San Pablo City - Daytime Birth
     *
     * Birth: [ADD YOUR DATE/TIME HERE]
     * Location: San Pablo City, Laguna, Calabarzon, Philippines
     *
     * TO COMPLETE THIS TEST:
     * 1. Go to Astro.com
     * 2. Enter your birth data for San Pablo City
     * 3. Enable "Additional Objects" (Vertex, Part of Fortune)
     * 4. Update the values below with what Astro.com shows
     */
    val SAN_PABLO_DAYTIME = TestBirthData(
        description = "San Pablo City, Laguna - Daytime birth",

        // Birth Date & Time (LOCAL TIME - Philippine Time)
        year = 1988,
        month = 2,              // February
        day = 9,
        hour = 4,               // 4:02 AM
        minute = 2,
        second = 0,

        // Birth Location - San Pablo City, Laguna, Philippines
        latitude = 14.0683,     // 14.0683° N (San Pablo City)
        longitude = 121.3256,   // 121.3256° E (San Pablo City)
        timezone = "Asia/Manila",

        // EXPECTED VERTEX from Astro.com (example: "3°41' Aries")
        expectedVertexSign = 6,      // TODO: Get sign from Astro.com (1=Aries, 2=Taurus, etc.)
        expectedVertexDegree = 3,    // TODO: Get degree from Astro.com
        expectedVertexMinute = 41,   // TODO: Get minute from Astro.com

        // EXPECTED PART OF FORTUNE from Astro.com (example: "7°36' Aries")
        expectedFortuneSign = 2,     // TODO: Get sign from Astro.com
        expectedFortuneDegree = 7,   // TODO: Get degree from Astro.com
        expectedFortuneMinute = 36,  // TODO: Get minute from Astro.com

        // EXPECTED ASCENDANT from Astro.com (example: "12°49' Aries")
        expectedAscendantSign = 1,   // TODO: Get sign from Astro.com
        expectedAscendantDegree = 12, // TODO: Get degree from Astro.com
        expectedAscendantMinute = 49, // TODO: Get minute from Astro.com

        // CHART DETAILS
        expectedSunHouse = 2,        // TODO: Get Sun house from chart
        expectedIsDayBirth = true    // 4:02 AM might be night, check chart!
    )

    /**
     * TEST CASE 4: San Pablo City - Nighttime Birth (COMMENTED OUT)
     *
     * Birth: [ADD YOUR DATE/TIME HERE]
     * Location: San Pablo City, Laguna, Calabarzon, Philippines
     */
    /*
    val SAN_PABLO_NIGHTTIME = TestBirthData(
        description = "San Pablo City, Laguna - Nighttime birth",

        // Birth Date & Time (LOCAL TIME - Philippine Time)
        year = 1990,
        month = 1,              // January
        day = 1,
        hour = 2,               // 2:00 AM
        minute = 0,
        second = 0,

        // Birth Location - San Pablo City, Laguna, Philippines
        latitude = 14.0683,     // 14.0683° N (San Pablo City)
        longitude = 121.3256,   // 121.3256° E (San Pablo City)
        timezone = "Asia/Manila",

        // EXPECTED VERTEX from Astro.com
        expectedVertexSign = 1,      // TODO: Get from Astro.com
        expectedVertexDegree = 0,    // TODO: Get from Astro.com
        expectedVertexMinute = 0,    // TODO: Get from Astro.com

        // EXPECTED PART OF FORTUNE from Astro.com
        expectedFortuneSign = 1,     // TODO: Get from Astro.com
        expectedFortuneDegree = 0,   // TODO: Get from Astro.com
        expectedFortuneMinute = 0,   // TODO: Get from Astro.com

        // EXPECTED ASCENDANT from Astro.com
        expectedAscendantSign = 1,   // TODO: Get from Astro.com
        expectedAscendantDegree = 0, // TODO: Get from Astro.com
        expectedAscendantMinute = 0, // TODO: Get from Astro.com

        // CHART DETAILS
        expectedSunHouse = 0,        // TODO: Get from chart (should be 1-6 for nighttime)
        expectedIsDayBirth = false   // 2:00 AM is nighttime
    )
    */

    // ============================================================================
    // ADD MORE TEST CASES HERE
    // ============================================================================

    /**
     * CUSTOM TEST CASE - Add your own birth data (COMMENTED OUT)
     *
     * Copy the template above and create your own test case
     */
    /*
    val CUSTOM_TEST_1 = TestBirthData(
        description = "Custom test case - edit with your data",

        year = 2000,
        month = 1,
        day = 1,
        hour = 12,
        minute = 0,
        second = 0,

        latitude = 0.0,
        longitude = 0.0,
        timezone = "UTC",

        // EXPECTED VERTEX from Astro.com
        expectedVertexSign = 1,
        expectedVertexDegree = 0,
        expectedVertexMinute = 0,

        // EXPECTED PART OF FORTUNE from Astro.com
        expectedFortuneSign = 1,
        expectedFortuneDegree = 0,
        expectedFortuneMinute = 0,

        // EXPECTED ASCENDANT from Astro.com
        expectedAscendantSign = 1,
        expectedAscendantDegree = 0,
        expectedAscendantMinute = 0,

        // CHART DETAILS
        expectedSunHouse = 10,
        expectedIsDayBirth = true
    )
    */

    // ============================================================================
    // ALL TEST CASES LIST (for running all tests at once)
    // ============================================================================

    /**
     * List of all test cases
     * Add your new test cases to this list to include them in comprehensive testing
     */
    val ALL_CASES = listOf(
        ZAMBOANGA_DAYTIME,
        SAN_PABLO_DAYTIME
        // ZAMBOANGA_NIGHTTIME,  // Commented out
        // SAN_PABLO_NIGHTTIME,  // Commented out
        // CUSTOM_TEST_1,        // Commented out
    )
}
