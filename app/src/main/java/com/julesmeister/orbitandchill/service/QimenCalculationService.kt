package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.qimen.QimenInterpretations
import kotlin.math.*

/**
 * Qimen Dunjia (奇门遁甲) Calculator
 *
 * Implements traditional Qimen Dunjia calculation with:
 * - 24 solar terms based on astronomical sun longitude
 * - Ju number (局数) from solar term + 三元
 * - Yang/Yin Dun from solar term
 * - 值符/值使 calculation
 * - Independent star, door, god placement
 */
object QimenCalculationService {

    private val TIAN_GAN = listOf("甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸")
    private val DI_ZHI = listOf("子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥")
    private val JIA_ZI = List(60) { i -> TIAN_GAN[i % 10] + DI_ZHI[i % 12] }

    private val JIE_QI = listOf(
        "小寒", "大寒", "立春", "雨水", "惊蛰", "春分",
        "清明", "谷雨", "立夏", "小满", "芒种", "夏至",
        "小暑", "大暑", "立秋", "处暑", "白露", "秋分",
        "寒露", "霜降", "立冬", "小雪", "大雪", "冬至"
    )

    private val JIE_QI_LONGITUDE = listOf(
        285.0, 300.0, 315.0, 330.0, 345.0, 0.0,
        15.0, 30.0, 45.0, 60.0, 75.0, 90.0,
        105.0, 120.0, 135.0, 150.0, 165.0, 180.0,
        195.0, 210.0, 225.0, 240.0, 255.0, 270.0
    )

    private val YANG_JU_SHU = mapOf(
        "冬至" to listOf(1, 7, 4), "小寒" to listOf(2, 8, 5), "大寒" to listOf(3, 9, 6),
        "立春" to listOf(8, 5, 2), "雨水" to listOf(9, 6, 3), "惊蛰" to listOf(1, 7, 4),
        "春分" to listOf(3, 9, 6), "清明" to listOf(4, 1, 7), "谷雨" to listOf(5, 2, 8),
        "立夏" to listOf(4, 1, 7), "小满" to listOf(5, 2, 8), "芒种" to listOf(6, 3, 9)
    )

    private val YIN_JU_SHU = mapOf(
        "夏至" to listOf(9, 3, 6), "小暑" to listOf(8, 2, 5), "大暑" to listOf(7, 1, 4),
        "立秋" to listOf(2, 5, 8), "处暑" to listOf(1, 4, 7), "白露" to listOf(9, 3, 6),
        "秋分" to listOf(7, 1, 4), "寒露" to listOf(6, 9, 3), "霜降" to listOf(5, 8, 2),
        "立冬" to listOf(6, 9, 3), "小雪" to listOf(5, 8, 2), "大雪" to listOf(4, 7, 1)
    )

    private val YANG_JIE_QI = setOf(
        "冬至", "小寒", "大寒", "立春", "雨水", "惊蛰",
        "春分", "清明", "谷雨", "立夏", "小满", "芒种"
    )

    private val JIU_XING = listOf("天蓬", "天任", "天冲", "天辅", "天英", "天芮", "天柱", "天心", "天禽")

    private val XING_ORIGIN = mapOf(
        "天蓬" to 1, "天任" to 8, "天冲" to 3, "天辅" to 4,
        "天英" to 9, "天芮" to 2, "天柱" to 7, "天心" to 6, "天禽" to 5
    )

    private val BA_MEN = listOf("休", "生", "伤", "杜", "景", "死", "惊", "开")

    private val MEN_ORIGIN = mapOf(
        "休" to 1, "生" to 8, "伤" to 3, "杜" to 4,
        "景" to 9, "死" to 2, "惊" to 7, "开" to 6
    )

    private val XING_MEN_MAP = mapOf(
        "天蓬" to "休", "天任" to "生", "天冲" to "伤", "天辅" to "杜",
        "天英" to "景", "天芮" to "死", "天柱" to "惊", "天心" to "开", "天禽" to "死"
    )

    private val GONG_XING_MAP = mapOf(
        1 to "天蓬", 2 to "天芮", 3 to "天冲", 4 to "天辅",
        5 to "天禽", 6 to "天心", 7 to "天柱", 8 to "天任", 9 to "天英"
    )

