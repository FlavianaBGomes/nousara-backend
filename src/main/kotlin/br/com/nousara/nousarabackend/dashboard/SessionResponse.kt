package br.com.nousara.nousarabackend.dashboard

data class SessionResponse(
    val id: Long,
    val professional: String,
    val specialty: String,
    val date: String,
    val time: String,
    val status: String,
    val modality: String,
    val sessionLink: String?,
    val canReschedule: Boolean = false,
    val canCancel: Boolean = false,
    val canJoin: Boolean = false,
    val additionalInformation: String? = null
)
