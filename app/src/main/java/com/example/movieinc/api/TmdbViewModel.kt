package com.example.movieinc.api

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TmdbViewModel : ViewModel() {
    private val repository = MovieRepository()
    private val tvRepository = TvShowsRepository()

    private val searchRepository = SearchRepository()

    private val personRepository = PersonRepository()

    private val homeRepository = HomeRepository()

    private val _trending = MutableStateFlow<List<SearchResult?>>(emptyList())
    val trending: StateFlow<List<SearchResult?>> = _trending

    private val _trendingMovies = MutableStateFlow<List<Movie?>>(emptyList())
    val trendingMovies: StateFlow<List<Movie?>> = _trendingMovies

    private val _trendingTvShows = MutableStateFlow<List<TvShow?>>(emptyList())
    val trendingTvShows: StateFlow<List<TvShow?>> = _trendingTvShows

    private val _trendingPeople = MutableStateFlow<List<Person?>>(emptyList())
    val trendingPeople: StateFlow<List<Person?>> = _trendingPeople


    private val _popularTvShows = MutableStateFlow<List<TvShow?>>(emptyList())
    val popularTvShows: StateFlow<List<TvShow?>> = _popularTvShows

    private val _topRatedTvShows = MutableStateFlow<List<TvShow?>>(emptyList())
    val topRatedTvShows: StateFlow<List<TvShow?>> = _topRatedTvShows

    private val _onAirTvShows = MutableStateFlow<List<TvShow?>>(emptyList())
    val onAirTvShows: StateFlow<List<TvShow?>> = _onAirTvShows

    private val _popularMovies = MutableStateFlow<List<Movie?>>(emptyList())
    val popularMovies: StateFlow<List<Movie?>> = _popularMovies

    private val _topRatedMovies = MutableStateFlow<List<Movie?>>(emptyList())
    val topRatedMovies: StateFlow<List<Movie?>> = _topRatedMovies

    private val _upcomingMovies = MutableStateFlow<List<Movie?>>(emptyList())
    val upcomingMovies: StateFlow<List<Movie?>> = _upcomingMovies

    private val _movieDetails = MutableStateFlow<MovieDetailsResponse?>(null)
    val movieDetailsState: StateFlow<MovieDetailsResponse?> = _movieDetails

    private val _tvDetails = MutableStateFlow<TvShowDetailsResponse?>(null)
    val tvDetailsState: StateFlow<TvShowDetailsResponse?> = _tvDetails

    private val _personDetails = MutableStateFlow<PersonDetailsResponse?>(null)
    val personDetailsState: StateFlow<PersonDetailsResponse?> = _personDetails

    private val _personCredits = MutableStateFlow<List<CastCombined?>>(emptyList())
    val personCreditsState: StateFlow<List<CastCombined?>> = _personCredits

    private val _personImages = MutableStateFlow<List<Profile?>>(emptyList())
    val personImagesState: StateFlow<List<Profile?>> = _personImages


    private val _movieCredits = MutableStateFlow<List<Cast?>>(emptyList())
    val movieCreditsState: StateFlow<List<Cast?>> = _movieCredits

    private val _tvCredits = MutableStateFlow<List<Cast?>>(emptyList())
    val tvCreditsState: StateFlow<List<Cast?>> = _tvCredits

    private val _multiSearchResult = MutableStateFlow<List<SearchResult?>>(emptyList())
    val multiSearchResult: StateFlow<List<SearchResult?>> = _multiSearchResult


    fun fetchPopularMovies() {
        _popularMovies.value = emptyList()
        viewModelScope.launch {
            val result = repository.getPopularMovies()
            result.onSuccess { popularMovies ->
                Log.i("API Call Popular Movie - ", "Success")
                // This will now print "null" for any null properties, which is fine.
                Log.i("API Call Popular Movie Data - ", result.toString())
                _popularMovies.value = popularMovies
            }.onFailure {
                Log.i("Popular Movie - ", "Failure")
            }
        }
    }

    fun fetchTopRatedMovies() {
        _topRatedMovies.value = emptyList()
        viewModelScope.launch {
            val result = repository.getTopRatedMovies()
            result.onSuccess { topRatedMovies ->
                Log.i("API Call Top Rated Movie - ", "Success")
                Log.i("API Call Top Rated Movie Data - ", result.toString())
                _topRatedMovies.value = topRatedMovies
            }.onFailure {
                Log.i("Top Rated Movie - ", "Failure")
            }
        }
    }

    fun fetchUpcomingMovies() {
        _upcomingMovies.value = emptyList()
        viewModelScope.launch {
            val result = repository.getUpcomingMovies()
            result.onSuccess { upcomingMovies ->
                Log.i("API Call Upcoming Movie - ", "Success")
                Log.i("API Call Upcoming Movie Data - ", result.toString())
                _upcomingMovies.value = upcomingMovies
            }.onFailure {
                Log.i("Upcoming Movie - ", "Failure")
            }
        }
    }

    fun fetchPopularTvShows() {
        _popularTvShows.value = emptyList()
        viewModelScope.launch {
            val result = tvRepository.fetchPopularTvShows()
            result.onSuccess { popularTvShows ->
                Log.i("API Call Popular Tv Shows - ", "Success")
                Log.i("API Call Popular Tv Shows Data - ", result.toString())
                _popularTvShows.value = popularTvShows
            }.onFailure {
                Log.i("API Call Popular Tv Shows - ", "Failure")
            }
        }
    }

    fun fetchTopRatedTvShows() {
        _topRatedTvShows.value = emptyList()
        viewModelScope.launch {
            val result = tvRepository.fetchTopRatedTvShows()
            result.onSuccess { topRatedTvShows ->
                Log.i("API Call Top Rated Tv Shows - ", "Success")
                Log.i("API Call Top Rated Tv Shows Data - ", result.toString())
                _topRatedTvShows.value = topRatedTvShows
            }.onFailure {
                Log.i("API Call Top Rated Tv Shows - ", "Failure")
            }
        }
    }

    fun fetchOnAirTvShows() {
        _onAirTvShows.value = emptyList()
        viewModelScope.launch {
            val result = tvRepository.fetchOnAirTvShows()
            result.onSuccess { onAirTvShows ->
                Log.i("API Call On Air Tv Shows - ", "Success")
                Log.i("API Call On Air Tv Shows Data - ", result.toString())
                _onAirTvShows.value = onAirTvShows
            }.onFailure {
                Log.i("API Call On Air Tv Shows - ", "Failure")
            }
        }
    }

    fun fetchMovieDetails(movieId: Int) {
        _movieDetails.value = null
        viewModelScope.launch {
            val result = repository.getMovieDetails(movieId)
            result.onSuccess {
                Log.i("API Call Movie Details - ", "Success")
                Log.i("API Call Movie Details Data - ", result.toString())
                _movieDetails.value = it
            }.onFailure {
                Log.i("API Call Movie Details - ", "Failure")
            }
        }
    }

    fun fetchPersonDetails(personId: Int) {
        _personDetails.value = null
        viewModelScope.launch {
            val result = personRepository.getPersonDetails(personId)
            result.onSuccess {
                Log.i("API Call Person Details - ", "Success")
                Log.i("API Call Person Details Data - ", result.toString())
                _personDetails.value = it
                }.onFailure {
                Log.i("API Call Person Details - ", "Failure")
            }
        }
    }

    fun fetchPersonCredits(personId: Int) {
        _personCredits.value = emptyList()
        viewModelScope.launch {
            val result = personRepository.getPersonCredits(personId)
            result.onSuccess {
                Log.i("API Call Person Credits - ", "Success")
                Log.i("API Call Person Credits Data - ", result.toString())
                _personCredits.value = it
            }.onFailure {
                Log.i("API Call Person Credits - ", "Failure")
            }
        }
    }

    fun fetchPersonImages(personId: Int) {
        _personImages.value = emptyList()
        viewModelScope.launch {
            val result = personRepository.getPersonImages(personId)
            result.onSuccess {
                Log.i("API Call Person Images - ", "Success")
                Log.i("API Call Person Images Data - ", result.toString())
                _personImages.value = it
            }.onFailure {
                Log.i("API Call Person Images - ", "Failure")
            }
        }
    }

    fun fetchTvShowDetails(seriesId: Int) {
        _tvDetails.value = null
        viewModelScope.launch {
            val result = tvRepository.fetchTvShowDetails(seriesId)
            result.onSuccess {
                Log.i("API Call Tv Show Details - ", "Success")
                Log.i("API Call Tv Show Details Data - ", result.toString())
                _tvDetails.value = it
            }.onFailure {
                Log.i("API Call Tv Show Details - ", "Failure")
            }
        }
    }

    fun fetchMovieCredits(movieId: Int) {
        _movieCredits.value = emptyList()
        viewModelScope.launch {
            val result = repository.getMovieCredits(movieId)
            result.onSuccess {
                Log.i("API Call Movie Credits - ", "Success")
                Log.i("API Call Movie Credits Data - ", result.toString())
                _movieCredits.value = it
            }.onFailure {
                Log.i("API Call Movie Credits - ", "Failure")
            }
        }
    }

    fun fetchTvShowCredits(seriesId: Int) {
        _tvCredits.value = emptyList()
        viewModelScope.launch {
            val result = tvRepository.fetchTvShowCredits(seriesId)
            result.onSuccess {
                Log.i("API Call Tv Show Credits - ", "Success")
                Log.i("API Call Tv Show Credits Data - ", result.toString())
                _tvCredits.value = it
            }.onFailure {
                Log.i("API Call Tv Show Credits - ", "Failure")
            }
        }
    }

    fun fetchMultiSearchResults(query: String) {
        if (query.isBlank()) {
            _multiSearchResult.value = emptyList()
            return
        }
        viewModelScope.launch {
            val result = searchRepository.getMultiSearchResults(query)
            result.onSuccess {
                Log.i("API Call Multi Search Results - ", "Success")
                Log.i("API Call Multi Search Results Data - ", result.toString())
                _multiSearchResult.value = it
            }.onFailure {
                Log.i("API Call Multi Search Results - ", "Failure")
            }
        }
    }

    fun getTrending() {
        _trending.value = emptyList()
        viewModelScope.launch {
            val result = homeRepository.getTrending()
            result.onSuccess {
                Log.i("API Call Trending - ", "Success")
                Log.i("API Call Trending Data - ", result.toString())
                _trending.value = it
            }.onFailure {
                Log.i("API Call Trending - ", "Failure")
            }
        }
    }

    fun getTrendingMovies() {
        _trendingMovies.value = emptyList()
        viewModelScope.launch {
            val result = homeRepository.getTrendingMovie()
            result.onSuccess {
                Log.i("API Call Trending Movies - ", "Success")
                Log.i("API Call Trending Movies Data - ", result.toString())
                _trendingMovies.value = it
            }.onFailure {
                Log.i("API Call Trending Movies - ", "Failure")
            }
        }
    }

    fun getTrendingTvShows() {
        _trendingTvShows.value = emptyList()
        viewModelScope.launch {
            val result = homeRepository.getTrendingTvShows()
            result.onSuccess {
                Log.i("API Call Trending Tv Shows - ", "Success")
                Log.i("API Call Trending Tv Shows Data - ", result.toString())
                _trendingTvShows.value = it
            }.onFailure {
                Log.i("API Call Trending Tv Shows - ", "Failure")
            }
        }
    }

    fun getTrendingPeople() {
        _trendingPeople.value = emptyList()
        viewModelScope.launch {
            val result = homeRepository.getTrendingPeople()
            result.onSuccess {
                Log.i("API Call Trending People - ", "Success")
                Log.i("API Call Trending People Data - ", result.toString())
                _trendingPeople.value = it
            }.onFailure {
                Log.i("API Call Trending People - ", "Failure")
            }
        }
    }

    fun clearSearch() {
        _multiSearchResult.value = emptyList()
    }
}