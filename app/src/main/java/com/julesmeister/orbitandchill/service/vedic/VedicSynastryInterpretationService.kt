package com.julesmeister.orbitandchill.service.vedic

data class NakshatraCompatibilityResult(
    val person1Nakshatra: String,
    val person2Nakshatra: String,
    val yoniAnimal1: String,
    val yoniAnimal2: String,
    val yoniGender1: String,
    val yoniGender2: String,
    val compatibilityScore: Int,
    val interpretation: String,
    val strengths: String,
    val challenges: String
)

data class RahuKetuSynastryResult(
    val person1RahuNakshatra: String,
    val person1KetuNakshatra: String,
    val person2RahuNakshatra: String,
    val person2KetuNakshatra: String,
    val karmicConnection: String,
    val interpretation: String
)

data class SadeSatiSynastryResult(
    val person1InSadeSati: Boolean,
    val person1Phase: String,
    val person2InSadeSati: Boolean,
    val person2Phase: String,
    val relationshipImpact: String,
    val advice: String
)

data class VedicRelationshipYogaResult(
    val yogaName: String,
    val description: String,
    val effect: String,
    val strength: String
)

data class VedicSynastryInterpretation(
    val nakshatraCompatibility: NakshatraCompatibilityResult,
    val rahuKetuSynastry: RahuKetuSynastryResult,
    val sadeSatiImpact: SadeSatiSynastryResult,
    val relationshipYogas: List<VedicRelationshipYogaResult>,
    val overallVedicInsight: String
)

object VedicSynastryInterpretationService {

    private val NAKSHATRA_NAMES = listOf(
        "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra",
        "Punarvasu", "Pushya", "Ashlesha", "Magha", "Purva Phalguni",
        "Uttara Phalguni", "Hasta", "Chitra", "Swati", "Vishakha",
        "Anuradha", "Jyeshtha", "Mula", "Purva Ashadha", "Uttara Ashadha",
        "Shravana", "Dhanishtha", "Shatabhisha", "Purva Bhadrapada",
        "Uttara Bhadrapada", "Revati"
    )

    private val YONI_ANIMALS = listOf(
        "Horse", "Elephant", "Sheep", "Serpent", "Serpent", "Dog",
        "Cat", "Sheep", "Cat", "Rat", "Rat", "Cow",
        "Buffalo", "Tiger", "Buffalo", "Tiger", "Hare", "Hare",
        "Dog", "Monkey", "Mongoose", "Monkey", "Lion", "Horse",
        "Lion", "Cow", "Elephant"
    )

    private val YONI_GENDERS = listOf(
        "Male", "Male", "Female", "Male", "Female", "Female",
        "Female", "Male", "Male", "Male", "Female", "Female",
        "Female", "Female", "Male", "Male", "Female", "Male",
        "Male", "Female", "Female", "Male", "Female", "Female",
        "Male", "Male", "Female"
    )

    private val YONI_MATRIX = arrayOf(
        intArrayOf(0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),
        intArrayOf(0,4,2,2,3,2,2,2,1,0,1,3,3,2,1),
        intArrayOf(0,2,4,3,3,2,2,2,2,3,1,2,3,2,0),
        intArrayOf(0,2,3,4,2,1,2,1,3,3,1,2,0,3,1),
        intArrayOf(0,3,3,2,4,2,1,1,1,1,2,2,2,0,2),
        intArrayOf(0,2,2,1,2,4,2,1,2,2,1,0,2,1,1),
        intArrayOf(0,2,2,2,1,2,4,0,2,2,1,3,3,2,1),
        intArrayOf(0,2,2,1,1,1,0,4,2,2,2,2,2,1,2),
        intArrayOf(0,1,2,3,1,2,2,2,4,3,0,3,2,2,1),
        intArrayOf(0,0,3,3,1,2,2,2,3,4,1,2,2,2,1),
        intArrayOf(0,1,1,1,2,1,1,2,0,1,4,1,1,2,1),
        intArrayOf(0,1,2,2,2,0,3,2,3,2,1,4,2,2,1),
        intArrayOf(0,3,3,0,2,2,3,2,2,2,1,2,4,3,2),
        intArrayOf(0,2,2,3,0,1,2,1,2,2,2,2,3,4,2),
        intArrayOf(0,1,0,1,2,1,1,2,1,2,1,1,2,2,4)
    )

