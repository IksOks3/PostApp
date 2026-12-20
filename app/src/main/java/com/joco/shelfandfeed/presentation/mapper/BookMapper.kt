package com.joco.shelfandfeed.presentation.mapper

import com.joco.shelfandfeed.data.room.model.Book
import com.joco.shelfandfeed.presentation.model.BookUiModel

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