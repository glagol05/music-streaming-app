package com.example.music

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.music.pages.Albums
import com.example.music.pages.Artists
import com.example.music.pages.LikedSongs
import com.example.music.pages.MainScreen
import com.example.music.pages.Playlists
import com.example.music.pages.Tags

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.MainScreen.route) {
        composable(route = Screen.MainScreen.route) {
            MainScreen(navController = navController)
        }
        composable(route = Screen.Artists.route) {
            Artists(navController = navController)
        }
        composable(route = Screen.Albums.route) {
            Albums(navController = navController)
        }
        composable(route = Screen.LikedSongs.route) {
            LikedSongs(navController = navController)
        }
        composable(route = Screen.Playlists.route) {
            Playlists(navController = navController)
        }
        composable(route = Screen.Tags.route) {
            Tags(navController = navController)
        }
    }
}