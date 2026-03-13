package com.julesmeister.orbitandchill.service.insights

/**
 * Stellium narrative interpretations by sign and house.
 */
object StelliumInterpretations {

    fun getSignStelliumNarrative(sign: String, planets: List<String>): String {
        val count = planets.size
        val planetList = planets.joinToString(", ")
        return when (sign.lowercase()) {
            "aries" -> "With $count planets in Aries ($planetList), you have an overwhelming drive to initiate, lead, and blaze new trails. Your identity is deeply tied to independence and courage — but you may struggle with impatience and burning out."
            "taurus" -> "With $count planets in Taurus ($planetList), your life revolves around security, pleasure, and building something lasting. You have incredible persistence but may resist change even when it's desperately needed."
            "gemini" -> "With $count planets in Gemini ($planetList), your mind never stops. Communication, learning, and variety drive everything you do. You're brilliantly versatile but may spread yourself too thin."
            "cancer" -> "With $count planets in Cancer ($planetList), emotional security and family bonds dominate your inner world. Your sensitivity is your superpower — but boundaries are your lifelong lesson."
            "leo" -> "With $count planets in Leo ($planetList), creative self-expression and being seen are non-negotiable needs. You were born to shine — but you must learn that real confidence doesn't need an audience."
            "virgo" -> "With $count planets in Virgo ($planetList), you're driven to analyze, improve, and perfect everything around you. Your attention to detail is extraordinary — but perfectionism can become a prison."
            "libra" -> "With $count planets in Libra ($planetList), relationships and harmony define your existence. You see beauty and balance everywhere — but must learn to honor your own needs as much as others'."
            "scorpio" -> "With $count planets in Scorpio ($planetList), you live at an emotional intensity that most people can't handle. Transformation, power, and truth drive everything — nothing surface-level will ever satisfy you."
            "sagittarius" -> "With $count planets in Sagittarius ($planetList), you're on an endless quest for meaning, adventure, and truth. Freedom and expansion are oxygen for you — but commitment and follow-through are the lessons."
            "capricorn" -> "With $count planets in Capricorn ($planetList), ambition, structure, and legacy dominate your life. You're here to build something that lasts — but must learn that rest isn't failure."
            "aquarius" -> "With $count planets in Aquarius ($planetList), you're wired for innovation, independence, and collective progress. You see the future before others do — but emotional intimacy may feel like a foreign language."
            "pisces" -> "With $count planets in Pisces ($planetList), you're deeply sensitive, intuitive, and connected to something beyond the material world. Your empathy is a gift — but you must learn to protect your energy."
            else -> "$count planets cluster in $sign ($planetList), creating an intense concentration of energy in this area."
        }
    }

    fun getHouseStelliumNarrative(house: Int, planets: List<String>): String {
        val count = planets.size
        val planetList = planets.joinToString(", ")
        return when (house) {
            1 -> "$count planets in the 1st house ($planetList) — your entire existence revolves around self-discovery and personal identity. You ARE the project."
            2 -> "$count planets in the 2nd house ($planetList) — money, possessions, and self-worth are your life's central curriculum."
            3 -> "$count planets in the 3rd house ($planetList) — communication, siblings, and learning dominate. You're a natural teacher or writer."
            4 -> "$count planets in the 4th house ($planetList) — home and family are everything. Your roots define you more than most."
            5 -> "$count planets in the 5th house ($planetList) — creativity, romance, and self-expression are your reason for being."
            6 -> "$count planets in the 6th house ($planetList) — daily routines, health, and service are central. You find God in the details."
            7 -> "$count planets in the 7th house ($planetList) — relationships ARE your life path. You discover yourself through others."
            8 -> "$count planets in the 8th house ($planetList) — transformation, shared resources, and deep psychology drive everything."
            9 -> "$count planets in the 9th house ($planetList) — travel, education, and the search for meaning propel your life."
            10 -> "$count planets in the 10th house ($planetList) — career and public legacy are central. You were born to leave a mark."
            11 -> "$count planets in the 11th house ($planetList) — community, friends, and collective vision define your path."
            12 -> "$count planets in the 12th house ($planetList) — spirituality, the unconscious, and hidden matters shape your life from behind the scenes."
            else -> "$count planets concentrate in House $house ($planetList)."
        }
    }
}
