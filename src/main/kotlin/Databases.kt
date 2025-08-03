package com.gustavo

import com.mongodb.kotlin.client.coroutine.MongoDatabase
import com.mongodb.kotlin.client.coroutine.MongoClient
import io.ktor.server.application.*
import io.ktor.server.config.*
import org.koin.ktor.ext.inject

fun Application.connectToMongo(): MongoClient {
    val user = environment.config.tryGetString("db.mongo.user")
    val password = environment.config.tryGetString("db.mongo.password")
    val host = environment.config.tryGetString("db.mongo.host") ?: "127.0.0.1"
    val port = environment.config.tryGetString("db.mongo.port") ?: "27017"
    val maxPoolSize = environment.config.tryGetString("db.mongo.maxPoolSize")?.toInt() ?: 20
    val databaseName = environment.config.tryGetString("db.mongo.database.name") ?: "myDatabase"

    val credentials = user?.let { userVal -> password?.let { passwordVal -> "$userVal:$passwordVal@" } }.orEmpty()
    val uri = "mongodb+srv://$credentials$host/?retryWrites=true&w=majority&appName=mongo-free"

    val mongoClient = MongoClient.create(uri)
    return mongoClient
}

fun Application.getDatabase(): MongoDatabase {
    val client by inject<MongoClient>()
    val databaseName = environment.config.tryGetString("db.mongo.database.name") ?: throw IllegalStateException("Mongo database not provided")
    return client.getDatabase(databaseName)
}


