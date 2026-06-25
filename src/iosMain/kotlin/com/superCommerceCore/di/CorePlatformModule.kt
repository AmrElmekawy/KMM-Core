package com.superCommerceCore.di

import coil3.PlatformContext
import com.superCommerceCore.base.CoreEnvironment
import com.superCommerceCore.base.domain.repos.RepositoriesFactory
import com.superCommerceCore.base.errorhandling.SerializableNetworkError
import com.superCommerceCore.base.presentation.base.CommonViewModel
import com.superCommerceCore.permissions.PermissionManager
import com.superCommerceCore.util.ClipboardHelper
import com.superCommerceCore.util.IResourceProvider
import com.superCommerceCore.util.ResourceProvider
import com.superCommerceCore.util.imagePreloader.IPreloader
import com.superCommerceCore.util.imagePreloader.Preloader
import com.superCommerceCore.util.launchers.IIntentLauncher
import com.superCommerceCore.util.launchers.IntentLauncher
import org.koin.core.definition.Definition
import org.koin.core.definition.KoinDefinition
import org.koin.core.module.Module
import org.koin.core.qualifier.Qualifier
import org.koin.dsl.module
import platform.Foundation.NSBundle
import platform.Foundation.NSFileManager
import kotlin.reflect.KClass

actual fun <T : SerializableNetworkError> corePlatformModule(
    appStorageName: String,
    coreEnvironment: CoreEnvironment,
    shouldShowActualErrorMessages: Boolean,
    errorClass: KClass<T>,
) = module {
    single {
        RepositoriesFactory<T>(
            environment = get(),
            appStorageName = appStorageName,
            shouldShowActualErrorMessages = shouldShowActualErrorMessages,
            errorClass = errorClass
        )
    }

    single<IResourceProvider> {
        ResourceProvider(
            bundle = NSBundle.mainBundle,
            fileManager = NSFileManager.defaultManager()
        )
    }

    single<IPreloader> {
        Preloader(
            context = PlatformContext.INSTANCE
        )
    }

    single {
        com.superCommerceCore.util.eventBroadcaster.EventBroadcaster
    }

    single<com.superCommerceCore.permissions.IPermissionManager> {
        PermissionManager(
            delegateFactory = get()
        )
    }

    single<IIntentLauncher> {
        IntentLauncher()
    }

    single<ClipboardHelper> {
        ClipboardHelper()
    }

    // Push notifications (KMPNotifier-backed), iOS. Flags come from CoreEnvironment.
    single<com.superCommerceCore.util.notificationManager.INotificationManager> {
        com.superCommerceCore.util.notificationManager.NotificationManager(
            notificationCenter = platform.UserNotifications.UNUserNotificationCenter.currentNotificationCenter(),
            notifier = get(),
        )
    }
    single<com.mmk.kmpnotifier.notification.NotifierManager> {
        com.mmk.kmpnotifier.notification.NotifierManager.apply {
            initialize(
                com.mmk.kmpnotifier.notification.configuration.NotificationPlatformConfiguration.Ios(
                    showPushNotification = coreEnvironment.showRemoteNotifications,
                    askNotificationPermissionOnStart = coreEnvironment.askRemoteNotificationPermissionOnStart,
                ),
            )
        }
    }
}

actual inline fun <reified T : CommonViewModel> Module.commonViewModel(
    qualifier: Qualifier?,
    noinline definition: Definition<T>,
): KoinDefinition<T> {
    return factory(qualifier, definition)
}