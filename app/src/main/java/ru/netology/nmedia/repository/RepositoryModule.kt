package ru.netology.nmedia.repository

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    // Эта функция говорит Hilt: "Когда тебе понадобится PostRepository,
    // создай экземпляр PostRepositoryImpl и отдай его."
    @Singleton
    @Provides
    fun providePostRepository(impl: PostRepositoryImpl): PostRepository {
        return impl
    }
}