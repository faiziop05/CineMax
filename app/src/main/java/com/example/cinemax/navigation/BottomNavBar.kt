package com.example.cinemax.navigation

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cinemax.ui.theme.Black
import com.example.cinemax.ui.theme.Purple800

@SuppressLint("SuspiciousIndentation")
@Composable
fun BottomNavBar(navController: NavController) {

    val screenList=listOf(
        Screen.Home,
        Screen.Search
    )

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute=backStackEntry?.destination?.route


        Row (
            modifier = Modifier
            .fillMaxWidth()
            .padding(top=12.dp, bottom = 36.dp)
            .background(Black),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically,
        ) {

            screenList.forEach { screen ->
                var isSelected= currentRoute == screen.route
                IconButton(onClick = {navController.navigate(screen.route) {
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }}) {
                    Icon(
                        imageVector = when (screen) {
                            Screen.Home   -> if (isSelected) Icons.Outlined.Home  else Icons.Outlined.Home
                            Screen.Search -> if (isSelected) Icons.Outlined.Search else Icons.Outlined.Search
                            else          -> Icons.Filled.Home
                        },
                        contentDescription = screen.route,
                        modifier = Modifier.size(28.dp
                        ),
                        tint = if(isSelected) Purple800 else Color.Gray
                    )
                }
            }
        }
    }


@Preview(showBackground = true)
@Composable
fun BottomNavBar2Preview() {
    val navController = rememberNavController()
    BottomNavBar(navController = navController)
}