package com.superCommerceCore.base.presentation.base

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.BuildType
import com.superCommerceCore.base.CoreEnvironment
import com.superCommerceCore.base.errorhandling.AppException
import com.superCommerceCore.base.errorhandling.NetworkMapperConstants
import com.superCommerceCore.base.presentation.globalState.ICoreGlobalState
import com.superCommerceCore.base.presentation.globalState.models.ConfirmationPopupParams
import com.superCommerceCore.base.presentation.globalState.models.LoadingType
import com.superCommerceCore.base.presentation.globalState.models.MessagePopupParams
import com.superCommerceCore.base.presentation.globalState.models.SnackBarParams
import com.superCommerceCore.base.presentation.globalState.models.SnackBarType
import com.superCommerceCore.navigation.NavManager
import com.superCommerceCore.permissions.IPermissionManager
import com.superCommerceCore.util.IResourceProvider
import com.superCommerceCore.util.Logger
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.crashlytics.crashlytics
import dev.icerock.moko.resources.StringResource
import io.ktor.client.network.sockets.ConnectTimeoutException
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.plugins.HttpRequestTimeoutException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import kotlin.coroutines.CoroutineContext

interface ViewEvent

interface ViewState

interface ViewSideEffect

const val SIDE_EFFECTS_KEY = "side-effects_key"

expect open class CommonViewModel()

