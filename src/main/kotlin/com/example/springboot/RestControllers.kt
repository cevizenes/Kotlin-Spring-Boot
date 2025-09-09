package com.example.springboot

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/articles")
class ArticleController {


    val articles = mutableListOf(
        Article(title = "My title", content = "My content"),
        Article(title = "My title2", content = "My content2"),
        Article(title = "My title3", content = "My content3")
    )

    @GetMapping
    fun getArticle() = articles

    @PostMapping
    fun newArticle(@RequestBody article: Article): Article {
        articles.add(article)
        return article
    }

    @GetMapping("/{slug}")
    fun getArticle(@PathVariable slug: String) =
        articles.find { article -> article.slug == slug } ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)

    @PutMapping("/{slug}")
    fun updateArticle(@RequestBody article: Article, @PathVariable slug: String) : Article {
        val existingArticle = articles.find { article -> article.slug == slug }
        existingArticle?.content = article.content
        return article
    }

    @DeleteMapping("/{slug}")
    fun deleteArticle(@PathVariable slug: String) = articles.removeIf { article -> article.slug == slug }
}