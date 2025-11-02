package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import java.time.LocalDate

/**
 * Service for calculating Matrix of Destiny
 * Based on Russian Matrix of Destiny system by Natalia Ladini (2006)
 */
object MatrixCalculationService {

    /**
     * Core reduction algorithm - reduces numbers > 22 by summing digits
     */
    private fun reduceNumber(num: Int): Int {
        var result = num
        while (result > 22) {
            result = result.toString().map { it.toString().toInt() }.sum()
        }
        return if (result == 0) 22 else result
    }

    /**
     * Calculate complete Matrix of Destiny from birth date
     */
    fun calculateMatrix(birthDate: LocalDate): MatrixCalculation {
        val day = birthDate.dayOfMonth
        val month = birthDate.monthValue
        val year = birthDate.year

        // Step 1: Calculate base components
        val dayReduced = reduceNumber(day)
        val monthReduced = reduceNumber(month)

        // Year: sum all digits first, then reduce
        val yearSum = year.toString().map { it.toString().toInt() }.sum()
        val yearReduced = reduceNumber(yearSum)

        // Karma: sum of reduced components
        val karma = reduceNumber(dayReduced + monthReduced + yearReduced)

        // Step 2: Create base matrix points (diagonal square)
        val basePoints = BaseMatrixPoints(
            aPoint = dayReduced,      // A: Left (West)
            bPoint = monthReduced,    // B: Top (North)
            cPoint = yearReduced,     // C: Right (East)
            dPoint = karma            // D: Bottom (South)
        )

        // Step 3: Calculate straight square (ancestral energies)
        val straightSquare = StraightSquare(
            fPoint = reduceNumber(basePoints.aPoint + basePoints.bPoint),  // F: Top-left
            gPoint = reduceNumber(basePoints.bPoint + basePoints.cPoint),  // G: Top-right
            hPoint = reduceNumber(basePoints.cPoint + basePoints.dPoint),  // H: Bottom-right
            iPoint = reduceNumber(basePoints.dPoint + basePoints.aPoint)   // I: Bottom-left
        )

        // Step 4: Calculate center points
        val ePoint = reduceNumber(
            basePoints.aPoint + basePoints.bPoint +
            basePoints.cPoint + basePoints.dPoint
        )  // E: Personal center (A + B + C + D)

        val centerPoints = CenterPoints(
            ePoint = ePoint,
            jPoint = reduceNumber(basePoints.dPoint + ePoint)  // J: Past Life Mistakes (D + E)
        )

        // Step 5: Calculate inner circle elements
        val innerCircle = InnerCircleElements(
            heart = reduceNumber(centerPoints.ePoint + straightSquare.gPoint),  // Heart/Wishes
            talent = straightSquare.gPoint,                                     // Talent (G)
            guard = reduceNumber(basePoints.aPoint + centerPoints.ePoint),      // Guard/Blockage
            earthPurpose = reduceNumber(basePoints.aPoint + basePoints.cPoint), // Earth Purpose
            skyPurpose = reduceNumber(basePoints.bPoint + basePoints.dPoint)    // Sky Purpose
        )

        // Step 5b: Calculate all additional inner positions (matching React implementation)
        val nPoint = reduceNumber(basePoints.cPoint + centerPoints.ePoint)
        val lPoint = reduceNumber(centerPoints.jPoint + nPoint)
        val mPoint = reduceNumber(lPoint + nPoint)
        val kPoint = reduceNumber(centerPoints.jPoint + lPoint)
        val qPoint = reduceNumber(nPoint + basePoints.cPoint)
        val rPoint = reduceNumber(centerPoints.jPoint + basePoints.dPoint)
        val sPoint = reduceNumber(basePoints.aPoint + centerPoints.ePoint)
        val tPoint = reduceNumber(basePoints.bPoint + centerPoints.ePoint)
        val oPoint = reduceNumber(basePoints.aPoint + sPoint)
        val pPoint = reduceNumber(basePoints.bPoint + tPoint)
        val uPoint = reduceNumber(straightSquare.fPoint + straightSquare.gPoint + straightSquare.hPoint + straightSquare.iPoint)
        val vPoint = reduceNumber(centerPoints.ePoint + uPoint)
        val wPoint = reduceNumber(sPoint + centerPoints.ePoint)
        val xPoint = reduceNumber(tPoint + centerPoints.ePoint)

        // Generational line inner circles
        // F line (top-left diagonal toward center)
        val f2Point = reduceNumber(straightSquare.fPoint + uPoint)  // F2 = F + U (inner, closer to center)
        val f1Point = reduceNumber(straightSquare.fPoint + f2Point) // F1 = F + F2 (outer, closer to F)

        // G line (top-right diagonal toward center)
        val g2Point = reduceNumber(straightSquare.gPoint + uPoint)  // G2 = G + U (inner, closer to center)
        val g1Point = reduceNumber(straightSquare.gPoint + g2Point) // G1 = G + G2 (outer, closer to G)

        // H and I are SWAPPED: H values go on I positions, I values go on H positions
        // H line values (but positioned on I's diagonal - bottom-left)
        val h2Point = reduceNumber(straightSquare.hPoint + uPoint)  // H2 = H + U
        val h1Point = reduceNumber(straightSquare.hPoint + h2Point) // H1 = H + H2

        // I line values (but positioned on H's diagonal - bottom-right)
        val i2Point = reduceNumber(straightSquare.iPoint + uPoint)  // I2 = I + U
        val i1Point = reduceNumber(straightSquare.iPoint + i2Point) // I1 = I + I2

        val additionalPositions = AdditionalPositions(
            nPoint = nPoint,
            lPoint = lPoint,
            mPoint = mPoint,
            kPoint = kPoint,
            qPoint = qPoint,
            rPoint = rPoint,
            sPoint = sPoint,
            tPoint = tPoint,
            oPoint = oPoint,
            pPoint = pPoint,
            uPoint = uPoint,
            vPoint = vPoint,
            wPoint = wPoint,
            xPoint = xPoint,
            f1Point = f1Point,
            f2Point = f2Point,
            g1Point = g1Point,
            g2Point = g2Point,
            h1Point = h1Point,
            h2Point = h2Point,
            i1Point = i1Point,
            i2Point = i2Point
        )

        // Step 6: Calculate karmic tail
        val karmicTail = KarmicTail(
            d1 = reduceNumber(dayReduced + monthReduced),
            d2 = reduceNumber(dayReduced + reduceNumber(dayReduced + monthReduced)),
            d = dayReduced
        )

        // Step 7: Create age connections with brackets
        val ageConnections = createAgeConnections()

        // Step 8: Calculate age destiny map
        val ageDestinyMap = calculateAgeDestinyArcana(basePoints, straightSquare)

        return MatrixCalculation(
            day = day,
            month = month,
            year = yearSum,
            basePoints = basePoints,
            straightSquare = straightSquare,
            centerPoints = centerPoints,
            innerCircle = innerCircle,
            additionalPositions = additionalPositions,
            karmicTail = karmicTail,
            ageConnections = ageConnections,
            ageDestinyMap = ageDestinyMap
        )
    }

