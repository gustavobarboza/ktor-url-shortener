package com.gustavo.mongo

import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.mongoRoutes(mongoService: MongoService) {
    route("/mongo/collections") {
        get {
            val listCollectionNames = mongoService.listCollectionNames()
            call.respond(mapOf("collectionNames" to listCollectionNames))
        }
        post("/{collection}") {
            val collection = call.parameters["collection"] ?: return@post call.respond(HttpStatusCode.BadRequest)
            mongoService.createCollection(collection)
            call.respond(HttpStatusCode.Created)
        }
        delete("/{collection}") {
            val collection = call.parameters["collection"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
            mongoService.dropCollection(collection)
            call.respond(HttpStatusCode.OK)
        }
    }
}