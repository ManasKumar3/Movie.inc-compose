package com.example.movieinc.api

data class PersonCreditsResponse(
    val cast: List<CastCombined?>?,
    val id: Int?
)