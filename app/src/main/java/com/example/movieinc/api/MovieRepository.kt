package com.example.movieinc.api


class MovieRepository {
    private val apiService = RetrofitInstance.tmdbApi

    suspend fun getPopularMovies(): Result<List<Movie?>> {
        return try {
            val response = apiService.getPopularMovies(apiKey = Constants.apiKey)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTopRatedMovies(): Result<List<Movie?>> {
        return try {
            val response = apiService.getTopRatedMovies(apiKey = Constants.apiKey)
            Result.success(response.body()?.results ?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUpcomingMovies() : Result<List<Movie?>> {
        return try {
            val response = apiService.getUpcomingMovies(apiKey = Constants.apiKey)
            Result.success(response.body()?.results?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMovieDetails(movieId: Int): Result<MovieDetailsResponse?> {
        return try {
            val response = apiService.getMovieDetails(movieId = movieId, apiKey = Constants.apiKey)
            Result.success(response.body())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMovieCredits(movieId: Int): Result<List<Cast?>> {
        return try {
            val response = apiService.getMovieCredits(movieId = movieId, apiKey = Constants.apiKey)
            Result.success(response.body()?.cast?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
