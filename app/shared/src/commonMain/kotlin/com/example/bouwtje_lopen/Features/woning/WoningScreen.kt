
package com.example.bouwtje_lopen.features.woning

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bouwtje_lopen.Features.notitie.data.NotitieApi
import com.example.bouwtje_lopen.domain.Notitie
import com.example.bouwtje_lopen.domain.Building
import com.example.bouwtje_lopen.domain.BuildingType
import com.example.bouwtje_lopen.features.woning.data.WoningApi
import com.example.bouwtje_lopen.ui.components.notitie.NotitieCard
import com.example.bouwtje_lopen.ui.components.notitie.NotitieFormCard
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

@Composable
fun WoningScreen(
    woningId: String,
    woningApi: WoningApi,
    notitieApi: NotitieApi
) {
    var isLoading by remember(woningId) {
        mutableStateOf(true)
    }

    var loadError by remember(woningId) {
        mutableStateOf<String?>(null)
    }

    var showNotitieForm by remember {
        mutableStateOf(false)
    }

    var isSubmitting by remember {
        mutableStateOf(false)
    }

    var submitError by remember {
        mutableStateOf<String?>(null)
    }

    val scope = rememberCoroutineScope()

    var woning by remember(woningId) {
        mutableStateOf(
            Building(
                id = "",
                name = "naam",
                address = "adres",
                type = BuildingType.HUIS,
                hasLogbook = false,
                projectID = ""
            )
        )
    }

    var notites by remember(woningId) {
        mutableStateOf(emptyList<Notitie>())
    }

    LaunchedEffect(woningId, woningApi, notitieApi) {
        isLoading = true
        loadError = null
        notites = emptyList()

        try {
            woning = woningApi.getBuilding(woningId)
            notites = notitieApi.getNotities(woningId)
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            loadError = exception.message ?: "Onbekende fout"
        } finally {
            isLoading = false
        }
    }

    // Main scrollable screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        when {
            isLoading -> {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Woning laden...",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            loadError != null -> {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Woning kon niet worden geladen.",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.error
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = loadError ?: "",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    TextButton(
                        onClick = {
                            scope.launch {
                                isLoading = true
                                loadError = null

                                try {
                                    woning = woningApi.getBuilding(woningId)
                                    notites = notitieApi.getNotities(woningId)
                                } catch (e: CancellationException) {
                                    throw e
                                } catch (e: Exception) {
                                    loadError = e.message ?: "Onbekende fout"
                                } finally {
                                    isLoading = false
                                }
                            }
                        }
                    ) {
                        Text("Opnieuw proberen")
                    }
                }
            }

            else -> {
                // Woninginformatie
                Text(
                    text = woning.name,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = woning.address,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Bouwlogboek
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Bouwlogboek",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "${notites.size} notities",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Nieuwe notitie knop
                Button(
                    onClick = {
                        showNotitieForm = !showNotitieForm
                        submitError = null
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = MaterialTheme.shapes.medium,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Text(
                        text = if (showNotitieForm) {
                            "Annuleren"
                        } else {
                            "+ Nieuwe notitie"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Notitieformulier
                if (showNotitieForm) {
                    NotitieFormCard(
                        woningId = woningId,
                        onCreateNotitie = { dto ->
                            if (!isSubmitting) {
                                scope.launch {
                                    isSubmitting = true
                                    submitError = null

                                    try {
                                        notitieApi.addNotitie(dto)
                                        notites = notitieApi.getNotities(woningId)
                                        showNotitieForm = false
                                    } catch (exception: CancellationException) {
                                        throw exception
                                    } catch (exception: Exception) {
                                        submitError = exception.message
                                            ?: "Notitie toevoegen mislukt"
                                    } finally {
                                        isSubmitting = false
                                    }
                                }
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                }

                // Foutmelding bij opslaan
                submitError?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Opslaan-indicator
                if (isSubmitting) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator()

                        Spacer(modifier = Modifier.padding(horizontal = 8.dp))

                        Text("Notitie opslaan...")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Notitieoverzicht
                if (notites.isEmpty() && !showNotitieForm) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Nog geen notities",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Voeg een notitie toe aan het bouwlogboek.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        notites.forEach { notitie ->
                            NotitieCard(notitie)
                        }
                    }
                }
            }
        }
    }
}
