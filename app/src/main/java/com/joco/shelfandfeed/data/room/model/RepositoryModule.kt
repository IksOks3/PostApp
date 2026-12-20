package com.joco.shelfandfeed.data.room.model

import com.joco.shelfandfeed.data.repository.BookRepositoryImpl
import com.joco.shelfandfeed.domain.repository.BookRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.joco.shelfandfeed.data.repository.CategoryRepositoryImpl
import com.joco.shelfandfeed.domain.repository.CategoryRepository

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindBookRepository(
        implementation: BookRepositoryImpl
    ): BookRepository

    @Binds
    abstract fun bindCategoryRepository(
        implementation: CategoryRepositoryImpl
    ): CategoryRepository
}