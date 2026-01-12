package com.example.movieinc.api

import com.example.movieinc.BuildConfig

class MovieRepository {
    private val apiService = RetrofitInstance.tmdbApi

    suspend fun getPopularMovies(): Result<List<Movie?>> {
        return try {
            val response = apiService.getPopularMovies(apiKey = BuildConfig.API_KEY)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTopRatedMovies(): Result<List<Movie?>> {
        return try {
            val response = apiService.getTopRatedMovies(apiKey = BuildConfig.API_KEY)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUpcomingMovies() : Result<List<Movie?>> {
        return try {
            val response = apiService.getUpcomingMovies(apiKey = BuildConfig.API_KEY)
            Result.success(response.body()?.results?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMovieDetails(movieId: Int): Result<MovieDetailsResponse?> {
        return try {
            val response = apiService.getMovieDetails(movieId = movieId, apiKey = BuildConfig.API_KEY)
            Result.success(response.body())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMovieCredits(movieId: Int): Result<List<Cast?>> {
        return try {
            val response = apiService.getMovieCredits(movieId = movieId, apiKey = BuildConfig.API_KEY)
            Result.success(response.body()?.cast?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
