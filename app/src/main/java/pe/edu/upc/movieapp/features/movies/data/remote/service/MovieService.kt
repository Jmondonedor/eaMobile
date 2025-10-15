package pe.edu.upc.movieapp.features.movies.data.remote.service

import pe.edu.upc.movieapp.features.movies.data.remote.models.MovieDto
import pe.edu.upc.movieapp.features.movies.data.remote.models.ReviewDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface MovieService {
    @GET("movies")
    suspend fun getAllMovies(): Response<List<MovieDto>>

    @GET("movies/{id}")
    suspend fun getMovieById(@Path("id") id: Int): Response<MovieDto>

    @GET("comments/{id}")
    suspend fun getReviewsByMovieId(@Path("id") movieId: Int): Response<List<ReviewDto>>
}