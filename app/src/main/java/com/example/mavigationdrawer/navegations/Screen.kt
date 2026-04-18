package com.example.mavigationdrawer.navegations

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Profile : Screen("profile")
    object Settings : Screen("settings")
    object Login : Screen("login")
}