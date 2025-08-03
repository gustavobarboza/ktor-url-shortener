package com.gustavo.url_shortener

import com.mongodb.client.model.Filters
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import kotlinx.coroutines.flow.firstOrNull
import org.bson.BsonValue

class ShortUrlRepo (private val mongoDatabase: MongoDatabase) {
    companion object {
        private const val COLLECTION = "short_urls"
    }

    suspend fun createUrl(shortUrl: ShortenedUrl): BsonValue? {
        val collection = mongoDatabase.getCollection<ShortenedUrl>(COLLECTION)
        val insertOne = collection.insertOne(shortUrl)
        return insertOne.insertedId
    }

    suspend fun getShortUrlByKey(key: String): ShortenedUrl? {
        val collection = mongoDatabase.getCollection<ShortenedUrl>(COLLECTION)
        return collection.find<ShortenedUrl>(Filters.eq("key", key)).firstOrNull()
    }
}