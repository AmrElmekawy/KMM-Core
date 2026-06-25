package com.superCommerceCore.base.domain.repos

import android.content.Context
import android.content.SharedPreferences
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

    // Capture the ctor param as a property so member functions (createEncryptedPrefs)
    // can reference it — a plain ctor param is only visible to property initializers.
    private val appContext: Context = context

    private val sharedPreferencesDelegate = appContext.getSharedPreferences(
        appStorageName,
        Context.MODE_PRIVATE
    )
    private val encryptedSharedPreferences = createEncryptedPrefs()

    /**
     * EncryptedSharedPreferences is fragile: if the encrypted file survives but its
     * AndroidKeyStore master key does not (release reinstall, OS backup/restore, cleared
     * keystore), `create()` throws and — because this object is a Koin singleton built at
     * boot — the whole app crashes during DI. Build defensively: on failure wipe the
     * corrupt store and retry once; if it still refuses, fall back to plain prefs so the
     * app always boots (the user just gets logged out and re-authenticates).
     */
    private fun createEncryptedPrefs(): SharedPreferences {
        val name = "${appStorageName}_encrypted"
        fun build(): SharedPreferences {
            val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)
            return EncryptedSharedPreferences.create(
                name,
                masterKeyAlias,
                appContext,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )
        }
        return try {
            build()
        } catch (first: Throwable) {
            runCatching {
                appContext.getSharedPreferences(name, Context.MODE_PRIVATE).edit().clear().commit()
            }
            runCatching { build() }.getOrElse {
                appContext.getSharedPreferences("${name}_plain", Context.MODE_PRIVATE)
            }
        }
    }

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