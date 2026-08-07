package br.com.nousara.nousarabackend.dashboard

import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class ContentService {

    private val contents = listOf(
        ContentDetailsResponse(
            id = 1L,
            title = "Como lidar com a ansiedade no dia a dia",
            category = "Ansiedade",
            author = "Dra. Juliana Santos",
            readingTime = "5 min",
            thumbnail = "https://example.com/images/ansiedade-dia-a-dia.jpg",
            summary = "Estratégias práticas para reconhecer gatilhos e reduzir a ansiedade na rotina.",
            content = "Reconhecer os sinais da ansiedade é o primeiro passo para lidar com ela. Observe seus gatilhos, pratique a respiração consciente e organize pequenas pausas ao longo do dia. Quando os sintomas persistirem, busque apoio profissional.",
            authorId = 1L,
            theme = "Saúde emocional",
            publicationDate = "05/08/2026",
            views = 1240,
            likes = 318,
            recommended = true,
            references = listOf(
                "Organização Mundial da Saúde - Saúde mental",
                "Associação Americana de Psicologia - Ansiedade"
            ),
            tags = listOf("ansiedade", "respiração", "saúde emocional")
        ),
        ContentDetailsResponse(
            id = 2L,
            title = "A importância de uma rotina de sono saudável",
            category = "Sono",
            author = "Dr. Carlos Mendes",
            readingTime = "4 min",
            thumbnail = "https://example.com/images/rotina-sono.jpg",
            summary = "Entenda como pequenos hábitos podem melhorar a qualidade do sono e o bem-estar.",
            content = "Uma rotina regular ajuda o organismo a reconhecer o momento de descansar. Procure manter horários consistentes, reduzir a exposição a telas à noite e preparar um ambiente silencioso e confortável para dormir.",
            authorId = 2L,
            theme = "Hábitos saudáveis",
            publicationDate = "02/08/2026",
            views = 980,
            likes = 205,
            recommended = false,
            references = listOf("Sociedade Brasileira do Sono - Higiene do sono"),
            tags = listOf("sono", "rotina", "bem-estar")
        ),
        ContentDetailsResponse(
            id = 3L,
            title = "Mindfulness para iniciantes",
            category = "Mindfulness",
            author = "Dra. Mariana Costa",
            readingTime = "6 min",
            thumbnail = "https://example.com/images/mindfulness-iniciantes.jpg",
            summary = "Um guia simples para começar a praticar atenção plena em poucos minutos por dia.",
            content = "Comece reservando cinco minutos em um lugar tranquilo. Direcione sua atenção para a respiração e perceba pensamentos e sensações sem julgá-los. A constância é mais importante do que a duração da prática.",
            authorId = 3L,
            theme = "Autocuidado",
            publicationDate = "30/07/2026",
            views = 1560,
            likes = 442,
            recommended = true,
            references = listOf("Mindfulness-Based Stress Reduction - Guia introdutório"),
            tags = listOf("mindfulness", "meditação", "respiração")
        ),
        ContentDetailsResponse(
            id = 4L,
            title = "Construindo relacionamentos mais saudáveis",
            category = "Relacionamentos",
            author = "Dra. Juliana Santos",
            readingTime = "7 min",
            thumbnail = "https://example.com/images/relacionamentos-saudaveis.jpg",
            summary = "Aprenda a fortalecer vínculos por meio do diálogo, da empatia e de limites claros.",
            content = "Relacionamentos saudáveis dependem de comunicação honesta, escuta ativa e respeito aos limites. Expresse suas necessidades com clareza e procure compreender a perspectiva da outra pessoa antes de responder.",
            authorId = 1L,
            theme = "Convivência",
            publicationDate = "27/07/2026",
            views = 870,
            likes = 190,
            recommended = false,
            references = listOf("Conselho Federal de Psicologia - Relações saudáveis"),
            tags = listOf("relacionamentos", "comunicação", "empatia")
        ),
        ContentDetailsResponse(
            id = 5L,
            title = "Autocuidado sem culpa",
            category = "Bem-estar",
            author = "Dra. Mariana Costa",
            readingTime = "5 min",
            thumbnail = "https://example.com/images/autocuidado.jpg",
            summary = "Descubra formas realistas de incluir o autocuidado na rotina e preservar sua saúde emocional.",
            content = "Autocuidado não precisa ser complexo. Alimentação equilibrada, movimento, descanso e momentos de prazer podem fazer parte da rotina. Cuidar de si permite que você se relacione melhor com suas responsabilidades e com outras pessoas.",
            authorId = 3L,
            theme = "Autocuidado",
            publicationDate = "24/07/2026",
            views = 1320,
            likes = 376,
            recommended = true,
            references = listOf("Organização Mundial da Saúde - Bem-estar e autocuidado"),
            tags = listOf("autocuidado", "bem-estar", "saúde emocional")
        )
    )

    fun getContents(
        search: String? = null,
        theme: String? = null,
        author: String? = null,
        category: String? = null
    ): List<RecommendedContentResponse> {
        return contents
            .asSequence()
            .filter { content ->
                search.isNullOrBlank() || content.matchesSearch(search)
            }
            .filter { content ->
                theme.isNullOrBlank() || content.theme.equals(theme, ignoreCase = true)
            }
            .filter { content ->
                author.isNullOrBlank() || content.author.contains(author, ignoreCase = true)
            }
            .filter { content ->
                category.isNullOrBlank() || content.category.equals(category, ignoreCase = true)
            }
            .map { it.toRecommendedContentResponse() }
            .toList()
    }

    fun getRecommendedContents(): List<RecommendedContentResponse> {
        return contents
            .filter { it.recommended }
            .map { it.toRecommendedContentResponse() }
    }

    fun getContentById(id: Long): ContentDetailsResponse {
        val content = getStoredContentById(id)
        val relatedContents = contents
            .filter { related ->
                related.id != id && (
                    related.category.equals(content.category, ignoreCase = true) ||
                        related.tags.any { tag ->
                            content.tags.any { it.equals(tag, ignoreCase = true) }
                        }
                    )
            }
            .take(3)
            .map { it.toRecommendedContentResponse() }

        return content.copy(relatedContents = relatedContents)
    }

    fun getCategories(): List<String> {
        return contents.map { it.category }.distinct().sorted()
    }

    fun likeContent(id: Long): ContentInteractionResponse {
        getStoredContentById(id)
        return successfulInteraction(id, "like", "Conteúdo curtido com sucesso.")
    }

    fun favoriteContent(id: Long): ContentInteractionResponse {
        getStoredContentById(id)
        return successfulInteraction(id, "favorite", "Conteúdo favoritado com sucesso.")
    }

    fun viewContent(id: Long): ContentInteractionResponse {
        getStoredContentById(id)
        return successfulInteraction(id, "view", "Visualização registrada com sucesso.")
    }

    private fun ContentDetailsResponse.toRecommendedContentResponse(): RecommendedContentResponse {
        return RecommendedContentResponse(
            id = id,
            title = title,
            category = category,
            author = author,
            readingTime = readingTime,
            thumbnail = thumbnail,
            summary = summary,
            authorId = authorId,
            theme = theme,
            publicationDate = publicationDate,
            views = views,
            likes = likes,
            recommended = recommended
        )
    }

    private fun ContentDetailsResponse.matchesSearch(search: String): Boolean {
        return title.contains(search, ignoreCase = true) ||
            summary.contains(search, ignoreCase = true) ||
            content.contains(search, ignoreCase = true) ||
            tags.any { it.contains(search, ignoreCase = true) }
    }

    private fun getStoredContentById(id: Long): ContentDetailsResponse {
        return contents.find { it.id == id }
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Conteúdo não encontrado.")
    }

    private fun successfulInteraction(
        id: Long,
        interaction: String,
        message: String
    ): ContentInteractionResponse {
        return ContentInteractionResponse(
            success = true,
            message = message,
            contentId = id,
            interaction = interaction
        )
    }
}
