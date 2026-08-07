package br.com.nousara.nousarabackend.dashboard

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/contents")
class ContentController(
    private val contentService: ContentService
) {

    @GetMapping
    fun getContents(
        @RequestParam(required = false) search: String?,
        @RequestParam(required = false) theme: String?,
        @RequestParam(required = false) author: String?,
        @RequestParam(required = false) category: String?
    ): List<RecommendedContentResponse> {
        return contentService.getContents(search, theme, author, category)
    }

    @GetMapping("/recommended")
    fun getRecommendedContents(): List<RecommendedContentResponse> {
        return contentService.getRecommendedContents()
    }

    @GetMapping("/categories")
    fun getCategories(): List<String> {
        return contentService.getCategories()
    }

    @PostMapping("/{id}/like")
    fun likeContent(@PathVariable id: Long): ContentInteractionResponse {
        return contentService.likeContent(id)
    }

    @PostMapping("/{id}/favorite")
    fun favoriteContent(@PathVariable id: Long): ContentInteractionResponse {
        return contentService.favoriteContent(id)
    }

    @PostMapping("/{id}/view")
    fun viewContent(@PathVariable id: Long): ContentInteractionResponse {
        return contentService.viewContent(id)
    }

    @GetMapping("/{id}")
    fun getContentById(@PathVariable id: Long): ContentDetailsResponse {
        return contentService.getContentById(id)
    }
}
