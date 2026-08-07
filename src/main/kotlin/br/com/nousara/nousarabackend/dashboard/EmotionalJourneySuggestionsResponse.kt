package br.com.nousara.nousarabackend.dashboard

data class EmotionalJourneySuggestionsResponse(
    val recommendedContents: List<RecommendedContentResponse>,
    val recommendedConversationCircles: List<ConversationCircleResponse>,
    val nextSession: NextSessionResponse
)
