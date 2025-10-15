package pe.edu.upc.movieapp.features.movies.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import pe.edu.upc.movieapp.features.movies.domain.Movie
import pe.edu.upc.movieapp.features.movies.domain.MovieRepository
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _favorites = MutableStateFlow<List<Movie>>(emptyList())
    val favorites: StateFlow<List<Movie>> = _favorites

    init {
        loadFavorites()
    }

    private fun loadFavorites() {
        viewModelScope.launch {
            try {
                _favorites.value = repository.getAllFavorites()
            } catch (e: Exception) {
                _favorites.value = emptyList()
            }
        }
    }

    fun removeFavorite(movie: Movie) {
        viewModelScope.launch {
            try {
                repository.deleteFavorite(movie)
                _favorites.value = _favorites.value.filterNot { it.id == movie.id }

                // NUEVO: Actualizar el caché para que otras vistas lo reflejen
                val updatedMovie = movie.copy(isFavorite = false)
                MoviesViewModel.cacheMovie(updatedMovie)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun refreshFavorites() {
        loadFavorites()
    }
}