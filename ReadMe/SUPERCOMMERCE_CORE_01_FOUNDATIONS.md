# superCommerceCore — Part 1: Foundations & Architecture

> **Read this before building any new screen or UI in this app.**
>
> `superCommerceCore` (the git submodule at `/superCommerceCore`, public mirror
> `github.com/AmrElmekawy/KMM-Core`) is a large, battle-tested Compose Multiplatform
> design system + MVI architecture. **Almost everything you need already exists in it.**
> When you build new UI, your job is to *compose existing core components*, not to write
> new `Column`/`Button`/`TextField`/dialog code from scratch.
>
> ### The golden rule
> 1. **Look here first.** Before writing any composable, scan these three docs for a
>    component that already does the job.
> 2. **Reuse it.** Wire the existing core component into your screen.
> 3. **You are explicitly free to ADD new attributes (parameters) to any existing core
>    component** when the current API can't express what you need — e.g. add a new color
>    slot, a `trailingContent` slot, a `maxLines`, etc. Prefer adding an *optional*
>    parameter (with a sensible default that preserves current behavior) over forking the
>    component. Every attribute you add this way **improves the core for every consumer
>    app**, so treat it as a contribution, not a hack. Only create a brand-new component
>    when nothing close exists.
> 4. When you add a parameter, follow the file's existing conventions: default it from
>    `CoreTheme.*`, keep the `modifier: Modifier = Modifier` first-after-required ordering,
>    and mirror the naming used by sibling components.
>
> ### The three docs
> - **Part 1 (this file)** — architecture: base classes, the MVI `CoreViewModel`, the
>   `CoreTheme` design tokens, screen containers, toolbars, navigation, and global
>   dialogs/snackbars/loading. *This is how a screen is wired together.*
> - **Part 2 — `SUPERCOMMERCE_CORE_02_COMPONENTS.md`** — the visual building blocks:
>   buttons, input fields, texts, images, dividers, chips/tags, progress, snackbars,
>   visibility animations.
> - **Part 3 — `SUPERCOMMERCE_CORE_03_COLLECTIONS_SHEETS.md`** — lists & empty/error
>   states, dialogs, bottom sheets, the ready-made picker sheets (image / item / options /
>   searchable / date-time), tabs & pager indicators, number selectors, web views.

All paths below are relative to
`superCommerceCore/src/commonMain/kotlin/com/superCommerceCore/`.

---

## 1. How a screen is built (the standard recipe)

Every screen in this app is three pieces: a **Contract** (state/event/effect types), a
**ViewModel** (`CoreViewModel`), and a **Screen** (`BaseScreen`). The core wires them to
Voyager navigation, Koin DI, and a global overlay host automatically.

```kotlin
// 1) Contract — implement the three MVI marker interfaces
data class MyState(val title: String = "", val items: List<Foo> = emptyList()) : ViewState
sealed interface MyEvent : ViewEvent {
    data object Refresh : MyEvent
    data class RowClicked(val id: String) : MyEvent
}
sealed interface MyEffect : ViewSideEffect {
    data class ShowToast(val msg: String) : MyEffect
}

// 2) ViewModel — extend CoreViewModel<S, E, SF>
class MyViewModel(
    private val repo: MyRepository,   // injected by Koin
) : CoreViewModel<MyState, MyEvent, MyEffect>() {

    override fun setInitialState() = MyState()

    override fun handleEvents(event: MyEvent) = when (event) {
        MyEvent.Refresh        -> load()
        is MyEvent.RowClicked  -> navManager.navigate(DetailsScreen(event.id))
    }

    private fun load() = executeCatching(            // auto loading + error handling
        block = { repo.getItems() },
        onError = { _, _ -> /* optional */ },
    ).also { /* job */ }
        .let { }                                     // (executeCatching returns a Job)

    // typical body:
    private fun reallyLoad() {
        executeCatching {
            val items = repo.getItems()
            setState { copy(items = items) }
        }
    }
}

// 3) Screen — extend BaseScreen<MyViewModel>, render with a core container
class MyScreen : BaseScreen<MyViewModel>() {
    @Composable
    override fun Content() {
        val viewModel = rememberViewModel<MyViewModel>()
        val state by viewModel.viewState

        ToolbarScreenColumn(
            title = state.title,
            showStartIcon = true,
            onStartIconClick = { onBackPressed() },
            isScrollable = true,
        ) {
            // compose core components here…
        }
    }
}
```

