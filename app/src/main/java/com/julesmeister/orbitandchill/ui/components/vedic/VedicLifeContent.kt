@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.*
import com.julesmeister.orbitandchill.util.preferences.AstroPreferences
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import kotlin.math.*

@Composable
fun VedicLifeContent(
    person: Person,
    chartData: NatalChartData
) {
    val prediction = remember(person.id, chartData) {
        VedicLifePredictionService.calculateLifePrediction(
            birthDateTime = person.birthDateTime,
            timezone = person.timezone,
            latitude = person.latitude,
            longitude = person.longitude
        )
    }

    val dasaPeriods = prediction.dasaPeriods
    val birthTime = dasaPeriods.firstOrNull()?.startTime ?: person.birthDateTime
    val totalSpanYears = ChronoUnit.DAYS.between(
        dasaPeriods.firstOrNull()?.startTime ?: birthTime,
        dasaPeriods.lastOrNull()?.endTime ?: birthTime.plusYears(120)
    ).toDouble() / 365.25

    val context = LocalContext.current
    val prefs = remember(context) { AstroPreferences }

    var timeOffsetYears by remember { mutableDoubleStateOf(prefs.getVedicTimeOffset(context)) }
    val nowYearsFromBirth = ChronoUnit.DAYS.between(birthTime, LocalDateTime.now()).toDouble() / 365.25
    var zoomScale by remember { mutableFloatStateOf(prefs.getVedicZoomScale(context)) }
    LaunchedEffect(Unit) {
        if (timeOffsetYears == 0.0) {
            val span = totalSpanYears / zoomScale.toDouble()
            timeOffsetYears = (nowYearsFromBirth - span / 2).coerceIn(0.0, (totalSpanYears - span).coerceAtLeast(0.0))
        }
    }
    var selectedLevel by remember { mutableIntStateOf(prefs.getVedicDasaLevel(context)) }

    // Persist when changed
    LaunchedEffect(zoomScale) { prefs.saveVedicZoomScale(context, zoomScale) }
    LaunchedEffect(timeOffsetYears) { prefs.saveVedicTimeOffset(context, timeOffsetYears) }
    LaunchedEffect(selectedLevel) { prefs.saveVedicDasaLevel(context, selectedLevel) }
    var showDetails by remember { mutableStateOf(false) }
    var showBindu by remember { mutableStateOf(false) }

    val visibleSpan = totalSpanYears / zoomScale.coerceIn(1f, 130f)
    val visibleStart = timeOffsetYears.coerceIn(0.0, (totalSpanYears - visibleSpan).coerceAtLeast(0.0))
    val visibleEnd = visibleStart + visibleSpan

    val focusedDate = birthTime.plusDays(((visibleStart + visibleSpan * 0.5) * 365.25).toLong())

    // Recompute muhurtha/gochara for the focused date, not now
    val focusMuhurtha = remember(focusedDate, person.id) {
        VedicMuhurthaService.calculateAllMuhurtha(person.birthDateTime, person.timezone, person.latitude, person.longitude, focusedDate)
    }
    val focusGochara = remember(focusedDate, prediction) {
        val zoneId = java.time.ZoneId.of(person.timezone)
        val utc = focusedDate.atZone(java.time.ZoneId.systemDefault()).withZoneSameInstant(java.time.ZoneOffset.UTC)
        val t = io.github.cosinekitty.astronomy.Time(utc.year, utc.monthValue, utc.dayOfMonth, utc.hour, utc.minute, utc.second.toDouble())
        val obs = io.github.cosinekitty.astronomy.Observer(person.latitude, person.longitude, 0.0)
        val aya = VedicLifePredictionService.calculateLahiriAyanamsaInternally(utc)
        val moonSid = VedicLifePredictionService.getMoonSiderealForDate(utc, obs, aya)
        val positions = PlanetName.all().associateWith { p ->
            val b = when(p.name){"Sun"->io.github.cosinekitty.astronomy.Body.Sun;"Moon"->io.github.cosinekitty.astronomy.Body.Moon;"Mars"->io.github.cosinekitty.astronomy.Body.Mars;"Mercury"->io.github.cosinekitty.astronomy.Body.Mercury;"Jupiter"->io.github.cosinekitty.astronomy.Body.Jupiter;"Venus"->io.github.cosinekitty.astronomy.Body.Venus;"Saturn"->io.github.cosinekitty.astronomy.Body.Saturn;else->null}
            if(b!=null){val g=io.github.cosinekitty.astronomy.geoVector(b,t,io.github.cosinekitty.astronomy.Aberration.Corrected);val e=io.github.cosinekitty.astronomy.equatorialToEcliptic(g);var l=e.elon-aya;while(l<0)l+=360;while(l>=360)l-=360;l}else null
        }.filterValues{it!=null}.mapValues{it.value!!}
        VedicLifePredictionService.computeGocharaStatic(moonSid, positions)
    }
    fun timeToFraction(lt: LocalDateTime): Double {
        val d = ChronoUnit.DAYS.between(birthTime, lt).toDouble() / 365.25
        return ((d - visibleStart) / visibleSpan).coerceIn(0.0, 1.0)
    }

    fun periodInWindow(p: DasaPeriod): Boolean {
        val s = ChronoUnit.DAYS.between(birthTime, p.startTime).toDouble() / 365.25
        val e = ChronoUnit.DAYS.between(birthTime, p.endTime).toDouble() / 365.25
        return e > visibleStart && s < visibleEnd
    }

    val visibleL1 = dasaPeriods.filter { it.level == 1 && periodInWindow(it) }
    val visibleL2 = dasaPeriods.filter { it.level == 2 && periodInWindow(it) }
    val visibleL3 = dasaPeriods.filter { it.level == 3 && periodInWindow(it) }
    val visibleL4 = dasaPeriods.filter { it.level == 4 && periodInWindow(it) }

    val surfaceColor = MaterialTheme.colorScheme.surface
    val onSurfaceColor = MaterialTheme.colorScheme.onSurface
    val primaryColor = MaterialTheme.colorScheme.primary
    val surfaceVariantColor = MaterialTheme.colorScheme.surfaceVariant
    val goodColor = Color(0xFF66BB6A); val neutralColor = Color(0xFFFFA726); val badColor = Color(0xFFEF5350)
    val chipColor = Color(0xFF5C6BC0)
    val ringColor = Color(0xFF7E57C2)

    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text("Vedic Life Predictor", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp, start = 4.dp))

        // Date header with focus subtitle inside
        val rangeStartDate = birthTime.plusDays((visibleStart * 365.25).toLong())
        val rangeEndDate = birthTime.plusDays((visibleEnd * 365.25).toLong())
        val dateFmt = DateTimeFormatter.ofPattern("MMM yyyy")
        val focusFmt = DateTimeFormatter.ofPattern("dd MMMM yyyy")
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { timeOffsetYears = (timeOffsetYears - visibleSpan * 0.1).coerceAtLeast(0.0) }) {
                    Icon(Icons.Default.ChevronLeft, "Back", tint = onSurfaceColor.copy(alpha = 0.5f))
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("${rangeStartDate.format(dateFmt)} \u2014 ${rangeEndDate.format(dateFmt)}",
                        style = MaterialTheme.typography.labelMedium, color = onSurfaceColor.copy(alpha = 0.6f))
                    Text(
                        focusFmt.format(focusedDate),
                        style = MaterialTheme.typography.labelSmall,
                        color = onSurfaceColor.copy(alpha = 0.4f)
                    )
                }
                IconButton(onClick = { timeOffsetYears = (timeOffsetYears + visibleSpan * 0.1).coerceAtMost((totalSpanYears - visibleSpan).coerceAtLeast(0.0)) }) {
                    Icon(Icons.Default.ChevronRight, "Forward", tint = onSurfaceColor.copy(alpha = 0.5f))
                }
            }
        }

        // Sunburst Wheel
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Canvas(
                modifier = Modifier.size(340.dp).pointerInput(zoomScale) {
                    detectTransformGestures { centroid, pan, zoom, _ ->
                        val cx = size.width / 2f; val cy = size.height / 2f
                        val dist = sqrt((centroid.x - cx) * (centroid.x - cx) + (centroid.y - cy) * (centroid.y - cy))
                        val maxR = min(cx, cy) * 0.92f
                        if (dist > maxR * 0.2f) {
                            val angle = atan2((centroid.y - cy).toDouble(), (centroid.x - cx).toDouble()) * 180.0 / PI
                            val tapFraction = (((angle + 90.0 + 360.0) % 360.0) / 360.0).coerceIn(0.0, 1.0)
                            val tapTimeYears = visibleStart + tapFraction * visibleSpan
                            timeOffsetYears = (tapTimeYears - visibleSpan / 2).coerceIn(0.0, (totalSpanYears - visibleSpan).coerceAtLeast(0.0))
                        }
                        timeOffsetYears -= pan.x.toDouble() * visibleSpan / size.width.toDouble()
                        timeOffsetYears = timeOffsetYears.coerceIn(0.0, (totalSpanYears - visibleSpan).coerceAtLeast(0.0))
                        if (zoom != 1f) zoomScale = (zoomScale * zoom).coerceIn(1f, 130f)
                    }
                }
            ) {
                val cx = size.width / 2; val cy = size.height / 2
                val maxR = min(cx, cy) * 0.92f
                val numRings = selectedLevel.coerceIn(1, 4)
                val ringWidth = maxR / numRings
                val centerR = maxR - ringWidth * numRings

                fun drawRing(periods: List<DasaPeriod>, innerR: Float, outerR: Float) {
                    if (periods.isEmpty()) return
                    periods.forEach { p ->
                        val s = timeToFraction(p.startTime).toFloat()
                        val e = timeToFraction(p.endTime).toFloat()
                        if (e <= s) return@forEach
                        val startAngle = s * 360f - 90f
                        val sweep = ((e - s) * 360f).coerceAtLeast(0.5f)
                        val c = when (p.nature) { VedicEventNature.Good -> goodColor; VedicEventNature.Bad -> badColor; else -> neutralColor }
                        drawArc(c.copy(alpha = 0.82f), startAngle, sweep, true,
                            Offset(cx - outerR, cy - outerR), Size(outerR * 2, outerR * 2))
                    }
                    drawArc(onSurfaceColor.copy(alpha = 0.12f), 0f, 360f, false,
                        Offset(cx - outerR, cy - outerR), Size(outerR * 2, outerR * 2), style = Stroke(1f))
                    drawArc(onSurfaceColor.copy(alpha = 0.08f), 0f, 360f, false,
                        Offset(cx - innerR, cy - innerR), Size(innerR * 2, innerR * 2), style = Stroke(1f))
                }

                if (selectedLevel >= 4) drawRing(visibleL4, maxR - ringWidth, maxR)
                if (selectedLevel >= 3) drawRing(visibleL3, maxR - ringWidth * 2, maxR - ringWidth)
                if (selectedLevel >= 2) drawRing(visibleL2, maxR - ringWidth * 3, maxR - ringWidth * 2)
                drawRing(visibleL1, maxR - ringWidth * numRings, maxR - ringWidth * (numRings - 1))

                // Center
                if (centerR > 8f) {
                    drawCircle(surfaceColor, centerR - 2f, Offset(cx, cy))
                    drawCircle(onSurfaceColor.copy(alpha = 0.15f), centerR - 1.5f, Offset(cx, cy), style = Stroke(1.5f))
                }
                val levelName = when (selectedLevel) { 1 -> "Dasa"; 2 -> "Bhukti"; 3 -> "Antaram"; 4 -> "Sukshma"; else -> "" }
                drawContext.canvas.nativeCanvas.drawText(levelName, cx, cy + 5f,
                    android.graphics.Paint().apply {
                        color = toArgb(onSurfaceColor.copy(alpha = 0.7f))
                        textSize = 24f; textAlign = android.graphics.Paint.Align.CENTER; isFakeBoldText = true; isAntiAlias = true
                    })

                // Tick marks on edge
                val tickColor = onSurfaceColor.copy(alpha = 0.15f)
                val tickCount2 = (visibleSpan / (when { visibleSpan < 2 -> 1.0/12; visibleSpan < 6 -> 0.25; visibleSpan < 15 -> 1.0; visibleSpan < 50 -> 5.0; else -> 10.0 })).toInt().coerceAtMost(100)
                for (i in 0..tickCount2) {
                    val frac = i.toFloat() / tickCount2
                    val angle = (frac * 360f - 90f) * PI.toFloat() / 180f
                    val tickLen = if (i % 5 == 0) 6f else 3f
                    drawLine(tickColor, Offset(cx + cos(angle) * (maxR + 2f), cy + sin(angle) * (maxR + 2f)),
                        Offset(cx + cos(angle) * (maxR + 2f + tickLen), cy + sin(angle) * (maxR + 2f + tickLen)), 1f)
                }

                // Triangle pointer fixed at bottom
                val tipX2 = cx; val tipY2 = cy + maxR + 16f
                val baseL = tipX2 - 10f; val baseR = tipX2 + 10f; val baseY2 = tipY2 + 15f
                val triPath = androidx.compose.ui.graphics.Path().apply {
                    moveTo(tipX2, tipY2); lineTo(baseL, baseY2); lineTo(baseR, baseY2); close()
                }
                drawPath(triPath, primaryColor)
            }
        }

        // Time presets
        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf("1yr" to 120.0, "2yr" to 60.0, "3yr" to 40.0, "5yr" to 24.0, "10yr" to 12.0, "20yr" to 6.0, "40yr" to 3.0, "All" to 1.0).forEach { (l, z) ->
                val sel = abs(zoomScale - z.toFloat()) < 0.05f || (l == "All" && zoomScale < 1.1f)
                val newSpan = totalSpanYears / z
                FilterChip(selected = sel, onClick = {
                    zoomScale = z.toFloat()
                    timeOffsetYears = (nowYearsFromBirth - newSpan / 2).coerceIn(0.0, (totalSpanYears - newSpan).coerceAtLeast(0.0))
                }, modifier = Modifier.height(28.dp),
                    label = { Text(l, style = MaterialTheme.typography.labelMedium) },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = chipColor.copy(alpha = 0.3f), selectedLabelColor = MaterialTheme.colorScheme.onSurface, containerColor = Color.Transparent, labelColor = MaterialTheme.colorScheme.onSurfaceVariant),
                    border = if (sel) FilterChipDefaults.filterChipBorder(true, true) else null)
            }
        }

        // Level selector
        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf("Dasa" to 1, "Bhukti" to 2, "Antaram" to 3, "Sukshma" to 4).forEach { (l, lv) ->
                FilterChip(selected = selectedLevel == lv, onClick = { selectedLevel = lv }, modifier = Modifier.height(28.dp),
                    label = { Text(l, style = MaterialTheme.typography.labelMedium) },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = ringColor.copy(alpha = 0.3f), selectedLabelColor = MaterialTheme.colorScheme.onSurface, containerColor = Color.Transparent, labelColor = MaterialTheme.colorScheme.onSurfaceVariant),
                    border = if (selectedLevel == lv) FilterChipDefaults.filterChipBorder(true, true) else null)
            }
        }

        // Summary with focused date
        FocusedSummaryCard(dasaPeriods, prediction.currentActiveDasa, focusedDate, visibleL1)

        TextButton(onClick = { showDetails = !showDetails }) { Text(if (showDetails) "Hide Details" else "Show Details") }
        if (showDetails) {
            NakshatraCompactCard(prediction.birthNakshatra, prediction.moonSiderealLongitude, prediction.ayanamsa, prediction.currentActiveDasa)
            if (prediction.currentGochara.isNotEmpty()) GocharaCompactCard(focusGochara)
            if (prediction.muhurtha != null) MuhurthaCompactCard(focusMuhurtha)
            if (prediction.ashtakavargaScores.isNotEmpty()) AshtakavargaDetailCard(prediction.ashtakavargaScores, showBindu) { showBindu = it }
            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
private fun FocusedSummaryCard(
    allPeriods: List<DasaPeriod>, active: DasaPeriod?, focusedDate: LocalDateTime, visibleL1: List<DasaPeriod>
) {
    val dateFmt = DateTimeFormatter.ofPattern("dd MMM yyyy")
    val focusedDasa = visibleL1.firstOrNull { !focusedDate.isBefore(it.startTime) && focusedDate.isBefore(it.endTime) }
    val focusedBhukti = allPeriods.filter { it.level == 2 }.firstOrNull {
        !focusedDate.isBefore(it.startTime) && focusedDate.isBefore(it.endTime) && it.parentLord == focusedDasa?.lord
    }
    val focusedAntaram = allPeriods.filter { it.level == 3 }.firstOrNull {
        !focusedDate.isBefore(it.startTime) && focusedDate.isBefore(it.endTime) && it.parentLord == focusedBhukti?.lord
    }

    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f))) {
        Column(Modifier.padding(12.dp)) {
            Text("Summary", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(focusedDate.format(dateFmt), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)

            if (focusedDasa != null) {
                val c = when(focusedDasa.nature){VedicEventNature.Good->Color(0xFF4CAF50);VedicEventNature.Bad->Color(0xFFE53935);else->Color(0xFFFFA726)}
                Text("${focusedDasa.lord.name} Dasa \u2014 ${focusedDasa.nature.label}",
                    style = MaterialTheme.typography.bodySmall, color = c, fontWeight = FontWeight.Medium)
                if (focusedDasa.description.isNotBlank()) {
                    Text(focusedDasa.description, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f), maxLines = 4)
                }
            }
            if (focusedBhukti != null) {
                Spacer(Modifier.height(4.dp))
                val c = when(focusedBhukti.nature){VedicEventNature.Good->Color(0xFF4CAF50);VedicEventNature.Bad->Color(0xFFE53935);else->Color(0xFFFFA726)}
                Text("${focusedBhukti.lord.name} Bhukti \u2014 ${focusedBhukti.nature.label}",
                    style = MaterialTheme.typography.bodySmall, color = c)
                if (focusedBhukti.description.isNotBlank()) {
                    Text(focusedBhukti.description, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f), maxLines = 3)
                }
            }
            if (focusedAntaram != null) {
                Spacer(Modifier.height(4.dp))
                Text("${focusedAntaram.lord.name} Antaram \u2014 ${focusedAntaram.nature.label}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
            }
            if (active != null) {
                Spacer(Modifier.height(4.dp))
                WavyDivider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f), strokeWidth = 1.dp)
                Spacer(Modifier.height(4.dp))
                val ac = when(active.nature){VedicEventNature.Good->Color(0xFF4CAF50);VedicEventNature.Bad->Color(0xFFE53935);else->Color(0xFFFFA726)}
                Text("Now: ${active.lord.name} Dasa \u2014 ${active.nature.label}",
                    style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium, color = ac)
                if (active.description.isNotBlank()) {
                    Text(active.description, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f), maxLines = 3)
                }
            }
        }
    }
}

