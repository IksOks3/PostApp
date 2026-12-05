package com.joco.zadatak4.domain

interface  PostRepository {

    suspend fun getPosts(): List<Post>
    suspend fun getPostById(id: String): Post
    suspend fun createPost(title: String, body: String, userId: Int): Post
    suspend fun deletePost(id: String)
    suspend fun editPost(id: String, body: Post): Post
}