Navigate to it with `navManager.navigate(MyScreen())`.

---

## 2. Base classes — `base/presentation/base/`

### `CoreViewModel<S : ViewState, E : ViewEvent, SF : ViewSideEffect>`
The MVI base for all view logic. Manages state, events, side-effects, loading, and error
handling. Extend it for every screen.

**You must implement:**
- `fun setInitialState(): S` — the starting state.
- `fun handleEvents(event: E): Any` — reduce incoming UI events.

**State / event API:**
- `val viewState: State<S>` / `val currentState: S` — read state (`val s by viewModel.viewState`).
- `val effect` — flow of one-shot side effects (collect in the screen).
- `fun setEvent(event: E)` — UI dispatches events into the VM.
- `protected fun setState(reducer: S.() -> S)` — e.g. `setState { copy(items = …) }`.
- `protected fun setEffect(builder: () -> SF)` — emit a one-shot effect.

**Coroutine + error helpers (use these instead of raw `launch`):**
```kotlin
// Runs block with a loading overlay + full error handling:
//   401 → re-login popup, no internet → snackbar, AppException/timeout → message popup.
open fun <T> executeCatching(
    block: suspend () -> T,
    loadingType: LoadingType = defaultLoadingType,   // default: LottieBlocking
    errorType: ErrorType = defaultErrorType,          // default: Popup
    scope: CoroutineScope = screenModelScope,
    context: CoroutineContext = defaultDispatcher,    // default: Dispatchers.IO
    debounce: Long = 0,
    oldDebounceJob: Job? = null,
    onCreated: (Job) -> Unit = {},
    onError: ((Throwable, String?) -> Unit)? = null,
    onComplete: (() -> Unit)? = null,
): Job

// Same, but NO loading UI and NO error surfacing (still handles auth errors).
// Use for background / fire-and-forget work, and for collecting nav results.
open fun <T> executeSilent( block: suspend () -> T, /* …same shape… */ ): Job
```

**Other helpers:**
- `showLoading(type)` / `hideLoading()` / `isLoading()`
- `showError(errorRes: StringResource, errorType)` and `showError(error: String, errorType)`
- `showSuccess(message: String, successType: SnackBarType = SUCCESS)`
- `collectNavResult<D, R> { result -> … }` — receive a result from a pushed screen/sheet
  (see §6 and Part 3 picker sheets).
- Overridable defaults: `defaultLoadingType`, `defaultErrorType`, `defaultDispatcher`.

**Injected dependencies available in every VM (protected):**
`coreGlobalState: ICoreGlobalState`, `navManager: NavManager`,
`resourceProvider: IResourceProvider`, `permissionManager: IPermissionManager`.

### `BaseScreen<T : CoreViewModel<*, *, *>>`
The Voyager `Screen` + Koin component every screen extends. You implement only
`@Composable override fun Content()`.
- Get the VM inside `Content()`: `val vm = rememberViewModel<MyViewModel>()`.
- Override `fun onBackPressed()` to customize back behavior (default = `navManager.goBack()`).
- Open: `screenTag`, `viewModelTag`, `key` (all random UUIDs by default).

### `BaseTabScreen<T>` — a `BaseScreen` for bottom-nav tab destinations.
Adds: `tabTitle: String`, `tabIconRes: String?`, `tabIconVector: ImageVector?`, and
`fun onDisplayed(forceRefresh: Boolean = false)` (override to refresh when the tab is shown).
*This is what the app's main 5-tab shell uses for each tab.*

### `BaseSheet<T>` — a `BaseScreen` presented as a bottom sheet. Same surface as `BaseScreen`.

### `ErrorType` enum — how `showError` surfaces: `Popup`, `SnackBar`, `NoError`.

---

## 3. The theme — `base/presentation/theme/`

`CoreTheme` is a Kotlin `object` with four `@Composable` accessors backed by
CompositionLocals. **Always pull colors / spacing / shapes / type from here — never
hardcode.**

```kotlin
CoreTheme.colors      // CoreColors
CoreTheme.spacings    // CoreSpacings   (note the plural)
CoreTheme.shapes      // CoreShapes
CoreTheme.typography  // CoreTypography
```

