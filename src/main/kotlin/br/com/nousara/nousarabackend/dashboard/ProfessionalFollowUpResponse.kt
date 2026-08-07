package br.com.nousara.nousarabackend.dashboard

data class ProfessionalFollowUpResponse(
    val id: Long,
    val name: String,
    val specialty: String,
    val crp: String,
    val approach: String,
    val followingSince: String
)