private fun formatYear(years: Double): String { val y = years.toInt(); return if (y <= 0) "Birth" else "Year $y" }

private fun toArgb(color: Color): Int = android.graphics.Color.argb(
    (color.alpha * 255).toInt(), (color.red * 255).toInt(), (color.green * 255).toInt(), (color.blue * 255).toInt()
)

@Composable
private fun NakshatraCompactCard(n: BirthNakshatraResult, moonLon: Double, ayanamsa: Double, active: DasaPeriod?) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))) {
        Column(Modifier.padding(12.dp)) {
            Text("Birth Data", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold); Spacer(Modifier.height(4.dp))
            Text("Nakshatra: ${n.nakshatra.name} (Lord: ${n.nakshatra.lord.name})", style = MaterialTheme.typography.bodySmall)
            Text("Moon: ${"%.2f".format(moonLon)}° Sidereal  |  Ayanamsa: ${"%.4f".format(ayanamsa)}°", style = MaterialTheme.typography.bodySmall)
            Text("Nakshatra #: ${(moonLon / (360.0/27.0)).toInt()+1}/27  |  ${"%.1f".format(n.elapsedFraction * 100)}% elapsed", style = MaterialTheme.typography.bodySmall)
            if (active != null) Text("Active: ${active.lord.name} Dasa (${active.nature.label})", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable private fun GocharaCompactCard(g: List<GocharaResult>) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.15f))) {
        Column(Modifier.padding(12.dp)) {
            Text("Current Gochara Transits", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold); Spacer(Modifier.height(4.dp))
            g.sortedByDescending{it.nature.ordinal}.take(5).forEach{result ->
                val c = when(result.nature){VedicEventNature.Good->Color(0xFF4CAF50);VedicEventNature.Bad->Color(0xFFE53935);else->Color(0xFFFFA726)}
                Row(verticalAlignment=Alignment.CenterVertically,modifier=Modifier.padding(vertical=1.dp)){
                    Box(Modifier.size(6.dp).clip(RoundedCornerShape(50)).background(c));Spacer(Modifier.width(6.dp))
                    Text("${result.planet.name} in H${result.house}", style=MaterialTheme.typography.bodySmall, fontWeight=FontWeight.Medium,color=c)
                }
                Text(result.description, style=MaterialTheme.typography.bodySmall,
                    color=MaterialTheme.colorScheme.onSurface.copy(alpha=0.7f), maxLines=3,
                    modifier=Modifier.padding(start=12.dp))
            }
        }
    }
}

