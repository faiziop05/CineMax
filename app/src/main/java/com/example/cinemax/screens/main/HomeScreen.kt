package com.example.cinemax.screens.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.cinemax.R
import com.example.cinemax.ViewModels.MovieViewModel
import com.example.cinemax.components.CustomHorizontalCarausel
import com.example.cinemax.components.Header
import com.example.cinemax.components.HorizontalListTitle
import com.example.cinemax.components.SmallCard
import com.example.cinemax.ui.theme.Black
import com.example.cinemax.ui.theme.GlassyGray
val list1 = listOf(
    "Batman", "Warrior", "Hitman", "Sniper", "Assassin", "Heist", "Gladiator"
)

val list2 = listOf(
    "Wedding", "Friends", "Holiday", "Bachelor", "Vacation", "Neighbors", "Prom"
)

val list3 = listOf(
    "Haunted", "Demon", "Witch", "Nightmare", "Curse", "Ghost", "Possession"
)

val list4 = listOf(
    "Galaxy", "Robot", "Alien", "Matrix", "Clone", "Planet", "Cyborg"
)
@Composable
fun HomeScreen(navController: NavController) {
    val viewModel: MovieViewModel = viewModel()



    LaunchedEffect(Unit) {
        viewModel.fetchMovies(
            list1[(Math.random() * 7).toInt()],
            list2[(Math.random() * 7).toInt()],
            list3[(Math.random() * 7).toInt()],
            list4[(Math.random() * 7).toInt()],
            page=1
        )
    }

    val response1 = viewModel.movieState
    val response2 = viewModel.movieState2
    val response3 = viewModel.movieState3
    val carasolMoveis = viewModel.CarasolMovieState


    var movies = response1?.Search ?: emptyList()
    var movies2 = response2?.Search ?: emptyList()
    var movies3 = response3?.Search ?: emptyList()
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Black)
    ) {
        item {
            Header(modifier = Modifier)
            if (carasolMoveis == null) {
                LazyRow(
                    modifier = Modifier.padding(start = 16.dp),
                ) {
                    items(10) { item ->
                        Card(
                            modifier = Modifier
                                .padding(end = 16.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .height(270.dp)
                                .fillMaxWidth(), backgroundColor = Color.DarkGray
                        ) {}
                    }
                }
            } else {

                CustomHorizontalCarausel(carasolMoveis)
            }
            HorizontalListTitle(
                sectinoName = "Featured", icon = R.drawable.ic_trending_up
            )
            if (movies == null) {
                LazyRow(
                    modifier = Modifier.padding(start = 16.dp),
                ) {
                    items(10) { item ->
                        Card(
                            modifier = Modifier
                                .padding(end = 16.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(GlassyGray)
                                .height(180.dp)
                                .width(120.dp),
                            backgroundColor = Color.DarkGray
                        ) {}
                    }
                }
            } else {
                LazyRow(
                    modifier = Modifier.padding(start = 16.dp),
                ) {
                    items(movies.size) { item ->
                        Box(modifier = Modifier.padding(end = 16.dp)) {
                            SmallCard(
                                movies,
                                item,
                                onClick = { id: String -> navController.navigate("movie_detail/$id") })
                        }
                    }
                }

            }
            HorizontalListTitle(
                sectinoName = "Trending Now", icon = R.drawable.ic_flame
            )
            if (movies2 == null) {
                LazyRow(
                    modifier = Modifier.padding(start = 16.dp),
                ) {
                    items(10) { item ->
                        Card(
                            modifier = Modifier
                                .padding(end = 16.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(GlassyGray)
                                .height(180.dp)
                                .width(120.dp),
                            backgroundColor = Color.DarkGray
                        ) {}
                    }
                }
            } else {
                LazyRow(
                    modifier = Modifier.padding(start = 16.dp),
                ) {
                    items(movies2.size) { item ->
                        Box(modifier = Modifier.padding(end = 16.dp)) {
                            SmallCard(
                                movies2,
                                item,
                                onClick = { id: String -> navController.navigate("movie_detail/$id") })
                        }
                    }
                }
            }
            HorizontalListTitle(
                sectinoName = "Popular", icon = R.drawable.ic_trophy
            )
            if (movies3 == null) {
                LazyRow(
                    modifier = Modifier.padding(start = 16.dp),
                ) {
                    items(10) { item ->
                        Card(
                            modifier = Modifier
                                .padding(end = 16.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(GlassyGray)
                                .height(180.dp)
                                .width(120.dp),
                            backgroundColor = Color.DarkGray
                        ) {}
                    }
                }
            } else {
                LazyRow(
                    modifier = Modifier.padding(start = 16.dp),
                ) {
                    items(movies3.size) { item ->
                        Box(modifier = Modifier.padding(end = 16.dp)) {
                            SmallCard(
                                movies3,
                                item,
                                onClick = { id: String -> navController.navigate("movie_detail/$id") })
                        }
                    }
                }

            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    val navController = rememberNavController()
    HomeScreen(navController = navController)
}