package com.superCommerceCore.base.presentation.app

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection.Ltr
import androidx.compose.ui.unit.LayoutDirection.Rtl
import cafe.adriel.voyager.core.screen.Screen
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.domain.CoreConstants.ARABIC
import com.superCommerceCore.base.presentation.components.dialogs.ChoicesDialog
import com.superCommerceCore.base.presentation.components.dialogs.ConfirmationDialog
import com.superCommerceCore.base.presentation.components.dialogs.MessageDialog
import com.superCommerceCore.base.presentation.components.dialogs.PopupAdsDialog
import com.superCommerceCore.base.presentation.components.dialogs.SuccessDialog
import com.superCommerceCore.base.presentation.components.dialogs.datePicker.DatePickerDialog
import com.superCommerceCore.base.presentation.components.dialogs.timePicker.TimePickerDialog
import com.superCommerceCore.base.presentation.components.progress.LottieProgressIndicator
import com.superCommerceCore.base.presentation.components.progress.PrimaryProgressIndicator
import com.superCommerceCore.base.presentation.components.progress.ProgressIndicator
import com.superCommerceCore.base.presentation.components.progress.SecondaryProgressIndicator
import com.superCommerceCore.base.presentation.components.snackBar.ErrorSnackBar
import com.superCommerceCore.base.presentation.components.snackBar.SuccessSnackBar
import com.superCommerceCore.base.presentation.components.visibilities.TopSlideVisibility
import com.superCommerceCore.base.presentation.globalState.ICoreGlobalState
import com.superCommerceCore.base.presentation.globalState.models.LoadingType
import com.superCommerceCore.base.presentation.globalState.models.SnackBarType
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.navigation.CoreAppNavigator
import com.superCommerceCore.navigation.NavManager
import com.superCommerceCore.util.extensions.dismissKeyboard
import com.superCommerceCore.util.extensions.setNavigationBarColor
import com.superCommerceCore.util.extensions.setStatusBarColor
import dev.icerock.moko.resources.compose.colorResource
import org.koin.compose.koinInject

