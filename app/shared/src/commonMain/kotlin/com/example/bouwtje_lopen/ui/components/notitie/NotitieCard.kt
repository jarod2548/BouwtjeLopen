
package com.example.bouwtje_lopen.ui.components.notitie

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bouwtje_lopen.domain.Notitie
import com.example.bouwtje_lopen.domain.Urgentie

@Composable
fun NotitieCard(
    notitie: Notitie
) {
    val urgentieLabel = when (notitie.Urgentie) {
        Urgentie.GEEN -> "Geen urgentie"
        Urgentie.LAAG -> "Lage urgentie"
        Urgentie.MIDDEL -> "Gemiddelde urgentie"
        Urgentie.HOOG -> "Hoge urgentie"
    }

    val urgentieBackground = when (notitie.Urgentie) {
        Urgentie.GEEN -> MaterialTheme.colorScheme.surfaceVariant
        Urgentie.LAAG -> MaterialTheme.colorScheme.secondaryContainer
        Urgentie.MIDDEL -> MaterialTheme.colorScheme.tertiaryContainer
        Urgentie.HOOG -> MaterialTheme.colorScheme.errorContainer
    }

    val urgentieTextColor = when (notitie.Urgentie) {
        Urgentie.GEEN -> MaterialTheme.colorScheme.onSurfaceVariant
        Urgentie.LAAG -> MaterialTheme.colorScheme.onSecondaryContainer
        Urgentie.MIDDEL -> MaterialTheme.colorScheme.onTertiaryContainer
        Urgentie.HOOG -> MaterialTheme.colorScheme.onErrorContainer
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Titel en urgentie
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = notitie.titel,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.padding(horizontal = 4.dp))

                Text(
                    text = urgentieLabel,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(urgentieBackground)
                        .padding(
                            horizontal = 10.dp,
                            vertical = 8.dp
                        ),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = urgentieTextColor
                )
            }

            // Notitietekst
            Text(
                text = notitie.tekst,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = MaterialTheme.typography.bodyLarge.lineHeight
            )
        }
    }
}
