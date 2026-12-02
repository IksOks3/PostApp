package com.joco.zadatak4.domain

interface  PostRepository {

    suspend fun getPosts(): List<Post>
}