@Composable
fun CoreAppContent(
    modifier: Modifier = Modifier,
    globalState: ICoreGlobalState = koinInject(),
    navManager: NavManager = koinInject(),
    startScreen: Screen,
    appLocal: String,
) {
    // Get global states
    val messageParams by globalState.messagePopupState
    val successParams by globalState.successPopupState
    val confirmationParams by globalState.confirmationPopupState
    val choicesParams by globalState.choicesPopupState
    val datePickerParams by globalState.datePickerState
    val timePickerParams by globalState.timePickerState
    val loadingType by globalState.loadingState
    val snackBarParams by globalState.snackBarState
    val isStatusBarDark by globalState.isStatusBarDarkState
    val isNavigationBarDark by globalState.isNavigationBarDarkState
    val popupParams by globalState.popupAdsState


    // Core container
    CompositionLocalProvider(LocalLayoutDirection provides if (appLocal == ARABIC) Rtl else Ltr) {
        CoreAppContainer(
            modifier = modifier.fillMaxSize()
        ) {
            // Render container box
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectTapGestures(onTap = { globalState.dismissKeyboard() })
                    }
            ) {
                // Render navigator
                CoreAppNavigator(
                    modifier = Modifier.fillMaxSize(),
                    navManager = navManager,
                    startScreen = startScreen
                )

                // Handle message popup
                messageParams?.let { params ->
                    MessageDialog(
                        isCancellable = params.isCancellable,
                        title = params.title,
                        body = params.body,
                        buttonText = params.buttonText,
                        onPositiveClick = {
                            globalState.idle()
                            params.onPositiveClick?.invoke()
                        },
                        onDismiss = {
                            globalState.idle()
                            params.onDismiss?.invoke()
                        }
                    )
                }

                // Handle success popup
                successParams?.let { params ->
                    SuccessDialog(
                        isCancellable = params.isCancellable,
                        title = params.title,
                        body = params.body,
                        buttonText = params.buttonText,
                        onPositiveClick = {
                            globalState.idle()
                            params.onPositiveClick?.invoke()
                        },
                        onDismiss = {
                            globalState.idle()
                            params.onDismiss?.invoke()
                        }
                    )
                }

                // Handle confirmation popup
                confirmationParams?.let { params ->
                    ConfirmationDialog(
                        modifier = Modifier.padding(horizontal = CoreTheme.spacings.paddingMedium),
                        isCancellable = params.isCancellable,
                        title = params.title,
                        body = params.body,
                        titlePadding = CoreTheme.spacings.paddingXSmall,
                        buttonsPadding = PaddingValues(top = CoreTheme.spacings.paddingMedium),
                        negativeButtonTextColor = MaterialTheme.colorScheme.outlineVariant,
                        positiveButtonTextColor = MaterialTheme.colorScheme.primary,
                        bodyTextColor = colorResource(CoreMR.colors.neutral),
                        bodyTextStyle = MaterialTheme.typography.bodyMedium,
                        positiveButtonText = params.positiveButtonText,
                        negativeButtonText = params.negativeButtonText,
                        onPositiveClick = {
                            globalState.idle()
                            params.onPositiveClick?.invoke()
                        },
                        onNegativeClick = {
                            globalState.idle()
                            params.onNegativeClick?.invoke()
                        },
                        onDismiss = {
                            globalState.idle()
                            params.onDismiss?.invoke()
                        }
                    )
                }

                // Handle choices popup
                choicesParams?.let { params ->
                    ChoicesDialog(
                        isCancellable = params.isCancellable,
                        title = params.title,
                        choices = params.choices,
                        onChoiceSelected = { choice, index ->
                            params.onChoiceSelected?.invoke(choice, index)
                            globalState.idle()
                        },
                        onDismiss = {
                            globalState.idle()
                            params.onDismiss?.invoke()
                        }
                    )
                }

                // Handle date picker popup
                datePickerParams?.let { params ->
                    DatePickerDialog(
                        locale = appLocal,
                        selectedDate = params.selectedDate,
                        minDate = params.minDate,
                        maxDate = params.maxDate,
                        isCancellable = params.isCancellable,
                        onDatePicked = {
                            globalState.idle()
                            params.onDatePicked.invoke(it)
                        },
                        onDismiss = {
                            globalState.idle()
                        }
                    )
                }

                // Handle time picker popup
                timePickerParams?.let { params ->
                    TimePickerDialog(
                        selectedTime = params.selectedTime,
                        minTime = params.minTime,
                        maxTime = params.maxTime,
                        isCancellable = params.isCancellable,
                        onTimePicked = {
                            globalState.idle()
                            params.onTimePicked.invoke(it)
                        },
                        onDismiss = {
                            globalState.idle()
                        }
                    )
                }

                popupParams?.let { params ->
                    PopupAdsDialog(
                        icon = params.icon,
                        isCancellable = params.isCancellable,
                        onDismiss = {
                            globalState.idle()
                            params.onDismiss?.invoke()
                        },
                        onAdsClick = {
                            globalState.idle()
                            params.onAdsClick.invoke()
                        }
                    )
                }

                // Handle progress indicator
                when (loadingType) {
                    LoadingType.PrimaryCircular -> PrimaryProgressIndicator(
                        isBlocking = false
                    )

                    LoadingType.PrimaryCircularBlocking -> PrimaryProgressIndicator(
                        isBlocking = true
                    )

                    LoadingType.SecondaryCircular -> SecondaryProgressIndicator(
                        isBlocking = false
                    )

                    LoadingType.SecondaryCircularBlocking -> SecondaryProgressIndicator(
                        isBlocking = true
                    )

                    is LoadingType.Lottie -> LottieProgressIndicator(
                        lottieRes = (loadingType as? LoadingType.Lottie)?.anim
                            ?: CoreMR.assets.loading_indicator_anim_json,
                        isBlocking = false
                    )

                    is LoadingType.LottieBlocking -> LottieProgressIndicator(
                        lottieRes = (loadingType as LoadingType.LottieBlocking).anim
                            ?: CoreMR.assets.loading_indicator_anim_json,
                        isBlocking = true
                    )

                    LoadingType.HiddenBlocking -> ProgressIndicator(
                        color = CoreTheme.colors.transparent,
                        isBlocking = true
                    )

                    LoadingType.NoLoading -> {}
                }
            }

            // Handle snack bar
            TopSlideVisibility(
                visible = snackBarParams.isVisible
            ) {
                when (snackBarParams.type) {
                    SnackBarType.ERROR -> ErrorSnackBar(
                        modifier = Modifier.padding(top = CoreTheme.spacings.noSpacing),
                        text = snackBarParams.message,
                        onClick = { globalState.hideSnackBar() }
                    )

                    SnackBarType.SUCCESS -> SuccessSnackBar(
                        text = snackBarParams.message,
                        onClick = { globalState.hideSnackBar() }
                    )
                }
            }

            // Handle dismiss keyboard state
            if (globalState.dismissKeyboardState.value) {
                globalState.resetDismissKeyboardState()
                dismissKeyboard()
            }

            // Handle changing status bar color
            setStatusBarColor(
                isDark = isStatusBarDark
            )

            // Handle changing navigation bar color
            setNavigationBarColor(
                isDark = isNavigationBarDark
            )
        }
    }
}