@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.screens.qimen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.OrbitBadgeRow
import androidx.compose.material.icons.filled.Star

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainPalaceInfoScreen(
    onNavigateBack: () -> Unit
) {
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Understanding the Main Palace",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            IntroWithBadges()
            WhatIsQimenCard()
            YangYinDunCard()
            JuNumberCard()
            SolarTermsCard()
            SanYuanCard()
            ZhiFuZhiShiCard()
            HowToReadMainPalaceCard()
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun IntroWithBadges() {
    com.julesmeister.orbitandchill.ui.components.common.InfoIntroCard(
        title = "How to Read This",
        description = "The Main Palace card shows your Qimen Dunjia chart's core configuration. Each element represents a layer of cosmic energy at your birth moment:"
    ) {
        Text(
            text = "Chart Elements",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold
        )
        OrbitBadgeRow {
            DirectionBadge("阳遁 Yang Dun", Color(0xFF3B82F6))
            DirectionBadge("阴遁 Yin Dun", Color(0xFF8B5CF6))
            DirectionBadge("局 Ju", Color(0xFF10B981))
            DirectionBadge("值符 Chief", Color(0xFFD97706))
            DirectionBadge("值使 Door", Color(0xFFEF4444))
        }
    }
}

@Composable
private fun DirectionBadge(text: String, color: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(color.copy(alpha = 0.15f))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = color
        )
    }
}

