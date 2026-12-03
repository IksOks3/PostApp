package com.joco.zadatak4.data

data class CreatePostRequest(
    val title: String,
    val body: String,
    val userId: Int
)