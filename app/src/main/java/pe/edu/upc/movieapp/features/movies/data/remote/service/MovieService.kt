package pe.edu.upc.movieapp.features.movies.data.remote.service

import pe.edu.upc.movieapp.features.movies.data.remote.models.MovieDto
import pe.edu.upc.movieapp.features.movies.data.remote.models.MoviesResponseDto
import pe.edu.upc.movieapp.features.movies.data.remote.models.ReviewDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface MovieService {
    @GET("api/movies")
    suspend fun getAllMovies(): Response<MoviesResponseDto>

    @GET("api/movies/{id}")
    suspend fun getMovieById(@Path("id") id: Int): Response<MovieDto>

    @GET("api/comments/{movieId}")
    suspend fun getReviewsByMovieId(@Path("movieId") movieId: Int): Response<List<ReviewDto>>
}
