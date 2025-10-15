package pe.edu.upc.movieapp.features.movies.data.local.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_movies")
data class MovieEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val year: Int,
    val rating: Double,
    val imageUrl: String,
    val synopsis: String,
    val director: String
)