package com.example.movieinc.api

data class MovieCreditsResponse(
    val cast: List<Cast?>?,
    val id: Int?
)