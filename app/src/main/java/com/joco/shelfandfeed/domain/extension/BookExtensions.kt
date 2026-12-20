package com.joco.shelfandfeed.domain.extension

import com.joco.shelfandfeed.data.room.model.Book

fun Book.isWrittenAfter2000(): Boolean = year > 2000