package com.superCommerceCore.base.presentation.globalState

import androidx.compose.runtime.State
import com.superCommerceCore.base.presentation.globalState.models.ChoicesPopupParams
import com.superCommerceCore.base.presentation.globalState.models.ConfirmationPopupParams
import com.superCommerceCore.base.presentation.globalState.models.DatePickerParams
import com.superCommerceCore.base.presentation.globalState.models.LoadingType
import com.superCommerceCore.base.presentation.globalState.models.MessagePopupParams
import com.superCommerceCore.base.presentation.globalState.models.PopupAdsParams
import com.superCommerceCore.base.presentation.globalState.models.SnackBarParams
import com.superCommerceCore.base.presentation.globalState.models.SuccessPopupParams
import com.superCommerceCore.base.presentation.globalState.models.TimePickerParams

interface ICoreGlobalState {
    val appLoadedState: State<Boolean>
    val navigateToLogin: State<Boolean>
    val loadingState: State<LoadingType>
    val messagePopupState: State<MessagePopupParams?>
    val successPopupState: State<SuccessPopupParams?>
    val confirmationPopupState: State<ConfirmationPopupParams?>
    val choicesPopupState: State<ChoicesPopupParams?>
    val datePickerState: State<DatePickerParams?>
    val timePickerState: State<TimePickerParams?>
    val snackBarState: State<SnackBarParams>
    val dismissKeyboardState: State<Boolean>
    val isStatusBarDarkState: State<Boolean>
    val isNavigationBarDarkState: State<Boolean>
    val appLang: State<String?>
    val popupAdsState: State<PopupAdsParams?>

    fun idle()
    fun navigateToLogin()
    fun resetNavigateToLogin()
    fun setAppLoaded()
    fun loading(type: LoadingType)
    fun messagePopup(params: MessagePopupParams)
    fun successPopup(params: SuccessPopupParams)
    fun confirmationPopup(params: ConfirmationPopupParams)
    fun choicesPopup(params: ChoicesPopupParams)
    fun datePicker(params: DatePickerParams)
    fun timePicker(params: TimePickerParams)
    fun snackBar(params: SnackBarParams)
    fun hideSnackBar(delay: Long = 0)
    fun dismissKeyboard()
    fun resetDismissKeyboardState()
    fun setStatusBarDark()
    fun setStatusBarLight()
    fun setNavigationBarDark()
    fun setNavigationBarLight()
    fun changeAppLang(appLang: String)
    fun popupAds(params: PopupAdsParams)
}