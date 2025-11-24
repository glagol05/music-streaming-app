package com.example.music.pages

import android.R.attr.fontWeight
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.music.Screen
import com.example.music.components.navigationRow
import java.time.format.TextStyle
import androidx.compose.ui.graphics.Color

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainScreen(navController: NavController) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
        ) {
            Text(
                text = "Recently listened: ",
                style = androidx.compose.ui.text.TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Magenta
                )

            )

            Box() {

            }

            navigationRow(
                pageName = "Artists",
                onClick = { navController.navigate(Screen.Artists.route) }
            )
            navigationRow(
                pageName = "Albums",
                onClick = { navController.navigate(Screen.Albums.route) }
            )
            navigationRow(
                pageName = "Liked Songs",
                onClick = { navController.navigate(Screen.LikedSongs.route) }
            )
            navigationRow(
                pageName = "Playlists",
                onClick = { navController.navigate(Screen.Playlists.route) }
            )
            navigationRow(
                pageName = "Tags",
                onClick = { navController.navigate(Screen.Tags.route) }
            )
        }
    }
}