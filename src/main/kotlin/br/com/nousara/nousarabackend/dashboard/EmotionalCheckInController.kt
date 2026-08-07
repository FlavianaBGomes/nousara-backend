package br.com.nousara.nousarabackend.dashboard

import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class EmotionalCheckInController(
    private val emotionalCheckInService: EmotionalCheckInService
) {

    @PostMapping("/emotional-check-in")
    fun register(
        @Valid @RequestBody request: EmotionalCheckInRequest
    ): EmotionalCheckInSuccessResponse {
        return emotionalCheckInService.register(request)
    }
}
