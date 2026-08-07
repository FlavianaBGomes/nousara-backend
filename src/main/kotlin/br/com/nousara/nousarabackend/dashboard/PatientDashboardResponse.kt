package br.com.nousara.nousarabackend.dashboard

data class PatientDashboardResponse(
    val patientName: String,
    val currentStreak: Int,
    val dailyInsight: String,
    val emotionalJourney: EmotionalJourneyResponse,
    val nextSession: NextSessionResponse,
    val sessionHistory: List<SessionHistoryResponse>,
    val conversationCircles: List<ConversationCircleResponse>,
    val recommendedContents: List<RecommendedContentResponse>,
    val emotionalCheckIn: EmotionalCheckInResponse,
)
