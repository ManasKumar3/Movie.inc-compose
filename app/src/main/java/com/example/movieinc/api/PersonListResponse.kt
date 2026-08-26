package com.example.movieinc.api

data class PersonListResponse(
    val page: Int?,
    val results: List<Person?>?,
    val total_pages: Int?,
    val total_results: Int?
)