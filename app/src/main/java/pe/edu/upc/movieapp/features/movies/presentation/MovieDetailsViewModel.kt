package pe.edu.upc.movieapp.features.movies.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import pe.edu.upc.movieapp.features.movies.domain.Movie
import pe.edu.upc.movieapp.features.movies.domain.MovieRepository
import pe.edu.upc.movieapp.features.movies.domain.Review
import javax.inject.Inject

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _movie = MutableStateFlow<Movie?>(null)
    val movie: StateFlow<Movie?> = _movie

    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val reviews: StateFlow<List<Review>> = _reviews

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun loadMovie(movieId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val cachedMovie = MoviesViewModel.getMovieFromCache(movieId)

                if (cachedMovie != null) {
                    val favorites = repository.getAllFavorites()
                    val isFavorite = favorites.any { it.id == movieId }
                    _movie.value = cachedMovie.copy(isFavorite = isFavorite)
                } else {
                    _movie.value = repository.getMovieById(movieId)
                }

                _reviews.value = repository.getReviewsByMovieId(movieId)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            _movie.value?.let { currentMovie ->
                try {
                    if (currentMovie.isFavorite) {
                        repository.deleteFavorite(currentMovie)
                        _movie.value = currentMovie.copy(isFavorite = false)
                    } else {
                        repository.insertFavorite(currentMovie)
                        _movie.value = currentMovie.copy(isFavorite = true)
                    }

                    _movie.value?.let { MoviesViewModel.cacheMovie(it) }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }
}