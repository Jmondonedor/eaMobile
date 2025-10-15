package pe.edu.upc.movieapp.features.movies.data.remote.models

data class MovieDto(
    val id: Int,
    val title: String,
    val year: Int,
    val rating: Double,
    val imageUrl: String,
    val synopsis: String,
    val director: String
)