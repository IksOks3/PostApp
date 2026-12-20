package com.joco.shelfandfeed.data.repository

import com.joco.shelfandfeed.data.room.dao.BookDao
import com.joco.shelfandfeed.data.room.model.Book
import com.joco.shelfandfeed.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor(
    private val bookDao: BookDao
) : BookRepository {

    override suspend fun insertBook(book: Book) {
        bookDao.insertBook(book)
    }

    override fun getAllBooks(): Flow<List<Book>> {
        return bookDao.getAllBooks()
    }

    override fun getBooksByTitleAsc(): Flow<List<Book>> {
        return bookDao.getBooksByTitleAsc()
    }

    override fun getBooksByTitleDesc(): Flow<List<Book>> {
        return bookDao.getBooksByTitleDesc()
    }

    override suspend fun updateAvailability(bookId: Int, isAvailable: Boolean) {
        bookDao.updateAvailability(bookId, isAvailable)
    }

    override suspend fun deleteBook(bookId: Int) {
        bookDao.deleteBook(bookId)
    }

    override fun searchBooks(
        query: String,
        ascending: Boolean?
    ): Flow<List<Book>> {
        return bookDao.searchBooks(query, ascending)
    }
}