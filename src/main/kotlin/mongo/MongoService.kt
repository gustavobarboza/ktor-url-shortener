package com.gustavo.mongo

import com.gustavo.logger
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import kotlinx.coroutines.flow.toList


class MongoService(private val mongoDatabase: MongoDatabase) {
   private val log = logger<MongoService>()

    suspend fun listCollectionNames(): List<String> {
        val collections = mutableListOf<String>()
        return mongoDatabase.listCollectionNames().toList(collections)
    }

    suspend fun createCollection(name: String) {
        log.info("Creating a new collection: $name")
        mongoDatabase.createCollection(name)
    }

    suspend fun dropCollection(name: String) {
        log.info("Deleting existing collection: $name")
        val collection = mongoDatabase.getCollection<Any>(name)
        collection.drop()
    }
}