package com.example.cinemax.ViewModels

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinemax.data.MovieResponse
import com.example.cinemax.data.SearchResponse
import com.example.cinemax.models.WeatherApi
import com.example.cinemax.screens.main.UiState
import kotlinx.coroutines.launch

class MovieViewModel : ViewModel() {

    var movieState by mutableStateOf<SearchResponse?>(null)
        private set
    var movieState2 by mutableStateOf<SearchResponse?>(null)
        private set
    var movieState3 by mutableStateOf<SearchResponse?>(null)
        private set
    var CarasolMovieState by mutableStateOf<SearchResponse?>(null)
        private set
    var movieByIdState by mutableStateOf<MovieResponse?>(null)
        private set
    var searchMoviesState by mutableStateOf<UiState<SearchResponse>>(UiState.Loading)
        private set
    private var isHomeDataFetched = false

    fun fetchMovieById(id: String) {
        if (movieByIdState?.imdbID == id) return
        viewModelScope.launch {
            try {
                val response = WeatherApi.weatherService.getMovieById(
                    imdbId = id
                )

                movieByIdState = response

                Log.d("MovieAPI", "Response: $response")

            } catch (e: Exception) {
                Log.e("MovieAPI", "Error fetching movie", e)
            }
        }
    }

    fun fetchMovies(
        title1: String,
        title2: String,
        title3: String,
        title4: String,
        page: Int = 1
    ) {
        if (isHomeDataFetched) return

        viewModelScope.launch {
            try {
                CarasolMovieState = WeatherApi.weatherService.searchMovies(
                    search = title1,
                    page = page
                )
                movieState = WeatherApi.weatherService.searchMovies(
                    search = title2,
                    page = page
                )

                movieState2 = WeatherApi.weatherService.searchMovies(
                    search = title3,
                    page = page
                )
                movieState3 = WeatherApi.weatherService.searchMovies(
                    search = title4,
                    page = page
                )
                isHomeDataFetched = true

            } catch (e: Exception) {
                Log.e("MovieAPI", "Error fetching movies", e)
            }
        }
    }


    fun searchMovies(
        title1: String,
        page: Int = 1
    ) {

        viewModelScope.launch {
            try {
                searchMoviesState= UiState.Loading
               var response =  WeatherApi.weatherService.searchMovies(
                    search = title1,
                    page = page
                )
                searchMoviesState = UiState.Success(response)
            } catch (e: Exception) {
                searchMoviesState = UiState.Error("Failed to load movies")
                Log.e("MovieAPI", "Error fetching movies", e)
            }
        }
    }
}