    private val ANIMAL_INDEX = mapOf(
        "Horse" to 1, "Elephant" to 2, "Sheep" to 3, "Serpent" to 4,
        "Dog" to 5, "Cat" to 6, "Rat" to 7, "Cow" to 8,
        "Buffalo" to 9, "Tiger" to 10, "Hare" to 11, "Monkey" to 12,
        "Mongoose" to 13, "Lion" to 14
    )

    fun getNakshatraCompatibility(nakshatraIndex1: Int, nakshatraIndex2: Int): NakshatraCompatibilityResult {
        val n1 = NAKSHATRA_NAMES[nakshatraIndex1.coerceIn(0, 26)]
        val n2 = NAKSHATRA_NAMES[nakshatraIndex2.coerceIn(0, 26)]
        val animal1 = YONI_ANIMALS[nakshatraIndex1.coerceIn(0, 26)]
        val animal2 = YONI_ANIMALS[nakshatraIndex2.coerceIn(0, 26)]
        val gender1 = YONI_GENDERS[nakshatraIndex1.coerceIn(0, 26)]
        val gender2 = YONI_GENDERS[nakshatraIndex2.coerceIn(0, 26)]

        val idx1 = ANIMAL_INDEX[animal1] ?: 0
        val idx2 = ANIMAL_INDEX[animal2] ?: 0
        val yoniScore = if (idx1 in YONI_MATRIX.indices && idx2 in YONI_MATRIX[idx1].indices) {
            YONI_MATRIX[idx1][idx2]
        } else 0

        val isSameAnimal = animal1 == animal2
        val isOppositeGender = gender1 != gender2

        val score = when {
            isSameAnimal && isOppositeGender -> 4
            isSameAnimal -> 2
            yoniScore >= 3 -> yoniScore
            else -> yoniScore
        }

        val interpretation = when {
            isSameAnimal && isOppositeGender ->
                "Perfect yoni match! Both share the $animal1 energy with complementary masculine/feminine polarity. This creates deep instinctive understanding and powerful sexual chemistry. You naturally understand each other's primal needs."
            isSameAnimal ->
                "Same yoni animal ($animal1) but same gender polarity. You share similar instincts but may compete for the same energy. The relationship works best when you find complementary roles."
            score >= 3 ->
                "Good yoni compatibility between $animal1 ($gender1) and $animal2 ($gender2). Your instinctive energies harmonize well, creating natural understanding in intimate moments."
            score >= 1 ->
                "Moderate yoni compatibility. $animal1 and $animal2 energies have some friction but also potential for growth. You may need to consciously understand each other's primal needs."
            else ->
                "Challenging yoni match. $animal1 ($gender1) and $animal2 ($gender2) have fundamentally different instinctive energies. This can create tension but also powerful attraction through difference."
        }

        val strengths = buildString {
            if (isSameAnimal && isOppositeGender) append("Perfect instinctive harmony, deep sexual chemistry, natural understanding of each other's needs. ")
            if (score >= 3) append("Strong physical attraction, comfortable intimacy, complementary energies. ")
            if (score >= 1) append("Potential for growth through understanding differences. ")
            if (isNotEmpty()) append("The yoni connection supports physical and emotional bonding.")
        }

        val challenges = buildString {
            if (score <= 1) append("May require conscious effort to understand each other's primal needs. Physical intimacy may need patience and communication. ")
            if (isSameAnimal && !isOppositeGender) append("Same animal energy can create competition; find complementary roles. ")
            if (isNotEmpty()) append("Awareness of these dynamics helps transform challenges into depth.")
        }

        return NakshatraCompatibilityResult(
            person1Nakshatra = n1,
            person2Nakshatra = n2,
            yoniAnimal1 = animal1,
            yoniAnimal2 = animal2,
            yoniGender1 = gender1,
            yoniGender2 = gender2,
            compatibilityScore = score,
            interpretation = interpretation,
            strengths = strengths,
            challenges = challenges
        )
    }

