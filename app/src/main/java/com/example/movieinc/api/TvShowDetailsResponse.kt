package com.example.movieinc.api

data class TvShowDetailsResponse(
    val backdrop_path: String?,
    val first_air_date: String?,
    val genres: List<Genre?>?,
    val id: Int?,
    val name: String?,
    val number_of_episodes: Int?,
    val number_of_seasons: Int?,
    val original_name: String?,
    val overview: String?,
    val popularity: Double?,
    val poster_path: String?,
    val tagline: String?,
    val type: String?,
    val vote_average: Double?,
    val vote_count: Int?
)