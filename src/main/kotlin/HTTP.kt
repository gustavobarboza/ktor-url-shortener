package com.gustavo

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.plugins.*
import io.ktor.server.plugins.openapi.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.plugins.swagger.*
import io.ktor.server.request.ContentTransformationException
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureHTTP() {
    install(StatusPages) {
        exception<ContentTransformationException> { call, cause ->
            call.respond(status = HttpStatusCode.BadRequest, mapOf("message" to cause.localizedMessage))
        }
        exception<BadRequestException> { call, cause ->
            call.respond(status = HttpStatusCode.BadRequest, mapOf("message" to cause.localizedMessage))
        }
    }
    routing {
        openAPI(path = "openapi")
    }

    routing {
        swaggerUI(path = "swagger-ui")
    }
}