```kotlin
// inside any @Composable
Text("Hi", style = CoreTheme.typography.bodyLarge, color = CoreTheme.colors.onPrimary)
Box(
    Modifier
        .padding(CoreTheme.spacings.paddingXLarge)
        .clip(CoreTheme.shapes.medium)
        .background(CoreTheme.colors.primaryFilledButton.bgColor)
)
```

### Colors (`CoreColors`)
**Global semantic tokens (use these most):**
`primary`, `primaryDark`, `onPrimary`, `primaryContainer`, `onPrimaryContainer`,
`secondary`, `onSecondary`, `secondaryContainer`, `tertiary`, `onTertiary`, `tertiaryBorder`,
`background`, `outline`, `divider`, `placeholder`,
`danger`, `dangerContainer`, `success`, `successContainer`,
`black`, `white`, `gray`, `lightGray`, `natural300`, `natural500`, `red`, `transparent`.
Nav bar: `navBarBg`, `activeNavBarItem`, `inActiveNavBarItem`.

**Component-specific color groups** follow the pattern
`CoreTheme.colors.<component>.<role>`, where roles are `bgColor`, `textColor`, `iconColor`,
`strokeColor`, `borderColor`, `placeholderColor`, `labelColor`, `errorColor`,
`focusedBorderColor`, `unFocusedBorderColor`, `dividerColor`, `progressColor`, `color`.
Example: `CoreTheme.colors.primaryFilledButton.bgColor`, `CoreTheme.colors.errorSnackBar.color`.
Groups exist for every button, input field, snackbar, dialog, toolbar, etc.

> **Brand note:** the Wesam brand blue is `#0055FF`. When a screen needs it and a themed
> token doesn't fit, prefer adding/using a flavor color rather than a literal — but a
> literal `Color(0xFF0055FF)` is acceptable for one-off brand accents.

### Spacings (`CoreSpacings`, all `Dp`)
| Token | Value | Token | Value |
|---|---|---|---|
| `noSpacing` | 0 | `paddingXXLarge` | 20 |
| `stroke` | 1 | `paddingXXXLarge` | 24 |
| `paddingXXSmall` | 2 | `screenPadding` | 26 |
| `paddingXSmall` | 4 | `iconSmall` | 18 |
| `paddingSmall` | 6 | `iconMedium` | 20 |
| `paddingMedium` | 10 | `iconLarge` | 24 |
| `paddingLarge` | 12 | `btnMinHeightNormal` | 52 |
| `paddingXLarge` | 16 | `btnMinHeightSmall` | 40 |

Plus many component-specific spacings (e.g. `toolbarHeight`, `navBarHeight`, `tabIconSize`)
that just alias the bases above.

### Shapes (`CoreShapes`, `RoundedCornerShape`)
`xxSmall` (4), `xSmall` (8), `small` (10), `medium` (12), `large` (14), `xLarge` (16),
`xxLarge` (20), `xxxLarge` (24), `circle` (`CircleShape`), `sheet` (top corners 12 only).

### Typography (`CoreTypography`, `TextStyle`)
Weight bases: `primaryBold`, `primarySemiBold`, `primaryMedium`, `primaryRegular`, `primaryLight`.
Reusable styles: `headline` (Bold 24), `titleBold` (Bold 18), `toolbarTitle` (SemiBold 18),
`sheetTitle` (16), `bodyXXLarge` (24), `bodyXLarge` (20), `bodyLarge` (16), `bodyMedium` (14),
`bodySmall` (12), `labelLarge` (18), `labelMedium` (16), `labelSmall` (14),
`btnLabelMedium` (SemiBold 20), `btnLabelSmall` (SemiBold 16), `inputFieldText` (Medium 18),
`tabText` (14). Component styles alias these (e.g. `primaryFilledBtnTextStyle = btnLabelMedium`).

---

## 4. Screen containers & scaffolding — `base/presentation/components/containers/`

Wrap your screen content in a container; it applies safe-area insets + `screenPadding`
automatically. **Pick by what the top bar / bottom needs:**

