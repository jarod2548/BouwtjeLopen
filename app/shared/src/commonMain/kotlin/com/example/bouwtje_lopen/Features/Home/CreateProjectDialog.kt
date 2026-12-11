
package com.example.bouwtjelopen.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bouwtje_lopen.Features.Project.data.CreateProjectDTO

@Composable
fun CreateProjectDialog(
    onDismiss: () -> Unit,
    onCreateProject: (CreateProjectDTO) -> Unit
) {
    var projectName by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text(
                text = "Nieuw project",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        },

        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Vul de naam van het project in.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                OutlinedTextField(
                    value = projectName,
                    onValueChange = { projectName = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 56.dp),
                    label = {
                        Text("Projectnaam")
                    },
                    placeholder = {
                        Text("Bijvoorbeeld: Renovatie woning")
                    },
                    singleLine = true,
                    shape = MaterialTheme.shapes.medium
                )
            }
        },

        confirmButton = {
            Button(
                onClick = {
                    val project = CreateProjectDTO(
                        name = projectName.trim()
                    )
                    onCreateProject(project)
                },
                enabled = projectName.isNotBlank(),
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                Text(
                    text = "Aanmaken",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        },

        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                Text(
                    text = "Annuleren",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        },

        shape = MaterialTheme.shapes.large,
        containerColor = MaterialTheme.colorScheme.surface
    )
}
