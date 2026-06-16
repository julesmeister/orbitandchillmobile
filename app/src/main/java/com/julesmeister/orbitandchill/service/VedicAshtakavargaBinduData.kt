package com.julesmeister.orbitandchill.service

object VedicAshtakavargaBinduData {

    data class BinduResult(val bindu: Int, val description: String)

    fun getDescription(planet: String, bindu: Int): String {
        return BINDU_DATA[planet]?.get(bindu) ?: "No data"
    }

    fun getResults(planet: String, bindu: Int): BinduResult {
        return BinduResult(bindu, getDescription(planet, bindu))
    }

    private val BINDU_DATA = mapOf(
        "Sun" to mapOf(
            8 to "wealth and prosperity and royal favour",
            7 to "welfare, happiness and pomp",
            6 to "rising power",
            5 to "wealth",
            4 to "both good and bad will be equal",
            3 to "fatigue through journey",
            2 to "sinful actions",
            1 to "severe sickness",
            0 to "death"
        ),
        "Moon" to mapOf(
            8 to "happiness, prosperity and help from relatives",
            7 to "gain of clothes, agreeable food and gain of perfumes",
            6 to "study of Mantras and association with religious heads",
            5 to "courage and mental satisfaction",
            4 to "misery and ill-health",
            3 to "quarrels with relations",
            2 to "quarrels brought about by one's wife and one's wealth",
            1 to "irreparable losses",
            0 to "sorrow and extreme panic"
        ),
        "Mars" to mapOf(
            8 to "gain of landed property and moneys, acquisition of a house and victory",
            7 to "prosperity through brothers",
            6 to "favour through kings",
            5 to "pleasing experiences",
            4 to "good and bad in equal proportion",
            3 to "separation from brothers and women",
            2 to "quarrels due to wife and wealth",
            1 to "disease, as smallpox, etc.",
            0 to "disease in the stomach, fits and exhaustion"
        ),
        "Mercury" to mapOf(
            8 to "respect from rulers",
            7 to "increase of wealth and learning",
            6 to "success attending all efforts",
            5 to "reconciliation with relation",
            4 to "want of spirit in everything",
            3 to "anxiety through disturbed thoughts",
            2 to "diseases caused by mental worry",
            1 to "imprisonment by force and unexpected calamities",
            0 to "unexpected loss of everything and consequent mental worries"
        ),
        "Jupiter" to mapOf(
            8 to "sovereignty, ownership and kingly prosperity",
            7 to "gain of wealth and happiness",
            6 to "gain of clothes, vehicles and gold",
            5 to "ruin to enemies, accomplishment of desired objects",
            4 to "gain and loss in equal measure",
            3 to "nervous debility and ear diseases",
            2 to "royal frowns",
            1 to "loss of wealth and relations",
            0 to "derangement of the mind, loss of wealth and children"
        ),
        "Venus" to mapOf(
            8 to "comfort from good clothes, women, flowers and wholesome food",
            7 to "gain of ornaments and pearls",
            6 to "happiness from agreeable wife",
            5 to "meeting with friends",
            4 to "equal dose of good and bad",
            3 to "quarrel with the people of the locality and relatives",
            2 to "diseases and dismissal from service",
            1 to "fear from water and poison",
            0 to "all sorts of calamities"
        ),
        "Saturn" to mapOf(
            8 to "acquisition of administrative control over a village or town",
            7 to "acquisition of servants and domestic animals",
            6 to "popularity with thieves, hill tribes and army chief",
            5 to "gain of grain",
            4 to "good and bad equal",
            3 to "loss of wealth, servants, women and happiness",
            2 to "imprisonment, fear and disease",
            1 to "dirty fallen life",
            0 to "ill-luck in everything"
        )
    )
}
