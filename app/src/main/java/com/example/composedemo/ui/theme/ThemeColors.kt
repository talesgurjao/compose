package com.example.composedemo.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val LightColorScheme = lightColorScheme(
	primary = Color(0xFF1B5E20),
	onPrimary = Color.White,
	secondary = Color(0xFFFF9800),
	onSecondary = Color.Black,
	background = Color(0xFFFFFBFE),
	onBackground = Color.Black,
	surface = Color.White,
	onSurface = Color.Black
)

val DarkColorScheme = darkColorScheme(
	primary = Color(0xFF81C784),
	onPrimary = Color.Black,
	secondary = Color(0xFFFFB74D),
	onSecondary = Color.Black,
	background = Color(0xFF121212),
	onBackground = Color.White,
	surface = Color(0xFF1E1E1E),
	onSurface = Color.White
)