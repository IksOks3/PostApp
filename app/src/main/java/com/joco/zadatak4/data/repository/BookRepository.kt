package com.joco.zadatak4.data.repository

import com.joco.zadatak4.data.room.dao.BookDao
import com.joco.zadatak4.data.room.model.Book
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BookRepository @Inject constructor(
    private val bookDao : BookDao
) {

    suspend fun insertBook(book : Book){
        bookDao.insertBook(book)
    }

    fun getAllBooks() : Flow<List<Book>> {
        return bookDao.getAllBooks()
    }

    fun getBooksByTitleAsc(): Flow<List<Book>> {
        return bookDao.getBooksByTitleAsc()
    }

    fun getBooksByTitleDesc(): Flow<List<Book>> {
        return bookDao.getBooksByTitleDesc()
    }

    suspend fun updateAvailability(bookId: Int, isAvailable: Boolean) {
        bookDao.updateAvailability(bookId, isAvailable)
    }

    suspend fun deleteBook(bookId: Int) {
        bookDao.deleteBook(bookId)
    }
}