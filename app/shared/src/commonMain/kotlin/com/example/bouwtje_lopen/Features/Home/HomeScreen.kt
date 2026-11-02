
package com.example.bouwtjelopen.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bouwtje_lopen.features.Project.data.ProjectApi
import com.example.bouwtje_lopen.ui.theme.FieldDimensions
import com.example.bouwtje_lopen.ui.theme.FieldColors
import androidx.compose.foundation.layout.heightIn
import com.example.bouwtjelopen.domain.Project
import com.example.bouwtjelopen.ui.components.ProjectCard
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

@Composable
fun HomeScreen(
    projectApi: ProjectApi,
    onProjectClick: (Project) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }

    var showCreateProjectDialog by remember {
        mutableStateOf(false)
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    val scope = rememberCoroutineScope()

    var errorMessage by remember {
        mutableStateOf<String?>(null)
    }

    var projects by remember {
        mutableStateOf<List<Project>>(emptyList())
    }

    // Load projects
    LaunchedEffect(projectApi) {
        try {
            isLoading = true
            errorMessage = null

            projects = projectApi.getProjects()

        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            errorMessage = "Kon projecten niet ophalen."
        } finally {
            isLoading = false
        }
    }

    // Search filtering
    val filteredProjects = projects.filter {
        it.name.contains(searchQuery, ignoreCase = true) ||
                it.id.contains(searchQuery, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(FieldDimensions.ScreenPadding)
    ) {

        // Header
        Text(
            text = "Bouwplaats",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(
            modifier = Modifier.height(FieldDimensions.ExtraSmall)
        )

        Text(
            text = "Beheer je bouwprojecten",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(
            modifier = Modifier.height(FieldDimensions.Large)
        )

        // Search field
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = FieldDimensions.InputHeight),
            singleLine = true,
            placeholder = {
                Text("Zoek op projectnaam of ID")
            },
            shape = MaterialTheme.shapes.medium
        )

        Spacer(
            modifier = Modifier.height(FieldDimensions.Large)
        )

        // Project section header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Mijn projecten",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "${filteredProjects.size} projecten",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(
            modifier = Modifier.height(FieldDimensions.Medium)
        )

        // Create project button
        Button(
            onClick = {
                showCreateProjectDialog = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = FieldDimensions.PrimaryButtonHeight),
            shape = MaterialTheme.shapes.medium
        ) {
            Text(
                text = "+ Nieuw project",
                style = MaterialTheme.typography.labelLarge
            )
        }

        Spacer(
            modifier = Modifier.height(FieldDimensions.Medium)
        )

        // Project list / loading / errors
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

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Projecten laden...",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            errorMessage != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = errorMessage ?: "Er is iets misgegaan.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            filteredProjects.isEmpty() -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = if (searchQuery.isNotBlank()) {
                            "Geen projecten gevonden."
                        } else {
                            "Er zijn nog geen projecten."
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Maak een nieuw project aan om te beginnen.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(
                        FieldDimensions.Medium
                    )
                ) {
                    items(
                        items = filteredProjects,
                        key = { it.id }
                    ) { project ->
                        ProjectCard(
                            project = project,
                            onClick = {
                                onProjectClick(project)
                            }
                        )
                    }
                }
            }
        }
    }

    // Create project dialog
    if (showCreateProjectDialog) {
        CreateProjectDialog(
            onDismiss = {
                showCreateProjectDialog = false
            },
            onCreateProject = { project ->
                scope.launch {
                    try {
                        projectApi.addProject(project)

                        projects = projectApi.getProjects()

                        errorMessage = null
                        showCreateProjectDialog = false

                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        errorMessage = "Project aanmaken is mislukt."
                    }
                }
            }
        )
    }
}
