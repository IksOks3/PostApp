package com.joco.zadatak4.data.room

import android.content.Context
import androidx.room.Room
import com.joco.zadatak4.data.room.dao.BookDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "book_manager_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideBookDao(
        database: AppDatabase
    ): BookDao {
        return database.bookDao()
    }
}