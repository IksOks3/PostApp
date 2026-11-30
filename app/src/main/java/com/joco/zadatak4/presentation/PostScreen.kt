package com.joco.zadatak4.presentation

import androidx.compose.runtime.Composable
import com.joco.zadatak4.domain.Post

@Composable
fun PostScreen(){
    val firstPost = Post(
        1,
        1,
        "Prvi post",
        "Ovo je probni post"
    )
}