package com.example.cinemax.models

import com.example.cinemax.data.MovieResponse
import com.example.cinemax.data.SearchResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

private const val BASE_URL = "https://www.omdbapi.com/"

private const val API_KEY = "d67ae5d3"

object WeatherApi {
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val weatherService: MovieApi = retrofit.create(MovieApi::class.java)
}

interface MovieApi {

    @GET("/")
    suspend fun getMovieByTitle(
        @Query("t") title: String,
        @Query("plot") plot: String = "short",
        @Query("apikey") apiKey: String = API_KEY
    ): MovieResponse

    @GET("/")
    suspend fun getMovieById(
        @Query("i") imdbId: String,
        @Query("plot") plot: String = "short",
        @Query("apikey") apiKey: String = API_KEY
    ): MovieResponse

    @GET("/")
    suspend fun searchMovies(
        @Query("s") search: String,
        @Query("page") page: Int = 1,
        @Query("apikey") apiKey: String = API_KEY
    ): SearchResponse
}