    fun getRahuKetuSynastry(
        person1MoonSignIndex: Int,
        person2MoonSignIndex: Int,
        person1NakshatraIndex: Int,
        person2NakshatraIndex: Int
    ): RahuKetuSynastryResult {
        val p1RahuNakshatra = NAKSHATRA_NAMES[person1NakshatraIndex.coerceIn(0, 26)]
        val p1KetuNakshatra = NAKSHATRA_NAMES[(person1NakshatraIndex + 13) % 27]
        val p2RahuNakshatra = NAKSHATRA_NAMES[person2NakshatraIndex.coerceIn(0, 26)]
        val p2KetuNakshatra = NAKSHATRA_NAMES[(person2NakshatraIndex + 13) % 27]

        val isRahuKetuOpposite = (person1NakshatraIndex + 13) % 27 == person2NakshatraIndex ||
                (person2NakshatraIndex + 13) % 27 == person1NakshatraIndex

        val isSameNakshatra = person1NakshatraIndex == person2NakshatraIndex
        val isOppositeNakshatra = (person1NakshatraIndex + 13) % 27 == person2NakshatraIndex

        val karmicConnection = when {
            isRahuKetuOpposite ->
                "RAHU-KETU AXIS CONNECTION: You are born on opposite sides of the Rahu-Ketu axis. This is one of the most powerful karmic connections in Vedic astrology. One of you carries the Rahu energy (desire, ambition, worldly growth) while the other carries Ketu energy (detachment, spiritual mastery, past-life completion). Your relationship is a classroom for karmic evolution."
            isSameNakshatra ->
                "SHARED KARMIC PATH: You share the same birth nakshatra, meaning you are working through similar karmic lessons. This creates deep understanding but also amplifies both strengths and challenges. You are mirrors for each other's soul growth."
            isOppositeNakshatra ->
                "OPPOSITE NAKSHATRA CONNECTION: Your nakshatras are 13 positions apart, creating a polarity dynamic. You each embody what the other is learning to develop. This creates both attraction and friction — the engine of growth."
            else ->
                "Your Rahu-Ketu positions suggest complementary karmic paths. You are learning different lessons that support each other's evolution."
        }

        val interpretation = buildString {
            append("Person 1's Rahu is in $p1RahuNakshatra (Ketu in $p1KetuNakshatra). ")
            append("Person 2's Rahu is in $p2RahuNakshatra (Ketu in $p2KetuNakshatra). ")
            append("\n\n")
            append(karmicConnection)
            append("\n\n")
            when {
                isRahuKetuOpposite -> append("This is a once-in-a-lifetime karmic meeting. The relationship will push both of you toward spiritual growth, often through challenges that force you to confront your deepest desires and fears.")
                isSameNakshatra -> append("Your shared nakshatra energy creates a powerful bond of mutual understanding. Use this connection to support each other's growth rather than enabling comfortable stagnation.")
                isOppositeNakshatra -> append("The polarity between your nakshatras creates dynamic tension. Embrace what you see in each other that you lack in yourself — this is the gift of your connection.")
                else -> append("Your karmic paths complement each other in unique ways. Pay attention to what each of you teaches the other through the relationship.")
            }
        }

        return RahuKetuSynastryResult(
            person1RahuNakshatra = p1RahuNakshatra,
            person1KetuNakshatra = p1KetuNakshatra,
            person2RahuNakshatra = p2RahuNakshatra,
            person2KetuNakshatra = p2KetuNakshatra,
            karmicConnection = karmicConnection,
            interpretation = interpretation
        )
    }

