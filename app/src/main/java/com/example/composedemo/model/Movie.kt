package com.example.composedemo.model

data class Movie(val id: String, val title: String, val year: Int, val genre: Genre, val poster: String, val summary: String, val cast: List<String>)
