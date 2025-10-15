package pe.edu.upc.movieapp.features.movies.data.remote.models

import com.google.gson.annotations.SerializedName

data class MovieDto(
    val id: Int,
    val title: String,
    val year: Int,
    val rating: Double,
    @SerializedName("poster")
    val imageUrl: String,
    @SerializedName("overview")
    val synopsis: String,
    val director: String,
    val genre: String? = null
)