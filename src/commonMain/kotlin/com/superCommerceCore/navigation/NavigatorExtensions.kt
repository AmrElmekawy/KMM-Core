package com.superCommerceCore.navigation

import cafe.adriel.voyager.navigator.Navigator
import kotlin.reflect.KClass

fun Navigator.navigateTo(
    screen: NavDestination,
    behaviour: NavigateBehaviour
) {
    // Prepare isSameCurrentScreen flag
    val isSameCurrentScreen = (lastItemOrNull as? NavDestination)?.screenTag == screen.screenTag

    // Handle navigation according to behavior
    when(behaviour) {
        NavigateBehaviour.Normal -> {
            push(screen)
        }
        NavigateBehaviour.ReplaceIfCurrent -> {
            if (isSameCurrentScreen) {
                replace(screen)
            } else {
                push(screen)
            }
        }
        NavigateBehaviour.KeepIfCurrent -> {
            if (isSameCurrentScreen.not()) {
                push(screen)
            }
        }
    }
}

fun Navigator.clearAndNavigateTo(screen: NavDestination) {
    replaceAll(screen)
}

fun <D : NavDestination> Navigator.popToExclusive(screenClass: KClass<D>) {
    popUntil { it::class == screenClass }
}

fun <D : NavDestination> Navigator.popToInclusive(screenClass: KClass<D>) {
    val result = popUntil { it::class == screenClass }
    if (result) pop()
}

fun Navigator.popByCount(popCount: Int) {
    repeat(popCount) {
        pop()
    }
}

fun Navigator.navigateAndPopCurrent(screen: NavDestination) {
    replace(screen)
}

fun Navigator.goBack() {
    pop()
}

/**
 * Get the current screen from the navigator
 * @return The current NavDestination or null if no screen is available
 */
fun Navigator.getCurrentScreen(): NavDestination? {
    return lastItemOrNull as? NavDestination
}

/**
 * Get the current screen's class name
 * @return The current screen's class name or null if no screen is available
 */
//fun Navigator.getCurrentScreenName(): String? {
//    return getCurrentScreen()?.javaClass?.simpleName
//}

/**
 * Check if the current screen is of a specific type
 * @param screenClass The class to check against
 * @return true if the current screen is of the specified type, false otherwise
 */
//fun <T : NavDestination> Navigator.isCurrentScreen(screenClass: KClass<T>): Boolean {
//    return getCurrentScreen()?.javaClass == screenClass
//}