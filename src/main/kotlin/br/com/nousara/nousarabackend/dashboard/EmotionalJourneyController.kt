package br.com.nousara.nousarabackend.dashboard

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class EmotionalJourneyController(
    private val emotionalJourneyService: EmotionalJourneyService
) {

    @GetMapping("/emotional-journey")
    fun getEmotionalJourney(): EmotionalJourneyResponse {
        return emotionalJourneyService.getEmotionalJourney()
    }
}
