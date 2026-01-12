package com.example.movieinc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.example.movieinc.api.TmdbViewModel
import com.example.movieinc.ui.Nav
import com.example.movieinc.ui.theme.MovieincTheme
import com.google.android.gms.ads.MobileAds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MobileAds.initialize(this) {}
        val tmdbViewModel = ViewModelProvider(this)[TmdbViewModel::class.java]
        enableEdgeToEdge()
        setContent {
            MovieincTheme {
                val navController = rememberNavController()
                Nav(
                    navController = navController,
                    viewModel = tmdbViewModel,
                )
            }
        }
    }
}

