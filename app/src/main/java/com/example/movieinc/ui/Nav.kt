package com.example.movieinc.ui

import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.movieinc.api.TmdbViewModel

// Define the routes as constants to avoid typos
object Routes {
    const val HOME = "home"
    const val DETAILS = "details/{type}/{id}" // Route with arguments for type (movie/tv) and id

    const val SEARCH = "search"
    fun details(type: String, id: Int): String {
        return "details/$type/$id"
    }
}

@Composable
fun Nav(navController: NavHostController, viewModel: TmdbViewModel) {
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomePage(
                viewModel = viewModel,
                onItemClick = { type, id ->
                    Log.i("Nav", "Clicked on item: $type  $id")
                    navController.navigate(Routes.details(type, id))
                },
                onSearchClicked = { navController.navigate(Routes.SEARCH) }
            )
        }

        // Details Screen
        composable(Routes.DETAILS) { backStackEntry ->
            // Extract arguments from the route
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull()
            val type = backStackEntry.arguments?.getString("type")

            Log.d("Nav_DetailsRoute", "Reached details route. Raw ID: ${backStackEntry.arguments?.getString("id")}, Raw Type: ${backStackEntry.arguments?.getString("type")}")

            if (id != null && type != null) {
                Log.d("Nav_DetailsRoute", "Parsed successfully. ID: $id, Type: $type")
                DetailsPage(
                    viewModel = viewModel,
                    contentId = id,
                    contentType = type,
                    onUpClick = { navController.popBackStack() } // For a back button
                )
            } else {
                Log.e("Nav_DetailsRoute", "Failed to parse arguments. ID or Type is null.")
            }
        }

        composable(Routes.SEARCH) {
            SearchPage(
                viewModel = viewModel,
                onBackButtonClick = { navController.popBackStack() },
                onItemClick = { type, id ->
                    navController.navigate(Routes.details(type, id))
                }
            )
        }
    }
}
