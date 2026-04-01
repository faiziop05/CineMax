package com.example.cinemax.screens.main

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.cinemax.ViewModels.MovieViewModel
import com.example.cinemax.data.SearchItem
import com.example.cinemax.ui.theme.Zinc900

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

@Composable
fun MovieItemImage(modifier: Modifier, movie: SearchItem) {
    Image(
        painter = rememberAsyncImagePainter(movie.Poster),
        contentDescription = movie.Title,
    )
}

@Composable
fun SearchScreen(navController: NavController) {

    val viewModel: MovieViewModel = viewModel()

    LaunchedEffect(Unit) {
        viewModel.searchMovies("Batman")
    }

    val state = viewModel.searchMoviesState

    when (state) {

        is UiState.Loading -> {
            Text("Loading...")
        }

        is UiState.Error -> {
            Text("Error: ${state.message}")
        }

        is UiState.Success -> {

            val movies = state.data.Search

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentSize()
                    .padding(16.dp)
            ) {

                itemsIndexed(movies) { index, movie ->
                    Card(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .fillMaxWidth()
                            .
                            padding(0.dp)
                            .height(220.dp)
                            .border(1.dp, Zinc900, RoundedCornerShape(16.dp))
                            .clickable { }
                    ) {

                        Box {

                            Image(
                                painter = rememberAsyncImagePainter(movie.Poster),
                                contentScale = ContentScale.Crop,

                                contentDescription = movie.Title,
                                modifier = Modifier.fillMaxWidth().fillMaxHeight()
                            )

                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color.Transparent,
                                                Color.Transparent,
                                                Color.Black.copy(alpha = 0.3f),
                                                Color.Black.copy(alpha = 0.7f)
                                            )
                                        )
                                    )
                            )


                        }
                    }
                }
            }
        }
    }
}