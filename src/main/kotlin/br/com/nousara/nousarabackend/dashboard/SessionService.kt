package br.com.nousara.nousarabackend.dashboard

import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class SessionService {

    private val sessions = listOf(
        SessionResponse(
            id = 1L,
            professional = "Dra. Juliana Santos",
            specialty = "Psicologia Clínica",
            date = "14/08/2026",
            time = "14:00 - 15:00",
            status = "Agendada",
            modality = "Online",
            sessionLink = "https://meet.nousara.com/sessions/1",
            canReschedule = true,
            canCancel = true,
            canJoin = true
        ),
        SessionResponse(
            id = 2L,
            professional = "Dr. Carlos Mendes",
            specialty = "Psicologia Cognitivo-Comportamental",
            date = "21/08/2026",
            time = "10:00 - 11:00",
            status = "Agendada",
            modality = "Presencial",
            sessionLink = null,
            canReschedule = true,
            canCancel = true,
            canJoin = false
        ),
        SessionResponse(
            id = 3L,
            professional = "Dra. Juliana Santos",
            specialty = "Psicologia Clínica",
            date = "31/07/2026",
            time = "14:00 - 15:00",
            status = "Realizada",
            modality = "Online",
            sessionLink = "https://meet.nousara.com/sessions/3",
            additionalInformation = "Sessão concluída com foco em estratégias para manejo da ansiedade."
        ),
        SessionResponse(
            id = 4L,
            professional = "Dra. Juliana Santos",
            specialty = "Psicologia Clínica",
            date = "24/07/2026",
            time = "14:00 - 15:00",
            status = "Realizada",
            modality = "Presencial",
            sessionLink = null,
            additionalInformation = "Sessão concluída com acompanhamento da evolução emocional semanal."
        ),
        SessionResponse(
            id = 5L,
            professional = "Dr. Carlos Mendes",
            specialty = "Psicologia Cognitivo-Comportamental",
            date = "17/07/2026",
            time = "10:00 - 11:00",
            status = "Remarcada",
            modality = "Online",
            sessionLink = "https://meet.nousara.com/sessions/5",
            additionalInformation = "Sessão remarcada a pedido do paciente."
        )
    )

    fun getUpcomingSessions(): List<SessionResponse> {
        return sessions.filter { it.status == "Agendada" }
    }

    fun getProfessionalFollowUp(): ProfessionalFollowUpResponse {
        val professionalSession = getUpcomingSessions().first()

        return ProfessionalFollowUpResponse(
            id = 1L,
            name = professionalSession.professional,
            specialty = professionalSession.specialty,
            crp = "CRP 06/123456",
            approach = "Terapia Cognitivo-Comportamental",
            followingSince = "Março de 2026"
        )
    }

    fun getSessionHistory(): List<SessionResponse> {
        return sessions.filter { it.status != "Agendada" }
    }

    fun getNextSessionSummary(): NextSessionResponse {
        val nextSession = getUpcomingSessions().first()

        return NextSessionResponse(
            professional = nextSession.professional,
            specialty = nextSession.specialty,
            date = nextSession.date,
            time = nextSession.time
        )
    }

    fun getSessionHistorySummary(): List<SessionHistoryResponse> {
        return getSessionHistory().map { session ->
            SessionHistoryResponse(
                professional = session.professional,
                date = session.date,
                time = session.time,
                status = session.status
            )
        }
    }

    fun rescheduleSession(
        id: Long,
        request: SessionRescheduleRequest
    ): SessionActionResponse {
        getAvailableSessionById(id)

        return SessionActionResponse(
            success = true,
            message = "Sessão remarcada com sucesso.",
            sessionId = id,
            status = "Remarcada",
            date = request.date,
            time = request.time
        )
    }

    fun cancelSession(id: Long): SessionActionResponse {
        getAvailableSessionById(id)

        return SessionActionResponse(
            success = true,
            message = "Sessão cancelada com sucesso.",
            sessionId = id,
            status = "Cancelada"
        )
    }

    fun getSessionById(id: Long): SessionResponse {
        return sessions.find { it.id == id }
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Sessão não encontrada.")
    }

    private fun getAvailableSessionById(id: Long): SessionResponse {
        val session = getSessionById(id)

        if (session.status != "Agendada") {
            throw ResponseStatusException(
                HttpStatus.CONFLICT,
                "Apenas sessões agendadas podem ser alteradas."
            )
        }

        return session
    }
}
