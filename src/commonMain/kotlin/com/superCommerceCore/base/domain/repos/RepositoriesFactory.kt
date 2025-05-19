package com.superCommerceCore.base.domain.repos

import com.superCommerceCore.base.CoreEnvironment
import com.superCommerceCore.base.datasource.network.services.strapi.StrapiService
import com.superCommerceCore.base.errorhandling.SerializableNetworkError
import com.superCommerceCore.base.sharedpreference.KmmPreference
import kotlin.reflect.KClass

expect open class RepositoriesFactory<T : SerializableNetworkError> {
    val sharedPreference: KmmPreference
    val strapiService: StrapiService
    val environment: CoreEnvironment
    val appStorageName: String
    val shouldShowActualErrorMessages: Boolean
    val errorClass: KClass<T>
}