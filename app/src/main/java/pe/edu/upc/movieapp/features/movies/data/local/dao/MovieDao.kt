package pe.edu.upc.movieapp.features.movies.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import pe.edu.upc.movieapp.features.movies.data.local.models.MovieEntity

@Dao
interface MovieDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movie: MovieEntity)

    @Delete
    suspend fun delete(movie: MovieEntity)

    @Query("SELECT * FROM favorite_movies")
    suspend fun fetchAll(): List<MovieEntity>

    @Query("SELECT * FROM favorite_movies WHERE id = :id")
    suspend fun fetchById(id: Int): MovieEntity?
}
