package com.julesmeister.orbitandchill.service

/**
 * Constants for chart rendering
 */

// Zodiac colors (matching React ZodiacSymbols.tsx)
val ZODIAC_COLORS = listOf(
    "#ff6b6b", "#4ecdc4", "#ffe66d", "#a8e6cf",
    "#ff8b94", "#c7ceea", "#ffd93d", "#6c5ce7",
    "#fd79a8", "#00b894", "#0984e3", "#e17055"
)

// House colors (repeating pattern matching React HouseCusp.tsx)
val HOUSE_COLORS = listOf(
    "#ff91e9", "#4ade80", "#f2e356", "#6bdbff",
    "#ff8c42", "#ff91e9", "#4ade80", "#f2e356",
    "#6bdbff", "#ff8c42", "#ff91e9", "#4ade80"
)

// Planet symbols
val PLANET_SYMBOLS = mapOf(
    "sun" to "☉", "moon" to "☽", "mercury" to "☿",
    "venus" to "♀", "mars" to "♂", "jupiter" to "♃",
    "saturn" to "♄", "uranus" to "♅", "neptune" to "♆",
    "pluto" to "♇", "lilith" to "⚸", // "chiron" to "⚷",  // Removed - see docs/CHIRON.md
    "northNode" to "☊", "southNode" to "☋", "partOfFortune" to "⊕",
    "vertex" to "Vx"
)

// Planet colors (natal chart)
val PLANET_COLORS = mapOf(
    "sun" to "#FF8C00", "moon" to "#C0C0C0", "mercury" to "#FFA500",
    "venus" to "#FF69B4", "mars" to "#FF4500", "jupiter" to "#9932CC",
    "saturn" to "#8B4513", "uranus" to "#4169E1", "neptune" to "#4682B4",  // Changed from cyan to steel blue
    "pluto" to "#8B0000", "lilith" to "#800080", // "chiron" to "#228B22",  // Removed - see docs/CHIRON.md
    "northNode" to "#4682B4", "southNode" to "#708090", "partOfFortune" to "#DAA520",
    "vertex" to "#DC143C"
)

// Transit planet colors (brighter scheme)
val TRANSIT_COLORS = mapOf(
    "Sun" to "#FF8C00", "Moon" to "#E0E0E0", "Mercury" to "#FFB347",
    "Venus" to "#FF1493", "Mars" to "#FF0000", "Jupiter" to "#DA70D6",
    "Saturn" to "#D2691E", "Uranus" to "#1E90FF", "Neptune" to "#1E90FF",  // Changed from cyan to dodger blue
    "Pluto" to "#DC143C"
)

// Zodiac sign names
val SIGN_NAMES = listOf(
    "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
    "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces"
)
