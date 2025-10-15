package pe.edu.upc.movieapp.features.movies.data.remote.models

data class MoviesResponseDto(
    val count: Int,
    val results: List<MovieDto>
)