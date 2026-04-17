package com.custompcset.finebuilder.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.custompcset.finebuilder.ui.theme.screen.BuildDetailsScreen
import com.custompcset.finebuilder.ui.theme.screen.CreateBuildScreen
import com.custompcset.finebuilder.ui.theme.screen.HomeScreen
import com.custompcset.finebuilder.ui.theme.screen.SettingsScreen
import com.custompcset.finebuilder.ui.theme.screen.SplashScreen

@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.Splash
    ) {

        composable<Route.Splash> {
            SplashScreen(
                onFinish = {
                    navController.navigate(Route.Home) {
                        popUpTo(Route.Splash) { inclusive = true }
                    }
                }
            )
        }

        composable<Route.Home> {
            HomeScreen(
                onCreateClick = {
                    navController.navigate(Route.CreateBuild)
                },
                onOpenBuild = { id ->
                    navController.navigate(Route.BuildDetails(id))
                },
                onSettingsClick = {
                    navController.navigate(Route.Settings)
                }
            )
        }

        composable<Route.CreateBuild> {
            CreateBuildScreen(
                onBack = { navController.popBackStack() },
                onSave = {
                    navController.popBackStack()
                }
            )
        }

        composable<Route.BuildDetails> { backStackEntry ->

            val args = backStackEntry.toRoute<Route.BuildDetails>()

            BuildDetailsScreen(
                buildId = args.buildId,
                onBack = { navController.popBackStack() },
                onEdit = { id ->
                    navController.navigate(Route.EditBuild(id))
                }
            )
        }

        composable<Route.EditBuild> { entry ->

            val args = entry.toRoute<Route.EditBuild>()

            CreateBuildScreen(
                onBack = { navController.popBackStack() },
                onSave = { navController.popBackStack() },
                buildId = args.buildId
            )
        }

        composable<Route.Settings> {
            SettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}