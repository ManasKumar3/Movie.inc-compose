package com.example.movieinc.api

data class MultiSearchResponse(
    val page: Int?,
    val results: List<SearchResult?>?,
    val total_pages: Int?,
    val total_results: Int?
)