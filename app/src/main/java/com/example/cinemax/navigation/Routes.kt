package com.example.cinemax.navigation


sealed class Screen(val route: String) {
    object Home       : Screen("home")
    object Search : Screen("search")
    object MovieDetails : Screen("movie_detail/{movieId}")
    object Favourite     : Screen("favourite")
    object Profile    : Screen("profile")
}