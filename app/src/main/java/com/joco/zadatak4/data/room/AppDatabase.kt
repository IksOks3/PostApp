package com.joco.zadatak4.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.joco.zadatak4.data.room.dao.BookDao
import com.joco.zadatak4.data.room.dao.CategoryDao
import com.joco.zadatak4.data.room.model.Book
import com.joco.zadatak4.data.room.model.Category

@Database(
    entities = [Book::class, Category::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao

    abstract fun categoryDao(): CategoryDao
}