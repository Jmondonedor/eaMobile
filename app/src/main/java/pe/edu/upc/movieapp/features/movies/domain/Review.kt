package pe.edu.upc.movieapp.features.movies.domain

data class Review(
    val id: Int,
    val movieId: Int,
    val user: String,
    val rating: Double,
    val comment: String
)