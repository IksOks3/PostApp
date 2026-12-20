package com.joco.shelfandfeed.data

data class CreatePostRequest(
    val title: String,
    val body: String,
    val userId: Int
)