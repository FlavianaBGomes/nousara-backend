package br.com.nousara.nousarabackend.dashboard

import jakarta.validation.constraints.NotBlank

data class SessionRescheduleRequest(
    @field:NotBlank
    val date: String,
    @field:NotBlank
    val time: String
)
