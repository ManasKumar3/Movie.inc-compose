package com.example.movieinc.api

data class MovieListResponse(
    val page: Int?,
    val results: List<Movie?>?,
)