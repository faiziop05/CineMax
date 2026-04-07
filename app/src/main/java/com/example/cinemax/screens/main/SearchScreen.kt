package com.example.cinemax.screens.main

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.cinemax.ViewModels.MovieViewModel
import com.example.cinemax.data.SearchItem
import com.example.cinemax.ui.theme.GlassyGray
import com.example.cinemax.ui.theme.White
import com.example.cinemax.ui.theme.Zinc900

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

@Composable
fun SearchScreen(navController: NavController) {
    var searchString by remember { mutableStateOf("") }
    var viewModel: MovieViewModel = viewModel()
    val state = viewModel.searchMoviesState
    var searchStringResponse = viewModel.fetchSearchKeywordsState

    var isSearching by remember { mutableStateOf(true) }
    val gridState = rememberLazyGridState()

    val isAtBottom by remember {
        derivedStateOf {
            val lastVisible = gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            val totalItems = gridState.layoutInfo.totalItemsCount
            lastVisible >= totalItems - 3 // trigger 3 items before end
        }
    }

    LaunchedEffect(isAtBottom) {
        if (isAtBottom) viewModel.loadNextPage()
    }
    val focusManager = LocalFocusManager.current

    Column {
        TextField(
            value = searchString,
            onValueChange = {
                isSearching = true
                searchString = it
                viewModel.fetchSearchKeywords(it)
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(
                onSearch = {
                    isSearching = false
                    viewModel.searchMovies(searchString)
                    focusManager.clearFocus()
                }
            ),

            modifier = Modifier
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(16.dp))
                .border(1.dp, GlassyGray, RoundedCornerShape(16.dp))
                .fillMaxWidth()
                .height(50.dp),
            textStyle = TextStyle(
                color = White,
                fontSize = 16.sp,
            ),
            placeholder = {
                Text(
                    text = "Search here...",
                    fontSize = 16.sp,
                    modifier = Modifier.height(50.dp)
                )
            },
            colors = TextFieldDefaults.textFieldColors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                placeholderColor = White,

                )
        )
        Spacer(Modifier.height(10.dp))
        if (isSearching) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
            ) {
                items(searchStringResponse?.Search?.size ?: 0) { item ->
                    TextButton(
                        onClick = {
                            isSearching = false
                            searchString = searchStringResponse?.Search?.get(item)?.Title ?: ""
                            viewModel.searchMovies(searchString)
                        },
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .height(32.dp),
                        contentPadding = PaddingValues(0.dp),

                        ) {
                        Text(
                            maxLines = 1,
                            text = searchStringResponse?.Search?.get(item)?.Title ?: "",
                            color = White
                        )
                    }

                }
            }
        } else {

            when (state) {

                is UiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = Color.White,
                            strokeWidth = 3.dp
                        )
                    }
                }

                is UiState.Error -> {
                    Text("Error: ${state.message}")
                }

                is UiState.Success -> {
                    val movies = state.data.Search ?: emptyList()


                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentSize()
                            .padding(16.dp),
                        state = gridState
                    ) {
                        itemsIndexed(movies) { index, movie ->
                            Card(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .fillMaxWidth()
                                    .padding(0.dp)
                                    .height(220.dp)
                                    .border(1.dp, Zinc900, RoundedCornerShape(16.dp))
                                    .clickable { navController.navigate("movie_detail/${movie.imdbID}") }
                            ) {

                                Box {

                                    Image(
                                        painter = rememberAsyncImagePainter(movie.Poster),
                                        contentScale = ContentScale.Crop,

                                        contentDescription = movie.Title,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .fillMaxHeight()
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
                        if (!isAtBottom) {
                            item(span = { GridItemSpan(2) }) {
                                CircularProgressIndicator(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp)
                                        .wrapContentWidth(
                                            Alignment.CenterHorizontally
                                        )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}