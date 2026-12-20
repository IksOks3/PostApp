package com.joco.zadatak4.domain.extension

import com.joco.zadatak4.data.room.model.Book

fun Book.isWrittenAfter2000(): Boolean = year > 2000