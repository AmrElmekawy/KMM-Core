package com.superCommerceCore.base.domain.repos

import com.russhwolf.settings.ExperimentalSettingsImplementation
import com.russhwolf.settings.KeychainSettings
import com.russhwolf.settings.NSUserDefaultsSettings
import com.superCommerceCore.base.CoreEnvironment
import com.superCommerceCore.base.datasource.network.services.strapi.StrapiService
import com.superCommerceCore.base.errorhandling.SerializableNetworkError
import platform.Foundation.NSUserDefaults
import kotlin.reflect.KClass

@OptIn(ExperimentalSettingsImplementation::class)
actual open class RepositoriesFactory<T: SerializableNetworkError> constructor(
    actual val environment: CoreEnvironment,
    actual val appStorageName: String,
    actual val shouldShowActualErrorMessages: Boolean,
    actual val errorClass: KClass<T>
) {
    actual val sharedPreference = com.superCommerceCore.base.sharedpreference.KmmPreference(
        preferences = NSUserDefaultsSettings(NSUserDefaults.standardUserDefaults()),
        encryptedPreferences = KeychainSettings(appStorageName)
    )

    private val ktorClientFactory = com.superCommerceCore.base.datasource.network.KtorClientFactory(
        networkLogLevel = environment.networkLogLevel,
        preference = sharedPreference,
        shouldShowActualErrorMessages = shouldShowActualErrorMessages
    )

    actual val strapiService = StrapiService(
        httpClient = ktorClientFactory.build(errorClass),
        baseUrl = environment.baseUrl,
        kmmPreference = sharedPreference
    )
}