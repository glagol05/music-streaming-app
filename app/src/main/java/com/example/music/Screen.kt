package com.example.music

sealed class Screen(val route: String) {

    object MainScreen : Screen("main_screen")
    object Artists : Screen("artists")
    object Albums : Screen("albums")
    object LikedSongs : Screen("liked_songs")
    object Playlists : Screen("playlists")
    object Tags : Screen("tags")
}