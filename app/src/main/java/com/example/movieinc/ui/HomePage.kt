package com.example.movieinc.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.movieinc.api.TmdbViewModel
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView


@Composable
fun HomePage(modifier: Modifier = Modifier, viewModel: TmdbViewModel, onItemClick: (type: String, id: Int) -> Unit, onSearchClicked: () -> Unit) {
    var currentSelectedItem by remember { mutableStateOf(0) }
    val scrollState = rememberScrollState()
    LaunchedEffect(currentSelectedItem) {
        when (currentSelectedItem) {
            0 -> {
                viewModel.fetchPopularMovies()
                viewModel.fetchTopRatedMovies()
                viewModel.fetchUpcomingMovies()
            }

            1 -> {
                viewModel.fetchPopularTvShows()
                viewModel.fetchTopRatedTvShows()
                viewModel.fetchOnAirTvShows()
            }
        }

    }
    val popularMovies by viewModel.popularMovies.collectAsState()
    val topRatedMovies by viewModel.topRatedMovies.collectAsState()
    val upcomingMovies by viewModel.upcomingMovies.collectAsState()
    val popularTvShows by viewModel.popularTvShows.collectAsState()
    val topRatedTvShows by viewModel.topRatedTvShows.collectAsState()
    val onAirTvShows by viewModel.onAirTvShows.collectAsState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        topBar = {
            HomePageTopBar(onSearchClicked = { onSearchClicked() })
        },
        bottomBar = {

            AndroidView(
                modifier = Modifier.fillMaxWidth(),
                factory = { context ->
                    AdView(context).apply {
                        setAdSize(AdSize.BANNER)
                        // Use this test ID for now. Replace with your real ID later.
                        adUnitId = "ca-app-pub-3940256099942544/6300978111"
                        loadAd(AdRequest.Builder().build())
                    }
                }
            )

            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = 1.dp,
                color = Color.White
            )
            HomePageBottomBar(
                contentList = listOf("Movies", "TV Shows"),
                currentItem = currentSelectedItem,
                onClick = {
                    currentSelectedItem = it
                }
            )
        },
        containerColor = Color.Black
    ) { innerPadding ->
        val isMoviesLoading = (currentSelectedItem == 0 && (popularMovies.isEmpty() && topRatedMovies.isEmpty() && upcomingMovies.isEmpty()))
        val isTvShowsLoading = (currentSelectedItem == 1 && (popularTvShows.isEmpty() && topRatedTvShows.isEmpty() && onAirTvShows.isEmpty()))
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            if(isMoviesLoading || isTvShowsLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = Color.White
                )
            } else {
                Column(
                    modifier = modifier
                        .fillMaxWidth()
                        .verticalScroll(scrollState)
                        .padding(16.dp),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.Top
                ) {
                    if (currentSelectedItem == 0) {
                        Carousel(title = "Popular", rowItems = popularMovies, onItemClick = onItemClick)
                        Carousel(title = "Top Rated", rowItems = topRatedMovies, onItemClick = onItemClick)
                        Carousel(title = "Upcoming", rowItems = upcomingMovies, onItemClick = onItemClick)
                    }
                    if (currentSelectedItem == 1) {
                        Carousel(title = "Popular", rowItems = popularTvShows, onItemClick = onItemClick)
                        Carousel(title = "Top Rated", rowItems = topRatedTvShows, onItemClick = onItemClick)
                        Carousel(title = "On The Air", rowItems = onAirTvShows, onItemClick = onItemClick)
                    }
                }
            }
        }
    }
}