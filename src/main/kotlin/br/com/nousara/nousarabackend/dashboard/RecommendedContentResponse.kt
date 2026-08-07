package br.com.nousara.nousarabackend.dashboard

data class RecommendedContentResponse(
    val id: Long,
    val title: String,
    val category: String,
    val author: String,
    val readingTime: String,
    val thumbnail: String?,
    val summary: String,
    val authorId: Long = 0L,
    val theme: String = "",
    val publicationDate: String = "",
    val views: Int = 0,
    val likes: Int = 0,
    val recommended: Boolean = false
)
