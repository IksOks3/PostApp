package com.joco.shelfandfeed.domain.usecase

import com.joco.shelfandfeed.data.room.model.Book
import com.joco.shelfandfeed.domain.extension.isWrittenAfter2000
import com.joco.shelfandfeed.domain.repository.BookRepository
import javax.inject.Inject

class AddBookUseCase @Inject constructor(
    private val bookRepository: BookRepository
) {
    suspend operator fun invoke(book: Book) {
        val bookToSave = book.copy(isBookNew = book.isWrittenAfter2000())
        bookRepository.insertBook(bookToSave)
    }
}