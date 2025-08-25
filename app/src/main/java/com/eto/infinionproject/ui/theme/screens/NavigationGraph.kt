package com.eto.infinionproject.ui.theme.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import com.eto.infinionproject.HomeScreen

import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState


import com.google.android.gms.wallet.Wallet


//define your screens class
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object City : Screen("city")
    object Preference : Screen("preference")

}

// set up a navigation graph using the screen class and the pages already created
@Composable
fun NavigationGraph(navController: NavHostController) {


    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) { Home() }
        composable (Screen.City.route) { City() }
        composable(Screen.Preference.route) { Preference() }

    }
}

// Bottom navigation items using the screen class
val items = listOf(
    Screen.Home,
    Screen.City,
    Screen.Preference,

)

@Composable
fun BottomNavigationBar(navController: NavController) {
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    NavigationBar {
        items.forEach { screen ->
            NavigationBarItem(
                selected = currentRoute == screen.route,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(Screen.Home.route) { inclusive = false }
                        launchSingleTop = true
                    }
                },
                icon = {
                    Icon(
                        imageVector = when (screen) {
                            Screen.Home -> Icons.Rounded.Home
                            Screen.City -> Icons.Rounded.LocationOn
                            Screen.Preference -> Icons.Rounded.Person
                            else -> Icons.Rounded.Info // Default icon (you can change this)
                        },
                        contentDescription = screen.route
                    )
                },
                label = { Text(text = screen.route.capitalize()) }
            )
        }
    }
}

// Sample screen contents

