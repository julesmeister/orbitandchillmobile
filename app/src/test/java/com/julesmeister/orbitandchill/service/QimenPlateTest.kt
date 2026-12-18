package com.julesmeister.orbitandchill.service

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

/**
 * Turning-plate (转盘, 中五寄坤二) Qimen. Expected plates are worked by hand from the method and
 * cross-checked with an independent script; 阳遁一局 乙丑时 matches the textbook result of 天蓬 flying to 离九.
 */
class QimenPlateTest {

    private fun plateMap(ju: Int, yang: Boolean, hour: String, field: (com.julesmeister.orbitandchill.data.QimenPosition) -> String) =
        QimenCalculationService.buildPlate(ju, yang, hour).pan.associate { it.position to field(it) }

    @Test
    fun earthPlate_yangRunsForwardFromTheJu() {
        val e = QimenCalculationService.earthPlate(4, isYangDun = true)
        assertEquals("戊", e[4]); assertEquals("己", e[5]); assertEquals("乙", e[3]); assertEquals("丁", e[1])
    }

    @Test
    fun earthPlate_yinRunsBackwardFromTheJu() {
        val e = QimenCalculationService.earthPlate(9, isYangDun = false)
        assertEquals(mapOf(1 to "乙", 2 to "丙", 3 to "丁", 4 to "癸", 5 to "壬", 6 to "辛", 7 to "庚", 8 to "己", 9 to "戊"), e)
    }

    @Test
    fun yang1_yichou_heavenPlateTurns() {
        val plate = QimenCalculationService.buildPlate(1, true, "乙丑")
        assertEquals("天蓬", plate.zhiFuStar)
        assertEquals("休", plate.zhiShiDoor)
        assertEquals(9, plate.starTargetGong)
        assertEquals(2, plate.doorTargetGong)
        assertEquals(
            mapOf(1 to "天英", 2 to "天任", 3 to "天柱", 4 to "天心", 5 to "", 6 to "天辅", 7 to "天冲", 8 to "天芮", 9 to "天蓬"),
            plateMap(1, true, "乙丑") { it.star }
        )
        assertEquals(
            mapOf(1 to "乙", 2 to "丙", 3 to "丁", 4 to "癸", 5 to "", 6 to "辛", 7 to "庚", 8 to "己壬", 9 to "戊"),
            plateMap(1, true, "乙丑") { it.heavenStem }
        )
        assertEquals(
            mapOf(1 to "杜", 2 to "休", 3 to "死", 4 to "惊", 5 to "", 6 to "伤", 7 to "生", 8 to "景", 9 to "开"),
            plateMap(1, true, "乙丑") { it.door }
        )
        assertEquals(
            mapOf(1 to "白虎", 2 to "螣蛇", 3 to "九地", 4 to "九天", 5 to "", 6 to "六合", 7 to "太阴", 8 to "玄武", 9 to "值符"),
            plateMap(1, true, "乙丑") { it.god }
        )
    }

    @Test
    fun yin9_yichou_godsRunAnticlockwise() {
        val plate = QimenCalculationService.buildPlate(9, false, "乙丑")
        assertEquals("天英", plate.zhiFuStar)
        assertEquals("景", plate.zhiShiDoor)
        assertEquals(1, plate.starTargetGong)
        assertEquals(8, plate.doorTargetGong)
        assertEquals(
            mapOf(1 to "值符", 2 to "六合", 3 to "九地", 4 to "玄武", 5 to "", 6 to "螣蛇", 7 to "太阴", 8 to "九天", 9 to "白虎"),
            plateMap(9, false, "乙丑") { it.god }
        )
        assertEquals(
            mapOf(1 to "戊", 2 to "己", 3 to "庚", 4 to "辛", 5 to "", 6 to "癸", 7 to "丁", 8 to "丙壬", 9 to "乙"),
            plateMap(9, false, "乙丑") { it.heavenStem }
        )
    }

    @Test
    fun jiaHour_isFuYin_everythingAtHome() {
        val pan = QimenCalculationService.buildPlate(4, true, "甲子").pan.associateBy { it.position }
        val homeStars = mapOf(1 to "天蓬", 2 to "天芮", 3 to "天冲", 4 to "天辅", 6 to "天心", 7 to "天柱", 8 to "天任", 9 to "天英")
        val homeDoors = mapOf(1 to "休", 2 to "死", 3 to "伤", 4 to "杜", 6 to "开", 7 to "惊", 8 to "生", 9 to "景")
        homeStars.forEach { (p, star) -> assertEquals(star, pan.getValue(p).star) }
        homeDoors.forEach { (p, door) -> assertEquals(door, pan.getValue(p).door) }
        assertEquals("值符", pan.getValue(4).god)
    }

    @Test
    fun heavenStemsDifferFromEarthOnceThePlateTurns() {
        val pan = QimenCalculationService.buildPlate(1, true, "乙丑").pan.filter { it.position != 5 }
        assertNotEquals(pan.map { it.earthStem }, pan.map { it.heavenStem })
    }

    @Test
    fun everyPalaceGetsExactlyOneStarDoorAndGod() {
        for (ju in 1..9) for (yang in listOf(true, false)) for (hour in listOf("甲子", "丁卯", "庚午", "癸亥", "戊申")) {
            val outer = QimenCalculationService.buildPlate(ju, yang, hour).pan.filter { it.position != 5 }
            assertEquals("$ju $yang $hour stars", 8, outer.map { it.star }.toSet().size)
            assertEquals("$ju $yang $hour doors", 8, outer.map { it.door }.toSet().size)
            assertEquals("$ju $yang $hour gods", 8, outer.map { it.god }.toSet().size)
        }
    }

    @Test
    fun sanYuan_followsTheFuTouBranch() {
        assertEquals("上元", QimenCalculationService.getSanYuan("甲子"))
        assertEquals("中元", QimenCalculationService.getSanYuan("己巳"))
        assertEquals("下元", QimenCalculationService.getSanYuan("甲戌"))
        assertEquals("上元", QimenCalculationService.getSanYuan("己卯"))   // was 下元 before the fix
        assertEquals("上元", QimenCalculationService.getSanYuan("壬午"))   // 符头 己卯
        assertEquals("下元", QimenCalculationService.getSanYuan("癸亥"))   // 符头 己未
    }
}
