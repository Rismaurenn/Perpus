package com.uji.perpus.ui.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.uji.perpus.ui.screen.favorit.FavoritScreen
import com.uji.perpus.ui.screen.home.AppTopNavigation
import com.uji.perpus.ui.screen.home.HomeScreen
import com.uji.perpus.ui.screen.login.LoginScreen
import com.uji.perpus.ui.screen.profil.ProfilScreen
import com.uji.perpus.ui.screen.rak.RakScreen

// 1. Definisikan sealed class untuk route yang aman dan rapi
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Rak : Screen("rak")
    object Favorit : Screen("favorit")
    object Profil : Screen("profil")
    object Login : Screen("login")
}

// Data class untuk item navigasi
data class BottomNavItem(
    val title: String,
    val icon: ImageVector,
    val screen: Screen
)

@Composable
fun PerpusApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Tentukan apakah BottomBar dan TopBar harus ditampilkan
    val showBars = currentRoute in listOf(
        Screen.Home.route,
        Screen.Rak.route,
        Screen.Favorit.route,
        Screen.Profil.route
    )

    Scaffold(
        topBar = {
            // TopAppBar hanya muncul jika showBars bernilai true
            if (showBars) {
                AppTopNavigation()
            }
        },
        bottomBar = {
            // BottomBar hanya muncul jika showBars bernilai true
            if (showBars) {
                AppBottomNavigation(navController = navController, currentRoute = currentRoute)
            }
        }
    ) { innerPadding ->
        // Setup NavHost sebagai area konten utama
        NavHost(
            navController = navController,
            // Mulai dari halaman Login
            startDestination = Screen.Login.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Definisikan LoginScreen
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        // Navigasi ke home dan hapus login dari back stack
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) {
                                inclusive = true
                            }
                        }
                    }
                )
            }

            // Definisikan halaman utama dan lainnya
            composable(Screen.Home.route) {
                HomeScreen()
            }
            composable(Screen.Rak.route) {
                RakScreen()
            }
            composable(Screen.Favorit.route) {
                FavoritScreen()
            }
            composable(Screen.Profil.route) {
                ProfilScreen()
            }
        }
    }
}

@Composable
fun AppBottomNavigation(
    navController: NavHostController,
    currentRoute: String?
) {
    val navigationItems = listOf(
        BottomNavItem(
            title = "Beranda",
            icon = Icons.Default.Home,
            screen = Screen.Home
        ),
        BottomNavItem(
            title = "Rak Buku",
            icon = Icons.Default.MenuBook,
            screen = Screen.Rak
        ),
        BottomNavItem(
            title = "Favorit",
            icon = Icons.Default.Favorite,
            screen = Screen.Favorit
        ),
        BottomNavItem(
            title = "Profil",
            icon = Icons.Default.Person,
            screen = Screen.Profil
        ),
    )

    NavigationBar {
        navigationItems.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.screen.route,
                onClick = {
                    navController.navigate(item.screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(imageVector = item.icon, contentDescription = item.title) },
                label = { Text(item.title) }
            )
        }
    }
}
