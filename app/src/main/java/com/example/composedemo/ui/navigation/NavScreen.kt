package com.example.composedemo.ui.navigation

import androidx.navigation.NamedNavArgument
import androidx.navigation.NavType
import androidx.navigation.navArgument

const val ROUTE_SEARCH = "search"
const val ROUTE_DETAILS = "details"
const val ROUTE_FAVORITES = "favorites"
const val PARAM_MOVIE_ID = "movieId"

sealed class NavScreen(
	val route: String,
	val args: List<NamedNavArgument> = emptyList()
) {
	object Search : NavScreen(ROUTE_SEARCH)
	object Details : NavScreen(
		"$ROUTE_DETAILS/{$PARAM_MOVIE_ID}", listOf(
			navArgument(PARAM_MOVIE_ID) { type = NavType.StringType }
		))

	object Favorites : NavScreen(ROUTE_FAVORITES)
}