    /**
     * Create age connections with 7 age brackets per decade
     */
    private fun createAgeConnections(): List<AgeConnection> {
        return listOf(
            AgeConnection(
                from = "A",
                to = "F",
                ageBrackets = listOf(
                    AgeBracket(1, "1-2.5"),
                    AgeBracket(2, "2.5-3.5"),
                    AgeBracket(3, "3.5-4"),
                    AgeBracket(4, "4-5"),
                    AgeBracket(5, "6-7.5"),
                    AgeBracket(6, "7.5-8.5"),
                    AgeBracket(7, "8.5-9")
                )
            ),
            AgeConnection(
                from = "F",
                to = "B",
                ageBrackets = listOf(
                    AgeBracket(8, "11-12.5"),
                    AgeBracket(9, "12.5-13.5"),
                    AgeBracket(10, "13.5-14"),
                    AgeBracket(11, "14-15"),
                    AgeBracket(12, "16-17.5"),
                    AgeBracket(13, "17.5-18.5"),
                    AgeBracket(14, "18.5-19")
                )
            ),
            AgeConnection(
                from = "B",
                to = "G",
                ageBrackets = listOf(
                    AgeBracket(15, "21-22.5"),
                    AgeBracket(16, "22.5-23.5"),
                    AgeBracket(17, "23.5-24"),
                    AgeBracket(18, "24-25"),
                    AgeBracket(19, "26-27.5"),
                    AgeBracket(20, "27.5-28.5"),
                    AgeBracket(21, "28.5-29")
                )
            ),
            AgeConnection(
                from = "G",
                to = "C",
                ageBrackets = listOf(
                    AgeBracket(22, "31-32.5"),
                    AgeBracket(23, "32.5-33.5"),
                    AgeBracket(24, "33.5-34"),
                    AgeBracket(25, "34-35"),
                    AgeBracket(26, "36-37.5"),
                    AgeBracket(27, "37.5-38.5"),
                    AgeBracket(28, "38.5-39")
                )
            ),
            AgeConnection(
                from = "C",
                to = "H",
                ageBrackets = listOf(
                    AgeBracket(29, "41-42.5"),
                    AgeBracket(30, "42.5-43.5"),
                    AgeBracket(31, "43.5-44"),
                    AgeBracket(32, "44-45"),
                    AgeBracket(33, "46-47.5"),
                    AgeBracket(34, "47.5-48.5"),
                    AgeBracket(35, "48.5-49")
                )
            ),
            AgeConnection(
                from = "H",
                to = "D",
                ageBrackets = listOf(
                    AgeBracket(36, "51-52.5"),
                    AgeBracket(37, "52.5-53.5"),
                    AgeBracket(38, "53.5-54"),
                    AgeBracket(39, "54-55"),
                    AgeBracket(40, "56-57.5"),
                    AgeBracket(41, "57.5-58.5"),
                    AgeBracket(42, "58.5-59")
                )
            ),
            AgeConnection(
                from = "D",
                to = "I",
                ageBrackets = listOf(
                    AgeBracket(43, "61-62.5"),
                    AgeBracket(44, "62.5-63.5"),
                    AgeBracket(45, "63.5-64"),
                    AgeBracket(46, "64-65"),
                    AgeBracket(47, "66-67.5"),
                    AgeBracket(48, "67.5-68.5"),
                    AgeBracket(49, "68.5-69")
                )
            ),
            AgeConnection(
                from = "I",
                to = "A",
                ageBrackets = listOf(
                    AgeBracket(50, "71-72.5"),
                    AgeBracket(51, "72.5-73.5"),
                    AgeBracket(52, "73.5-74"),
                    AgeBracket(53, "74-75"),
                    AgeBracket(54, "76-77.5"),
                    AgeBracket(55, "77.5-78.5"),
                    AgeBracket(56, "78.5-79")
                )
            )
        )
    }

