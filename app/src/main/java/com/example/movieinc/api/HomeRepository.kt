package com.example.movieinc.api

class HomeRepository {
    private val apiService = RetrofitInstance.tmdbApi
    suspend fun getTrending(): Result<List<SearchResult?>> {
        return try {
            val response = apiService.getTrending(apiKey = Constants.apiKey)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTrendingMovie(): Result<List<Movie?>> {
        return try {
            val response = apiService.getTrendingMovies(apiKey = Constants.apiKey)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTrendingTvShows(): Result<List<TvShow?>> {
        return try {
            val response = apiService.getTrendingTvShows(apiKey = Constants.apiKey)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTrendingPeople(): Result<List<Person?>> {
        return try {
            val response = apiService.getTrendingPeople(apiKey = Constants.apiKey)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}