    private val SAN_QI_LIU_YI = listOf("戊", "己", "庚", "辛", "壬", "癸", "丁", "丙", "乙")

    private val GONG_NAMES = mapOf(
        1 to "坎", 2 to "坤", 3 to "震", 4 to "巽",
        5 to "中", 6 to "乾", 7 to "兑", 8 to "艮", 9 to "离"
    )

    private val XUN_SHOU_YI_MAP = mapOf(
        "甲子" to "戊", "甲戌" to "己", "甲申" to "庚",
        "甲午" to "辛", "甲辰" to "壬", "甲寅" to "癸"
    )

    /**
     * Calculate complete Qimen chart from birth date/time
     */
    fun calculateChart(
        birthDateTime: java.time.LocalDateTime,
        timezone: String = "UTC"
    ): QimenChart {
        val zonedTime = birthDateTime.atZone(java.time.ZoneId.of(timezone))
        val year = zonedTime.year
        val month = zonedTime.monthValue
        val day = zonedTime.dayOfMonth
        val hour = zonedTime.hour

        val yearGanzhi = getYearGanzhi(year, month, day)
        val monthGanzhi = getMonthGanzhi(year, month, day)
        val dayGanzhi = getDayGanzhi(year, month, day)
        val hourGanzhi = getHourGanzhi(dayGanzhi, hour)

        val jieqi = getCurrentJieqi(year, month, day)
        val isYangDun = isYangDun(jieqi)
        val sanYuan = getSanYuan(dayGanzhi)
        val juNumber = getJuShu(jieqi, sanYuan)

        val (zhiFuStar, zhiFuGong) = getZhiFu(juNumber, hourGanzhi, isYangDun)
        val (zhiShiDoor, zhiShiGong) = getZhiShi(juNumber, hourGanzhi, isYangDun)

        val pan = createPan(juNumber, hourGanzhi, isYangDun, zhiFuStar, zhiFuGong, zhiShiDoor, zhiShiGong)

        val analysis = generateAnalysis(dayGanzhi, hourGanzhi, pan, juNumber, isYangDun, jieqi)

        return QimenChart(
            juNumber = juNumber,
            isYangDun = isYangDun,
            jieqi = jieqi,
            sanYuan = sanYuan,
            yearGanzhi = yearGanzhi,
            monthGanzhi = monthGanzhi,
            dayGanzhi = dayGanzhi,
            hourGanzhi = hourGanzhi,
            zhiFuStar = zhiFuStar,
            zhiShiDoor = zhiShiDoor,
            pan = pan,
            analysis = analysis
        )
    }

    // ===== SOLAR TERM CALCULATION =====

    private fun getCurrentJieqi(year: Int, month: Int, day: Int): String {
        val jieqiList = getJieqiList(year)
        val target = java.time.LocalDateTime.of(year, month, day, 12, 0)

        for (i in jieqiList.indices.reversed()) {
            if (target >= jieqiList[i].second) {
                return jieqiList[i].first
            }
        }

        val prevJieqiList = getJieqiList(year - 1)
        for (i in prevJieqiList.indices.reversed()) {
            if (target >= prevJieqiList[i].second) {
                return prevJieqiList[i].first
            }
        }

        return "冬至"
    }

    private fun getJieqiList(year: Int): List<Pair<String, java.time.LocalDateTime>> {
        val result = mutableListOf<Pair<String, java.time.LocalDateTime>>()

        for (i in JIE_QI.indices) {
            val longitude = JIE_QI_LONGITUDE[i]
            val jieqiTime = findJieqiTime(year, longitude, i)
            result.add(JIE_QI[i] to jieqiTime)
        }

        return result
    }

    private fun findJieqiTime(year: Int, targetLongitude: Double, jieqiIndex: Int): java.time.LocalDateTime {
        val jdBase = dateToJd(year, 1, 15)

        var jd = jdBase + jieqiIndex * 15.0

        for (iteration in 0 until 20) {
            val lon = sunLongitude(jd)
            var diff = lon - targetLongitude
            while (diff > 180) diff -= 360.0
            while (diff < -180) diff += 360.0

            if (abs(diff) < 0.001) break

            val lon2 = sunLongitude(jd + 0.0001)
            var diff2 = lon2 - lon
            while (diff2 > 180) diff2 -= 360.0
            while (diff2 < -180) diff2 += 360.0

            val deriv = diff2 / 0.0001
            if (deriv != 0.0) {
                jd -= diff / deriv
            }
        }

        return jdToDate(jd)
    }

