package com.joco.shelfandfeed.presentation.model

data class BookUiModel(
    val id: Int,
    val title: String,
    val author: String,
    val genre: String,
    val year: Int,
    val description: String,
    val isAvailable: Boolean
)