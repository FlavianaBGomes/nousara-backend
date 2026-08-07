package br.com.nousara.nousarabackend.dashboard

data class ConversationCircleResponse(
    val title: String,
    val facilitator: String,
    val date: String,
    val time: String,
    val participants: Int,
    val capacity: Int,
    val status: String,
    val id: Long = 0L,
    val description: String = ""
)
