package com.example.cinemax.screens.main

import com.example.cinemax.R

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.cinemax.ViewModels.MovieViewModel
import com.example.cinemax.ui.theme.Purple800
import com.example.cinemax.ui.theme.White

@Composable

fun MovieDetailScreen(navController: NavController, movieId: String) {
    val viewModel: MovieViewModel = viewModel()

    LaunchedEffect(Unit) {
        viewModel.fetchMovieById(movieId)
    }

    val movie = viewModel.movieByIdState

    val genres = movie?.Genre?.split(", ")?.toList()

    if (movie == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "Loading...", color = White)
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxSize(),

            ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(movie.Poster),
                        contentDescription = movie.Title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(400.dp),
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Black.copy(alpha = 1f), // bottom dark
                                        Color.Transparent,
                                        Color.Transparent,
                                        Color.Transparent,              // top normal
                                        Color.Black.copy(alpha = 0.7f), // mid slight dark
                                        Color.Black.copy(alpha = 1f)  // bottom dark
                                    )
                                )
                            )
                    )
                    Row(modifier = Modifier
                        .fillMaxWidth().
                        padding(16.dp).
                        align(Alignment.TopCenter),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        IconButton(
                            onClick = { navController.popBackStack() },
                            modifier = Modifier
                                .clip(RoundedCornerShape(50.dp))
                                .height(45.dp)
                                .width(45.dp)
                                .background(Color.White.copy(alpha=0.3F))
                                .padding(6.dp)
                                .align(Alignment.CenterVertically)
                        ) {
                            Image(
                                painter = painterResource(R.drawable.arrow_back_24px),
                                contentDescription = "BackIcon",
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(50.dp))
                                    .padding(6.dp)
                            )
                        }
                        IconButton(
                            onClick = { navController.popBackStack() },
                            modifier = Modifier
                                .clip(RoundedCornerShape(50.dp))
                                .height(45.dp)
                                .width(45.dp)
                                .background(Color.White.copy(alpha=0.3F))
                                .padding(6.dp)
                                .align(Alignment.CenterVertically)
                        ) {
                            Image(
                                painter = painterResource(R.drawable.share_24px),
                                contentDescription = "BackIcon",
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(50.dp))
                                    .padding(6.dp)
                            )
                        }
                    }
                    Column(
                        modifier = Modifier
                            .padding(horizontal = 16.dp, vertical = 30.dp)
                            .height(400.dp),
                        verticalArrangement = Arrangement.Bottom,
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = movie.Title,
                            fontSize = 30.sp,
                            color = White,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(3.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(R.drawable.ic_star_filled),
                                contentDescription = "Star Image",
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(3.dp))

                            Text(
                                text = movie.Ratings[0].Value,
                                modifier = Modifier,
                                fontSize = 12.sp,
                                color = White,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(Modifier.width(8.dp))

                            Text(
                                text = movie.Runtime,
                                color = White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(Modifier.width(8.dp))

                            Text(
                                text = movie.Year,
                                color = White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Spacer(Modifier.height(8.dp))
                        Row {
                            genres?.forEach { r ->
                                Text(
                                    text = r,
                                    fontSize = 12.sp,
                                    color = White,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier
                                        .padding(end = 5.dp)
                                        .clip(RoundedCornerShape(100.dp))
                                        .background(Color.White.copy(alpha=0.3F))
                                        .padding(horizontal = 5.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
            item {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Overview",
                        color = White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = movie.Plot,
                        color = Color.LightGray,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        lineHeight = 18.sp,
                    )
                }
            }
        }
    }
}