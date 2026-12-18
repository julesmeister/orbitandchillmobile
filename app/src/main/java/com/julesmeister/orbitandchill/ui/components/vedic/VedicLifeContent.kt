@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.foundation.layout.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.*
import com.julesmeister.orbitandchill.ui.components.AccentSectionCard
import com.julesmeister.orbitandchill.util.preferences.AstroPreferences
import java.time.LocalDateTime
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

    val maxOffset = (totalSpanYears - visibleSpan).coerceAtLeast(0.0)
    fun moveTo(offset: Double) { timeOffsetYears = offset.coerceIn(0.0, maxOffset) }
    val selectedZoomLabel = VEDIC_ZOOM_PRESETS.firstOrNull { (_, years) ->
        if (years == 0.0) zoomScale < 1.05f else abs(visibleSpan - years) < 0.05 * years
    }?.first

    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Spacer(Modifier.height(4.dp))
        AccentSectionCard(label = "Vedic Life Predictor", accent = VedicStyle.Focus) {
            VedicTimelineHeader(
                focusedDate = focusedDate,
                rangeStart = birthTime.plusDays((visibleStart * 365.25).toLong()),
                rangeEnd = birthTime.plusDays((visibleEnd * 365.25).toLong()),
                onEarlier = { moveTo(visibleStart - visibleSpan * 0.25) },
                onToday = { moveTo(nowYearsFromBirth - visibleSpan / 2) },
                onLater = { moveTo(visibleStart + visibleSpan * 0.25) }
            )
            VedicTimeline(
                lanes = listOf(visibleL1, visibleL2, visibleL3, visibleL4).take(selectedLevel.coerceIn(1, 4)),
                dayQuality = muhurthaRange,
                birthTime = birthTime,
                visibleStart = visibleStart,
                visibleSpan = visibleSpan,
                focusedDate = focusedDate,
                onPan = { delta -> moveTo(timeOffsetYears.coerceIn(0.0, maxOffset) - delta) },
                onZoom = { factor -> zoomScale = (zoomScale * factor).coerceIn(1f, 130f) },
                onFocusYears = { y -> moveTo(y - visibleSpan / 2) }
            )
            VedicZoomAndDetailPickers(
                selectedZoomLabel = selectedZoomLabel,
                onZoom = { years ->
                    val scale = if (years <= 0.0) 1f else (totalSpanYears / years).toFloat().coerceIn(1f, 130f)
                    zoomScale = scale
                    val newSpan = totalSpanYears / scale
                    timeOffsetYears = (nowYearsFromBirth - newSpan / 2).coerceIn(0.0, (totalSpanYears - newSpan).coerceAtLeast(0.0))
                },
                selectedLevel = selectedLevel,
                onLevel = { selectedLevel = it }
            )
            VedicTimelineLegend()
        }

        FocusedPeriodsCard(dasaPeriods, focusedDate)
        DayQualityCard(focusMuhurtha)
        if (focusGochara.isNotEmpty()) GocharaCard(focusGochara)
        BirthStarCard(prediction.birthNakshatra, prediction.moonSiderealLongitude, prediction.ayanamsa)
        if (prediction.ashtakavargaScores.isNotEmpty()) StrengthScoresCard(prediction.ashtakavargaScores)
        Spacer(modifier = Modifier.height(32.dp))
    }
}
