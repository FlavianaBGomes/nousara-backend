package br.com.nousara.nousarabackend.dashboard

data class SessionActionResponse(
    val success: Boolean,
    val message: String,
    val sessionId: Long,
    val status: String,
    val date: String? = null,
    val time: String? = null
)
