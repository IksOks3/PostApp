package com.joco.shelfandfeed.domain.repository

import com.joco.shelfandfeed.data.room.model.Book
import kotlinx.coroutines.flow.Flow

interface BookRepository {
    suspend fun insertBook(book: Book)

    fun getAllBooks(): Flow<List<Book>>
    fun getBooksByTitleAsc(): Flow<List<Book>>
    fun getBooksByTitleDesc(): Flow<List<Book>>

    suspend fun updateAvailability(bookId: Int, isAvailable: Boolean)
    suspend fun deleteBook(bookId: Int)

    fun searchBooks(query: String, ascending: Boolean?): Flow<List<Book>>
}