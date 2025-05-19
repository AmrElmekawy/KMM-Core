package com.superCommerceCore.base.domain.repos

import coil3.Image
import com.superCommerceCore.base.CoreEnvironment
import com.superCommerceCore.base.constants.SharedConstants
import com.superCommerceCore.base.datasource.network.services.strapi.JsonFlatter
import com.superCommerceCore.base.datasource.network.services.strapi.StrapiService
import com.superCommerceCore.base.datasource.network.services.strapi.convert
import com.superCommerceCore.base.sharedpreference.KmmPreference
import com.superCommerceCore.util.extensions.randomUUID
import io.ktor.client.call.body
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.jsonObject

class UploadRepository(
    private val appEnvironment: CoreEnvironment,
    private val uploadService: StrapiService,
    private val sharedPreference: KmmPreference
) {
    @Throws(Throwable::class)
    suspend fun uploadImage(bytes: ByteArray, imageName: String = randomUUID()): Image {
        val token = sharedPreference.getSecureString(SharedConstants.ACCESS_TOKEN)
        val response = uploadService.httpClient.submitFormWithBinaryData(
            url = "${appEnvironment.baseUrl}/upload",
            formData = formData {
                append(
                    "files",
                    bytes,
                    Headers.build {
                        append(HttpHeaders.ContentDisposition, "filename=$imageName.jpg")
                        append(HttpHeaders.Authorization, "Bearer $token")
                    }
                )
            }
        )

        val responseContent = ((response.body() as JsonArray)[0].jsonObject)
        return JsonFlatter.flat<Image>(responseContent).convert()
    }
}