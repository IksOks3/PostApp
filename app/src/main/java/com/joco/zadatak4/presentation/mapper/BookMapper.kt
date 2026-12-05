package com.joco.zadatak4.presentation.mapper

import com.joco.zadatak4.data.room.model.Book
import com.joco.zadatak4.presentation.model.BookUiModel

fun Book.toUiModel(): BookUiModel {
    return BookUiModel(
        id = this.id,
        title = this.title,
        author = this.author,
        genre = this.genre,
        year = this.year,
        description = this.description,
        isAvailable = this.isAvailable
    )
}