    private fun dateToJd(year: Int, month: Int, day: Int): Double {
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = y / 100
        val b = 2 - a + a / 4
        return floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524.5
    }

    private fun jdToDate(jd: Double): java.time.LocalDateTime {
        val jd2 = jd + 0.5
        val z = jd2.toInt()
        val f = jd2 - z

        val a = if (z < 2299161) z else {
            val alpha = ((z - 1867216.25) / 36524.25).toInt()
            z + 1 + alpha - alpha / 4
        }

        val b = a + 1524
        val c = ((b - 122.1) / 365.25).toInt()
        val d = (365.25 * c).toInt()
        val e = ((b - d) / 30.6001).toInt()

        val day = b - d - (30.6001 * e).toInt()
        val month = if (e < 14) e - 1 else e - 13
        val year = if (month > 2) c - 4716 else c - 4715

        val hours = f * 24
        val hour = hours.toInt()
        val minutes = ((hours - hour) * 60).toInt()

        return java.time.LocalDateTime.of(year, month, day, hour, minutes)
    }

    private fun sunLongitude(jd: Double): Double {
        val t = (jd - 2451545.0) / 36525.0

        var l0 = 280.46646 + 36000.76983 * t + 0.0003032 * t * t
        l0 = l0 % 360.0
        if (l0 < 0) l0 += 360.0

        var m = 357.52911 + 35999.05029 * t - 0.0001537 * t * t
        m = m % 360.0
        if (m < 0) m += 360.0
        val mRad = Math.toRadians(m)

        val c = (1.914602 - 0.004817 * t - 0.000014 * t * t) * sin(mRad) +
                (0.019993 - 0.000101 * t) * sin(2 * mRad) +
                0.000289 * sin(3 * mRad)

        var longitude = (l0 + c) % 360.0
        if (longitude < 0) longitude += 360.0
        return longitude
    }

    private fun isYangDun(jieqi: String): Boolean = jieqi in YANG_JIE_QI

    // ===== GANZHI CALCULATIONS =====

    private fun getYearGanzhi(year: Int, month: Int, day: Int): String {
        val liChun = findJieqiTime(year, 315.0, 2)
        val target = java.time.LocalDateTime.of(year, month, day, 12, 0)
        val effectiveYear = if (target < liChun) year - 1 else year

        val baseYear = 1984
        val offset = ((effectiveYear - baseYear) % 60 + 60) % 60
        return JIA_ZI[offset]
    }

    private fun getMonthGanzhi(year: Int, month: Int, day: Int): String {
        val target = java.time.LocalDateTime.of(year, month, day, 12, 0)
        val jieqiList = getJieqiList(year)

        val jieqiToMonthZhi = mapOf(
            "立春" to 2, "惊蛰" to 3, "清明" to 4, "立夏" to 5,
            "芒种" to 6, "小暑" to 7, "立秋" to 8, "白露" to 9,
            "寒露" to 10, "立冬" to 11, "大雪" to 0, "小寒" to 1
        )

        var monthZhiIdx = 2
        for (i in jieqiList.indices.reversed()) {
            if (target >= jieqiList[i].second && jieqiList[i].first in jieqiToMonthZhi) {
                monthZhiIdx = jieqiToMonthZhi[jieqiList[i].first]!!
                break
            }
        }

        if (target < jieqiList.first().second) {
            val prevJieqiList = getJieqiList(year - 1)
            for (i in prevJieqiList.indices.reversed()) {
                if (target >= prevJieqiList[i].second && prevJieqiList[i].first in jieqiToMonthZhi) {
                    monthZhiIdx = jieqiToMonthZhi[prevJieqiList[i].first]!!
                    break
                }
            }
        }

        val monthZhi = DI_ZHI[monthZhiIdx]

        val yearGanzhi = getYearGanzhi(year, month, day)
        val yearGan = yearGanzhi[0]

        val ganStartMap = mapOf(
            '甲' to 2, '己' to 2,
            '乙' to 4, '庚' to 4,
            '丙' to 6, '辛' to 6,
            '丁' to 8, '壬' to 8,
            '戊' to 0, '癸' to 0
        )

        val monthGanIdx = (ganStartMap[yearGan]!! + (monthZhiIdx - 2 + 12) % 12) % 10
        val monthGan = TIAN_GAN[monthGanIdx]

        return "$monthGan$monthZhi"
    }

