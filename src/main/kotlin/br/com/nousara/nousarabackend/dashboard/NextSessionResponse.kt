package br.com.nousara.nousarabackend.dashboard

data class NextSessionResponse(
    val professional: String,
    val specialty: String,
    val date: String,
    val time: String
)