package com.example.mychat.data.model

data class NewsArticle(
    val id: String,
    val title: String,
    val summary: String,
    val content: String,
    val publishDate: String,
    val author: String,
    val imageUrl: String? = null,
    val category: String = "Electric Vehicles"
)
