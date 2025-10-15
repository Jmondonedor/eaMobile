package pe.edu.upc.movieapp.features.movies.data.remote.models

data class ReviewDto(
    val user: UserDto,
    val movieId: Int,
    val comment: String,
    val rating: Double,
    val date: String
)