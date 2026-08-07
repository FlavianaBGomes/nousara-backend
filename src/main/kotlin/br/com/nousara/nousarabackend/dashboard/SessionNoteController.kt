package br.com.nousara.nousarabackend.dashboard

import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/session-notes")
class SessionNoteController(
    private val sessionNoteService: SessionNoteService
) {

    @PostMapping
    fun createNote(
        @Valid @RequestBody request: SessionNoteCreateRequest
    ): SessionNoteResponse {
        return sessionNoteService.createNote(request)
    }

    @GetMapping
    fun getNotes(): List<SessionNoteResponse> {
        return sessionNoteService.getNotes()
    }
}
