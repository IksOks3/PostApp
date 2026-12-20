package com.joco.zadatak4.domain.usecase

import com.joco.zadatak4.data.room.model.Book
import com.joco.zadatak4.domain.extension.isWrittenAfter2000
import com.joco.zadatak4.domain.repository.BookRepository
import javax.inject.Inject

class AddBookUseCase @Inject constructor(
    private val bookRepository: BookRepository
) {
    suspend operator fun invoke(book: Book) {
        val bookToSave = book.copy(isBookNew = book.isWrittenAfter2000())
        bookRepository.insertBook(bookToSave)
    }
}