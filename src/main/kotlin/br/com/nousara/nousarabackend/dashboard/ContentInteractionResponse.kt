package br.com.nousara.nousarabackend.dashboard

data class ContentInteractionResponse(
    val success: Boolean,
    val message: String,
    val contentId: Long,
    val interaction: String
)
