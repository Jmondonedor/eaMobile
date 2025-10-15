package pe.edu.upc.movieapp.features.movies.data.repositories

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import pe.edu.upc.movieapp.features.movies.data.local.dao.MovieDao
import pe.edu.upc.movieapp.features.movies.data.local.models.MovieEntity
import pe.edu.upc.movieapp.features.movies.data.remote.models.MovieDto
import pe.edu.upc.movieapp.features.movies.data.remote.models.ReviewDto
import pe.edu.upc.movieapp.features.movies.data.remote.service.MovieService
import pe.edu.upc.movieapp.features.movies.domain.Movie
import pe.edu.upc.movieapp.features.movies.domain.MovieRepository
import pe.edu.upc.movieapp.features.movies.domain.Review
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val service: MovieService,
    private val dao: MovieDao
) : MovieRepository {

    override suspend fun getAllMovies(): List<Movie> =
        withContext(Dispatchers.IO) {
            try {
                val response = service.getAllMovies()
                if (response.isSuccessful && response.body() != null) {
                    val favorites = dao.fetchAll()
                    val favoriteIds = favorites.map { it.id }.toSet()

                    return@withContext response.body()!!.results.map { dto ->
                        dto.toDomain(isFavorite = favoriteIds.contains(dto.id))
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                return@withContext emptyList()
            }
            return@withContext emptyList()
        }

    override suspend fun getMovieById(id: Int): Movie? =
        withContext(Dispatchers.IO) {
            try {
                val response = service.getMovieById(id)
                if (response.isSuccessful && response.body() != null) {
                    val isFavorite = dao.fetchById(id) != null
                    return@withContext response.body()!!.toDomain(isFavorite)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
            return@withContext null
        }

    override suspend fun getReviewsByMovieId(movieId: Int): List<Review> =
        withContext(Dispatchers.IO) {
            try {
                val response = service.getReviewsByMovieId(movieId)
                if (response.isSuccessful && response.body() != null) {
                    return@withContext response.body()!!.map { it.toDomain() }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                return@withContext emptyList()
            }
            return@withContext emptyList()
        }

    override suspend fun insertFavorite(movie: Movie) =
        withContext(Dispatchers.IO) {
            dao.insert(movie.toEntity())
        }

    override suspend fun deleteFavorite(movie: Movie) =
        withContext(Dispatchers.IO) {
            dao.delete(movie.toEntity())
        }

    override suspend fun getAllFavorites(): List<Movie> =
        withContext(Dispatchers.IO) {
            dao.fetchAll().map { it.toDomain() }
        }
}

private fun MovieDto.toDomain(isFavorite: Boolean = false) = Movie(
    id = id,
    title = title,
    year = year,
    rating = rating,
    imageUrl = imageUrl,
    synopsis = synopsis,
    director = director,
    isFavorite = isFavorite
)

private fun MovieEntity.toDomain() = Movie(
    id = id,
    title = title,
    year = year,
    rating = rating,
    imageUrl = imageUrl,
    synopsis = synopsis,
    director = director,
    isFavorite = true
)

private fun Movie.toEntity() = MovieEntity(
    id = id,
    title = title,
    year = year,
    rating = rating,
    imageUrl = imageUrl,
    synopsis = synopsis,
    director = director
)

private fun ReviewDto.toDomain() = Review(
    id = movieId,
    movieId = movieId,
    user = "${user.firstName} ${user.lastName}",
    rating = rating,
    comment = comment
)
