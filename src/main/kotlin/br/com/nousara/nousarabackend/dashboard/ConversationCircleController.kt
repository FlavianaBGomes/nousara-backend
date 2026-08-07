package br.com.nousara.nousarabackend.dashboard

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/conversation-circles")
class ConversationCircleController(
    private val conversationCircleService: ConversationCircleService
) {

    @GetMapping
    fun getConversationCircles(): List<ConversationCircleResponse> {
        return conversationCircleService.getConversationCircles()
    }

    @GetMapping("/{id}")
    fun getConversationCircleById(@PathVariable id: Long): ConversationCircleResponse {
        return conversationCircleService.getConversationCircleById(id)
    }
}
