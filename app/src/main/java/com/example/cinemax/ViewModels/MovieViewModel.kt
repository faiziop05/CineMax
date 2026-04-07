package com.example.cinemax.ViewModels

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinemax.data.MovieResponse
import com.example.cinemax.data.SearchItem
import com.example.cinemax.data.SearchResponse
import com.example.cinemax.models.WeatherApi
import com.example.cinemax.screens.main.UiState
import kotlinx.coroutines.launch

class MovieViewModel : ViewModel() {
    private var currentpage = 1
    private var searchString = ""
    private var isLastPage = false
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
    var fetchSearchKeywordsState by mutableStateOf<SearchResponse?>(null)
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


    fun searchMovies(title1: String) {
        if (title1.isBlank()) return

        viewModelScope.launch {
            if (title1 != searchString) {
                searchString = title1
                currentpage = 1
                isLastPage = false
            }

            if (isLastPage) return@launch

            try {
                if (currentpage == 1) searchMoviesState = UiState.Loading

                val response = WeatherApi.weatherService.searchMovies(
                    search = title1,
                    page = currentpage
                )

                val newMovies = response.Search ?: emptyList()

                if (newMovies.isEmpty()) {
                    isLastPage = true
                    return@launch
                }

                val current = if (currentpage == 1) emptyList()
                else (searchMoviesState as? UiState.Success)?.data?.Search ?: emptyList()

                val updatedResponse = response.copy(Search = current + newMovies)
                searchMoviesState = UiState.Success(updatedResponse)

                currentpage++

            } catch (e: Exception) {
                searchMoviesState = UiState.Error("Failed to load movies")
                Log.e("MovieAPI", "Error fetching movies", e)
            }
        }
    }

    fun loadNextPage() {
        searchMovies(searchString)
    }

    fun fetchSearchKeywords(search: String) {
        viewModelScope.launch {
            try {
                var res = WeatherApi.weatherService.searchMovies(
                    search = search
                )
                fetchSearchKeywordsState = res
            } catch (e: Exception) {
                Log.e("MovieAPI", "Error fetching movies", e)
            }
        }
    }

}