package com.example.movieinc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.movieinc.api.TmdbViewModel
import com.example.movieinc.ui.DetailsPage
import com.example.movieinc.ui.HomePage
import com.example.movieinc.ui.HomePageBottomBar
import com.example.movieinc.ui.HomePageTopBar
import com.example.movieinc.ui.Nav
import com.example.movieinc.ui.theme.MovieincTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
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

