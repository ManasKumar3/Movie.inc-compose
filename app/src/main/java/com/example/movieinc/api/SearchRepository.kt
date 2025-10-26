package com.example.movieinc.api

import android.util.Log

class SearchRepository {
    private val apiService = RetrofitInstance.tmdbApi

    suspend fun getMultiSearchResults(query: String): Result<List<SearchResult?>> {
        return try {
            val response = apiService.searchMulti(query = query)
            Log.i("Search Repository", response.body().toString())
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }

    }
}