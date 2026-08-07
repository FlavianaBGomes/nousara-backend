package br.com.nousara.nousarabackend.dashboard

import org.springframework.stereotype.Service

@Service
class EmotionalJourneyService(
    private val emotionalCheckInService: EmotionalCheckInService,
    private val contentService: ContentService,
    private val conversationCircleService: ConversationCircleService,
    private val sessionService: SessionService
) {

    fun getEmotionalJourney(): EmotionalJourneyResponse {
        return EmotionalJourneyResponse(
            averageMood = 7.1,
            anxiety = 3.6,
            sleep = 8.2,
            records = 7,
            weeklyGrowth = 15,
            predominantEmotion = "Alegria",
            checkInOptions = emotionalCheckInService.getEmotionalCheckInOptions(),
            history = listOf(
                EmotionalJourneyHistoryResponse(
                    date = "11/04/2026",
                    mood = 6.5,
                    anxiety = 4.2,
                    sleepQuality = 7.5
                ),
                EmotionalJourneyHistoryResponse(
                    date = "12/04/2026",
                    mood = 7.0,
                    anxiety = 3.8,
                    sleepQuality = 8.0
                ),
                EmotionalJourneyHistoryResponse(
                    date = "13/04/2026",
                    mood = 6.8,
                    anxiety = 4.0,
                    sleepQuality = 7.8
                ),
                EmotionalJourneyHistoryResponse(
                    date = "14/04/2026",
                    mood = 7.2,
                    anxiety = 3.5,
                    sleepQuality = 8.2
                ),
                EmotionalJourneyHistoryResponse(
                    date = "15/04/2026",
                    mood = 7.5,
                    anxiety = 3.2,
                    sleepQuality = 8.5
                ),
                EmotionalJourneyHistoryResponse(
                    date = "16/04/2026",
                    mood = 7.3,
                    anxiety = 3.4,
                    sleepQuality = 8.3
                ),
                EmotionalJourneyHistoryResponse(
                    date = "17/04/2026",
                    mood = 7.4,
                    anxiety = 3.1,
                    sleepQuality = 8.7
                )
            ),
            identifiedPatterns = listOf(
                EmotionalPatternResponse(
                    id = 1L,
                    title = "Sono e ansiedade",
                    description = "A ansiedade foi mais intensa nos dias em que a qualidade do sono esteve mais baixa.",
                    category = "Sono"
                ),
                EmotionalPatternResponse(
                    id = 2L,
                    title = "Melhora gradual do humor",
                    description = "O humor apresentou evolução positiva ao longo dos últimos sete dias.",
                    category = "Humor"
                )
            ),
            importantEvents = listOf(
                EmotionalEventResponse(
                    id = 1L,
                    title = "Dia com maior ansiedade",
                    date = "11/04/2026",
                    category = "Ansiedade"
                ),
                EmotionalEventResponse(
                    id = 2L,
                    title = "Melhor qualidade de sono",
                    date = "17/04/2026",
                    category = "Sono"
                )
            ),
            personalizedSuggestions = EmotionalJourneySuggestionsResponse(
                recommendedContents = contentService.getRecommendedContents(),
                recommendedConversationCircles = conversationCircleService
                    .getConversationCircles()
                    .take(2),
                nextSession = sessionService.getNextSessionSummary()
            )
        )
    }
}