    fun getSadeSatiImpact(
        person1MoonSignIndex: Int,
        person2MoonSignIndex: Int,
        saturnSignIndex: Int
    ): SadeSatiSynastryResult {
        fun phaseForMoon(moonIdx: Int): Triple<Boolean, String, String> {
            val diff = ((saturnSignIndex - moonIdx + 12) % 12)
            return when (diff) {
                11 -> Triple(true, "Rising (12th from Moon)", "Saturn is approaching the Moon sign. The relationship may face increasing pressure, financial stress, and emotional heaviness. Patience and discipline are tested.")
                0 -> Triple(true, "Peak (on Moon sign)", "Saturn is transiting the Moon sign directly. This is the most intense phase — the relationship faces its greatest tests. Deep transformation is possible if both commit to growth.")
                1 -> Triple(true, "Setting (2nd from Moon)", "Saturn is moving past the Moon sign. The worst is over, but lingering effects remain. The relationship is learning the lessons and beginning to heal.")
                else -> Triple(false, "", "")
            }
        }

        val (p1InSadeSati, p1Phase, p1Desc) = phaseForMoon(person1MoonSignIndex)
        val (p2InSadeSati, p2Phase, p2Desc) = phaseForMoon(person2MoonSignIndex)

        val relationshipImpact = buildString {
            if (p1InSadeSati && p2InSadeSati) {
                append("BOTH PARTNERS IN SADE SATI: This is rare and intense. Both of you are undergoing Saturn's 7.5-year transit simultaneously. The relationship becomes a sanctuary and a testing ground. You may support each other through profound life changes, but the combined heaviness can be overwhelming. ")
                append("Advice: Build structure and routine together. Avoid major financial decisions. Practice patience and compassion. This period will either forge an unbreakable bond or reveal that the relationship needs restructuring.")
            } else if (p1InSadeSati) {
                append("Person 1 is in Sade Sati ($p1Phase). ")
                append(p1Desc)
                append("\n\nThe relationship may feel the weight of Person 1's Saturn transit. Person 2 should offer patience and support without enabling dependency. ")
                append("Advice: Person 1 should maintain discipline and avoid projecting stress onto the relationship. Person 2 should maintain healthy boundaries while offering compassion.")
            } else if (p2InSadeSati) {
                append("Person 2 is in Sade Sati ($p2Phase). ")
                append(p2Desc)
                append("\n\nThe relationship may feel the weight of Person 2's Saturn transit. Person 1 should offer patience and support without taking on Person 2's karmic burden. ")
                append("Advice: Person 2 should maintain discipline and avoid projecting stress onto the relationship. Person 1 should maintain healthy boundaries while offering compassion.")
            } else {
                append("Neither partner is currently in Sade Sati. The relationship is free from this particular Saturnian pressure. However, awareness of when Sade Sati approaches helps you prepare for future challenges.")
            }
        }

        val advice = when {
            p1InSadeSati && p2InSadeSati -> "Build routine together, avoid major changes, practice radical patience, seek spiritual counsel, maintain individual practices."
            p1InSadeSati -> "Person 1: Maintain discipline, avoid blaming partner, practice self-care. Person 2: Offer support without sacrifice, maintain your own joy."
            p2InSadeSati -> "Person 2: Maintain discipline, avoid blaming partner, practice self-care. Person 1: Offer support without sacrifice, maintain your own joy."
            else -> "No current Sade Sati impact. Use this time to build strong foundations before future Saturn transits test the relationship."
        }

        return SadeSatiSynastryResult(
            person1InSadeSati = p1InSadeSati,
            person1Phase = p1Phase,
            person2InSadeSati = p2InSadeSati,
            person2Phase = p2Phase,
            relationshipImpact = relationshipImpact,
            advice = advice
        )
    }

