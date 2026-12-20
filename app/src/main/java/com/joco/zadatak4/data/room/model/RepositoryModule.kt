package com.joco.zadatak4.data.room.model

import com.joco.zadatak4.data.repository.BookRepositoryImpl
import com.joco.zadatak4.domain.repository.BookRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindBookRepository(
        implementation: BookRepositoryImpl
    ): BookRepository
}