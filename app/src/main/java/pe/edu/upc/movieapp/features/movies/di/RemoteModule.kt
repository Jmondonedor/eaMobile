package pe.edu.upc.movieapp.features.movies.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import pe.edu.upc.movieapp.features.movies.data.remote.service.MovieService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RemoteModule {

    @Provides
    @Singleton
    @Named("movieUrl")
    fun provideMovieApiBaseUrl(): String {
        return "https://movieapp-buckehh3b8d9b0b3.eastus-01.azurewebsites.net/"
    }

    @Provides
    @Singleton
    @Named("movieRetrofit")
    fun provideMovieRetrofit(@Named("movieUrl") url: String): Retrofit {
        return Retrofit.Builder()
            .baseUrl(url)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideMovieService(@Named("movieRetrofit") retrofit: Retrofit): MovieService {
        return retrofit.create(MovieService::class.java)
    }
}