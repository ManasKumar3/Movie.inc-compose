package com.example.movieinc.api

class PersonRepository {

    private val apiService = RetrofitInstance.tmdbApi

    suspend fun getPersonDetails(personID: Int): Result<PersonDetailsResponse?> {
        return try {
            val response = apiService.getPersonDetails(personId = personID, apiKey = Constants.apiKey)
            Result.success(response.body())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPersonCredits(personID: Int): Result<List<CastCombined?>> {
        return try {
            val response = apiService.getPersonCredits(personId = personID, apiKey = Constants.apiKey)
            Result.success(response.body()?.cast?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getPersonImages(personID: Int): Result<List<Profile?>> {
        return try {
            val response = apiService.getPersonImages(personId = personID, apiKey = Constants.apiKey)
            Result.success(response.body()?.profiles?: emptyList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}