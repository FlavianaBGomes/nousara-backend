package br.com.nousara.nousarabackend.dashboard

import org.springframework.stereotype.Service

@Service
class EmotionalCheckInService {

    fun getEmotionalCheckInOptions(): EmotionalCheckInResponse {
        return EmotionalCheckInResponse(
            emotions = listOf(
                "Medo",
                "Tristeza",
                "Raiva",
                "Alegria",
                "Vergonha"
            ),
            allowCustomEmotion = true,
            physicalReactions = listOf(
                "Sudorese",
                "Palpitação",
                "Falta de ar",
                "Tontura",
                "Tremor",
                "Dor no peito",
                "Tensão muscular",
                "Frio na barriga",
                "Cansaço",
                "Agitação"
            ),
            allowCustomPhysicalReaction = true,
            sleepQualities = listOf(
                "Muito ruim",
                "Ruim",
                "Regular",
                "Bom",
                "Muito bom"
            )
        )
    }

    fun register(request: EmotionalCheckInRequest): EmotionalCheckInSuccessResponse {
        return EmotionalCheckInSuccessResponse(
            success = true,
            message = "Check-in emocional registrado com sucesso.",
            mainEmotion = request.mainEmotion,
            customEmotion = request.customEmotion,
            intensity = request.intensity,
            observation = request.observation,
            physicalReactions = request.physicalReactions,
            customPhysicalReaction = request.customPhysicalReaction,
            sleepQuality = request.sleepQuality
        )
    }
}
