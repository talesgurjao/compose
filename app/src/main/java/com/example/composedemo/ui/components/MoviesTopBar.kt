package com.example.composedemo.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.composedemo.ui.navigation.NavScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoviesTopBar(navController: NavController, title: String) {

	val backStackEntry by navController.currentBackStackEntryAsState()

	TopAppBar(
		title = { Text(title) },
		actions = {
			if (backStackEntry?.destination?.route != NavScreen.Favorites.route) {
				IconButton(
					onClick = { navController.navigate(NavScreen.Favorites.route) }
				) {
					Icon(Icons.Default.Favorite, contentDescription = null)
				}
			}
		},
		navigationIcon = {
			if (backStackEntry?.destination?.route != NavScreen.Search.route) {
				IconButton(onClick = { navController.navigateUp() }) {
					Icon(
						imageVector = Icons.AutoMirrored.Filled.ArrowBack,
						contentDescription = "Back"
					)
				}
			}
		}
	)
}