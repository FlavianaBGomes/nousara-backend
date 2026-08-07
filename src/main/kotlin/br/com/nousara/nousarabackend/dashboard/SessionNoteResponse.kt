package br.com.nousara.nousarabackend.dashboard

data class SessionNoteResponse(
    val id: Long,
    val text: String,
    val createdAt: String,
    val sessionId: Long?
)
