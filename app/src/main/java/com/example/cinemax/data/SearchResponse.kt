package com.example.cinemax.data

data class SearchResponse(
    val Search: List<SearchItem>,
    val totalResults: String,
    val Response: String
)

data class SearchItem(
    val Title: String,
    val Year: String,
    val imdbID: String,
    val Type: String,
    val Poster: String
)