@Composable private fun MuhurthaCompactCard(m: VedicMuhurthaData) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.15f))) {
        Column(Modifier.padding(12.dp)) {
            Text("Personal Muhurtha", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold); Spacer(Modifier.height(4.dp))
            MR("Tarabala", m.tarabala.name, m.tarabala.nature); MR("Chandrabala", if(m.chandrabala.isGood)"Good" else "Bad", if(m.chandrabala.isGood)VedicEventNature.Good else VedicEventNature.Bad)
            MR("Panchaka", m.panchaka.name, if(m.panchaka.isGood)VedicEventNature.Good else VedicEventNature.Bad)
            if(m.ghataka.isActive) {
                m.ghataka.types.forEach { type ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 1.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Ghataka ${type.label}", style = MaterialTheme.typography.bodySmall)
                        Text(type.effect, style = MaterialTheme.typography.bodySmall, color = Color(0xFFE53935), fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}
@Composable private fun MR(l: String, v: String, n: VedicEventNature) {
    val c = when(n){VedicEventNature.Good->Color(0xFF4CAF50);VedicEventNature.Bad->Color(0xFFE53935);else->Color(0xFFFFA726)}
    Row(Modifier.fillMaxWidth().padding(vertical=1.dp), horizontalArrangement=Arrangement.SpaceBetween){ Text(l,style=MaterialTheme.typography.bodySmall); Text(v,style=MaterialTheme.typography.bodySmall,fontWeight=FontWeight.Medium,color=c) }
}

@Composable
private fun AshtakavargaDetailCard(scores: Map<String, Int>, showBindu: Boolean, onToggle: (Boolean) -> Unit) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.15f))) {
        Column(Modifier.padding(12.dp)) {
            Text("Ashtakavarga", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold); Spacer(Modifier.height(4.dp))
            listOf("Sun","Moon","Mars","Mercury","Jupiter","Venus","Saturn").forEach{p->val s=scores[p]?:return@forEach;val c=when{s>=5->Color(0xFF4CAF50);s<=2->Color(0xFFE53935);else->Color(0xFFFFA726)};Row(Modifier.fillMaxWidth().padding(vertical=1.dp),horizontalArrangement=Arrangement.SpaceBetween){Text(p,style=MaterialTheme.typography.bodySmall);Text("$s/8",style=MaterialTheme.typography.bodySmall,fontWeight=FontWeight.Bold,color=c)}}
            HorizontalDivider(Modifier.padding(vertical=4.dp)); Text("Total: ${scores["Total"]?:0}/56", style=MaterialTheme.typography.bodySmall, fontWeight=FontWeight.Bold)
            TextButton(onClick={onToggle(!showBindu)}){Text(if(showBindu)"Hide" else "Show Bindu Meanings", style=MaterialTheme.typography.labelSmall)}
            if(showBindu) listOf("Sun","Moon","Mars","Mercury","Jupiter","Venus","Saturn").forEach{p->val s=scores[p]?:return@forEach;Text("$p ($s): ${VedicAshtakavargaBinduData.getDescription(p,s)}",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurface.copy(alpha=0.7f))}
        }
    }
}
