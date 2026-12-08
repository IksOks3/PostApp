package com.joco.zadatak4.data.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.joco.zadatak4.data.room.model.Book
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(book: Book)

    @Query("SELECT * FROM books")
    fun getAllBooks() : Flow<List<Book>>

    @Query("SELECT * FROM books ORDER BY title ASC")
    fun getBooksByTitleAsc(): Flow<List<Book>>

    @Query("SELECT * FROM books ORDER BY title DESC")
    fun getBooksByTitleDesc(): Flow<List<Book>>

    @Query("UPDATE books SET isAvailable = :isAvailable WHERE id = :bookId")
    suspend fun updateAvailability(bookId: Int, isAvailable: Boolean)

    @Query("DELETE FROM books WHERE id = :bookId")
    suspend fun deleteBook(bookId: Int)
}