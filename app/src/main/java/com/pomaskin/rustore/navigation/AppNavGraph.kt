package com.pomaskin.rustore.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pomaskin.rustore.presentation.hello.HelloScreen
import com.pomaskin.rustore.presentation.apps.AppsListScreen
import com.pomaskin.rustore.presentation.card.AppDetailsScreen

@Composable
fun AppNav(
    onboardingDone: Boolean,
    onOnboardingDone: () -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Main
    ) {

        // Роутер
        composable(Routes.Main) {
            LaunchedEffect(onboardingDone) {
                val target = if (onboardingDone) Routes.Apps else Routes.Hello
                navController.navigate(target) {
                    popUpTo(Routes.Main) { inclusive = true }
                }
            }
        }

        composable(Routes.Hello) {
            HelloScreen(
                onStartClick = {
                    onOnboardingDone()
                    navController.navigate(Routes.Apps) {
                        popUpTo(Routes.Hello) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.Apps) {
            AppsListScreen(
                onAppClick = { appId ->
                    navController.navigate(Routes.cardRoute(appId))
                }
            )
        }

        composable(
            route = Routes.cardPattern,
            arguments = listOf(navArgument("appId") { type = NavType.StringType })
        ) { backStackEntry ->
            val appId = backStackEntry.arguments?.getString("appId").orEmpty()
            AppDetailsScreen(appId = appId)
        }
    }
}
