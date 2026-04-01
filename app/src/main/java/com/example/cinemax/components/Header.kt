package com.example.cinemax.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cinemax.R
import com.example.cinemax.ui.theme.White

@Composable
fun Header(modifier: Modifier= Modifier){
    Row (
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,

    ) {
        Column {
            Text(
                text = "CineMax",
                modifier = Modifier,
                fontSize = MaterialTheme.typography.headlineLarge.fontSize,
                fontWeight = FontWeight.W900,
                color= White,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = "Discover amazing movies",
                modifier = Modifier,
                fontSize = MaterialTheme.typography.bodySmall.fontSize,
                fontWeight = FontWeight.Light,
                color= White
            )
        }
        Image(
            painter = painterResource(id= R.drawable.bell__1_ ),
            contentDescription = "heart",
            Modifier.size(
                width = 24.dp,
                height = 24.dp
            )
            )
    }
}


@Preview (showBackground = true,backgroundColor = 0xFF000000)
@Composable
fun HeaderPreview(){
    Header()
}