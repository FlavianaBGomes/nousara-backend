package br.com.nousara.nousarabackend.dashboard

import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class ConversationCircleService {

    private val conversationCircles = listOf(
        ConversationCircleResponse(
            id = 1L,
            title = "Ansiedade no Trabalho",
            description = "Um espaço seguro para compartilhar experiências e estratégias sobre ansiedade profissional.",
            facilitator = "Dr. Carlos Mendes",
            date = "18/08/2026",
            time = "18:00",
            participants = 8,
            capacity = 12,
            status = "Em breve"
        ),
        ConversationCircleResponse(
            id = 2L,
            title = "Mindfulness e Meditação",
            description = "Práticas guiadas de atenção plena para promover equilíbrio emocional.",
            facilitator = "Dra. Mariana Costa",
            date = "20/08/2026",
            time = "16:00",
            participants = 6,
            capacity = 10,
            status = "Disponível"
        ),
        ConversationCircleResponse(
            id = 3L,
            title = "Relacionamentos Saudáveis",
            description = "Conversa mediada sobre comunicação, empatia e limites nas relações.",
            facilitator = "Dra. Juliana Santos",
            date = "22/08/2026",
            time = "20:00",
            participants = 5,
            capacity = 12,
            status = "Disponível"
        )
    )

    fun getConversationCircles(): List<ConversationCircleResponse> {
        return conversationCircles
    }

    fun getConversationCircleById(id: Long): ConversationCircleResponse {
        return conversationCircles.find { it.id == id }
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Roda de conversa não encontrada.")
    }
}