    private fun getDayGanzhi(year: Int, month: Int, day: Int): String {
        val jd = dateToJd(year, month, day)
        val baseJd = dateToJd(1900, 1, 1)
        val offset = ((jd - baseJd).toInt() % 60 + 60) % 60
        val idx = (10 + offset) % 60
        return JIA_ZI[idx]
    }

    private fun getHourGanzhi(dayGanzhi: String, hour: Int): String {
        val hourZhiIdx = if (hour >= 23) 0 else ((hour + 1) / 2) % 12
        val hourZhi = DI_ZHI[hourZhiIdx]

        val dayGan = dayGanzhi[0]

        val ganStartMap = mapOf(
            '甲' to 0, '己' to 0,
            '乙' to 2, '庚' to 2,
            '丙' to 4, '辛' to 4,
            '丁' to 6, '壬' to 6,
            '戊' to 8, '癸' to 8
        )

        val hourGanIdx = (ganStartMap[dayGan]!! + hourZhiIdx) % 10
        val hourGan = TIAN_GAN[hourGanIdx]

        return "$hourGan$hourZhi"
    }

    // ===== JU NUMBER & SAN YUAN =====

    private fun getSanYuan(dayGanzhi: String): String {
        val shangYuan = setOf("甲子", "甲午", "己卯", "己酉")
        val zhongYuan = setOf("甲寅", "甲申", "己巳", "己亥")
        val xiaYuan = setOf("甲辰", "甲戌", "己丑", "己未")

        if (dayGanzhi in shangYuan) return "上元"
        if (dayGanzhi in zhongYuan) return "中元"
        if (dayGanzhi in xiaYuan) return "下元"

        val idx = JIA_ZI.indexOf(dayGanzhi)
        if (idx < 0) return "上元"

        val yuanIdx = idx % 20
        return when {
            yuanIdx < 5 -> "上元"
            yuanIdx < 10 -> "中元"
            else -> "下元"
        }
    }

    private fun getJuShu(jieqi: String, sanYuan: String): Int {
        val yuanIdx = when (sanYuan) {
            "上元" -> 0
            "中元" -> 1
            "下元" -> 2
            else -> 0
        }

        if (jieqi in YANG_JU_SHU) {
            return YANG_JU_SHU[jieqi]!![yuanIdx]
        }
        if (jieqi in YIN_JU_SHU) {
            return YIN_JU_SHU[jieqi]!![yuanIdx]
        }

        return 1
    }

    // ===== ZHI FU & ZHI SHI =====

    private fun getXunShou(ganzhi: String): String {
        val idx = JIA_ZI.indexOf(ganzhi)
        if (idx < 0) return "甲子"
        val xunIdx = (idx / 10) * 10
        return JIA_ZI[xunIdx]
    }

    private fun getDiPanLiuYi(juNumber: Int, isYangDun: Boolean): Map<Int, String> {
        val diPan = mutableMapOf<Int, String>()
        val liuYi = listOf("戊", "己", "庚", "辛", "壬", "癸", "丁", "丙", "乙")

        val gongOrder = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9)
        val startIdx = juNumber - 1

        for (i in gongOrder.indices) {
            val gong = gongOrder[i]
            val idx = if (isYangDun) {
                (startIdx + i) % 9
            } else {
                ((startIdx - i) % 9 + 9) % 9
            }
            diPan[gong] = liuYi[idx]
        }

