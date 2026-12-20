package com.joco.shelfandfeed.data.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.joco.shelfandfeed.data.room.model.Book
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

    @Query(
        """
    SELECT * FROM books
    WHERE title LIKE '%' || :query || '%'
       OR author LIKE '%' || :query || '%'
    ORDER BY
        CASE WHEN :ascending = 1 THEN title END ASC,
        CASE WHEN :ascending = 0 THEN title END DESC,
        id ASC
    """
    )
    fun searchBooks(query: String, ascending: Boolean?): Flow<List<Book>>
}