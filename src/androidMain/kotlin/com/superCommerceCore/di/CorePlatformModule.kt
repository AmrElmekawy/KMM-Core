package com.superCommerceCore.di

import com.superCommerceCore.base.CoreEnvironment
import com.superCommerceCore.base.domain.repos.RepositoriesFactory
import com.superCommerceCore.base.errorhandling.SerializableNetworkError
import com.superCommerceCore.base.presentation.base.CommonViewModel
import com.superCommerceCore.permissions.PermissionManager
import com.superCommerceCore.util.ClipboardHelper
import com.superCommerceCore.util.IResourceProvider
import com.superCommerceCore.util.eventBroadcaster.EventBroadcaster
import com.superCommerceCore.util.imagePreloader.IPreloader
import com.superCommerceCore.util.imagePreloader.Preloader
import com.superCommerceCore.util.launchers.IIntentLauncher
import com.superCommerceCore.util.launchers.IntentLauncher
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.definition.KoinDefinition
import org.koin.core.module.Module
import org.koin.core.qualifier.Qualifier
import org.koin.dsl.module
import kotlin.reflect.KClass

actual fun <T : SerializableNetworkError> corePlatformModule(
    appStorageName: String,
    coreEnvironment: CoreEnvironment,
    shouldShowActualErrorMessages: Boolean,
    errorClass: KClass<T>,
) = module {
    single {
        RepositoriesFactory<T>(
            context = androidContext(),
            environment = get(),
            appStorageName = appStorageName,
            shouldShowActualErrorMessages = shouldShowActualErrorMessages,
            errorClass = errorClass
        )
    }

    single<IResourceProvider> {
        com.superCommerceCore.util.ResourceProvider(androidContext())
    }

    single<IPreloader> {
        Preloader(
            context = androidContext().applicationContext
        )
    }

    single {
        EventBroadcaster
    }

    single<com.superCommerceCore.permissions.IPermissionManager> {
        PermissionManager(
            applicationContext = androidContext()
        )
    }

    single<IIntentLauncher> {
        IntentLauncher(
            context = androidContext()
        )
    }

    single<ClipboardHelper> {
        ClipboardHelper(context = androidContext())
    }

    // Push notifications (KMPNotifier-backed). The icon/flags come from CoreEnvironment
    // so core stays project-agnostic. KMPNotifier ships its own FirebaseMessagingService.
    single<com.superCommerceCore.util.notificationManager.INotificationManager> {
        com.superCommerceCore.util.notificationManager.NotificationManager(notifier = get())
    }
    single<com.mmk.kmpnotifier.notification.NotifierManager> {
        com.mmk.kmpnotifier.notification.NotifierManager.apply {
            initialize(
                com.mmk.kmpnotifier.notification.configuration.NotificationPlatformConfiguration.Android(
                    showPushNotification = coreEnvironment.showRemoteNotifications,
                    notificationChannelData = com.mmk.kmpnotifier.notification.configuration
                        .NotificationPlatformConfiguration.Android.NotificationChannelData(),
                    // Fall back to the app's launcher icon — a guaranteed-valid res id.
                    // Passing 0 makes KMPNotifier crash with "no valid small icon".
                    notificationIconResId = coreEnvironment.remoteNotificationIcon
                        ?: androidContext().applicationInfo.icon,
                ),
            )
        }
    }
}

actual inline fun <reified T : CommonViewModel> Module.commonViewModel(
    qualifier: Qualifier?,
    noinline definition: Definition<T>,
): KoinDefinition<T> {
    // Voyager owns these as ScreenModels via rememberScreenModel(). Registering
    // them as Android activity ViewModels returns an already-disposed instance
    // when a screen is revisited (for example Login after sign-out), whose
    // screenModelScope has been cancelled. A factory gives every ScreenModel
    // lifecycle a fresh instance, matching the iOS implementation.
    return factory(qualifier, definition)
}
