package com.example.composedemo

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.composedemo.data.FakeMovieRepository
import com.example.composedemo.ui.components.MoviesTopBar
import com.example.composedemo.ui.navigation.MoviesNavGraph
import com.example.composedemo.ui.theme.MoviesTheme

class MainActivity : AppCompatActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		enableEdgeToEdge()
		setContent {
			MoviesTheme {
				MoviesApp()
			}
		}
	}
}

@Composable
fun MoviesApp() {
	val repository = remember { FakeMovieRepository() }
	val navController = rememberNavController()
	var title by remember { mutableStateOf("") }

	Scaffold(
		topBar = { MoviesTopBar(navController, title) }
	) { padding ->
		MoviesNavGraph(
			modifier = Modifier.padding(padding),
			navController = navController,
			repository = repository
		) { newTitle ->
			title = newTitle
		}
	}
}