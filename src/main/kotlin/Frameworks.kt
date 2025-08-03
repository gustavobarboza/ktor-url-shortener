package com.gustavo

import com.gustavo.mongo.MongoService
import com.gustavo.url_shortener.KeyGenerationService
import com.gustavo.url_shortener.ShortUrlRepo
import com.gustavo.url_shortener.ShortUrlService
import com.mongodb.kotlin.client.coroutine.MongoClient
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import io.ktor.server.application.*
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun Application.configureFrameworks() {
    install(Koin) {
        slf4jLogger()
        modules(
            mongoModule(),
            shortUrlModule()
        )
    }
}

fun Application.shortUrlModule() : Module {
    return module {
        singleOf(::ShortUrlRepo)
        singleOf(::ShortUrlService)
        singleOf(::KeyGenerationService)
    }
}
fun Application.mongoModule(): Module {
    return module {
        single<MongoClient> { connectToMongo() }
        single<MongoDatabase> { getDatabase() }
        singleOf(::MongoService)
    }
}

