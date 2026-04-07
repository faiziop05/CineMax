package com.example.cinemax.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.cinemax.data.SearchResponse
import com.example.cinemax.ui.theme.Purple800
import com.example.cinemax.ui.theme.White
import com.example.cinemax.ui.theme.Zinc900

@Composable
fun CustomHorizontalCarausel(items: SearchResponse){
    val pageState = rememberPagerState(
        initialPage = 0,
        pageCount = { items?.Search?.size ?: 0 }
    )

    var movies = items?.Search ?: emptyList()

    HorizontalPager(
        state = pageState
    ) { page ->
        Card (
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .fillMaxWidth()
                .height(270.dp).padding(16.dp)
                .border(
                    1.dp,
                    Zinc900,
                    RoundedCornerShape(12.dp)
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(270.dp)
                    .clip(RoundedCornerShape(16.dp)),

                ) {
                Image(
                    painter = rememberAsyncImagePainter(movies[page].Poster),
                    contentDescription = movies[page].Title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(270.dp),
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,              // top normal
                                    Color.Black.copy(alpha = 0.7f), // mid slight dark
                                    Color.Black.copy(alpha = 1f)  // bottom dark
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .padding(10.dp)
                        .height(270.dp),
                    verticalArrangement = Arrangement.Bottom,
                    horizontalAlignment = Alignment.Start
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Featured",
                            modifier = Modifier
                                .clip(
                                    RoundedCornerShape(100.dp)
                                )
                                .background(Purple800)
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                            fontSize = 10.sp,
                            color = White,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(Modifier.width(3.dp))

                        Text(
                            text = movies[page].Year,
                            color = White,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = movies[page].Title,
                        fontSize = 20.sp,
                        color = White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(3.dp))

                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Purple800
                        ),
                        modifier = Modifier
                            .heightIn(min = 32.dp)   // better than fixed height
                            .padding(0.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "Watch now",
                            fontSize = 12.sp,
                            color = White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
