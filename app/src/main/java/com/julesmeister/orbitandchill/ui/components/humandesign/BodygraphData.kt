package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.Center

/**
 * SVG-faithful bodygraph data from myBodyGraph.com
 * ViewBox: 190 0 1600 2000
 */

// SVG coordinate for a gate circle center.
// The SVG uses translate(x,y) with circle at cx=24,cy=24 inside, so actual center = (x+24, y+24)
data class GatePosition(val gate: Int, val x: Float, val y: Float)

// ── Body silhouette figure path (from myBodyGraph.com SVG) ───────────────

const val FIGURE_PATH_DATA = "M671.25,720.333c65.375-9.208,139.079-31.648,174.117-78.966" +
    "c16.881-22.798,28.908-71.182,24.447-81.59c-5.669-14.687-12.07-18.102-41.12-12.717" +
    "c-15.263,2.493-45.825-2.943-46.283-29.05c1.443-21.161,3.351-77.706-2.598-86.628" +
    "c-5.948-8.922-25.356-11.331-23.87-21.74C757.432,399.234,787.812,340.841,788,329" +
    "c0.342-11.055-10.485-25.269-14.176-29.8c-0.701-0.861-1.308-2.242-1.308-2.242" +
    "s-0.447-1.587-0.411-2.653c0.353-10.534,3.855-69.289,39.709-123.306" +
    "c47.271-71.216,126.082-72.703,163-72.703c31.227,0,114.516-5.073,179,72.703" +
    "c87.732,105.736,22,227.669-18,297c-40.653,70.464-34.601,135.015-5.182,173.367" +
    "c51.63,67.306,140.211,75.574,177.034,79.299c6.29,0.775,30.712,2.604,42,10.667" +
    "c14,10,19.035,27.878,21,32.333c33.599,81.192,250.128,602.245,311.976,760.714" +
    "c9.01,24.849,14.156,42.028,13.288,54.655c-1.088,15.818-10.16,31.84-21.706,44.259" +
    "c-255.071,280.326-426.6,344.511-686.225,344.511l-0.22,0.005" +
    "c-258.299,0-438.955-66.053-685.481-344.145c-10.958-12.36-20.065-29.441-20.555-45.333" +
    "c-0.033-1.062-2.509-18.369,9.915-48.615c65.989-163.213,263.609-628.923,322.634-766.192" +
    "c10.524-24.476,24.68-31.761,24.832-31.859C645.625,727.5,653.981,723.124,671.25,720.333z"

// ── Exact SVG path data for each center (from myBodyGraph.com symbols) ───

