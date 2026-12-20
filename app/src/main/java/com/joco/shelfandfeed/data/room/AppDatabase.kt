package com.joco.shelfandfeed.data.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.joco.shelfandfeed.data.room.dao.BookDao
import com.joco.shelfandfeed.data.room.dao.CategoryDao
import com.joco.shelfandfeed.data.room.model.Book
import com.joco.shelfandfeed.data.room.model.Category

@Database(
    entities = [Book::class, Category::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao

    abstract fun categoryDao(): CategoryDao
}