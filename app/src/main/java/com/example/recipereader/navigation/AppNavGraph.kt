package com.example.recipereader.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recipereader.ui.screens.DetailsScreen
import com.example.recipereader.ui.screens.FavoritesScreen
import com.example.recipereader.ui.screens.SearchScreen
import com.example.recipereader.ui.viewmodel.DetailsViewModel
import com.example.recipereader.ui.viewmodel.FavoritesViewModel
import com.example.recipereader.ui.viewmodel.SearchViewModel

@Composable
fun AppNavGraph(
    searchViewModel: SearchViewModel,
    detailsViewModel: DetailsViewModel,
    favoritesViewModel: FavoritesViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "search"
    ) {
        composable("search") {
            SearchScreen(
                viewModel = searchViewModel,
                onMealClick = { mealId ->
                    navController.navigate("details/$mealId")
                },
                onGoToFavorites = {
                    navController.navigate("favorites")
                }
            )
        }

        composable(
            route = "details/{mealId}",
            arguments = listOf(navArgument("mealId") { type = NavType.StringType })
        ) { backStackEntry ->
            val mealId = backStackEntry.arguments?.getString("mealId").orEmpty()

            DetailsScreen(
                mealId = mealId,
                viewModel = detailsViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable("favorites") {
            FavoritesScreen(
                viewModel = favoritesViewModel,
                onMealClick = { mealId ->
                    navController.navigate("details/$mealId")
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
