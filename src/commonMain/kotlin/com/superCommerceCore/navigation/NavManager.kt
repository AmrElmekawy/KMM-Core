package com.superCommerceCore.navigation

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlin.reflect.KClass

val Class = NavManager::class

@OptIn(DelicateCoroutinesApi::class)
class NavManager {
    private val _effects: Channel<NavEffect> = Channel()
    private val effects = _effects.receiveAsFlow()
    private val _results = MutableStateFlow<NavResult<*>?>(null)

    // Track current screen
    private val _currentScreen = MutableStateFlow<NavDestination?>(null)
    val currentScreen = _currentScreen.asStateFlow()

    fun navigate(
        destination: NavDestination,
        behaviour: NavigateBehaviour = NavigateBehaviour.Normal,
    ) {
        GlobalScope.launch {
            _effects.send(
                NavEffect.NavigateTo(
                    destination = destination,
                    behaviour = behaviour
                )
            )
            // Update current screen
            _currentScreen.value = destination
        }
    }

    fun clearAndNavigate(destination: NavDestination) {
        GlobalScope.launch {
            _effects.send(
                NavEffect.ClearAndNavigateTo(destination)
            )
            // Update current screen
            _currentScreen.value = destination
        }
    }

    fun <D : NavDestination> popToExclusive(destClass: KClass<D>) {
        GlobalScope.launch {
            _effects.send(
                NavEffect.PopToExclusive(destClass)
            )
        }
    }

    fun <D : NavDestination> popToInclusive(destClass: KClass<D>) {
        GlobalScope.launch {
            _effects.send(
                NavEffect.PopToInclusive(destClass)
            )
        }
    }

    fun popByCount(popCount: Int) {
        GlobalScope.launch {
            _effects.send(
                NavEffect.PopByCount(popCount)
            )
        }
    }

    fun navigateAndPopupCurrent(destination: NavDestination) {
        GlobalScope.launch {
            _effects.send(
                NavEffect.NavigateAndPopCurrent(destination)
            )
            // Update current screen
            _currentScreen.value = destination
        }
    }

    fun navigateToBottomSheet(destination: NavDestination) {
        GlobalScope.launch {
            _effects.send(
                NavEffect.NavigateToBottomSheet(destination)
            )
        }
    }

    fun goBack() {
        GlobalScope.launch {
            _effects.send(
                NavEffect.GoBack
            )
        }
    }

    /**
     * Get the current screen that is currently displayed
     * @return The current NavDestination or null if no screen is set
     */
    fun getCurrentScreen(): NavDestination? {
        return _currentScreen.value
    }

    /**
     * Get the current screen's class name
     * @return The current screen's class name or null if no screen is set
     */
    fun getCurrentScreenName(): String? {
        return if (_currentScreen.value != null) {
            _currentScreen.value!!::class.simpleName
        } else {
            null
        }
    }

    /**
     * Check if the current screen is of a specific type
     * @param screenClass The class to check against
     * @return true if the current screen is of the specified type, false otherwise
     */
    fun <T : NavDestination> isCurrentScreen(screenClass: KClass<T>): Boolean {
        return _currentScreen.value?.screenTag == screenClass.simpleName
    }

    /**
     * Set the current screen (used internally by the navigator)
     * @param screen The screen to set as current
     */
    fun setCurrentScreen(screen: NavDestination?) {
        _currentScreen.value = screen
    }

    fun collectNavEffects(
        coroutineScope: CoroutineScope,
        callback: (NavEffect) -> Unit,
    ) {
        coroutineScope.launch {
            effects.onEach(callback).collect()
        }
    }

    fun <R> sendResult(source: String?, result: R) {
        GlobalScope.launch {
            val navResult = NavResult(
                source = source,
                result = result
            )

            // Push the nav result then push null value to prevent getting this value again once re-visit same screen
            _results.value = navResult
            _results.value = null
        }
    }

    suspend fun collectNavResults(callback: (NavResult<*>?) -> Unit) {
        _results.onEach(callback).collect()
    }

    fun <R> goBackWithResult(source: String?, result: R) {
        GlobalScope.launch {
            // Go back
            goBack()
            delay(50)
            // Create the nav results
            val navResult = NavResult(
                source = source,
                result = result
            )
            // Push the nav result then push null value to prevent getting this value again once re-visit same screen
            _results.value = navResult
            delay(1000)
            _results.value = null
        }
    }

    suspend inline fun <reified S, reified R> onNavResult(
        crossinline callback: (R) -> Unit,
    ) {
        collectNavResults {
            if (it?.source == S::class.simpleName && it?.result is R) {
                callback.invoke(it?.result as R)
            }
        }
    }
}