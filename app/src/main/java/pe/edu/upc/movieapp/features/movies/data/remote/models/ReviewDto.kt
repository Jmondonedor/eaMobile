package pe.edu.upc.movieapp.features.movies.data.remote.models

data class ReviewDto(
    val id: Int,
    val movieId: Int,
    val user: String,
    val rating: Double,
    val comment: String
)