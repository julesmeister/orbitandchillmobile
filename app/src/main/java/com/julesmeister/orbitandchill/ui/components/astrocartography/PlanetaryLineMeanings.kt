package com.julesmeister.orbitandchill.ui.components.astrocartography

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.PlanetColors
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Planetary Line Meanings Section - Reference guide for astrocartography
 * Shows what each planetary line and line type means
 */
@Composable
fun PlanetaryLineMeaningsSection() {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Planetary Line Meanings",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        // Line type meanings
        LineTypeMeaningCard("MC (Career Line)", "Places where your career and public reputation shine. You'll feel professionally energized, recognized for achievements, and opportunities for advancement flow naturally")
        LineTypeMeaningCard("IC (Home Line)", "Places where you feel deeply grounded and secure. Great for family life, building roots, and finding emotional peace. You'll retreat here to recharge")
        LineTypeMeaningCard("AC (Self Line)", "Places where you feel most like your authentic self. Your personality shines, confidence flows, and you naturally attract attention and respect")
        LineTypeMeaningCard("DC (Relationship Line)", "Places where you connect deeply with others. Partnerships thrive, relationships feel meaningful, and you'll find your people")

        Spacer(modifier = Modifier.height(8.dp))

        // Planet meanings - what it's like to live there
        Text(
            text = "Living on Planetary Lines",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        PlanetMeaningCard("Sun", "You'll feel energized, confident, and recognized. Success comes more easily, leadership roles feel natural, and your vitality is high")
        PlanetMeaningCard("Moon", "You'll feel emotionally nourished and intuitively guided. Home life is peaceful, relationships feel nurturing, and you trust your feelings")
        PlanetMeaningCard("Mercury", "Your mind is sharp and communication flows. Great for learning, writing, business, and intellectual pursuits. Ideas come easily")
        PlanetMeaningCard("Venus", "Beauty, love, and harmony surround you. Relationships feel blessed, artistic creativity flows, and life feels more pleasurable")
        PlanetMeaningCard("Mars", "You'll feel driven, active, and ambitious. Energy is high, initiative comes naturally, and you're motivated to take action and achieve")
        PlanetMeaningCard("Jupiter", "Luck, growth, and expansion find you. Opportunities appear, life feels abundant, and optimism is your natural state")
        PlanetMeaningCard("Saturn", "You'll build lasting foundations. Discipline feels natural, long-term goals succeed, and you master challenges through patience and structure")
        PlanetMeaningCard("Uranus", "Life is exciting and unconventional. Innovation flows, you embrace change, and breakthrough insights come naturally. Freedom is essential")
        PlanetMeaningCard("Neptune", "Dreams and intuition guide you. Creativity flows, spiritual insights deepen, and life feels more magical and inspired")
        PlanetMeaningCard("Pluto", "Deep transformation and empowerment occur. You face and overcome challenges, emerge stronger, and access hidden power within yourself")
    }
}

@Composable
private fun LineTypeMeaningCard(title: String, description: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = OrbitCardBg
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun PlanetMeaningCard(planet: String, description: String) {
    val color = PlanetColors.getColor(planet)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(color, CircleShape)
        )
        Text(
            text = planet,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = color,
            modifier = Modifier.width(70.dp)
        )
        Text(
            text = description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