        return diPan
    }

    private fun getZhiFu(juNumber: Int, hourGanzhi: String, isYangDun: Boolean): Pair<String, Int> {
        val xunShou = getXunShou(hourGanzhi)
        val xunShouYi = XUN_SHOU_YI_MAP[xunShou] ?: "戊"

        val diPan = getDiPanLiuYi(juNumber, isYangDun)

        var zhiFuGong = 1
        for ((gong, yi) in diPan) {
            if (yi == xunShouYi) {
                zhiFuGong = gong
                break
            }
        }

        val zhiFuStar = GONG_XING_MAP[zhiFuGong] ?: "天蓬"

        return zhiFuStar to zhiFuGong
    }

    private fun getZhiShi(juNumber: Int, hourGanzhi: String, isYangDun: Boolean): Pair<String, Int> {
        val (zhiFuStar, zhiFuGong) = getZhiFu(juNumber, hourGanzhi, isYangDun)

        val zhiShiDoor = XING_MEN_MAP[zhiFuStar] ?: "休"
        val zhiShiGong = MEN_ORIGIN[zhiShiDoor] ?: 1

        return zhiShiDoor to zhiShiGong
    }

    // ===== PAN CREATION =====

    private fun createPan(
        juNumber: Int,
        hourGanzhi: String,
        isYangDun: Boolean,
        zhiFuStar: String,
        zhiFuGong: Int,
        zhiShiDoor: String,
        zhiShiGong: Int
    ): List<QimenPosition> {
        val diPan = getDiPanLiuYi(juNumber, isYangDun)

        val tianPanStars = calculateTianPanStars(juNumber, hourGanzhi, isYangDun, zhiFuStar, zhiFuGong)
        val renPanDoors = calculateRenPanDoors(juNumber, hourGanzhi, isYangDun, zhiShiDoor, zhiShiGong)
        val shenPanGods = calculateShenPanGods(tianPanStars, isYangDun)
        val tianPanStems = calculateTianPanStems(tianPanStars, juNumber, isYangDun)

        val positions = mutableListOf<QimenPosition>()

        for (gong in 1..9) {
            val actualGong = if (gong == 5) 2 else gong

            positions.add(
                QimenPosition(
                    position = gong,
                    gongName = GONG_NAMES[gong] ?: "中",
                    star = tianPanStars[gong] ?: "天蓬",
                    door = renPanDoors[actualGong] ?: "休",
                    god = shenPanGods[gong] ?: "值符",
                    earthStem = diPan[gong] ?: "戊",
                    heavenStem = tianPanStems[gong] ?: "戊"
                )
            )
        }

        return positions
    }

    private fun calculateTianPanStars(
        juNumber: Int,
        hourGanzhi: String,
        isYangDun: Boolean,
        zhiFuStar: String,
        zhiFuGong: Int
    ): Map<Int, String> {
        val xingOrder = listOf("天蓬", "天任", "天冲", "天辅", "天英", "天芮", "天柱", "天心", "天禽")

        val zhiFuOrigin = XING_ORIGIN[zhiFuStar] ?: 1
        val offset = ((zhiFuGong - zhiFuOrigin) % 9 + 9) % 9

        val stars = mutableMapOf<Int, String>()

        for (xing in xingOrder) {
            val origin = XING_ORIGIN[xing] ?: 1
            val newGong = if (isYangDun) {
                ((origin - 1 + offset) % 9) + 1
            } else {
                ((origin - 1 - offset) % 9 + 9) % 9 + 1
            }

            if (newGong == 5) {
                stars[2] = xing
            } else {
                stars[newGong] = xing
            }
        }

        return stars
    }

    private fun calculateRenPanDoors(
        juNumber: Int,
        hourGanzhi: String,
        isYangDun: Boolean,
        zhiShiDoor: String,
        zhiShiGong: Int
    ): Map<Int, String> {
        val hourZhi = hourGanzhi[1].toString()
        val hourZhiIdx = DI_ZHI.indexOf(hourZhi)
        val hourNum = if (hourZhiIdx == 0) 0 else hourZhiIdx

        val zhiShiLuoGong = if (isYangDun) {
            ((zhiShiGong - 1 + hourNum) % 9) + 1
        } else {
            ((zhiShiGong - 1 - hourNum) % 9 + 9) % 9 + 1
        }

        val actualZhiShiGong = if (zhiShiLuoGong == 5) 2 else zhiShiLuoGong

        val menOrder = BA_MEN
        val zhiShiIdx = menOrder.indexOf(zhiShiDoor)

        val doors = mutableMapOf<Int, String>()

        for (i in menOrder.indices) {
            val relPos = ((i - zhiShiIdx) % 8 + 8) % 8

            val gong = if (isYangDun) {
                ((actualZhiShiGong - 1 + relPos) % 9) + 1
            } else {
                ((actualZhiShiGong - 1 - relPos) % 9 + 9) % 9 + 1
            }

            val actualGong = if (gong == 5) 2 else gong
            doors[actualGong] = menOrder[i]
        }

        return doors
    }

    private fun calculateShenPanGods(
        tianPanStars: Map<Int, String>,
        isYangDun: Boolean
    ): Map<Int, String> {
        val zhiFuGong = tianPanStars.entries.find { it.value == "天禽" || it.value == "天蓬" }?.key ?: 1

        val shenOrder = if (isYangDun) {
            listOf("值符", "螣蛇", "太阴", "六合", "白虎", "玄武", "九地", "九天")
        } else {
            listOf("值符", "九天", "九地", "玄武", "白虎", "六合", "太阴", "螣蛇")
        }

        val gods = mutableMapOf<Int, String>()
        gods[zhiFuGong] = "值符"

        for (i in 1 until shenOrder.size) {
            val gong = if (isYangDun) {
                ((zhiFuGong - 1 + i) % 9) + 1
            } else {
                ((zhiFuGong - 1 - i) % 9 + 9) % 9 + 1
            }

            val actualGong = if (gong == 5) {
                if (isYangDun) 6 else 4
            } else gong

            if (actualGong !in gods) {
                gods[actualGong] = shenOrder[i]
            }
        }

        return gods
    }

    private fun calculateTianPanStems(
        tianPanStars: Map<Int, String>,
        juNumber: Int,
        isYangDun: Boolean
    ): Map<Int, String> {
        val diPan = getDiPanLiuYi(juNumber, isYangDun)

        val stems = mutableMapOf<Int, String>()

        for ((gong, star) in tianPanStars) {
            val origin = XING_ORIGIN[star] ?: 1
            stems[gong] = diPan[origin] ?: "戊"
        }

        return stems
    }

    // ===== ANALYSIS =====

    private fun generateAnalysis(
        dayGanzhi: String,
        hourGanzhi: String,
        pan: List<QimenPosition>,
        juNumber: Int,
        isYangDun: Boolean,
        jieqi: String
    ): QimenAnalysis {
        val dayStem = dayGanzhi[0]
        val hourStem = hourGanzhi[0]

        val careerFortune = QimenInterpretations.getCareerFortune(dayStem)
        val wealthFortune = QimenInterpretations.getWealthFortune(dayStem)
        val relationshipFortune = QimenInterpretations.getRelationshipFortune(dayStem, hourStem)
        val healthFortune = QimenInterpretations.getHealthFortune(dayStem)

        val directionEfficacy = QimenInterpretations.calculateDirectionEfficacy(pan)
        val bestDirections = directionEfficacy.entries
            .sortedByDescending { it.value }
            .map { it.key }
            .take(4)

        val dunName = if (isYangDun) "阳遁" else "阴遁"
        val favorableActivities = listOf(
            "Start new projects during $dunName ${juNumber}局 energy",
            "Business negotiations in best directions",
            "Investment decisions aligned with $jieqi season",
            "Career advancement when doors are favorable"
        )

        val unfavorableActivities = listOf(
            "Legal contracts during 死门 or 惊门 hours",
            "Major purchases when 白虎 is active",
            "Travel in directions with low efficacy"
        )

        return QimenAnalysis(
            overallFortune = "$dunName ${juNumber}局 - $jieqi season energy",
            careerFortune = careerFortune,
            wealthFortune = wealthFortune,
            relationshipFortune = relationshipFortune,
            healthFortune = healthFortune,
            bestDirections = bestDirections,
            directionEfficacy = directionEfficacy,
            favorableActivities = favorableActivities,
            unfavorableActivities = unfavorableActivities,
            mainDoor = QimenInterpretations.getMainDoorInterpretation(jieqi),
            starInfluence = QimenInterpretations.getStarInfluenceInterpretation(dayGanzhi),
            timingAdvice = QimenInterpretations.getTimingAdvice(dayGanzhi, hourGanzhi),
            avoidPeriods = QimenInterpretations.getAvoidPeriods()
        )
    }
}
