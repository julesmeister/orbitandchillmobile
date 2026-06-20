@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.*
import com.julesmeister.orbitandchill.util.preferences.AstroPreferences
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import kotlin.math.abs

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
        if (timeOffsetYears < 0.0) {
            val span = totalSpanYears / zoomScale.toDouble()
            timeOffsetYears = (nowYearsFromBirth - span / 2).coerceIn(0.0, (totalSpanYears - span).coerceAtLeast(0.0))
        }
    }
    var selectedLevel by remember { mutableIntStateOf(prefs.getVedicDasaLevel(context)) }

    LaunchedEffect(zoomScale) { prefs.saveVedicZoomScale(context, zoomScale) }
    LaunchedEffect(timeOffsetYears) { prefs.saveVedicTimeOffset(context, timeOffsetYears) }
    LaunchedEffect(selectedLevel) { prefs.saveVedicDasaLevel(context, selectedLevel) }
    var showDetails by remember { mutableStateOf(com.julesmeister.orbitandchill.util.UserPreferences.getVedicShowDetails(context)) }
    var showBindu by remember { mutableStateOf(com.julesmeister.orbitandchill.util.UserPreferences.getVedicShowBindu(context)) }
    LaunchedEffect(showDetails) { com.julesmeister.orbitandchill.util.UserPreferences.saveVedicShowDetails(context, showDetails) }
    LaunchedEffect(showBindu) { com.julesmeister.orbitandchill.util.UserPreferences.saveVedicShowBindu(context, showBindu) }

    val visibleSpan = totalSpanYears / zoomScale.coerceIn(1f, 130f)
    val visibleStart = timeOffsetYears.coerceIn(0.0, (totalSpanYears - visibleSpan).coerceAtLeast(0.0))
    val visibleEnd = visibleStart + visibleSpan
    val focusedDate = birthTime.plusDays(((visibleStart + visibleSpan * 0.5) * 365.25).toLong())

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

    // Calculate muhurtha for the entire 120-year span once per person
    val muhurthaRange = remember(person.id) {
        val results = mutableListOf<Triple<LocalDateTime, LocalDateTime, VedicEventNature>>()
        val startDate = birthTime
        val endDate = birthTime.plusYears(120)
        var current = startDate
        while (current.isBefore(endDate)) {
            val nextMonth = current.plusMonths(1)
            try {
                val muhurtha = VedicMuhurthaService.calculateAllMuhurtha(
                    person.birthDateTime, person.timezone, person.latitude, person.longitude, current
                )
                val nature = when {
                    muhurtha.tarabala.nature == VedicEventNature.Good && muhurtha.chandrabala.isGood -> VedicEventNature.Good
                    muhurtha.tarabala.nature == VedicEventNature.Bad || !muhurtha.chandrabala.isGood -> VedicEventNature.Bad
                    else -> VedicEventNature.Neutral
                }
                results.add(Triple(current, nextMonth, nature))
            } catch (e: Exception) {
                results.add(Triple(current, nextMonth, VedicEventNature.Neutral))
            }
            current = nextMonth
        }
        results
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

    val onSurfaceColor = MaterialTheme.colorScheme.onSurface
    val goodColor = Color(0xFF66BB6A); val neutralColor = Color(0xFFFFA726); val badColor = Color(0xFFEF5350)
    val chipColor = Color(0xFF5C6BC0); val ringColor = Color(0xFF7E57C2)

    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text("Vedic Life Predictor", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp, start = 4.dp))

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
                    Text(focusFmt.format(focusedDate), style = MaterialTheme.typography.labelSmall, color = onSurfaceColor.copy(alpha = 0.4f))
                }
                IconButton(onClick = { timeOffsetYears = (timeOffsetYears + visibleSpan * 0.1).coerceAtMost((totalSpanYears - visibleSpan).coerceAtLeast(0.0)) }) {
                    Icon(Icons.Default.ChevronRight, "Forward", tint = onSurfaceColor.copy(alpha = 0.5f))
                }
            }
        }

        VedicWheelCanvas(
            visibleL1 = visibleL1, visibleL2 = visibleL2, visibleL3 = visibleL3, visibleL4 = visibleL4,
            selectedLevel = selectedLevel, visibleSpan = visibleSpan, visibleStart = visibleStart,
            totalSpanYears = totalSpanYears, timeOffsetYears = timeOffsetYears, zoomScale = zoomScale,
            muhurthaRange = muhurthaRange, birthTime = birthTime,
            surfaceColor = MaterialTheme.colorScheme.surface, onSurfaceColor = onSurfaceColor,
            primaryColor = MaterialTheme.colorScheme.primary,
            goodColor = goodColor, neutralColor = neutralColor, badColor = badColor,
            onTapToCenter = { newOffset -> timeOffsetYears = newOffset.coerceIn(0.0, (totalSpanYears - visibleSpan).coerceAtLeast(0.0)) },
            onDrag = { delta -> timeOffsetYears = (timeOffsetYears - delta).coerceIn(0.0, (totalSpanYears - visibleSpan).coerceAtLeast(0.0)) },
            onZoom = { factor -> zoomScale = (zoomScale * factor).coerceIn(1f, 130f) }
        )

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

        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf("Dasa" to 1, "Bhukti" to 2, "Antaram" to 3, "Sukshma" to 4).forEach { (l, lv) ->
                FilterChip(selected = selectedLevel == lv, onClick = { selectedLevel = lv }, modifier = Modifier.height(28.dp),
                    label = { Text(l, style = MaterialTheme.typography.labelMedium) },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = ringColor.copy(alpha = 0.3f), selectedLabelColor = MaterialTheme.colorScheme.onSurface, containerColor = Color.Transparent, labelColor = MaterialTheme.colorScheme.onSurfaceVariant),
                    border = if (selectedLevel == lv) FilterChipDefaults.filterChipBorder(true, true) else null)
            }
        }

        FocusedSummaryCard(dasaPeriods, prediction.currentActiveDasa, focusedDate, visibleL1)

        TextButton(onClick = { showDetails = !showDetails }) { Text(if (showDetails) "Hide Details" else "Show Details") }
        if (showDetails) {
            DasaPeriodDetailCard(dasaPeriods, focusedDate)
            NakshatraCompactCard(prediction.birthNakshatra, prediction.moonSiderealLongitude, prediction.ayanamsa, prediction.currentActiveDasa)
            if (focusGochara.isNotEmpty()) GocharaCompactCard(focusGochara)
            if (focusMuhurtha != null) MuhurthaCompactCard(focusMuhurtha)
            if (prediction.ashtakavargaScores.isNotEmpty()) AshtakavargaDetailCard(prediction.ashtakavargaScores, showBindu) { showBindu = it }
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
