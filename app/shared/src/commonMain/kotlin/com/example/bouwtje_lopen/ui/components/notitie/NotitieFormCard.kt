
package com.example.bouwtje_lopen.ui.components.notitie

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bouwtje_lopen.Features.notitie.data.CreateNotitieDTO
import com.example.bouwtje_lopen.domain.Urgentie
import io.github.ismoy.imagepickerkmp.extensions.loadBase64
import io.github.ismoy.imagepickerkmp.picker.ImagePickerResult
import io.github.ismoy.imagepickerkmp.picker.rememberImagePickerKMP
import io.github.ismoy.imagepickerkmp.extensions.loadPainter

@Composable
fun NotitieFormCard(
    woningId: String,
    onCreateNotitie: (CreateNotitieDTO) -> Unit,
    modifier: Modifier = Modifier
) {
    var titel by remember { mutableStateOf("") }
    var urgentie by remember { mutableStateOf(Urgentie.GEEN) }
    var tekst by remember { mutableStateOf("") }
    var typeDropdownExpanded by remember { mutableStateOf(false) }
    var photoError by remember { mutableStateOf<String?>(null) }

    // Camera picker
    val picker = rememberImagePickerKMP()

    fun urgentieLabel(type: Urgentie): String {
        return when (type) {
            Urgentie.GEEN -> "Geen"
            Urgentie.LAAG -> "Laag"
            Urgentie.MIDDEL -> "Middel"
            Urgentie.HOOG -> "Hoog"
        }
    }

    val canSubmit = titel.isNotBlank() && tekst.isNotBlank()

    Card(
        modifier = modifier.fillMaxWidth(),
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Nieuwe notitie",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "Leg werkzaamheden, bijzonderheden of aandachtspunten vast.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Notitietitel
            OutlinedTextField(
                value = titel,
                onValueChange = { titel = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp),
                label = { Text("Titel") },
                placeholder = {
                    Text("Bijvoorbeeld: Lekkage badkamer")
                },
                singleLine = true,
                shape = MaterialTheme.shapes.medium
            )

            // Urgentiekeuze
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Urgentie",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = urgentieLabel(urgentie),
                        onValueChange = {},
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 56.dp),
                        label = { Text("Selecteer urgentie") },
                        readOnly = true,
                        trailingIcon = { Text("▼") },
                        shape = MaterialTheme.shapes.medium
                    )

                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .clickable {
                                typeDropdownExpanded = true
                            }
                    )

                    DropdownMenu(
                        expanded = typeDropdownExpanded,
                        onDismissRequest = {
                            typeDropdownExpanded = false
                        }
                    ) {
                        Urgentie.entries.forEach { type ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = urgentieLabel(type),
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                },
                                onClick = {
                                    urgentie = type
                                    typeDropdownExpanded = false
                                }
                            )
                        }
                    }
                }
            }

            // Notitietekst
            OutlinedTextField(
                value = tekst,
                onValueChange = { tekst = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 140.dp),
                label = { Text("Notitie") },
                placeholder = {
                    Text("Beschrijf wat er is gebeurd of wat er moet gebeuren...")
                },
                minLines = 4,
                shape = MaterialTheme.shapes.medium
            )

            // Foto maken met camera
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Foto toevoegen",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Button(
                    onClick = {
                        photoError = null
                        picker.launchCamera()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 56.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text("Foto maken")
                }

                when (val result = picker.result) {
                    is ImagePickerResult.Success -> {
                        val photo = result.photos.firstOrNull()

                        if (photo != null) {
                            val painter = remember(photo) {
                                photo.loadPainter()
                            }

                            painter?.let {
                                Image(
                                    painter = it,
                                    contentDescription = "Foto van de notitie",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 180.dp)
                                )
                            }

                            TextButton(
                                onClick = {
                                    picker.reset()
                                    photoError = null
                                }
                            ) {
                                Text("Foto verwijderen")
                            }
                        }
                    }

                    is ImagePickerResult.Loading -> {
                        CircularProgressIndicator()
                    }

                    is ImagePickerResult.Error -> {
                        Text(
                            text = result.exception.message
                                ?: "Er is iets misgegaan bij het maken van de foto.",
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    is ImagePickerResult.Dismissed -> {
                        Text(
                            text = "Geen foto gemaakt.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    is ImagePickerResult.Idle -> Unit
                }

                photoError?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            // Opslaan
            Button(
                onClick = {
                    val photo = (picker.result as? ImagePickerResult.Success)?.first
                    val photoBase64 = photo?.let {
                        try {
                            it.loadBase64()
                        } catch (exception: Exception) {
                            photoError = exception.message
                                ?: "De gemaakte foto kon niet worden gelezen."
                            null
                        }
                    }

                    if (photo != null && photoBase64.isNullOrBlank()) {
                        if (photoError == null) {
                            photoError = "De gemaakte foto kon niet worden gelezen."
                        }
                    } else {
                        photoError = null
                        onCreateNotitie(
                            CreateNotitieDTO(
                                titel = titel.trim(),
                                tekst = tekst.trim(),
                                urgentie = urgentie,
                                woningId = woningId,
                                fotoBase64 = photoBase64
                            )
                        )
                    }
                },
                enabled = canSubmit && picker.result !is ImagePickerResult.Loading,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp),
                shape = MaterialTheme.shapes.medium,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(
                    text = "Notitie toevoegen",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