val CENTER_PATH_DATA: Map<Center, String> = mapOf(
    Center.HEAD to "M1122.594,193.576c19.709,30.77,3.73,55.714-35.688,55.715l-80.596,0.004c-9.854,0-25.832,0-35.687,0l-80.596-0.004c-39.418-0.001-55.396-24.945-35.688-55.715l40.295-62.911c4.927-7.692,12.915-20.163,17.843-27.855l40.301-62.907c19.711-30.769,51.668-30.769,71.379,0l40.3,62.907c4.928,7.692,12.917,20.163,17.844,27.855L1122.594,193.576z",
    Center.AJNA to "M854.339,356.152c-19.708-30.77-3.729-55.714,35.688-55.715l80.596-0.003c9.854-0.001,25.832-0.001,35.687,0l80.596,0.003c39.419,0.001,55.397,24.945,35.688,55.715l-40.294,62.911c-4.928,7.692-12.916,20.163-17.844,27.855l-40.301,62.908c-19.711,30.768-51.667,30.768-71.378,0l-40.301-62.908c-4.928-7.692-12.916-20.163-17.844-27.855L854.339,356.152z",
    Center.THROAT to "M1105.542,807.801c-0.001,29.746-22.378,53.859-49.982,53.86l-47.721,0.001c-11.042,0.001-28.943,0.001-39.984,0l-47.721-0.001c-27.604-0.001-49.981-24.114-49.982-53.86l-0.001-51.422c-0.001-11.898-0.001-31.188,0-43.087l0.001-51.423c0.001-29.745,22.378-53.858,49.982-53.859l47.721-0.001c11.041-0.001,28.942-0.001,39.984,0l47.721,0.001c27.604,0.001,49.981,24.114,49.982,53.859l0.001,51.423c0.001,11.898,0.001,31.188,0,43.087L1105.542,807.801z",
    Center.G to "M1023.042,1203.557c-19.519,19.518-51.165,19.517-70.685-0.002l-33.744-33.743c-7.808-7.808-20.466-20.466-28.273-28.273l-33.742-33.745c-19.519-19.521-19.519-51.167-0.001-70.686l33.742-33.744c7.807-7.807,20.465-20.465,28.272-28.272l33.744-33.741c19.519-19.519,51.164-19.518,70.684,0.001l33.745,33.743c7.808,7.808,20.466,20.466,28.272,28.274l33.743,33.745c19.519,19.52,19.519,51.166,0.001,70.685l-33.742,33.744c-7.807,7.808-20.465,20.466-28.272,28.272L1023.042,1203.557z",
    Center.HEART to "M1364.791,1286.496c11.264,24.11-3.228,39.686-32.368,34.789l-60.875-10.229c-7.377-1.239-19.338-3.25-26.715-4.49l-61.13-10.276c-29.14-4.898-38.271-24.444-20.396-43.657l37.34-40.135c4.525-4.864,11.862-12.75,16.389-17.613l37.5-40.302c17.877-19.211,41.501-15.241,52.767,8.868l23.534,50.365c2.852,6.104,7.476,15.999,10.327,22.104L1364.791,1286.496z",
    Center.SPLEEN to "M466.328,1362.758c-30.77-19.708-55.713-3.729-55.715,35.689l-0.003,80.596c0,9.854,0,25.832,0,35.687l0.003,80.595c0.001,39.419,24.945,55.397,55.715,35.689l62.911-40.295c7.692-4.927,20.164-12.915,27.855-17.843l62.908-40.301c30.768-19.711,30.768-51.668,0-71.379l-62.908-40.3c-7.692-4.928-20.163-12.917-27.855-17.844L466.328,1362.758z",
    Center.SOLAR_PLEXUS to "M1509.455,1362.758c30.77-19.708,55.714-3.729,55.715,35.689l0.003,80.596c0.001,9.854,0.001,25.832,0,35.687l-0.003,80.595c-0.001,39.419-24.945,55.397-55.715,35.689l-62.911-40.295c-7.692-4.927-20.163-12.915-27.855-17.843l-62.908-40.301c-30.768-19.711-30.768-51.668,0-71.379l62.908-40.3c7.692-4.928,20.163-12.917,27.855-17.844L1509.455,1362.758z",
    Center.SACRAL to "M1105.542,1585.162c-0.001,27.972-22.378,50.647-49.982,50.648l-47.721,0.001c-11.042,0.001-28.943,0.001-39.984,0l-47.721-0.001c-27.604-0.001-49.981-22.677-49.982-50.648l-0.001-48.356c-0.001-11.189-0.001-29.329,0-40.518l0.001-48.356c0.001-27.973,22.378-50.648,49.982-50.648l47.721-0.002c11.041,0,28.942,0,39.984,0l47.721,0.002c27.604,0,49.981,22.676,49.982,50.648l0.001,48.356c0.001,11.188,0.001,29.328,0,40.518L1105.542,1585.162z",
    Center.ROOT to "M1105.542,1903.162c-0.001,27.972-22.378,50.647-49.982,50.648l-47.721,0.001c-11.042,0.001-28.943,0.001-39.984,0l-47.721-0.001c-27.604-0.001-49.981-22.677-49.982-50.648l-0.001-48.356c-0.001-11.189-0.001-29.329,0-40.518l0.001-48.356c0.001-27.973,22.378-50.648,49.982-50.648l47.721-0.002c11.041,0,28.942,0,39.984,0l47.721,0.002c27.604,0,49.981,22.676,49.982,50.648l0.001,48.356c0.001,11.188,0.001,29.328,0,40.518L1105.542,1903.162z"
)

