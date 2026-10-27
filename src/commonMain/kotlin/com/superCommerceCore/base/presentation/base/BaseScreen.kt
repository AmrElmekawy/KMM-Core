package com.superCommerceCore.base.presentation.base

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.core.screen.ScreenKey
import com.superCommerceCore.navigation.NavManager
import com.superCommerceCore.util.extensions.randomUUID
import org.koin.core.component.KoinComponent
import org.koin.core.component.get
import org.koin.core.component.inject

abstract class BaseScreen<T : CoreViewModel<*, *, *>> : Screen, KoinComponent {
    override val key: ScreenKey = randomUUID()
    open val viewModelTag: String = randomUUID()
    open val screenTag: String
        get() = this::class.simpleName ?: key

    protected val navManager: NavManager by inject()

    open fun onBackPressed() {
        navManager.goBack()
    }
}

@Composable
inline fun <reified VM : CoreViewModel<*, *, *>> BaseScreen<VM>.rememberViewModel(
    tag: String? = null,
): VM {
    return rememberScreenModel(tag ?: viewModelTag) {
        get<VM>()
    }
}

@Deprecated(
    message = "Bypasses Voyager ScreenModelStore and leaks CoreViewModel coroutines. Use rememberViewModel() inside Content() instead.",
    replaceWith = ReplaceWith("rememberViewModel()"),
)
inline fun <reified VM : CoreViewModel<*, *, *>> BaseScreen<*>.getViewModel(): VM {
    return get<VM>()
}