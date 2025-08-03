package com.gustavo

import com.gustavo.mongo.MongoService
import com.gustavo.mongo.mongoRoutes
import com.gustavo.url_shortener.ShortUrlService
import com.gustavo.url_shortener.shortUrlRoutes
import io.ktor.server.application.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject

fun Application.configureRouting() {
    val mongoService by inject<MongoService>()
    val shortUrlService by inject<ShortUrlService>()
    routing {
        mongoRoutes(mongoService)
        shortUrlRoutes(shortUrlService)
    }
}
