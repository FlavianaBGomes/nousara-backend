package br.com.nousara.nousarabackend.dashboard

data class EmotionalEventResponse(
    val id: Long,
    val title: String,
    val date: String,
    val category: String
)