    /**
     * Calculate age destiny arcana for all 56 age brackets
     * Based on authentic DestinyMatrix algorithm
     */
    private fun calculateAgeDestinyArcana(
        basePoints: BaseMatrixPoints,
        straightSquare: StraightSquare
    ): Map<Int, Int> {
        val ageDestinyMap = mutableMapOf<Int, Int>()

        // Edge A-F: Ages 1-7
        val afpoint = reduceNumber(basePoints.aPoint + straightSquare.fPoint)
        val af1point = reduceNumber(basePoints.aPoint + afpoint)
        val af2point = reduceNumber(basePoints.aPoint + af1point)
        val af3point = reduceNumber(afpoint + af1point)
        val af4point = reduceNumber(afpoint + straightSquare.fPoint)
        val af5point = reduceNumber(afpoint + af4point)
        val af6point = reduceNumber(af4point + straightSquare.fPoint)

        ageDestinyMap[1] = af2point
        ageDestinyMap[2] = af1point
        ageDestinyMap[3] = af3point
        ageDestinyMap[4] = afpoint
        ageDestinyMap[5] = af4point
        ageDestinyMap[6] = af5point
        ageDestinyMap[7] = af6point

        // Edge F-B: Ages 8-14
        val fbpoint = reduceNumber(straightSquare.fPoint + basePoints.bPoint)
        val fb1point = reduceNumber(straightSquare.fPoint + fbpoint)
        val fb2point = reduceNumber(straightSquare.fPoint + fb1point)
        val fb3point = reduceNumber(fbpoint + fb1point)
        val fb4point = reduceNumber(fbpoint + basePoints.bPoint)
        val fb5point = reduceNumber(fbpoint + fb4point)
        val fb6point = reduceNumber(fb4point + basePoints.bPoint)

        ageDestinyMap[8] = fb2point
        ageDestinyMap[9] = fb1point
        ageDestinyMap[10] = fb3point
        ageDestinyMap[11] = fbpoint
        ageDestinyMap[12] = fb4point
        ageDestinyMap[13] = fb5point
        ageDestinyMap[14] = fb6point

        // Edge B-G: Ages 15-21
        val bgpoint = reduceNumber(basePoints.bPoint + straightSquare.gPoint)
        val bg1point = reduceNumber(basePoints.bPoint + bgpoint)
        val bg2point = reduceNumber(basePoints.bPoint + bg1point)
        val bg3point = reduceNumber(bgpoint + bg1point)
        val bg4point = reduceNumber(bgpoint + straightSquare.gPoint)
        val bg5point = reduceNumber(bgpoint + bg4point)
        val bg6point = reduceNumber(bg4point + straightSquare.gPoint)

        ageDestinyMap[15] = bg2point
        ageDestinyMap[16] = bg1point
        ageDestinyMap[17] = bg3point
        ageDestinyMap[18] = bgpoint
        ageDestinyMap[19] = bg4point
        ageDestinyMap[20] = bg5point
        ageDestinyMap[21] = bg6point

        // Edge G-C: Ages 22-28
        val gcpoint = reduceNumber(straightSquare.gPoint + basePoints.cPoint)
        val gc1point = reduceNumber(straightSquare.gPoint + gcpoint)
        val gc2point = reduceNumber(straightSquare.gPoint + gc1point)
        val gc3point = reduceNumber(gcpoint + gc1point)
        val gc4point = reduceNumber(gcpoint + basePoints.cPoint)
        val gc5point = reduceNumber(gcpoint + gc4point)
        val gc6point = reduceNumber(gc4point + basePoints.cPoint)

        ageDestinyMap[22] = gc2point
        ageDestinyMap[23] = gc1point
        ageDestinyMap[24] = gc3point
        ageDestinyMap[25] = gcpoint
        ageDestinyMap[26] = gc4point
        ageDestinyMap[27] = gc5point
        ageDestinyMap[28] = gc6point

        // Edge C-H: Ages 29-35
        val chpoint = reduceNumber(basePoints.cPoint + straightSquare.hPoint)
        val ch1point = reduceNumber(basePoints.cPoint + chpoint)
        val ch2point = reduceNumber(basePoints.cPoint + ch1point)
        val ch3point = reduceNumber(chpoint + ch1point)
        val ch4point = reduceNumber(chpoint + straightSquare.hPoint)
        val ch5point = reduceNumber(chpoint + ch4point)
        val ch6point = reduceNumber(ch4point + straightSquare.hPoint)

        ageDestinyMap[29] = ch2point
        ageDestinyMap[30] = ch1point
        ageDestinyMap[31] = ch3point
        ageDestinyMap[32] = chpoint
        ageDestinyMap[33] = ch4point
        ageDestinyMap[34] = ch5point
        ageDestinyMap[35] = ch6point

        // Edge H-D: Ages 36-42
        val hdpoint = reduceNumber(straightSquare.hPoint + basePoints.dPoint)
        val hd1point = reduceNumber(straightSquare.hPoint + hdpoint)
        val hd2point = reduceNumber(straightSquare.hPoint + hd1point)
        val hd3point = reduceNumber(hdpoint + hd1point)
        val hd4point = reduceNumber(hdpoint + basePoints.dPoint)
        val hd5point = reduceNumber(hdpoint + hd4point)
        val hd6point = reduceNumber(hd4point + basePoints.dPoint)

        ageDestinyMap[36] = hd2point
        ageDestinyMap[37] = hd1point
        ageDestinyMap[38] = hd3point
        ageDestinyMap[39] = hdpoint
        ageDestinyMap[40] = hd4point
        ageDestinyMap[41] = hd5point
        ageDestinyMap[42] = hd6point

        // Edge D-I: Ages 43-49
        val dipoint = reduceNumber(basePoints.dPoint + straightSquare.iPoint)
        val di1point = reduceNumber(basePoints.dPoint + dipoint)
        val di2point = reduceNumber(basePoints.dPoint + di1point)
        val di3point = reduceNumber(dipoint + di1point)
        val di4point = reduceNumber(dipoint + straightSquare.iPoint)
        val di5point = reduceNumber(dipoint + di4point)
        val di6point = reduceNumber(di4point + straightSquare.iPoint)

        ageDestinyMap[43] = di2point
        ageDestinyMap[44] = di1point
        ageDestinyMap[45] = di3point
        ageDestinyMap[46] = dipoint
        ageDestinyMap[47] = di4point
        ageDestinyMap[48] = di5point
        ageDestinyMap[49] = di6point

        // Edge I-A: Ages 50-56
        val iapoint = reduceNumber(straightSquare.iPoint + basePoints.aPoint)
        val ia1point = reduceNumber(straightSquare.iPoint + iapoint)
        val ia2point = reduceNumber(straightSquare.iPoint + ia1point)
        val ia3point = reduceNumber(iapoint + ia1point)
        val ia4point = reduceNumber(iapoint + basePoints.aPoint)
        val ia5point = reduceNumber(iapoint + ia4point)
        val ia6point = reduceNumber(ia4point + basePoints.aPoint)

        ageDestinyMap[50] = ia2point
        ageDestinyMap[51] = ia1point
        ageDestinyMap[52] = ia3point
        ageDestinyMap[53] = iapoint
        ageDestinyMap[54] = ia4point
        ageDestinyMap[55] = ia5point
        ageDestinyMap[56] = ia6point

        return ageDestinyMap
    }
}
