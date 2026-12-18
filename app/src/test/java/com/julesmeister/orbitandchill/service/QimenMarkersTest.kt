package com.julesmeister.orbitandchill.service

import org.junit.Assert.assertEquals
import org.junit.Test

class QimenMarkersTest {

    @Test
    fun voidBranches_followTheXunOfThePillar() {
        // Every pillar of a xun shares the same two void branches.
        assertEquals(listOf("戌", "亥"), QimenCalculationService.voidBranches("甲子"))
        assertEquals(listOf("戌", "亥"), QimenCalculationService.voidBranches("癸酉"))
        assertEquals(listOf("申", "酉"), QimenCalculationService.voidBranches("甲戌"))
        assertEquals(listOf("午", "未"), QimenCalculationService.voidBranches("乙酉"))   // 甲申 xun
        assertEquals(listOf("辰", "巳"), QimenCalculationService.voidBranches("丙申"))   // 甲午 xun
        assertEquals(listOf("寅", "卯"), QimenCalculationService.voidBranches("丁未"))   // 甲辰 xun
        assertEquals(listOf("子", "丑"), QimenCalculationService.voidBranches("癸亥"))   // 甲寅 xun
    }

    @Test
    fun voidBranches_unknownPillarIsEmpty() {
        assertEquals(emptyList<String>(), QimenCalculationService.voidBranches("甲丑"))
    }

    @Test
    fun horseBranch_followsTheTriads() {
        listOf("申", "子", "辰").forEach { assertEquals("寅", QimenCalculationService.horseBranch(it)) }
        listOf("寅", "午", "戌").forEach { assertEquals("申", QimenCalculationService.horseBranch(it)) }
        listOf("巳", "酉", "丑").forEach { assertEquals("亥", QimenCalculationService.horseBranch(it)) }
        listOf("亥", "卯", "未").forEach { assertEquals("巳", QimenCalculationService.horseBranch(it)) }
    }

    @Test
    fun branchesMapToTheirLaterHeavenPalaces() {
        val expected = mapOf(
            "子" to 1, "丑" to 8, "寅" to 8, "卯" to 3, "辰" to 4, "巳" to 4,
            "午" to 9, "未" to 2, "申" to 2, "酉" to 7, "戌" to 6, "亥" to 6
        )
        expected.forEach { (branch, palace) ->
            assertEquals(branch, palace, QimenCalculationService.palaceOfBranch(branch))
        }
    }

    @Test
    fun chartCarriesVoidAndHorseForItsHourPillar() {
        val chart = QimenCalculationService.calculateChart(
            java.time.LocalDateTime.of(2024, 3, 15, 10, 30), "Asia/Manila"
        )
        assertEquals(QimenCalculationService.voidBranches(chart.hourGanzhi), chart.voidBranches)
        assertEquals(2, chart.voidBranches.size)
        val horse = QimenCalculationService.horseBranch(chart.hourGanzhi[1].toString())
        assertEquals(horse, chart.horseBranch)
        assertEquals(QimenCalculationService.palaceOfBranch(horse), chart.horsePalace)
    }
}
