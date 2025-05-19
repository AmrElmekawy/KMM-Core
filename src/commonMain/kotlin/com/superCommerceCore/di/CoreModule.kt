package com.superCommerceCore.di

import com.superCommerceCore.base.CoreEnvironment
import com.superCommerceCore.base.domain.repos.RepositoriesFactory
import com.superCommerceCore.base.errorhandling.SerializableNetworkError
import com.superCommerceCore.navigation.NavManager
import com.superCommerceCore.util.Logger
import com.superCommerceCore.util.DateHelper
import org.koin.dsl.module
import kotlin.reflect.KClass

fun <T : SerializableNetworkError> coreModule(
    environment: CoreEnvironment,
    appStorageName: String,
    shouldShowActualErrorMessages: Boolean,
    errorClass: KClass<T>
) = module {

    includes(
        corePlatformModule(
            appStorageName,
            environment,
            shouldShowActualErrorMessages,
            errorClass
        )
    )

    includes(coreViewModelsModule)

    single {
        environment
    }

    single {
        NavManager()
    }


    single {
        get<RepositoriesFactory<T>>().strapiService
    }

    single {
        get<RepositoriesFactory<T>>().sharedPreference
    }

    single {
        Logger("")
    }

    single {
        DateHelper
    }
}