package com.example.lifecyclenav.navigation

import androidx.compose.runtime.Composable
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavHostController
import com.example.lifecyclenav.ui.AdaptiveScreen
import com.example.lifecyclenav.ui.CounterScreen
import com.example.lifecyclenav.ui.DetailsScreen
import com.example.lifecyclenav.ui.HomeScreen

@Composable
fun AppNavHost(
    widthSizeClass: WindowWidthSizeClass,
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController = navController, startDestination = Home) {
        composable<Home> {
            HomeScreen(
                onOpenDetails = { navController.navigate(Details) },
                onOpenCounter = { navController.navigate(Counter) },
                onOpenAdaptive = { navController.navigate(Adaptive) }
            )
        }
        composable<Details> {
            DetailsScreen(onBack = { navController.popBackStack() })
        }
        composable<Counter> {
            CounterScreen(onBack = { navController.popBackStack() })
        }
        composable<Adaptive> {
            AdaptiveScreen(
                widthSizeClass = widthSizeClass,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