// ── Gate positions per center (from SVG translate values) ─────────────────

// Gate positions: SVG translate + circle cx=24,cy=24 offset = actual center
private const val G = 24f // gate circle offset within its group

val HEAD_GATES = listOf(
    GatePosition(64, 910f+G, 198f+G), GatePosition(61, 967f+G, 198f+G), GatePosition(63, 1023f+G, 198f+G)
)
val AJNA_GATES = listOf(
    GatePosition(47, 910f+G, 306f+G), GatePosition(24, 967f+G, 306f+G), GatePosition(4, 1023f+G, 306f+G),
    GatePosition(17, 916f+G, 415f+G), GatePosition(11, 1020f+G, 415f+G), GatePosition(43, 966f+G, 480f+G)
)
val THROAT_GATES = listOf(
    GatePosition(62, 910f+G, 610f+G), GatePosition(23, 967f+G, 610f+G), GatePosition(56, 1023f+G, 610f+G),
    GatePosition(16, 872f+G, 675f+G), GatePosition(35, 1061f+G, 675f+G),
    GatePosition(20, 872f+G, 733f+G), GatePosition(12, 1061f+G, 733f+G),
    GatePosition(45, 1061f+G, 786f+G),
    GatePosition(31, 910f+G, 816f+G), GatePosition(8, 967f+G, 816f+G), GatePosition(33, 1023f+G, 816f+G)
)
val G_GATES = listOf(
    GatePosition(7, 910f+G, 972f+G), GatePosition(1, 962f+G, 928f+G), GatePosition(13, 1020f+G, 972f+G),
    GatePosition(10, 844f+G, 1048f+G), GatePosition(25, 1082f+G, 1052f+G),
    GatePosition(15, 910f+G, 1123f+G), GatePosition(46, 1020f+G, 1120f+G),
    GatePosition(2, 962f+G, 1167f+G)
)
val HEART_GATES = listOf(
    GatePosition(21, 1258f+G, 1144f+G), GatePosition(51, 1223f+G, 1178f+G),
    GatePosition(26, 1162f+G, 1247f+G), GatePosition(40, 1319f+G, 1276f+G)
)
val SPLEEN_GATES = listOf(
    GatePosition(48, 418f+G, 1357f+G), GatePosition(57, 473f+G, 1387f+G),
    GatePosition(44, 534f+G, 1426f+G), GatePosition(50, 590f+G, 1474f+G),
    GatePosition(32, 535f+G, 1524f+G), GatePosition(28, 484f+G, 1556f+G), GatePosition(18, 430f+G, 1590f+G)
)
val SOLAR_PLEXUS_GATES = listOf(
    GatePosition(36, 1512f+G, 1356f+G), GatePosition(22, 1459f+G, 1385f+G),
    GatePosition(37, 1405f+G, 1421f+G), GatePosition(6, 1337f+G, 1474f+G),
    GatePosition(49, 1397f+G, 1524f+G), GatePosition(55, 1449f+G, 1556f+G), GatePosition(30, 1502f+G, 1590f+G)
)
val SACRAL_GATES = listOf(
    GatePosition(5, 910f+G, 1400f+G), GatePosition(14, 967f+G, 1400f+G), GatePosition(29, 1023f+G, 1400f+G),
    GatePosition(34, 872f+G, 1451f+G), GatePosition(59, 1061f+G, 1541f+G),
    GatePosition(27, 872f+G, 1541f+G),
    GatePosition(42, 910f+G, 1590f+G), GatePosition(3, 967f+G, 1590f+G), GatePosition(9, 1023f+G, 1590f+G)
)
val ROOT_GATES = listOf(
    GatePosition(53, 910f+G, 1717f+G), GatePosition(60, 967f+G, 1717f+G), GatePosition(52, 1023f+G, 1717f+G),
    GatePosition(54, 872f+G, 1765f+G), GatePosition(19, 1061f+G, 1765f+G),
    GatePosition(38, 872f+G, 1824f+G), GatePosition(39, 1061f+G, 1824f+G),
    GatePosition(58, 872f+G, 1882f+G), GatePosition(41, 1061f+G, 1882f+G)
)

