package br.com.nousara.nousarabackend.dashboard

import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern

data class EmotionalCheckInRequest(
    @field:NotBlank
    val mainEmotion: String,
    val customEmotion: String? = null,
    @field:Min(1)
    @field:Max(10)
    val intensity: Int,
    val observation: String? = null,
    val physicalReactions: List<String> = emptyList(),
    val customPhysicalReaction: String? = null,
    @field:Pattern(regexp = "Muito ruim|Ruim|Regular|Bom|Muito bom")
    val sleepQuality: String? = null
)
