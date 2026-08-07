package br.com.nousara.nousarabackend.dashboard

data class SessionHistoryResponse(
    val professional: String,
    val date: String,
    val time: String,
    val status: String
)