/** All gate positions indexed by gate number */
val ALL_GATE_POSITIONS: Map<Int, GatePosition> by lazy {
    val all = HEAD_GATES + AJNA_GATES + THROAT_GATES + G_GATES + HEART_GATES +
            SPLEEN_GATES + SOLAR_PLEXUS_GATES + SACRAL_GATES + ROOT_GATES
    all.associateBy { it.gate }
}

/** Gates grouped by center */
val CENTER_GATE_POSITIONS: Map<Center, List<GatePosition>> = mapOf(
    Center.HEAD to HEAD_GATES, Center.AJNA to AJNA_GATES,
    Center.THROAT to THROAT_GATES, Center.G to G_GATES,
    Center.HEART to HEART_GATES, Center.SPLEEN to SPLEEN_GATES,
    Center.SOLAR_PLEXUS to SOLAR_PLEXUS_GATES, Center.SACRAL to SACRAL_GATES,
    Center.ROOT to ROOT_GATES
)

// ── Colors — flat light palette (traditional HD hues, modern shades) ─────

/** One distinct hue per center, running head-to-root like a spectrum. */
val DEFINED_CENTER_COLORS = mapOf(
    Center.HEAD         to Color(0xFFF59E0B),  // amber
    Center.AJNA         to Color(0xFF10B981),  // emerald
    Center.THROAT       to Color(0xFF1D4ED8),  // blue
    Center.G            to Color(0xFF7C3AED),  // violet
    Center.HEART        to Color(0xFFDC2626),  // red
    Center.SPLEEN       to Color(0xFF0F766E),  // teal
    Center.SOLAR_PLEXUS to Color(0xFFA21CAF),  // fuchsia
    Center.SACRAL       to Color(0xFFF97316),  // orange
    Center.ROOT         to Color(0xFFDB2777)   // pink
)

private val CENTER_TEXT_DARK = Color(0xFF1E293B)

/** Gate-number color that stays readable (4.5:1+) on top of a defined center's fill. */
fun centerTextColor(center: Center): Color {
    val fill = DEFINED_CENTER_COLORS[center] ?: return CENTER_TEXT_DARK
    return if (1.05f / (fill.luminance() + 0.05f) >= 4.5f) Color.White else CENTER_TEXT_DARK
}

val UNDEFINED_CENTER_COLOR = Color.White
val FIGURE_COLOR = Color(0xFFDDE3F8)                 // soft periwinkle silhouette
val BODYGRAPH_PANEL_COLOR = Color(0xFFF1F3FF)        // fallback panel tint
val BODYGRAPH_PANEL_BRUSH = Brush.verticalGradient(
    listOf(Color(0xFFEEF2FF), Color(0xFFFDF2F8))    // indigo mist → rose blush
)
val DESIGN_GATE_COLOR = Color(0xFFE11D48)            // rose — design / unconscious
val PERSONALITY_GATE_COLOR = Color(0xFF3730A3)       // deep indigo — personality / conscious
val CHANNEL_INACTIVE_COLOR = Color.White
val GATE_INACTIVE_TEXT = Color(0xFF64748B)   // slate-500: 4.5:1+ on white / panel (was 2.4:1)

// ── SVG viewport constants ────────────────────────────────────────────────

const val SVG_ORIGIN_X = 190f
const val SVG_ORIGIN_Y = 0f
const val SVG_WIDTH = 1600f
const val SVG_HEIGHT = 2000f

/** Gate circle radius in SVG coordinates */
const val GATE_CIRCLE_RADIUS = 24f
