
package com.example.bouwtje_lopen.features.Project.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bouwtje_lopen.Features.Project.CreateWoningDialog
import com.example.bouwtje_lopen.features.Project.data.ProjectApi
import com.example.bouwtje_lopen.domain.Building
import com.example.bouwtje_lopen.features.woning.data.WoningApi
import com.example.bouwtjelopen.ui.components.BuildingCard
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

@Composable
fun ProjectScreen(
    projectId: String,
    projectApi: ProjectApi,
    woningApi: WoningApi,
    onBuildingClick: (Building) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }

    var buildings by remember(projectId) {
        mutableStateOf(emptyList<Building>())
    }

    var isLoading by remember(projectId) {
        mutableStateOf(true)
    }

    var loadError by remember(projectId) {
        mutableStateOf<String?>(null)
    }

    var showCreateWoningDialog by remember {
        mutableStateOf(false)
    }

    val scope = rememberCoroutineScope()

    LaunchedEffect(projectId, projectApi) {
        isLoading = true
        loadError = null
        buildings = emptyList()

        try {
            buildings = projectApi.getBuildings(projectId)
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            loadError = exception.message ?: "Onbekende fout"
        } finally {
            isLoading = false
        }
    }

    val filteredBuildings = buildings.filter {
        it.name.contains(searchQuery, ignoreCase = true) ||
                it.address.contains(searchQuery, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Paginatitel
        Text(
            text = "Bouwplaats",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Woningen en appartementen",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Zoekveld
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            singleLine = true,
            label = {
                Text("Zoeken")
            },
            placeholder = {
                Text("Zoek woning of appartement")
            },
            shape = MaterialTheme.shapes.medium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Nieuwe woning toevoegen
        Button(
            onClick = {
                showCreateWoningDialog = true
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
                text = "+ Nieuwe woning toevoegen",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Overzicht woningen
        Text(
            text = "Woningen",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        when {
            isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator()

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Woningen laden...",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            loadError != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Woningen konden niet worden geladen.",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.error
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = loadError ?: "",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    TextButton(
                        onClick = {
                            scope.launch {
                                isLoading = true
                                loadError = null

                                try {
                                    buildings = projectApi.getBuildings(projectId)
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

            filteredBuildings.isEmpty() -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = if (searchQuery.isBlank()) {
                            "Nog geen woningen toegevoegd"
                        } else {
                            "Geen woningen gevonden"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (searchQuery.isBlank()) {
                            "Voeg een woning toe om te beginnen."
                        } else {
                            "Probeer een andere zoekterm."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = filteredBuildings,
                        key = { it.id }
                    ) { building ->
                        BuildingCard(
                            building = building,
                            onClick = {
                                onBuildingClick(building)
                            }
                        )
                    }
                }
            }
        }

        // Dialoog voor nieuwe woning
        if (showCreateWoningDialog) {
            CreateWoningDialog(
                onDismiss = {
                    showCreateWoningDialog = false
                },
                projectId,
                onCreateWoning = { building ->
                    scope.launch {
                        try {
                            woningApi.addWoning(building)

                            buildings = projectApi.getBuildings(projectId)
                            showCreateWoningDialog = false

                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: Exception) {
                            loadError = e.message ?: "Woning toevoegen mislukt"
                        }
                    }
                }
            )
        }
    }
}
