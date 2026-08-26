package com.example.movieinc.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.movieinc.api.TmdbViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsPage(viewModel: TmdbViewModel, contentId: Int, contentType: String, onUpClick: () -> Unit, onItemClicked: (type: String, id: Int) -> Unit) {
    val scrollState = rememberScrollState()
    LaunchedEffect(contentId) {
        if(contentType == "movie") {
            viewModel.fetchMovieDetails(movieId = contentId)
            viewModel.fetchMovieCredits(movieId = contentId)
        } else if(contentType == "tv"){
            viewModel.fetchTvShowDetails(seriesId = contentId)
            viewModel.fetchTvShowCredits(seriesId = contentId)
        } else if(contentType == "person"){
            viewModel.fetchPersonDetails(personId = contentId)
            viewModel.fetchPersonCredits(personId = contentId)
            viewModel.fetchPersonImages(personId = contentId)
        }
    }
    val movieDetails by viewModel.movieDetailsState.collectAsState()
    val tvDetails by viewModel.tvDetailsState.collectAsState()

    val movieCredits by viewModel.movieCreditsState.collectAsState()
    val tvCredits by viewModel.tvCreditsState.collectAsState()

    val personDetails by viewModel.personDetailsState.collectAsState()
    val personCredits by viewModel.personCreditsState.collectAsState()
    val personImages by viewModel.personImagesState.collectAsState()



    Scaffold(
        modifier = Modifier
            .fillMaxWidth(),
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onUpClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        containerColor = Color.Black
    ) { innerPadding ->
        val isMovieDetailsLoading = contentType == "movie" && (movieDetails == null || movieCredits.isEmpty())
        val isTvDetailsLoading = contentType == "tv" && (tvDetails == null || tvCredits.isEmpty())
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            if(isMovieDetailsLoading || isTvDetailsLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center), color = Color.White)
            } else {
                if(contentType == "movie") {
                    val genresText = movieDetails!!.genres?.joinToString(", ") { it?.name ?: "" }
                    DetailsPageContent(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .verticalScroll(scrollState),
                        posterPath = movieDetails!!.poster_path,
                        title = movieDetails!!.title,
                        releaseDate = movieDetails!!.release_date,
                        imdbRating = movieDetails!!.vote_average,
                        genres = genresText,
                        tagLine = movieDetails!!.tagline,
                        summary = movieDetails!!.overview,
                        castList = movieCredits.take(10),
                        onItemClicked = onItemClicked
                    )
                }
                else if(contentType == "tv") {
                    val genresText = tvDetails!!.genres?.joinToString(", ") { it?.name ?: "" }
                    DetailsPageContent(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .verticalScroll(scrollState),
                        posterPath = tvDetails!!.poster_path,
                        title = tvDetails!!.name,
                        releaseDate = tvDetails!!.first_air_date,
                        imdbRating = tvDetails!!.vote_average,
                        genres = genresText,
                        tagLine = tvDetails!!.tagline,
                        summary = tvDetails!!.overview,
                        castList = tvCredits.take(10),
                        onItemClicked = onItemClicked
                    )
                }
                else if(contentType == "person") {
                    PersonPageContent(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .verticalScroll(scrollState),
                        personDetails = personDetails,
                        personCredits = personCredits,
                        personImages = personImages,
                        onItemClicked = onItemClicked
                    )
                }
            }
        }
    }

}