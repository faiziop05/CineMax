package com.example.cinemax.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinemax.ui.theme.White


@Composable
fun HorizontalListTitle(sectinoName : String, icon: Int){
    Column {
        Row (verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding( 16.dp)) {
            Image(
                painter = painterResource(icon),
                contentDescription = "image",
                modifier = Modifier.padding(end = 8.dp))
            Text(
                text = sectinoName,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = White,
                modifier = Modifier
            )
        }

    }
}
