package ru.netology.nmedia.db

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import ru.netology.nmedia.dao.PostDao

@Module
@InstallIn(SingletonComponent::class)
class DataBaseModule {
    @Singleton
    @Provides
    fun provideAppDatabase(
        // @ApplicationContext - это специальный квалификатор Hilt.
        // Он просит Hilt внедрить сюда контекст всего приложения,
        // а не конкретной Activity или Service.
        @ApplicationContext context: Context
    ): AppDb {
        // Здесь мы используем ваш старый билдер, но без ручного управления синглтоном.
        return Room.databaseBuilder(
            context,
            AppDb::class.java,
            "app.db"
        )
            .fallbackToDestructiveMigration() // Оставляем вашу логику миграций
            .build()


    }

    @Provides
    fun providePostDao(db: AppDb): PostDao {
        return db.postDao()
    }
}

