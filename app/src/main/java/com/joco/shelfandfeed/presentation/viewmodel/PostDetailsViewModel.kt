package com.joco.shelfandfeed.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joco.shelfandfeed.data.State
import com.joco.shelfandfeed.domain.Post
import com.joco.shelfandfeed.domain.usecase.GetPostByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class PostDetailsViewModel @Inject constructor(
    private val getPostByIdUseCase: GetPostByIdUseCase
) : ViewModel() {

    private val _post = MutableStateFlow<State<Post>>(State.Loading())
    val post = _post.asStateFlow()

    fun loadPost(id: String) {
        viewModelScope.launch {
            _post.value = State.Loading()

            try {
                val loadedPost = getPostByIdUseCase.getPostById(id)
                _post.value = State.Success(loadedPost)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _post.value = State.Error("Učitavanje posta nije uspjelo.")
            }
        }
    }
}