package com.bottomnavigation.bottomnav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomBarScreen(
    val route: String,
    val title: String,
    val icon: ImageVector
){

    object Home: BottomBarScreen(

        route = "home",
        title = "Home",
        icon =  Icons.Default.Home

    )
    object Favorite: BottomBarScreen(

        route = "favorite",
        title = "Favorite",
        icon =  Icons.Filled.Favorite

    )
    object Profile: BottomBarScreen(

        route = "profile",
        title = "Profile",
        icon =  Icons.Default.Person

    )
    object Settings: BottomBarScreen(

        route = "settings",
        title = "Settings",
        icon =  Icons.Default.Settings

    )


}