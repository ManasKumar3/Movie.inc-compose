package com.example.movieinc.api

class TvShowsRepository {
    private val apiService = RetrofitInstance.tmdbApi

    suspend fun fetchPopularTvShows(): Result<List<TvShow?>> {
        return try {
            val response = apiService.getPopularTvShows(apiKey = Constants.apiKey)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchTopRatedTvShows(): Result<List<TvShow?>> {
        return try {
            val response = apiService.getTopRatedTvShows(apiKey = Constants.apiKey)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchOnAirTvShows(): Result<List<TvShow?>> {
        return try {
            val response = apiService.getOnAirTvShows(apiKey = Constants.apiKey)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchTvShowDetails(seriesId: Int): Result<TvShowDetailsResponse?> {
        return try {
            val response = apiService.getTvShowDetails( seriesId = seriesId, apiKey = Constants.apiKey)
            Result.success(response.body())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchTvShowCredits(seriesId: Int): Result<List<Cast?>> {
        return try {
            val response =
                apiService.getTvShowCredits(seriesId = seriesId, apiKey = Constants.apiKey)
            Result.success(response.body()?.cast ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}