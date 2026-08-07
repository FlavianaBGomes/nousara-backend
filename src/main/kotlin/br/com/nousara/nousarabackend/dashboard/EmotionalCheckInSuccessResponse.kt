package br.com.nousara.nousarabackend.dashboard

data class EmotionalCheckInSuccessResponse(
    val success: Boolean,
    val message: String,
    val mainEmotion: String,
    val customEmotion: String?,
    val intensity: Int,
    val observation: String?,
    val physicalReactions: List<String> = emptyList(),
    val customPhysicalReaction: String? = null,
    val sleepQuality: String? = null
)
