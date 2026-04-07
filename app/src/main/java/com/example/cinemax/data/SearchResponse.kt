package com.example.cinemax.data

data class SearchResponse(
    val Search: List<SearchItem>?=null,
    val totalResults: String?=null,
    val Response: String?=null
)

data class SearchItem(
    val Title: String,
    val Year: String,
    val imdbID: String,
    val Type: String,
    val Poster: String
)