abstract class CoreViewModel<S : ViewState, E : ViewEvent, SF : ViewSideEffect> :
    CommonViewModel(), ScreenModel, KoinComponent {

    // Inject main objects
    protected val coreGlobalState by inject<ICoreGlobalState>()
    protected val navManager by inject<NavManager>()
    protected val resourceProvider by inject<IResourceProvider>()
    private val logger by inject<Logger>()
    private val coreEnvironment by inject<CoreEnvironment>()
    protected val  permissionManager by inject<IPermissionManager>()

    abstract fun setInitialState(): S
    abstract fun handleEvents(event: E): Any

    private val initialState: S by lazy { setInitialState() }

    private val _stateFlow = MutableStateFlow(initialState)
    private val _viewState: MutableState<S> = mutableStateOf(initialState)
    val viewState: State<S> = _viewState
    val currentState: S get() = _stateFlow.value

    private val _event: MutableSharedFlow<E> = MutableSharedFlow()

    private val _effect: Channel<SF> = Channel()
    val effect = _effect.receiveAsFlow()

    private var loadingCount = 0

    init {
        subscribeToEvents()
        syncStateToCompose()
    }

    /**
     * Syncs the thread-safe StateFlow to the Compose MutableState
     * so that Compose UI observes state changes via the existing viewState property.
     */
    private fun syncStateToCompose() {
        screenModelScope.launch(Dispatchers.Main) {
            _stateFlow.collect { _viewState.value = it }
        }
    }

    private fun subscribeToEvents() {
        screenModelScope.launch {
            _event.collect {
                handleEvents(it)
            }
        }
    }

    fun setEvent(event: E) {
        screenModelScope.launch { _event.emit(event) }
    }

    protected fun setState(reducer: S.() -> S) {
        _stateFlow.update { it.reducer() }
    }

    protected fun setEffect(builder: () -> SF) {
        val effectValue = builder()
        screenModelScope.launch { _effect.send(effectValue) }
    }

    open fun <T> executeCatching(
        block: suspend () -> T,
        loadingType: LoadingType = defaultLoadingType,
        errorType: ErrorType = defaultErrorType,
        scope: CoroutineScope = screenModelScope,
        context: CoroutineContext = defaultDispatcher,
        debounce: Long = 0,
        oldDebounceJob: Job? = null,
        onCreated: (Job) -> Unit = {},
        onError: ((Throwable, String?) -> Unit)? = null,
        onComplete: (() -> Unit)? = null,
    ): Job {
        // Cancel old job if required
        if (debounce != 0L) oldDebounceJob?.cancel()

        // Create the new job
        val newJob = scope.launch(context) {
            // Debounce if required
            if (debounce != 0L) delay(debounce)

            val hasLoading = loadingType != LoadingType.NoLoading

            try {
                if (hasLoading) showLoading(loadingType)
                block.invoke()
            } catch (_: kotlin.coroutines.cancellation.CancellationException) {
            } catch (_: CancellationException) {
            } catch (throwable: Throwable) {
                // Handle the error
                traceError(throwable.message.orEmpty())

                if (isAuthError(throwable)) {
                    handleAuthError()
                    return@launch
                }

                if (isNetworkError(throwable)) {
                    handleNetworkError()
                    return@launch
                }
                val errorMessage = when (throwable) {
                    is AppException -> {
                        throwable.getErrorMessage().orEmpty()
                    }

                    is SocketTimeoutException,
                    is HttpRequestTimeoutException,
                    is ConnectTimeoutException,
                        -> {
                        resourceProvider.getString(CoreMR.strings.error_occured)
                    }

                    else -> {
                        throwable.message.orEmpty()
                    }
                }
                showError(
                    error = errorMessage,
                    errorType = errorType
                )
                onError?.invoke(throwable, errorMessage)
            } finally {
                // Hide from `finally`, never from the happy path alone: a blocking
                // loader is GLOBAL state, so a job cancelled mid-flight (screen
                // disposed, sign-out replacing the whole nav tree) would otherwise
                // leave a full-screen click-swallowing overlay on top of the NEXT
                // screen — it renders invisible until its Lottie json resolves, so
                // it just looks like a dead UI that ignores taps.
                if (hasLoading) hideLoading()
                onComplete?.invoke()
            }
        }

        // Invoke on created and return the new job
        onCreated.invoke(newJob)
        return newJob
    }

    open fun <T> executeSilent(
        block: suspend () -> T,
        scope: CoroutineScope = screenModelScope,
        context: CoroutineContext = defaultDispatcher,
        debounce: Long = 0,
        oldDebounceJob: Job? = null,
        onCreated: (Job) -> Unit = {},
        onError: (() -> Unit)? = null,
        onComplete: (() -> Unit)? = null,
    ): Job {
        // Cancel old job if required
        if (debounce != 0L) oldDebounceJob?.cancel()

        // Create the new job
        val newJob = scope.launch(context) {
            // Debounce if required
            if (debounce != 0L) delay(debounce)

            try {
                block.invoke()
            } catch (_: kotlin.coroutines.cancellation.CancellationException) {
            } catch (_: CancellationException) {
            } catch (throwable: Throwable) {
                traceError(throwable.message.orEmpty())

                if (isAuthError(throwable)) {
                    handleAuthError()
                    return@launch
                }
                onError?.invoke()
            } finally {
                onComplete?.invoke()
            }
        }

        // Invoke on created and return the new job
        onCreated.invoke(newJob)
        return newJob
    }

    private fun isAuthError(throwable: Throwable): Boolean {
        return throwable is AppException && throwable.getHttpErrorCode() == 401
    }

    private fun isNetworkError(throwable: Throwable): Boolean {
        return throwable is AppException && throwable.getErrorCode() == NetworkMapperConstants.NO_INTERNET_CONNECTION
    }

    private fun handleAuthError() {
        coreGlobalState.confirmationPopup(
            ConfirmationPopupParams(
                title = resourceProvider.getString(CoreMR.strings.session_expired),
                body = resourceProvider.getString(CoreMR.strings.your_session_expired_login_again),
                positiveButtonText = resourceProvider.getString(CoreMR.strings.ok),
                isCancellable = false,
                onPositiveClick = {
                    executeSilent({
                        coreGlobalState.navigateToLogin()
                    })
                },
                onNegativeClick = {
                    coreGlobalState.navigateToLogin()
                }
            )
        )
    }

    private fun handleNetworkError() {
        hideLoading()
        coreGlobalState.snackBar(
            SnackBarParams(
                message = resourceProvider.getString(CoreMR.strings.no_internet_connection_check_connection),
                type = SnackBarType.ERROR
            )
        )
    }

    open fun showLoading(type: LoadingType = defaultLoadingType) {
        coreGlobalState.loading(type)
        loadingCount++
    }

    open fun hideLoading() {
        coreGlobalState.loading(LoadingType.NoLoading)
        // Never let the counter go negative — `handleNetworkError` can hide a
        // loader it never showed, and a negative count would make a later
        // `isLoading()` lie about an outstanding loader.
        if (loadingCount > 0) loadingCount--
    }

    protected fun isLoading() = loadingCount > 0

    protected fun showError(
        errorRes: StringResource,
        errorType: ErrorType = defaultErrorType,
    ) = showError(
        error = resourceProvider.getString(errorRes),
        errorType = errorType
    )

    protected fun showError(
        error: String,
        errorType: ErrorType = defaultErrorType,
    ) {
        // handle the error based on the type
        when (errorType) {
            ErrorType.Popup -> coreGlobalState.messagePopup(
                MessagePopupParams(
                    title = resourceProvider.getString(CoreMR.strings.error),
                    body = error
                )
            )

            ErrorType.SnackBar -> coreGlobalState.snackBar(
                SnackBarParams(
                    message = error,
                    type = SnackBarType.ERROR
                )
            )

            ErrorType.NoError -> {}
        }

        // log and trace the error
        traceError(error)
    }

    protected fun showSuccess(
        message: String,
        successType: SnackBarType = SnackBarType.SUCCESS
    ) {
        // show the success message
        coreGlobalState.snackBar(
            SnackBarParams(
                message = message,
                type = successType,
            )
        )
    }

    private fun traceError(error: String) {
        // log and trace the error
        if (coreEnvironment.buildType == BuildType.PROD) {
            // Crashlytics only works when the host app has initialized a default
            // FirebaseApp (google-services plugin + google-services.json). If an
            // app ships PROD without that setup, Firebase.crashlytics throws
            // (e.g. "Default FirebaseApp is not initialized") — never let crash
            // reporting itself crash the app; fall back to the logger instead.
            try {
                Firebase.crashlytics.log(error)
                Firebase.crashlytics.recordException(Exception(error))
            } catch (e: Throwable) {
                logger.log("Crashlytics unavailable, error not reported: $error")
            }
        } else {
            logger.log("Error: $error")
        }
    }

    protected inline fun <reified D, reified R> NavManager.collectNavResult(
        crossinline onResult: (R) -> Unit,
    ) = executeSilent({
        // Get nav manager
        val navManager = this@collectNavResult

        // Collect results with view model scope
        navManager.onNavResult<D, R>(callback = onResult)
    })


    override fun onDispose() {
        screenModelScope.cancel()
        // Belt and braces on top of the `finally` in executeCatching: if this screen
        // dies while still holding a blocking loader, clear the global loading state
        // here too, so the overlay can never survive the screen that raised it.
        if (loadingCount > 0) {
            loadingCount = 0
            coreGlobalState.loading(LoadingType.NoLoading)
        }
        super.onDispose()
    }

    open val defaultLoadingType: LoadingType = LoadingType.LottieBlocking()

    open val defaultErrorType: ErrorType = ErrorType.Popup

    open val defaultDispatcher: CoroutineContext = Dispatchers.IO
}

expect fun AppException.getHttpErrorCode(): Int?
expect fun AppException.getErrorCode(): Int?
expect fun AppException.getErrorMessage(): String?