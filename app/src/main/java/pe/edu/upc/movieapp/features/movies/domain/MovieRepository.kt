package pe.edu.upc.movieapp.features.movies.domain

interface MovieRepository {
    suspend fun getAllMovies(): List<Movie>
    suspend fun getMovieById(id: Int): Movie?
    suspend fun getReviewsByMovieId(movieId: Int): List<Review>
    suspend fun insertFavorite(movie: Movie)
    suspend fun deleteFavorite(movie: Movie)
    suspend fun getAllFavorites(): List<Movie>
}