package br.com.nousara.nousarabackend.dashboard

import org.springframework.stereotype.Service

@Service
class SessionNoteService(
    private val sessionService: SessionService
) {

    private val notes = mutableListOf(
        SessionNoteResponse(
            id = 1L,
            text = "Conversar sobre as situações que aumentaram minha ansiedade durante a semana.",
            createdAt = "31/07/2026 15:10",
            sessionId = 3L
        ),
        SessionNoteResponse(
            id = 2L,
            text = "Praticar a técnica de respiração antes da próxima sessão.",
            createdAt = "01/08/2026 09:30",
            sessionId = null
        )
    )

    fun createNote(request: SessionNoteCreateRequest): SessionNoteResponse {
        request.sessionId?.let { sessionService.getSessionById(it) }

        val note = SessionNoteResponse(
            id = (notes.maxOfOrNull { it.id } ?: 0L) + 1L,
            text = request.text,
            createdAt = "07/08/2026 12:00",
            sessionId = request.sessionId
        )

        notes.add(note)
        return note
    }

    fun getNotes(): List<SessionNoteResponse> {
        return notes.toList()
    }
}
