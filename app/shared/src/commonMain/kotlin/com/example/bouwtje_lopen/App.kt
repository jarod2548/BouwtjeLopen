package com.example.bouwtje_lopen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.bouwtje_lopen.Features.notitie.data.NotitieApi
import com.example.bouwtje_lopen.features.Project.data.ProjectApi
import com.example.bouwtje_lopen.features.Project.view.ProjectScreen
import com.example.bouwtje_lopen.features.woning.WoningScreen
import com.example.bouwtje_lopen.features.woning.data.WoningApi
import com.example.bouwtje_lopen.ui.theme.FieldTheme
import com.example.bouwtjelopen.screens.HomeScreen

import com.example.bouwtjelopen.ui.components.Topbar

@Composable
@Preview
fun App() {
    FieldTheme {
        val navController = rememberNavController()
        val httpClient = remember { createHttpClient() }
        val projectApi = remember(httpClient) { ProjectApi(httpClient) }
        val woningApi = remember(httpClient){ WoningApi(httpClient) }
        val notitieApi = remember(httpClient){ NotitieApi(httpClient) }

        DisposableEffect(httpClient) {
            onDispose { httpClient.close() }
        }

        Scaffold(
            topBar = {
                Topbar()
            },
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->

            NavHost(
                navController = navController,
                startDestination = Navigation.Home,
                modifier = Modifier.padding(innerPadding)
            ) {

                composable<Navigation.Home> {
                    HomeScreen(
                        projectApi = projectApi,
                        onProjectClick = { project ->
                            navController.navigate(
                                Navigation.Project(
                                    id = project.id
                                )
                            )
                        }
                    )
                }

                composable<Navigation.Project> { backStackEntry ->

                    val project = backStackEntry.toRoute<Navigation.Project>()

                    ProjectScreen(
                        projectId = project.id,
                        projectApi = projectApi,
                        woningApi = woningApi,
                        onBuildingClick = { building ->
                            navController.navigate(
                                Navigation.Woning(
                                    id = building.id
                                )
                            )
                        }
                    )
                }

                composable<Navigation.Woning> { backStackEntry ->
                    val woning = backStackEntry.toRoute<Navigation.Woning>()

                    WoningScreen(
                        woningId = woning.id,
                        woningApi = woningApi,
                        notitieApi = notitieApi
                    )
                }
            }
        }
    }

}