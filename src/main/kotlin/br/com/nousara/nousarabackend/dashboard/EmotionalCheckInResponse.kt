package br.com.nousara.nousarabackend.dashboard

data class EmotionalCheckInResponse(
    val emotions: List<String>,
    val allowCustomEmotion: Boolean,
    val physicalReactions: List<String> = emptyList(),
    val allowCustomPhysicalReaction: Boolean = false,
    val sleepQualities: List<String> = emptyList()
)
