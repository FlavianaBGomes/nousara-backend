package br.com.nousara.nousarabackend.dashboard

import jakarta.validation.constraints.NotBlank

data class SessionNoteCreateRequest(
    @field:NotBlank
    val text: String,
    val sessionId: Long? = null
)
