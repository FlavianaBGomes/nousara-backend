package br.com.nousara.nousarabackend.dashboard

import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/sessions")
class SessionController(
    private val sessionService: SessionService
) {

    @GetMapping("/upcoming")
    fun getUpcomingSessions(): List<SessionResponse> {
        return sessionService.getUpcomingSessions()
    }

    @GetMapping("/professional")
    fun getProfessionalFollowUp(): ProfessionalFollowUpResponse {
        return sessionService.getProfessionalFollowUp()
    }

    @GetMapping("/history")
    fun getSessionHistory(): List<SessionResponse> {
        return sessionService.getSessionHistory()
    }

    @PatchMapping("/{id}/reschedule")
    fun rescheduleSession(
        @PathVariable id: Long,
        @Valid @RequestBody request: SessionRescheduleRequest
    ): SessionActionResponse {
        return sessionService.rescheduleSession(id, request)
    }

    @PatchMapping("/{id}/cancel")
    fun cancelSession(@PathVariable id: Long): SessionActionResponse {
        return sessionService.cancelSession(id)
    }

    @GetMapping("/{id}")
    fun getSessionById(@PathVariable id: Long): SessionResponse {
        return sessionService.getSessionById(id)
    }
}
