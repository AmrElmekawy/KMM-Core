package com.superCommerceCore.base.domain.repos

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import com.russhwolf.settings.SharedPreferencesSettings
import com.superCommerceCore.base.CoreEnvironment
import com.superCommerceCore.base.datasource.network.KtorClientFactory
import com.superCommerceCore.base.datasource.network.services.strapi.StrapiService
import com.superCommerceCore.base.errorhandling.SerializableNetworkError
import com.superCommerceCore.base.sharedpreference.KmmPreference
import kotlin.reflect.KClass

actual open class RepositoriesFactory<T : SerializableNetworkError> constructor(
    context: Context,
    actual val environment: CoreEnvironment,
    actual val appStorageName: String,
    actual val shouldShowActualErrorMessages: Boolean,
    actual val errorClass: KClass<T>
) {

    private val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)
    private val sharedPreferencesDelegate = context.getSharedPreferences(
        appStorageName,
        Context.MODE_PRIVATE
    )
    private val encryptedSharedPreferences = EncryptedSharedPreferences.create(
        "${appStorageName}_encrypted",
        masterKeyAlias,
        context,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    actual val sharedPreference = KmmPreference(
        preferences = SharedPreferencesSettings(sharedPreferencesDelegate),
        encryptedPreferences = SharedPreferencesSettings(encryptedSharedPreferences)
    )

    private val ktorClientFactory = KtorClientFactory(
        networkLogLevel = environment.networkLogLevel,
        preference = sharedPreference,
        shouldShowActualErrorMessages = shouldShowActualErrorMessages
    )

    actual val strapiService = StrapiService(
        httpClient = ktorClientFactory.build(errorClass),
        baseUrl = environment.baseUrl,
        kmmPreference = sharedPreference,
    )
}