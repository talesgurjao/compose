package com.example.composedemo.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun NetworkImage(modifier: Modifier, url: String, placeholder: Int? = null, error: Int? = null) {
	AsyncImage(
		model = ImageRequest.Builder(LocalContext.current)
			.data(url)
			.crossfade(true)
			.build(),
		placeholder = placeholder?.let { painterResource(it) },
		error = error?.let { painterResource(it) },
		contentDescription = "Profile image",
		contentScale = ContentScale.Crop,
		modifier = modifier
	)
}