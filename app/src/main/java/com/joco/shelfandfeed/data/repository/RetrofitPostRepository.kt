package com.joco.shelfandfeed.data.repository

import com.joco.shelfandfeed.data.CreatePostRequest
import com.joco.shelfandfeed.data.PostApi
import com.joco.shelfandfeed.domain.Post
import javax.inject.Inject
import javax.inject.Singleton
import retrofit2.HttpException

@Singleton
class RetrofitPostRepository @Inject constructor(
    private val postApi: PostApi
) : PostRepository {

    override suspend fun getPosts(): List<Post> {
        return postApi.getPosts()
    }

    override suspend fun getPostById(id: String): Post {
        return postApi.getPostById(id)
    }

    override suspend fun createPost(
        title: String,
        body: String,
        userId: Int
    ): Post {
        val request = CreatePostRequest(
            title = title,
            body = body,
            userId = userId
        )

        return postApi.createPost(request)
    }
    override suspend fun deletePost(id: String) {
        val response = postApi.deletePost(id)

        if (!response.isSuccessful) {
            throw HttpException(response)
        }
    }

    override suspend fun editPost(id: String, body: Post): Post {
        return postApi.editPost(id, body)
    }
}