| Need | Use | Wraps |
|---|---|---|
| Standard top bar | `ToolbarScreenColumn` | `Toolbar` |
| Secondary-colored bar | `SecondaryToolbarScreenColumn` | `SecondaryToolbar` |
| Top bar with trailing actions | `ActionToolbarScreenColumn` | `ActionToolbar` |
| Secondary bar + trailing actions | `SecondaryActionToolbarScreenColumn` | `SecondaryActionToolbar` |
| Anchored bottom CTA (button pinned bottom) | `ToolbarScreenBox` / `ScreenBox` | box layout |
| Lazy list body | `CoreLazyColumn`, or `SecondaryToolbarScreenLazyColumn` | lazy |
| Custom toolbar | `ScreenColumn` (base) | — |
| Raw building blocks | `CoreColumn`, `SafeInsetsColumn`, `ScrollableColumn`, `ScrollableRow` | — |

**`ToolbarScreenColumn`** — the everyday default:
```kotlin
ToolbarScreenColumn(
    title: String = "",
    showStartIcon: Boolean = false,            // back arrow
    startIcon: ImageResource = CoreMR.images.ic_arrow_back,
    onStartIconClick: () -> Unit = {},
    showEndIcon: Boolean = false,              // close
    endIcon: ImageResource = CoreMR.images.ic_close,
    onEndIconClick: () -> Unit = {},
    showToolbarDivider: Boolean = false,
    isScrollable: Boolean = false,
    enablePullToRefresh: Boolean = false,
    isRefreshing: Boolean = false,
    onSwipedToRefresh: (() -> Unit)? = null,
    topPadding/bottomPadding/startPadding/endPadding: Dp = screenPadding,
    titleStyle: TextStyle = CoreTheme.typography.toolbarTitle,
    content: @Composable ColumnScope.() -> Unit,
)
```

**`ScreenColumn`** (base under all the above) gives you a `toolbar` slot, optional
`topContent`, a padded scroll/refresh body (`mainContent`), and `enableSafeInsets`.

**Box variants** (`ToolbarScreenBox`, `ScreenBox`, `SafeInsetsBox`) add a `bottomContent`
slot that stays anchored to the bottom while `mainContent` scrolls — use for a fixed
"Continue/Submit" button.

> The chat UI in `plans/09-1-chat-ui.md` renders *inside the tab content area* with the
> composer pinned above the bottom nav — that's a `Column` filling the tab area (or a
> `ScreenBox`-style box with the composer as `bottomContent`), accounting for IME insets
> via `SafeInsetsColumn`/`BottomSheetInsetsContainer` patterns.

### Toolbars — `base/presentation/components/toolbar/`
`Toolbar` (base: title + optional start/end icons + divider), `SecondaryToolbar`
(secondary-themed), `ActionToolbar` (title + trailing `actions` slot), `SecondaryActionToolbar`.
You usually get these for free via the matching container; use directly only for custom bars.

---

## 5. App shell & global overlays — `base/presentation/app/` + `globalState/`

### `CoreAppContent` — mount once at app entry.
```kotlin
CoreAppContent(
    startScreen: Screen,
    appLocal: String,
    globalState: ICoreGlobalState = koinInject(),
    navManager: NavManager = koinInject(),
)
```
It hosts the navigator **and renders every global overlay** (message/success/confirmation/
choices dialogs, date/time pickers, popup ads, loading indicators, snackbar) and applies
status/nav-bar coloring. You never render those overlays yourself — you trigger them.

### `ICoreGlobalState` — trigger app-wide UI from anywhere (injected singleton)
A ViewModel never touches a dialog composable directly; it just mutates this state and the
root re-composes. `CoreViewModel` already exposes `coreGlobalState`, plus convenience
wrappers (`showError`, `showSuccess`, `showLoading`). Direct methods:

```kotlin
loading(type: LoadingType)                 // show/hide loading overlay
snackBar(SnackBarParams)                   // auto-hides after 3s; hideSnackBar(delay) to dismiss
messagePopup(MessagePopupParams)           // single-button info dialog
successPopup(SuccessPopupParams)           // success dialog
confirmationPopup(ConfirmationPopupParams) // two-button confirm
choicesPopup(ChoicesPopupParams)           // list-of-choices dialog
datePicker(DatePickerParams)               // wheel date picker
timePicker(TimePickerParams)               // wheel time picker
popupAds(PopupAdsParams)                   // full-image ad popup
dismissKeyboard()
setStatusBarDark()/Light(); setNavigationBarDark()/Light()
changeAppLang(lang: String)
navigateToLogin(); idle()                  // idle() clears all popups/loading at once
```