    fun getRelationshipYogas(
        person1MoonSignIndex: Int,
        person2MoonSignIndex: Int,
        person1NakshatraIndex: Int,
        person2NakshatraIndex: Int
    ): List<VedicRelationshipYogaResult> {
        val yogas = mutableListOf<VedicRelationshipYogaResult>()

        val jupiterHouseFromMoon1to2 = ((person2MoonSignIndex - person1MoonSignIndex + 12) % 12) + 1
        val jupiterHouseFromMoon2to1 = ((person1MoonSignIndex - person2MoonSignIndex + 12) % 12) + 1

        if (jupiterHouseFromMoon1to2 in listOf(1, 4, 7, 10)) {
            yogas.add(VedicRelationshipYogaResult(
                yogaName = "Gaja Kesari Yoga (Person 1's Moon → Person 2)",
                description = "Jupiter's influence connects Person 1's emotional center to Person 2's chart in a kendra (angular) position. This creates a relationship blessed with wisdom, respect, and mutual growth.",
                effect = "The relationship has a natural foundation of trust and emotional wisdom. You inspire each other's higher aspirations and create a home filled with learning and spiritual growth.",
                strength = "Strong"
            ))
        }

        if (jupiterHouseFromMoon2to1 in listOf(1, 4, 7, 10)) {
            yogas.add(VedicRelationshipYogaResult(
                yogaName = "Gaja Kesari Yoga (Person 2's Moon → Person 1)",
                description = "Jupiter's influence connects Person 2's emotional center to Person 1's chart in a kendra position. This creates mutual wisdom and emotional expansion.",
                effect = "Person 2 naturally supports Person 1's emotional growth and wisdom. The relationship benefits from Person 2's philosophical and nurturing influence.",
                strength = "Strong"
            ))
        }

        val sameElement = run {
            val elements = listOf("Fire", "Earth", "Air", "Water", "Fire", "Earth",
                "Air", "Water", "Fire", "Earth", "Air", "Water")
            elements[person1MoonSignIndex] == elements[person2MoonSignIndex]
        }

        if (sameElement) {
            yogas.add(VedicRelationshipYogaResult(
                yogaName = "Elemental Harmony Yoga",
                description = "Both Moon signs share the same element, creating natural emotional understanding and comfort. You speak the same emotional language.",
                effect = "Deep emotional resonance, easy communication, natural comfort with each other's feelings. You intuitively understand each other's emotional needs.",
                strength = "Moderate"
            ))
        }

        val diff12 = ((person2MoonSignIndex - person1MoonSignIndex + 12) % 12)
        val diff21 = ((person1MoonSignIndex - person2MoonSignIndex + 12) % 12)

        if (diff12 == 6 || diff21 == 6) {
            yogas.add(VedicRelationshipYogaResult(
                yogaName = "Saptama Rasi Kuta (7th House Connection)",
                description = "Your Moon signs are in mutual 7th house relationship — the house of partnership, marriage, and open enemies. This is the classic synastry connection.",
                effect = "The relationship has a natural pull toward partnership and commitment. You complete each other's emotional picture. This can manifest as deep attraction but also as projection of shadow qualities.",
                strength = "Strong"
            ))
        }

        if (diff12 == 11 || diff21 == 11) {
            yogas.add(VedicRelationshipYogaResult(
                yogaName = "Ekadasha Rasi (11th House Connection)",
                description = "Your Moon signs are in 11th house relationship — the house of gains, friendships, and fulfillment of desires. You are natural allies and friends.",
                effect = "The relationship feels like a friendship first and foremost. You support each other's goals, dreams, and social connections. Financial gains through partnership are possible.",
                strength = "Moderate"
            ))
        }

        if (diff12 == 4 || diff21 == 4) {
            yogas.add(VedicRelationshipYogaResult(
                yogaName = "Chaturthamsa Rasi (4th House Connection)",
                description = "Your Moon signs are in 4th house relationship — the house of home, mother, property, and inner peace. You create a nurturing domestic environment together.",
                effect = "The relationship feels like home. You provide emotional security and comfort to each other. Property, family, and domestic happiness are emphasized.",
                strength = "Moderate"
            ))
        }

        if (diff12 == 9 || diff21 == 9) {
            yogas.add(VedicRelationshipYogaResult(
                yogaName = "Navama Rasi (9th House Connection)",
                description = "Your Moon signs are in 9th house relationship — the house of fortune, dharma, teachers, and long-distance travel. The relationship is blessed with luck and spiritual growth.",
                effect = "The relationship brings good fortune, spiritual expansion, and possibly travel. You inspire each other's philosophical and spiritual development. Teacher-student dynamics may emerge.",
                strength = "Strong"
            ))
        }

        if (person1NakshatraIndex == person2NakshatraIndex) {
            yogas.add(VedicRelationshipYogaResult(
                yogaName = "Same Nakshatra Bond",
                description = "You share the same birth nakshatra, creating a profound soul connection. You are working through similar karmic lessons and can deeply understand each other.",
                effect = "Exceptional mutual understanding, shared values, and karmic familiarity. Challenges arise when you amplify each other's blind spots. Growth comes from conscious awareness.",
                strength = "Strong"
            ))
        }

        if (yogas.isEmpty()) {
            yogas.add(VedicRelationshipYogaResult(
                yogaName = "No Special Yogas Detected",
                description = "Your charts don't form specific Vedic relationship yogas, but this doesn't mean the relationship lacks depth. Every connection has its own unique gifts.",
                effect = "Focus on the individual kuta scores and nakshatra compatibility for relationship guidance. The absence of yogas means the relationship is more about practical compatibility than cosmic destiny.",
                strength = "Neutral"
            ))
        }

        return yogas
    }