@Composable
private fun WhatIsQimenCard() {
    com.julesmeister.orbitandchill.ui.components.common.InfoDetailCard(
        title = "What Is Qimen Dunjia?",
        subtitle = "奇门遁甲 - Ancient Chinese Strategic Divination",
        positionLabel = "QMDJ",
        headerBadges = {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                OrbitBadgeRow {
                    DirectionBadge("3000+ years old", Color(0xFF6366F1))
                }
            }
        },
        sections = {
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.Psychology,
                title = "Origins",
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "Qimen Dunjia was developed over 3,000 years ago during the Yellow Emperor's reign. Legend says the Mysterious Lady of the Nine Heavens (九天玄女) transmitted this system to help defeat the rebel Chi You. It was used by famous strategists like Zhuge Liang and Liu Bowen for military planning and statecraft.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.GridOn,
                title = "The Nine Palace Grid",
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "Qimen uses a 3×3 magic square (洛书 Luoshu) where each palace represents a direction, element, and life area. Four layers of energy rotate through these palaces: Nine Stars (天盘 Heaven Plate), Eight Doors (人盘 Human Plate), Eight Deities (神盘 Spirit Plate), and the fixed Earth Plate (地盘).",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.AutoAwesome,
                title = "Modern Applications",
                color = Color(0xFF6366F1)
            ) {
                Text(
                    text = "Today Qimen is used for business strategy, investment timing, relationship compatibility, career decisions, and personal growth. The chart shows which directions and times are most favorable for specific activities.",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    )
}

@Composable
private fun YangYinDunCard() {
    com.julesmeister.orbitandchill.ui.components.common.InfoDetailCard(
        title = "阳遁 / 阴遁 - Yang Dun & Yin Dun",
        subtitle = "The Two Cosmic Modes",
        positionLabel = "Dun",
        headerBadges = {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                OrbitBadgeRow {
                    DirectionBadge("阳 = Expanding", Color(0xFF3B82F6))
                    DirectionBadge("阴 = Contracting", Color(0xFF8B5CF6))
                }
            }
        },
        sections = {
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.AutoMirrored.Filled.TrendingUp,
                title = "阳遁 Yang Dun (Winter Solstice → Summer Solstice)",
                color = Color(0xFF3B82F6)
            ) {
                Text(
                    text = "Yang Dun is active from 冬至 (Winter Solstice, ~Dec 21) through 芒种 (Grain in Ear, ~Jun 5). During this period, Yang energy grows — days lengthen, nature expands. Energy flows forward (顺布), and the chart rotates clockwise. This is a time of growth, action, and outward expression.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.CompassCalibration,
                title = "阴遁 Yin Dun (Summer Solstice → Winter Solstice)",
                color = Color(0xFF8B5CF6)
            ) {
                Text(
                    text = "Yin Dun is active from 夏至 (Summer Solstice, ~Jun 21) through 大雪 (Heavy Snow, ~Dec 7). During this period, Yin energy grows — days shorten, nature contracts. Energy flows backward (逆布), and the chart rotates counter-clockwise. This is a time of reflection, consolidation, and inner work.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.CheckCircle,
                title = "Why It Matters",
                color = Color(0xFF22C55E)
            ) {
                Text(
                    text = "Yang Dun favors starting new projects, expansion, and visible action. Yin Dun favors planning, research, and behind-the-scenes work. Your birth chart's Dun type shows your natural energy rhythm — whether you thrive in expanding or contracting cycles.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    )
}

@Composable
private fun JuNumberCard() {
    com.julesmeister.orbitandchill.ui.components.common.InfoDetailCard(
        title = "局数 - Ju Number (1-9)",
        subtitle = "The Energy Configuration Index",
        positionLabel = "Ju",
        headerBadges = {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                OrbitBadgeRow {
                    DirectionBadge("1-9 configurations", Color(0xFF10B981))
                }
            }
        },
        sections = {
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.Psychology,
                title = "What Is Ju?",
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "The Ju number (局) determines which of the 1,080 possible Qimen configurations is active. It's calculated from your birth date's solar term (节气) and the 三元 (Three Cycles) system. Each Ju number creates a unique arrangement of stars, doors, and deities across the nine palaces.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.AutoMirrored.Filled.TrendingUp,
                title = "How It's Calculated",
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "Each solar term has 3 Ju numbers assigned (上元/中元/下元 - Upper/Middle/Lower Cycle). The day's Ganzhi (干支) determines which cycle applies. For example, 冬至 (Winter Solstice) has Ju 1, 7, 4 — if your day falls in 上元, the chart is 阳遁1局.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.AutoAwesome,
                title = "Your Ju Number",
                color = Color(0xFF6366F1)
            ) {
                Text(
                    text = "Your birth Ju number reveals your core energetic blueprint. Different Ju numbers emphasize different life areas — some favor wealth (生门), others career (开门), relationships (六合), or spiritual growth (天心). Check which door and star are strongest in your chart.",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    )
}

@Composable
private fun SolarTermsCard() {
    com.julesmeister.orbitandchill.ui.components.common.InfoDetailCard(
        title = "节气 - Solar Terms",
        subtitle = "24 Seasonal Energy Shifts",
        positionLabel = "JQ",
        headerBadges = {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                OrbitBadgeRow {
                    DirectionBadge("Astronomical precision", Color(0xFF059669))
                }
            }
        },
        sections = {
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.Explore,
                title = "What Are Solar Terms?",
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "The 24 solar terms (节气) divide the year based on the sun's position, not calendar months. Each term marks a shift in cosmic energy. Qimen uses these precise astronomical moments — calculated to the minute — to determine which energy pattern governs your chart.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.AutoMirrored.Filled.TrendingUp,
                title = "The 12 Yang Terms vs 12 Yin Terms",
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "Yang Dun terms: 冬至→小寒→大寒→立春→雨水→惊蛰→春分→清明→谷雨→立夏→小满→芒种\nYin Dun terms: 夏至→小暑→大暑→立秋→处暑→白露→秋分→寒露→霜降→立冬→小雪→大雪",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.AutoAwesome,
                title = "Your Birth Season",
                color = Color(0xFF6366F1)
            ) {
                Text(
                    text = "The solar term at your birth sets the foundation of your chart's energy. Spring births (立春-谷雨) carry growth energy, summer births (立夏-大暑) carry peak expression, autumn births (立秋-霜降) carry harvest energy, and winter births (立冬-大寒) carry storage and planning energy.",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    )
}

@Composable
private fun SanYuanCard() {
    com.julesmeister.orbitandchill.ui.components.common.InfoDetailCard(
        title = "三元 - Three Cycles",
        subtitle = "Upper, Middle & Lower Yuan",
        positionLabel = "SY",
        headerBadges = {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                OrbitBadgeRow {
                    DirectionBadge("上元 Upper", Color(0xFF3B82F6))
                    DirectionBadge("中元 Middle", Color(0xFFD97706))
                    DirectionBadge("下元 Lower", Color(0xFF8B5CF6))
                }
            }
        },
        sections = {
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.Psychology,
                title = "What Is San Yuan?",
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "The 60-day Ganzhi cycle is divided into three 20-day periods called 三元 (San Yuan). Each solar term has 3 different Ju numbers — one for each Yuan. Your birth day's Ganzhi determines which Yuan applies, selecting the correct Ju number from the solar term's set.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.AutoMirrored.Filled.TrendingUp,
                title = "How to Determine Your Yuan",
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = "上元 (Upper): Days starting with 甲子, 甲午, 己卯, 己酉 and their following days\n中元 (Middle): Days starting with 甲寅, 甲申, 己巳, 己亥 and their following days\n下元 (Lower): Days starting with 甲辰, 甲戌, 己丑, 己未 and their following days",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.AutoAwesome,
                title = "Your Cycle",
                color = Color(0xFF6366F1)
            ) {
                Text(
                    text = "Your San Yuan reveals which phase of the cosmic cycle you were born into. Upper Cycle births tend toward beginnings and initiative, Middle Cycle births toward development and refinement, and Lower Cycle births toward completion and transformation.",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    )
}

@Composable
private fun ZhiFuZhiShiCard() {
    com.julesmeister.orbitandchill.ui.components.common.InfoDetailCard(
        title = "值符 & 值使 - Chief Star & Chief Door",
        subtitle = "The Commanders of Your Chart",
        positionLabel = "ZF",
        headerBadges = {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                OrbitBadgeRow {
                    DirectionBadge("值符 Commander", Color(0xFFD97706))
                    DirectionBadge("值使 Executor", Color(0xFFEF4444))
                }
            }
        },
        sections = {
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.Star,
                title = "值符 Zhi Fu (Chief Star)",
                color = Color(0xFFD97706)
            ) {
                Text(
                    text = "The Chief Star is the commander of the Heaven Plate. It's determined by the hour's Ganzhi and represents the dominant celestial influence at your birth. The Chief Star leads the rotation of all nine stars and carries the strongest energy in your chart. Wherever it lands, that palace becomes the focal point of cosmic attention.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.CompassCalibration,
                title = "值使 Zhi Shi (Chief Door)",
                color = Color(0xFFEF4444)
            ) {
                Text(
                    text = "The Chief Door is the executor of the Human Plate. It's paired with the Chief Star and determines how cosmic energy manifests in practical, earthly terms. While the Chief Star represents the 'what' (the energy type), the Chief Door represents the 'how' (the method of expression).",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            com.julesmeister.orbitandchill.ui.components.common.InfoSection(
                icon = Icons.Default.AutoAwesome,
                title = "Your Commanders",
                color = Color(0xFF6366F1)
            ) {
                Text(
                    text = "Your Chief Star and Chief Door are the most important elements in your chart. They reveal your natural leadership style, decision-making approach, and the type of energy you project. Favorable Chief combinations (like 天辅 + 杜门) indicate scholarly, strategic energy, while others (like 天心 + 开门) indicate healing, opening energy.",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    )
}

@Composable
private fun HowToReadMainPalaceCard() {
    com.julesmeister.orbitandchill.ui.components.common.InfoGuideCard(
        title = "How to Read Your Main Palace",
        bulletPoints = listOf(
            "阳遁/阴遁 tells you whether your chart energy flows forward (expanding) or backward (contracting)",
            "局数 (1-9) identifies which of 1,080 possible configurations governs your birth moment",
            "节气 shows the seasonal energy pattern — this is the foundation of your chart's character",
            "三元 reveals which phase of the cosmic cycle you were born into",
            "值符 (Chief Star) is the dominant celestial influence — the 'commander' of your chart",
            "值使 (Chief Door) shows how that energy manifests practically — the 'executor'",
            "时干支 (Hour Pillar) anchors the chart to the specific 2-hour window of your birth"
        )
    )
}
