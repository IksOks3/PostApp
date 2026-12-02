package com.joco.zadatak4.data

import com.joco.zadatak4.domain.Post
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface PostApi {

    @GET("posts")
    suspend fun getPosts() : List<Post>

    @POST("users")
    suspend fun createPost(
    )

    @DELETE("users/{id}")
    suspend fun deleteUser(
        @Path ("id") id : String
    )
}