**Param models** (data classes in `globalState/models/`):
```kotlin
SnackBarParams(isVisible = true, message: String, type: SnackBarType)   // SnackBarType: ERROR | SUCCESS
ConfirmationPopupParams(isCancellable=true, title?, body?, positiveButtonText?, negativeButtonText?,
                        onPositiveClick?, onNegativeClick?, onDismiss?)
MessagePopupParams(isCancellable=true, title?, body="", buttonText?, onPositiveClick?, onDismiss?)
SuccessPopupParams(isCancellable=true, title?, body?, buttonText?, onPositiveClick?, onDismiss?)
ChoicesPopupParams(isCancellable=true, title?, choices=emptyList(), onChoiceSelected?, onDismiss?)
DatePickerParams(selectedDate?, minDate?, maxDate?, isCancellable=true, onDatePicked)
TimePickerParams(selectedTime?, minTime?, maxTime?, isCancellable=true, onTimePicked)
PopupAdsParams(isCancellable=true, icon?, onDismiss?, onAdsClick)
```

`LoadingType`: `Lottie`, `LottieBlocking`, `PrimaryCircular(Blocking)`,
`SecondaryCircular(Blocking)`, `HiddenBlocking`, `NoLoading`. "Blocking" variants block
input. `executeCatching` defaults to `LottieBlocking`.

Example from a ViewModel:
```kotlin
coreGlobalState.confirmationPopup(
    ConfirmationPopupParams(
        title = resourceProvider.getString(MR.strings.delete_q),
        body = resourceProvider.getString(MR.strings.cannot_undo),
        onPositiveClick = { deleteItem(); coreGlobalState.idle() },
        onNegativeClick = { coreGlobalState.idle() },
    )
)
```

---

## 6. Navigation — `navigation/`

`NavDestination` is a `typealias` for `BaseScreen<*>` — **every screen IS a destination**;
there's no registry, you just pass an instance. Inject `NavManager` (it's in every VM as
`navManager`).

```kotlin
navManager.navigate(destination, behaviour = NavigateBehaviour.Normal)  // push
navManager.clearAndNavigate(destination)             // wipe back stack, set as root
navManager.navigateAndPopupCurrent(destination)      // replace current top
navManager.navigateToBottomSheet(destination)        // present as bottom sheet
navManager.goBack()                                  // pop one (or hide sheet)
navManager.popByCount(n)
navManager.popToInclusive(SomeScreen::class)         // pop up to & including type
navManager.popToExclusive(SomeScreen::class)         // pop up to but keep type
navManager.getCurrentScreen() / getCurrentScreenName() / isCurrentScreen(X::class)
val current: StateFlow<NavDestination?> = navManager.currentScreen
```

**Returning results** (the picker-sheet pattern, see Part 3):
```kotlin
// In the opened screen/sheet VM, to pop and deliver a result:
navManager.goBackWithResult(source = MySheet::class.simpleName, result = pickedValue)

// In the caller VM, to receive it (runs on executeSilent under the hood):
navManager.collectNavResult<MySheet, PickerItem> { picked -> setState { copy(sel = picked) } }
```

`NavigateBehaviour`: `Normal` (always push), `ReplaceIfCurrent`, `KeepIfCurrent`
(skip if same `screenTag` already on top).

### Bottom navigation bars — `base/presentation/components/navBar/`
Production components (the app's custom Wesam bar may wrap or replace these, but these are
the canonical ones):
```kotlin
FlatNavBar(items: List<NavItemUIModel>, selectedRoute: String?,
           onItemClick: (NavItemUIModel, Int) -> Unit, barHeight = navBarHeight)
FloatingNavBar(items, selectedRoute, onItemClick: (NavItemUIModel) -> Unit,
               barHeight, middleIconSize)   // elevated middle item; expects odd item count

data class NavItemUIModel(
    route: String, title: String,
    tabIcon: String,                 // remote/url icon
    defaultIcon: ImageResource,      // moko-resources fallback
    notificationCounter: Int? = null // shows a red badge when > 0
)
```
Selected state is `item.route == selectedRoute`. A single cell is `BottomNavItem`
(in `NavBarItem.kt`): icon + selection bubble + notification badge + label.

---

## Cross-references
- Buttons, inputs, texts, images → **Part 2**.
- Lists/empty-error states, dialogs, sheets, pickers, tabs, web views → **Part 3**.
- Remember: **missing a parameter? Add it to the core component** (optional, themed default)
  rather than re-implementing.
