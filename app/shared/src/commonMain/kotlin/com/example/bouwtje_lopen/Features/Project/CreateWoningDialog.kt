package com.example.bouwtje_lopen.Features.Project

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bouwtje_lopen.Features.woning.data.CreateBuildingDTO
import com.example.bouwtje_lopen.Navigation
import com.example.bouwtje_lopen.domain.Building
import com.example.bouwtje_lopen.domain.BuildingType
import com.example.bouwtjelopen.domain.Project

@Composable
fun CreateWoningDialog(
    onDismiss: () -> Unit,
    projectID: String,
    onCreateWoning: (CreateBuildingDTO) -> Unit
) {
    var buildingName by remember { mutableStateOf("") }
    var buildingAddress by remember { mutableStateOf("") }
    var buildingType by remember {
        mutableStateOf(BuildingType.HUIS)
    }
    var typeDropdownExpanded by remember {
        mutableStateOf(false)
    }

    val buildingTypes = BuildingType.entries

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nieuwe woning") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = buildingName,
                    onValueChange = { buildingName = it },
                    label = { Text("Woningnaam") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = buildingAddress,
                    onValueChange = { buildingAddress = it },
                    label = { Text("Adres") },
                    singleLine = true
                )

                Box {
                    OutlinedTextField(
                        value = when (buildingType) {
                            BuildingType.APPARTEMENT -> "Appartement"
                            BuildingType.HUIS -> "Huis"
                        },
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Type woning") },
                        trailingIcon = {
                            TextButton(
                                onClick = {
                                    typeDropdownExpanded = true
                                }
                            ) {
                                Text("▼")
                            }
                        },
                        modifier = Modifier.clickable {
                            typeDropdownExpanded = true
                        }
                    )

                    DropdownMenu(
                        expanded = typeDropdownExpanded,
                        onDismissRequest = {
                            typeDropdownExpanded = false
                        }
                    ) {
                        BuildingType.entries.forEach { type ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        when (type) {
                                            BuildingType.APPARTEMENT -> "Appartement"
                                            BuildingType.HUIS -> "Huis"
                                        }
                                    )
                                },
                                onClick = {
                                    buildingType = type
                                    typeDropdownExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val woning = CreateBuildingDTO(
                        naam = buildingName.trim(),
                        adres = buildingAddress.trim(),
                        type = buildingType,
                        projectId = projectID
                    )
                    onCreateWoning(woning)
                },
                enabled = buildingName.isNotBlank()
            ) {
                Text("Aanmaken")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Annuleren")
            }
        }
    )
}
