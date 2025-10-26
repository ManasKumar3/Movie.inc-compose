package com.example.movieinc.utils

import java.text.SimpleDateFormat
import java.util.*

fun formatReleaseDate(dateString: String?): String {
    return try {
        if (dateString.isNullOrBlank()) return "Unknown"

        // TMDB gives yyyy-MM-dd (e.g., 2023-07-21)
        val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val outputFormat = SimpleDateFormat("MMMM d, yyyy", Locale.US)

        val date: Date = inputFormat.parse(dateString)!!
        outputFormat.format(date)  // "July 21, 2023"
    } catch (e: Exception) {
        "Unknown"
    }
}