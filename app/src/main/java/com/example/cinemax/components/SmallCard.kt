package com.example.cinemax.components
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.cinemax.data.SearchItem
import com.example.cinemax.ui.theme.White
import com.example.cinemax.ui.theme.Zinc900


@Composable
fun SmallCard(item: List<SearchItem>, key: Int, onClick: (id:String) -> Unit = {}){
    Card(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .width(120.dp)
            .height(180.dp)
            .padding(0.dp)
            .border(
                1.dp,
                Zinc900,
                RoundedCornerShape(16.dp)
            ).clickable{
                onClick(item[key].imdbID)
            },
    ){
        Image(
            painter = rememberAsyncImagePainter(item[key]?.Poster),
            contentDescription = item[key].Title,
            modifier = Modifier.size(120.dp, 180.dp)
        )
        Box(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,              // top normal
                            Color.Transparent,              // top normal
                            Color.Transparent,              // top normal
                            Color.Black.copy(alpha = 0.1f), // mid slight dark
                            Color.Black.copy(alpha = 0.2f),  // bottom dark
                            Color.Black.copy(alpha = 0.7f), // mid slight dark
                            Color.Black.copy(alpha = 0.9f)  // bottom dark
                        )
                    )
                )
        )
        Column (
            modifier = Modifier.height(180.dp).width(120.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Bottom
            ) {

            Text(
                text = item[key].Title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = White,
                modifier = Modifier.padding(start = 8.dp, bottom = 8.dp,end=8.dp),
                maxLines = 1,

            )
        }
    }
}


