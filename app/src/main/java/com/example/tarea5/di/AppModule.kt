package com.example.tarea5.di

import com.example.tarea5.crud.ApiService
import com.example.tarea5.crud.CrudRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient // <-- IMPORTANTE: Añadir este import
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit // <-- IMPORTANTE: Y este también
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // ... (el provider de FirebaseAuth se queda igual)
    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    // --- Configuración de Retrofit para el CRUD ---

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient { // <-- NUEVA FUNCIÓN
        return OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS) // Aumentamos el timeout a 60 segundos
            .writeTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://cursos-api-43gs.onrender.com/api/") // <-- LA CORRECCIÓN
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideCrudRepository(apiService: ApiService): CrudRepository {
        return CrudRepository(apiService)
    }
}