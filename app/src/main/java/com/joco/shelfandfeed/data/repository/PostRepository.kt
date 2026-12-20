package com.joco.shelfandfeed.data.repository

import com.joco.shelfandfeed.domain.Post

interface  PostRepository {

    suspend fun getPosts(): List<Post>
    suspend fun getPostById(id: String): Post
    suspend fun createPost(title: String, body: String, userId: Int): Post
    suspend fun deletePost(id: String)
    suspend fun editPost(id: String, body: Post): Post
}