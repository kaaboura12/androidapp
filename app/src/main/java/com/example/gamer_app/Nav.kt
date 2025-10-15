package com.example.gamer_app


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Face
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Home
import androidx.compose.ui.graphics.vector.ImageVector

class NavItem(val selectedIcon: ImageVector, val icon: ImageVector,val label: String, val route: String)

val myNavItems = listOf(
    NavItem(Icons.Filled.Home, Icons.Outlined.Home, "News", route = "news"),
    NavItem(Icons.Filled.DateRange, Icons.Outlined.DateRange,"Store", route = "Store"),
    NavItem(Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle,"Profile", route = "Profile"),
)
