package br.com.nousara.nousarabackend.dashboard

data class EmotionalJourneyResponse(
    val averageMood: Double,
    val anxiety: Double,
    val sleep: Double,
    val records: Int,
    val weeklyGrowth: Int,
    val history: List<EmotionalJourneyHistoryResponse> = emptyList(),
    val predominantEmotion: String = "",
    val checkInOptions: EmotionalCheckInResponse? = null,
    val identifiedPatterns: List<EmotionalPatternResponse> = emptyList(),
    val importantEvents: List<EmotionalEventResponse> = emptyList(),
    val personalizedSuggestions: EmotionalJourneySuggestionsResponse? = null
)
