package com.example.composedemo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.composedemo.data.MovieRepository
import com.example.composedemo.ui.screens.details.DetailsViewModel
import com.example.composedemo.ui.screens.details.MovieDetailsScreen
import com.example.composedemo.ui.screens.favorites.FavoritesScreen
import com.example.composedemo.ui.screens.favorites.FavoritesViewModel
import com.example.composedemo.ui.screens.search.SearchScreen
import com.example.composedemo.ui.screens.search.SearchViewModel

@Composable
fun NavDestinationSearch(navController: NavHostController, repository: MovieRepository, onTitleChanged: (String) -> Unit) {
	val viewModel = remember { SearchViewModel(repository) }
	SearchScreen(
		viewModel = viewModel,
		onMovieClick = { id ->
			navController.navigate("$ROUTE_DETAILS/$id")
		},
		onTitleChanged = onTitleChanged
	)
}

@Composable
fun NavDestinationDetails(navController: NavHostController, backStackEntry: NavBackStackEntry, repository: MovieRepository, onTitleChanged: (String) -> Unit) {
	val movieId = backStackEntry.arguments?.getString(PARAM_MOVIE_ID)!!

	val viewModel = remember { DetailsViewModel(repository) }

	MovieDetailsScreen(
		movieId = movieId,
		viewModel = viewModel,
		onBack = { navController.popBackStack() },
		onTitleChanged = onTitleChanged
	)
}

@Composable
fun NavDestinationFavorites(navController: NavHostController, repository: MovieRepository, onTitleChanged: (String) -> Unit) {
	val viewModel = remember { FavoritesViewModel(repository) }

	FavoritesScreen(
		viewModel = viewModel,
		onMovieClick = { id ->
			navController.navigate("$ROUTE_DETAILS/$id")
		},
		onTitleChanged = onTitleChanged
	)
}

@Composable
fun MoviesNavGraph(
	modifier: Modifier = Modifier,
	navController: NavHostController,
	repository: MovieRepository,
	onTitleChanged: (String) -> Unit
) {
	NavHost(
		navController = navController,
		startDestination = NavScreen.Search.route,
		modifier = modifier
	) {

		composable(NavScreen.Search.route) { NavDestinationSearch(navController, repository, onTitleChanged) }

		composable(NavScreen.Details.route, arguments = NavScreen.Details.args) { backStackEntry -> NavDestinationDetails(navController, backStackEntry, repository, onTitleChanged) }

		composable(NavScreen.Favorites.route) { NavDestinationFavorites(navController, repository, onTitleChanged) }
	}
}