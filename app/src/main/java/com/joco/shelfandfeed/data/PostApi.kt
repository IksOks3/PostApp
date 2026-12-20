package com.joco.shelfandfeed.data

import com.joco.shelfandfeed.domain.Post
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.Response
import retrofit2.http.PUT

interface PostApi {

    @GET("posts")
    suspend fun getPosts() : List<Post>

    @GET("posts/{id}")
    suspend fun getPostById(
        @Path("id") id: String
    ): Post

    @POST("posts")
    suspend fun createPost(
        @Body request: CreatePostRequest
    ): Post

    @DELETE("posts/{id}")
    suspend fun deletePost(@Path("id") id: String): Response<Void>

    @PUT("posts/{id}")
    suspend fun editPost(
        @Path("id") id: String,
        @Body body: Post
    ): Post
}