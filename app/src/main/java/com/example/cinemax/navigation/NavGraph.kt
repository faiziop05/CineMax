package com.example.cinemax.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cinemax.screens.main.HomeScreen
import com.example.cinemax.screens.main.MovieDetailScreen
import com.example.cinemax.screens.main.SearchScreen
import com.example.cinemax.ui.theme.Black

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute=navBackStackEntry?.destination?.route

    Scaffold (
        Modifier.background(Black),
        containerColor = Black,
        bottomBar = {
            if (currentRoute in listOf(Screen.Home.route, Screen.Search.route))  BottomNavBar(navController= navController)
        }
    ) { innerPadding ->
        NavHost(
            navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { slideInHorizontally() {it} + fadeIn() },
            exitTransition = { slideOutHorizontally() {-it} + fadeOut() },
            popEnterTransition = {slideInHorizontally() {-it} + fadeIn() },
            popExitTransition = { slideOutHorizontally() {it} + fadeOut() }
        ) {


            composable(Screen.Home.route) { HomeScreen(navController) }
            composable(Screen.Search.route) {
                SearchScreen(navController)
            }
            composable(Screen.MovieDetails.route) { navBackStackEntry ->
                val movieId= navBackStackEntry?.arguments?.getString("movieId")
                MovieDetailScreen(navController=navController, movieId = movieId.toString())
            }
        }
    }


}


