package com.joco.shelfandfeed.data.room.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true)
    val id : Int = 0,
    val title : String,
    val author : String,
    val genre : String,
    val year : Int,
    val description : String,
    val isAvailable : Boolean = true,
    @ColumnInfo(defaultValue = "0")
    val isBookNew: Boolean = false
)