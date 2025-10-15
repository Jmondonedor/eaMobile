package pe.edu.upc.movieapp.features.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import pe.edu.upc.movieapp.features.movies.presentation.FavoritesView
import pe.edu.upc.movieapp.features.movies.presentation.MovieDetailView
import pe.edu.upc.movieapp.features.movies.presentation.MoviesView

@Composable
fun MainView(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    var selectedIndex by remember { mutableIntStateOf(0) }

    val navigationItems = listOf(
        NavigationItem("Movies", Icons.Default.Movie, "movies"),
        NavigationItem("Favorites", Icons.Default.Favorite, "favorites")
    )

    Scaffold(
        bottomBar = {
            val currentRoute = navController.currentBackStackEntry?.destination?.route
            if (currentRoute != "movie_detail/{movieId}") {
                NavigationBar {
                    navigationItems.forEachIndexed { index, item ->
                        NavigationBarItem(
                            selected = selectedIndex == index,
                            onClick = {
                                selectedIndex = index
                                navController.navigate(item.route) {
                                    popUpTo("movies") { inclusive = false }
                                    launchSingleTop = true
                                }
                            },
                            icon = {
                                Icon(item.icon, contentDescription = item.label)
                            },
                            label = {
                                Text(item.label)
                            }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "movies",
            modifier = modifier.padding(paddingValues)
        ) {
            composable("movies") {
                selectedIndex = 0
                MoviesView(
                    onMovieClick = { movieId ->
                        navController.navigate("movie_detail/$movieId")
                    }
                )
            }

            composable("favorites") {
                selectedIndex = 1
                FavoritesView()
            }

            composable(
                route = "movie_detail/{movieId}",
                arguments = listOf(
                    navArgument("movieId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val movieId = backStackEntry.arguments?.getInt("movieId")
                MovieDetailView(movieId = movieId)
            }
        }
    }
}

data class NavigationItem(
    val label: String,
    val icon: ImageVector,
    val route: String
)
