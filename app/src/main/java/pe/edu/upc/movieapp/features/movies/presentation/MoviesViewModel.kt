package pe.edu.upc.movieapp.features.movies.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import pe.edu.upc.movieapp.features.movies.domain.Movie
import pe.edu.upc.movieapp.features.movies.domain.MovieRepository
import javax.inject.Inject

@HiltViewModel
class MoviesViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    companion object {
        private val movieCache = mutableMapOf<Int, Movie>()

        fun getMovieFromCache(id: Int): Movie? = movieCache[id]

        fun cacheMovie(movie: Movie) {
            movieCache[movie.id] = movie
        }

        fun clearCache() {
            movieCache.clear()
        }
    }

    init {
        loadMovies()
    }

    private fun loadMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val movieList = repository.getAllMovies()
                _movies.value = movieList

                // Cachear todas las películas
                movieList.forEach { cacheMovie(it) }
            } catch (e: Exception) {
                _movies.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refreshMoviesFromCache() {
        viewModelScope.launch {
            try {
                val favorites = repository.getAllFavorites()
                val favoriteIds = favorites.map { it.id }.toSet()

                _movies.update { currentList ->
                    currentList.map { movie ->
                        val cachedMovie = movieCache[movie.id]
                        val isFavorite = favoriteIds.contains(movie.id)

                        if (cachedMovie != null) {
                            // Usar el caché pero con el estado actualizado de favoritos
                            cachedMovie.copy(isFavorite = isFavorite)
                        } else {
                            movie.copy(isFavorite = isFavorite)
                        }.also { cacheMovie(it) }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun toggleFavorite(movie: Movie) {
        viewModelScope.launch {
            try {
                if (movie.isFavorite) {
                    repository.deleteFavorite(movie)
                } else {
                    repository.insertFavorite(movie)
                }

                _movies.update { list ->
                    list.map { m ->
                        if (m.id == movie.id) {
                            val updated = m.copy(isFavorite = !m.isFavorite)
                            cacheMovie(updated)
                            updated
                        } else m
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun refreshMovies() {
        loadMovies()
    }
}
