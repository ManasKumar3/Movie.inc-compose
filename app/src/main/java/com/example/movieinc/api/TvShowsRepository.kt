package com.example.movieinc.api

import com.example.movieinc.BuildConfig

class TvShowsRepository {
    private val apiService = RetrofitInstance.tmdbApi

    suspend fun fetchPopularTvShows(): Result<List<TvShow?>> {
        return try {
            val response = apiService.getPopularTvShows(apiKey = BuildConfig.API_KEY)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchTopRatedTvShows(): Result<List<TvShow?>> {
        return try {
            val response = apiService.getTopRatedTvShows(apiKey = BuildConfig.API_KEY)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchOnAirTvShows(): Result<List<TvShow?>> {
        return try {
            val response = apiService.getOnAirTvShows(apiKey = BuildConfig.API_KEY)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchTvShowDetails(seriesId: Int): Result<TvShowDetailsResponse?> {
        return try {
            val response = apiService.getTvShowDetails( seriesId = seriesId, apiKey = BuildConfig.API_KEY)
            Result.success(response.body())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchTvShowCredits(seriesId: Int): Result<List<Cast?>> {
        return try {
            val response =
                apiService.getTvShowCredits(seriesId = seriesId, apiKey = BuildConfig.API_KEY)
            Result.success(response.body()?.cast ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}