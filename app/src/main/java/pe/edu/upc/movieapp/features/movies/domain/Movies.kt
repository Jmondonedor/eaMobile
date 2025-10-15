package pe.edu.upc.movieapp.features.movies.domain

data class Movie(
    val id: Int,
    val title: String,
    val year: Int,
    val rating: Double,
    val imageUrl: String,
    val synopsis: String,
    val director: String,
    val isFavorite: Boolean = false
)