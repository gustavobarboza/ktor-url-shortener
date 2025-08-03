package com.gustavo.url_shortener

import com.gustavo.logger
import com.mongodb.MongoException
import com.mongodb.client.model.Filters
import com.mongodb.client.model.Updates
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import kotlinx.coroutines.flow.toList
import org.bson.types.ObjectId

class KeyGenerationService(private val mongoDatabase: MongoDatabase) {
    private val log = logger<KeyGenerationService>()

    private val currentKeys = mutableListOf<Key>()

    companion object {
        const val COLLECTION = "hashed_keys"
        val characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
        val stringLength = 10
    }

    suspend fun consumeAvailableKey(): String {
        if (currentKeys.isEmpty()) {
            fetchMoreKeys()
        }

        val nextKey = currentKeys[0]
        currentKeys.remove(nextKey)

        markKeyAsUsed(nextKey)
        return nextKey.key
    }

    private suspend fun fetchMoreKeys() {
        val unusedKeys = fetchUnusedKeys()
        if (unusedKeys.isNotEmpty()) {
            this.currentKeys.addAll(unusedKeys)
        } else {
            createAdditionalKeys()
        }
    }

    private suspend fun fetchUnusedKeys(): List<Key> {
        // TODO check return from mongo
        return mongoDatabase.getCollection<Key>(COLLECTION)
            .find(Filters.eq("used", false))
            .toList()
    }

    private suspend fun markKeyAsUsed(availableKey: Key) {
        // TODO check return from mongo
        mongoDatabase.getCollection<Key>(COLLECTION)
            .updateOne(
                Filters.eq("key", availableKey.key),
                Updates.set("used", true)
            )
    }

    private suspend fun createAdditionalKeys() {
        try {
            val randomKeys = generateRandomKeys().map { Key(ObjectId(), it, false) }
            val collection = mongoDatabase.getCollection<Key>(COLLECTION)
            collection.insertMany(randomKeys)
            this.currentKeys.addAll(randomKeys)
        } catch (e: MongoException) {
            log.error("Failed to generate keys", e)
            throw e
        }
    }

    private fun generateRandomKeys(): Set<String> {
        val randomSequence = generateSequence { generateRandomString() }
        return randomSequence.take(50).map { it.slice(0..8) }.toSet()
    }

    private fun generateRandomString(): String {
        return (1..stringLength).map { characters.random() }.joinToString("")
    }
}