package com.xxs.travel_app.app

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.xxs.travel_app.presentation.dashboard.DashboardScreen
import com.xxs.travel_app.presentation.detail.DetailScreen
import com.xxs.travel_app.presentation.splash.SplashScreen
import com.xxs.travel_app.presentation.ticket.TicketDetailScreen

@Composable
fun App() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.Splash
    ) {
        composable<Route.Splash> {
            SplashScreen(
                navigateToRoute = {
                    navController.navigate(it) {
                        popUpTo<Route.Splash> { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable<Route.Dashboard> {
            DashboardScreen(
                navigateToRoute = {
                    navController.navigate(it)
                }
            )
        }
        composable<Route.Detail> {
            DetailScreen(
                it.toRoute(),
                upPress = { navController.navigateUp() },
                navigateToRoute = { route-> navController.navigate(route) })
        }
        composable<Route.Ticket> {
            TicketDetailScreen(
                it.toRoute(),
                upPress = { navController.navigateUp() })
        }
    }
}