package com.gustavo.url_shortener

import io.ktor.server.plugins.*

class ShortUrlService(
    private val shortUrlRepo: ShortUrlRepo,
    private val keyGenerationService: KeyGenerationService
) {
    suspend fun createShortUrl(request: ShortUrlRequest): String {
        val hashedKey = keyGenerationService.consumeAvailableKey()
        val shortUrl = request.toShortenedUrl(hashedKey)

         shortUrlRepo.createUrl(shortUrl)
        return hashedKey
    }

    suspend fun getShortUrlByKey(key: String): ShortenedUrl {
        return shortUrlRepo.getShortUrlByKey(key) ?: throw BadRequestException("Key not found")
    }
}