    fun getFullSynastryInterpretation(
        person1MoonSignIndex: Int,
        person2MoonSignIndex: Int,
        person1NakshatraIndex: Int,
        person2NakshatraIndex: Int,
        saturnSignIndex: Int
    ): VedicSynastryInterpretation {
        val nakshatraCompat = getNakshatraCompatibility(person1NakshatraIndex, person2NakshatraIndex)
        val rahuKetu = getRahuKetuSynastry(person1MoonSignIndex, person2MoonSignIndex, person1NakshatraIndex, person2NakshatraIndex)
        val sadeSati = getSadeSatiImpact(person1MoonSignIndex, person2MoonSignIndex, saturnSignIndex)
        val yogas = getRelationshipYogas(person1MoonSignIndex, person2MoonSignIndex, person1NakshatraIndex, person2NakshatraIndex)

        val insight = buildString {
            append("Your Vedic synastry reveals a connection shaped by nakshatra compatibility, karmic Rahu-Ketu dynamics, and Saturn's transit influences. ")
            if (nakshatraCompat.compatibilityScore >= 3) {
                append("The strong yoni compatibility ($nakshatraCompat.yoniAnimal1-$nakshatraCompat.yoniAnimal2) creates natural instinctive harmony. ")
            }
            if (rahuKetu.karmicConnection.contains("RAHU-KETU AXIS")) {
                append("The Rahu-Ketu axis connection adds profound karmic depth to your bond. ")
            }
            if (sadeSati.person1InSadeSati || sadeSati.person2InSadeSati) {
                append("Saturn's transit through one partner's Moon sign adds testing energy that requires patience and discipline. ")
            }
            append("The kuta scoring system evaluates 16 compatibility criteria from traditional Vedic astrology, providing a comprehensive picture of your relationship's strengths and areas for growth.")
        }

        return VedicSynastryInterpretation(
            nakshatraCompatibility = nakshatraCompat,
            rahuKetuSynastry = rahuKetu,
            sadeSatiImpact = sadeSati,
            relationshipYogas = yogas,
            overallVedicInsight = insight
        )
    }
}
