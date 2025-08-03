package com.gustavo.url_shortener

import com.gustavo.config.LocalDateTimeSerializer
import kotlinx.serialization.Serializable
import org.bson.codecs.pojo.annotations.BsonId
import org.bson.types.ObjectId
import java.time.LocalDateTime

data class ShortenedUrl(
    @BsonId
    val id: ObjectId,
    val key: String,
    val originalUrl: String,
    val expirationDate: LocalDateTime?
)

data class Key (
    @BsonId
    val id: ObjectId,
    val key: String,
    val used: Boolean
)

@Serializable
data class ShortUrlRequest(
    val originalUrl: String,

    @Serializable(with = LocalDateTimeSerializer::class)
    val expirationDate: LocalDateTime?,
)

fun ShortUrlRequest.toShortenedUrl(hash: String): ShortenedUrl {
    return ShortenedUrl(
        id = ObjectId(),
        key = hash,
        originalUrl = this.originalUrl,
        expirationDate = this.expirationDate,
    )
}