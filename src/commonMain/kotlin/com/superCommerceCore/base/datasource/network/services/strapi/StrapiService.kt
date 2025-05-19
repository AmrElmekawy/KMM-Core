@file:OptIn(ExperimentalSerializationApi::class)

package com.superCommerceCore.base.datasource.network.services.strapi

import com.superCommerceCore.base.datasource.network.KmmBaseService
import com.superCommerceCore.base.datasource.network.NetworkLogConfiguration
import com.superCommerceCore.base.datasource.network.NetworkLogLevel
import com.superCommerceCore.base.errorhandling.AppException
import com.superCommerceCore.base.errorhandling.ErrorMapper
import com.superCommerceCore.base.errorhandling.NetworkMapperConstants
import com.superCommerceCore.base.errorhandling.errortype.isNetworkException
import com.superCommerceCore.base.sharedpreference.KmmPreference
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement

class StrapiService(
    val httpClient: HttpClient,
    baseUrl: String,
    kmmPreference: KmmPreference,
) : KmmBaseService(baseUrl, kmmPreference) {


    @Throws(Throwable::class)
    suspend fun getBytesFromUrl(url: String): ByteArray = executeRequestWithNetworkHandling {
        val httpResponse = httpClient.get(url)
        return@executeRequestWithNetworkHandling httpResponse.body()
    }
}

val JsonWithIgnoredUnknownKeys = Json {
    ignoreUnknownKeys = true
    useAlternativeNames = true
    encodeDefaults = false
    explicitNulls = false
    coerceInputValues = true
}

@Throws(Throwable::class)
inline fun <reified T> JsonElement.convert(): T {
    try {
        return JsonWithIgnoredUnknownKeys.decodeFromString(this.toString())
    } catch (throwable: Throwable) {
        if (throwable is kotlinx.serialization.SerializationException && NetworkLogConfiguration.logLevel == NetworkLogLevel.NONE) {
            throw ErrorMapper.mapToAppException(
                errorCode = NetworkMapperConstants.UNEXPECTED,
                errorMessage = NetworkMapperConstants.SOMETHING_WRONG_MESSAGE
            )
        } else {
            throw ErrorMapper.mapThrowable(throwable)
        }
    }
}

suspend fun <T> executeRequestWithNetworkHandling(block: suspend () -> T): T {
    try {
        return block()
    } catch (throwable: Throwable) {
        when {
            throwable.isNetworkException() -> throw ErrorMapper.mapToAppException(
                errorCode = NetworkMapperConstants.NO_INTERNET_CONNECTION,
                errorMessage = NetworkMapperConstants.NO_INTERNET_CONNECTION_MESSAGE
            )

            throwable is AppException -> throw throwable

            NetworkLogConfiguration.shouldShowActualErrorMessages -> throw ErrorMapper.mapThrowable(
                throwable
            )

            else -> throw ErrorMapper.mapToAppException(
                errorCode = NetworkMapperConstants.SOMETHING_WRONG,
                errorMessage = NetworkMapperConstants.SOMETHING_WRONG_MESSAGE
            )
        }
    }
}