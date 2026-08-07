package br.com.nousara.nousarabackend.dashboard

data class EmotionalJourneyHistoryResponse(
    val date: String,
    val mood: Double,
    val anxiety: Double,
    val sleepQuality: Double
)
