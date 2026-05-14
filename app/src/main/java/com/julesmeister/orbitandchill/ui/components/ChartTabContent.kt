package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.layer.GraphicsLayer
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.transit.TimeSpan
import kotlinx.coroutines.CoroutineScope

/**
 * Chart Tab Content - Tabbed interface for Qualities, Houses, Aspects, Transits
 * Conditionally renders only active tabs to prevent click-through issues
 */
@Composable
fun renderTabContent(
    selectedTabIndex: Int,
    captureChartForPdf: Boolean,
    chartData: NatalChartData,
    person: Person?,
    viewModel: com.julesmeister.orbitandchill.viewmodel.ChartViewModel,
    selectedTransitDateTime: java.time.LocalDateTime,
    selectedTimeSpan: TimeSpan,
    selectedAspects: Set<String>,
    showCelestialAspects: Boolean,
    qualitiesGraphicsLayer: GraphicsLayer,
    housesGraphicsLayer: GraphicsLayer,
    aspectsGraphicsLayers: List<GraphicsLayer>,
    careerGraphicsLayer: GraphicsLayer? = null,
    onDateTimeChange: (java.time.LocalDateTime) -> Unit,
    onTimeSpanChange: (TimeSpan) -> Unit,
    onHealthForecastClick: () -> Unit,
    onPillarsInfoClick: (com.julesmeister.orbitandchill.data.BaziChart) -> Unit = {},
    onLuckPillarInfoClick: (List<com.julesmeister.orbitandchill.data.LuckPillar>) -> Unit = {},
    onHiddenStemInfoClick: (List<com.julesmeister.orbitandchill.data.HiddenStem>) -> Unit = {},
    onNinePalacesInfoClick: () -> Unit = {},
    scrollState: ScrollState? = null,
    coroutineScope: CoroutineScope? = null
) {
    if (captureChartForPdf) {
        TabContentForIndex(
            tabIndex = selectedTabIndex,
            chartData = chartData,
            person = person,
            selectedTransitDateTime = selectedTransitDateTime,
            selectedTimeSpan = selectedTimeSpan,
            selectedAspects = selectedAspects,
            showCelestialAspects = showCelestialAspects,
            qualitiesGraphicsLayer = qualitiesGraphicsLayer,
            housesGraphicsLayer = housesGraphicsLayer,
            aspectsGraphicsLayers = aspectsGraphicsLayers,
            careerGraphicsLayer = careerGraphicsLayer,
            onDateTimeChange = onDateTimeChange,
            onTimeSpanChange = onTimeSpanChange,
            onHealthForecastClick = onHealthForecastClick,
            onPillarsInfoClick = onPillarsInfoClick,
            onLuckPillarInfoClick = onLuckPillarInfoClick,
            onHiddenStemInfoClick = onHiddenStemInfoClick,
            onNinePalacesInfoClick = onNinePalacesInfoClick,
            scrollState = scrollState,
            coroutineScope = coroutineScope,
            captureMode = true
        )
        return
    }

    key(chartData) {
        Crossfade(
            targetState = selectedTabIndex,
            animationSpec = tween(durationMillis = 200),
            label = "tabContent"
        ) { tabIndex ->
            TabContentForIndex(
                tabIndex = tabIndex,
                chartData = chartData,
                person = person,
                selectedTransitDateTime = selectedTransitDateTime,
                selectedTimeSpan = selectedTimeSpan,
                selectedAspects = selectedAspects,
                showCelestialAspects = showCelestialAspects,
                qualitiesGraphicsLayer = qualitiesGraphicsLayer,
                housesGraphicsLayer = housesGraphicsLayer,
                aspectsGraphicsLayers = aspectsGraphicsLayers,
                careerGraphicsLayer = careerGraphicsLayer,
                onDateTimeChange = onDateTimeChange,
                onTimeSpanChange = onTimeSpanChange,
                onHealthForecastClick = onHealthForecastClick,
                onPillarsInfoClick = onPillarsInfoClick,
                onLuckPillarInfoClick = onLuckPillarInfoClick,
                onHiddenStemInfoClick = onHiddenStemInfoClick,
                onNinePalacesInfoClick = onNinePalacesInfoClick,
                scrollState = scrollState,
                coroutineScope = coroutineScope,
                captureMode = false
            )
        }
    }
}
