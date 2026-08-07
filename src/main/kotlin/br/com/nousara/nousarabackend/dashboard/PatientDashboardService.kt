package br.com.nousara.nousarabackend.dashboard

import org.springframework.stereotype.Service

@Service
class PatientDashboardService(
    private val emotionalJourneyService: EmotionalJourneyService,
    private val emotionalCheckInService: EmotionalCheckInService,
    private val sessionService: SessionService,
    private val conversationCircleService: ConversationCircleService,
    private val contentService: ContentService
) {

    fun getDashboard(): PatientDashboardResponse {
        return PatientDashboardResponse(
            patientName = "Ana",
            currentStreak = 7,
            dailyInsight = "Você registrou mais ansiedade em dias com menos sono.",
            emotionalCheckIn = emotionalCheckInService.getEmotionalCheckInOptions(),
            emotionalJourney = emotionalJourneyService.getEmotionalJourney(),
            nextSession = sessionService.getNextSessionSummary(),
            sessionHistory = sessionService.getSessionHistorySummary(),
            conversationCircles = conversationCircleService.getConversationCircles(),
            recommendedContents = contentService.getContents()
        )
    }
}
