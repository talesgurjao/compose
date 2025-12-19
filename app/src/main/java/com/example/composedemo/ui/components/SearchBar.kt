package com.example.composedemo.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp

@Composable
fun SearchBar(
	modifier: Modifier = Modifier,
	text: String,
	onQueryChange: (String) -> Unit
) {
	TextField(
		value = text,
		onValueChange = {
			onQueryChange(it)
		},
		modifier = modifier
			.fillMaxWidth()
			.padding(16.dp),
		placeholder = {
			Text(text = "Search movies")
		},
		singleLine = true,
		leadingIcon = {
			Icon(
				imageVector = Icons.Default.Search,
				contentDescription = null
			)
		},
		keyboardOptions = KeyboardOptions(
			imeAction = ImeAction.Search
		),
		keyboardActions = KeyboardActions(
			onSearch = {
			}
		)
	)
}
