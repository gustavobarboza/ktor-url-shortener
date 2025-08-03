package com.gustavo.url_shortener

import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.shortUrlRoutes(shortUrlService: ShortUrlService) {
    route("{key}") {
        get {
            val key = call.parameters["key"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            val shortUrl = shortUrlService.getShortUrlByKey(key)
            call.respondRedirect(shortUrl.originalUrl)
        }
    }
    route("/v1/short-url") {
        post {
            val shortUrlRequest = call.receive<ShortUrlRequest>()
            val shortUrlKey = shortUrlService.createShortUrl(shortUrlRequest)
            call.respond(HttpStatusCode.Created, mapOf("hashedKey" to shortUrlKey))
        }
        get("/{key}") {
            val shortUrlKey = call.parameters["key"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            val shortenedUrl = shortUrlService.getShortUrlByKey(shortUrlKey)
            call.respond(HttpStatusCode.OK, mapOf("shortUrlKey" to shortenedUrl.key))
        }
    }
}