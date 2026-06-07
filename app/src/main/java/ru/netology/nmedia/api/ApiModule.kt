package ru.netology.nmedia.api

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import ru.netology.nmedia.BuildConfig
import javax.inject.Inject
import javax.inject.Singleton

// 1. Убираем object, делаем обычный класс.
// 2. Добавляем аннотацию @Inject к конструктору.
//    Hilt увидит эту пометку и поймет, что может сам создать экземпляр этого класса.
@Module
@InstallIn(SingletonComponent::class)
class ApiModule @Inject constructor() {

    // Метод для создания OkHttpClient остается с @Provides
    @Singleton
    @Provides
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    // Метод для создания Retrofit остается с @Provides
    @Singleton
    @Provides
    fun provideRetrofit(client: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("${BuildConfig.BASE_URL}/api/slow/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
    }

    // Метод для создания сервиса остается с @Provides
    @Singleton
    @Provides
    fun providePostsApiService(retrofit: Retrofit): PostsApiService {
        return retrofit.create(PostsApiService::class.java)
    }
}