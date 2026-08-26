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

@Composable
fun HomePage(modifier: Modifier = Modifier, viewModel: TmdbViewModel, onItemClick: (type: String, id: Int) -> Unit, onSearchClicked: () -> Unit) {
    var currentSelectedItem by remember { mutableStateOf(0) }
    val scrollState = rememberScrollState()
    LaunchedEffect(currentSelectedItem) {
        when (currentSelectedItem) {
            0 -> {
                viewModel.getTrending()
                viewModel.getTrendingMovies()
                viewModel.getTrendingTvShows()
                viewModel.getTrendingPeople()
            }
            1 -> {
                viewModel.fetchPopularMovies()
                viewModel.fetchTopRatedMovies()
                viewModel.fetchUpcomingMovies()
            }

            2 -> {
                viewModel.fetchPopularTvShows()
                viewModel.fetchTopRatedTvShows()
                viewModel.fetchOnAirTvShows()
            }
        }

    }

    val trending by viewModel.trending.collectAsState()
    val trendingMovies by viewModel.trendingMovies.collectAsState()
    val trendingTvShows by viewModel.trendingTvShows.collectAsState()
    val trendingPeople by viewModel.trendingPeople.collectAsState()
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
            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = 1.dp,
                color = Color.White
            )
            HomePageBottomBar(
                contentList = listOf( "Home", "Movies", "TV Shows"),
                currentItem = currentSelectedItem,
                onClick = {
                    currentSelectedItem = it
                }
            )
        },
        containerColor = Color.Black
    ) { innerPadding ->
        val isMoviesLoading = (currentSelectedItem == 1 && (popularMovies.isEmpty() && topRatedMovies.isEmpty() && upcomingMovies.isEmpty()))
        val isTvShowsLoading = (currentSelectedItem == 2 && (popularTvShows.isEmpty() && topRatedTvShows.isEmpty() && onAirTvShows.isEmpty()))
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
                    if(currentSelectedItem == 0) {
                        Carousel(title = "What's Trending", rowItems = trending, onItemClick = onItemClick)
                        Carousel(title = "Trending Movies", rowItems = trendingMovies, onItemClick = onItemClick)
                        Carousel(title = "Trending TV Shows", rowItems = trendingTvShows, onItemClick = onItemClick)
                        Carousel(title = "Trending People", rowItems = trendingPeople.sortedByDescending { it?.popularity }, onItemClick = onItemClick)
                    }
                    if (currentSelectedItem == 1) {
                        Carousel(title = "Popular", rowItems = popularMovies, onItemClick = onItemClick)
                        Carousel(title = "Top Rated", rowItems = topRatedMovies, onItemClick = onItemClick)
                        Carousel(title = "Upcoming", rowItems = upcomingMovies, onItemClick = onItemClick)
                    }
                    if (currentSelectedItem == 2) {
                        Carousel(title = "Popular", rowItems = popularTvShows, onItemClick = onItemClick)
                        Carousel(title = "Top Rated", rowItems = topRatedTvShows, onItemClick = onItemClick)
                        Carousel(title = "On The Air", rowItems = onAirTvShows, onItemClick = onItemClick)
                    }
                }
            }
        }
    }
}