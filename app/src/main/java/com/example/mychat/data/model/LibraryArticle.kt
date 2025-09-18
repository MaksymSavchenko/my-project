package com.example.mychat.data.model

data class LibraryArticle(
    val id: String,
    val title: String,
    val summary: String,
    val content: String,
    val author: String,
    val publishDate: String,
    val tags: List<String> = emptyList(),
    val readingTimeMinutes: Int,
    val category: String = "Electric Vehicles",
    val difficulty: String = "Beginner" // Beginner, Intermediate, Advanced
)
