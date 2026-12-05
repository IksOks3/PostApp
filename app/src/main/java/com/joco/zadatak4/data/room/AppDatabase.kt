package com.joco.zadatak4.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.joco.zadatak4.data.room.model.Book
import com.joco.zadatak4.data.room.dao.BookDao

@Database(
    entities = [Book::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao
}