# superCommerceCore — Part 3: Lists, Dialogs, Sheets, Pickers & Tabs

> Part 3 of 3. See **`SUPERCOMMERCE_CORE_01_FOUNDATIONS.md`** (architecture/theme/
> containers/navigation) and **`SUPERCOMMERCE_CORE_02_COMPONENTS.md`** (buttons, inputs,
> text, images, chips).
>
> This file covers the **higher-order, stateful components**: the generic list system
> (with built-in empty/error/loading/pagination/pull-to-refresh), dialogs, bottom-sheet
> scaffolds, the ready-made picker sheets you open via `NavManager`, tabs & pager
> indicators, number selectors, wheel pickers, and web views.
>
> Same rule as always: **reuse first; add an optional themed parameter to the core
> component if the API is missing something** rather than re-implementing.

Path root: `base/presentation/`. Defaults come from `CoreTheme.*`.

---

## 1. The generic list system — `components/list/`

**`GenericList` is the one-stop list.** Give it data + an item composable + state flags and
it handles layout (6 modes), empty/error/loading-shimmer, pagination, and pull-to-refresh
in a single `Box`. **Use this instead of a raw `LazyColumn` whenever the list has remote
data / loading / empty states.**

```kotlin
GenericList(
    items: List<T>,
    listType: GenericListType,                       // VERTICAL, HORIZONTAL, GRID_VERTICAL,
                                                     // GRID_HORIZONTAL, STAGGERED_GRID_VERTICAL/HORIZONTAL
    itemContent: @Composable (index: Int, item: T) -> Unit,
    headerContent: (@Composable () -> Unit)? = null,
    footerContent: (@Composable () -> Unit)? = null,
    shimmerItemContent: (@Composable () -> Unit)? = null,   // required to show loading shimmer
    shimmerItemsCount: Int = 10,
    spanCount: Int = 2,                              // grid columns/rows
    spacedBy: Dp = noSpacing,
    contentPadding: PaddingValues = PaddingValues(),
    isLoading: Boolean = false,                     // empty + loading + shimmer set → shimmer
    isError: Boolean = false,                       // → ErrorStateView(errorParams)
    enablePullToRefresh: Boolean = true,
    isRefreshing: Boolean = false,
    onRefreshCalled: () -> Unit = {},
    enablePagination: Boolean = false,
    onReachEndOfList: () -> Unit = {},              // fires ~5 items before the end
    onScrolled: (isScrolled: Boolean) -> Unit = {},
    currentVisibleItem: (Int) -> Unit = {},
    errorParams: GenericListErrorParams = GenericListErrorParams(),
    emptyParams: GenericListEmptyParams = GenericListEmptyParams(),
    forceShowEmpty: Boolean = true,
)
```

State logic it derives for you:
- **Empty** → `items.isEmpty() && !isLoading && !isError && forceShowEmpty` → `EmptyStateView`.
- **Loading shimmer** → `items.isEmpty() && isLoading && shimmerItemContent != null`.
- **Error** → `isError` → `ErrorStateView`.
- **Pagination spinner** → when loading more with items present.

```kotlin
GenericList(
    items = state.messages,
    listType = GenericListType.VERTICAL,
    isLoading = state.isLoadingHistory,
    isError = state.isError,
    shimmerItemContent = { RectShimmerItem(height = 56.dp) },
    enablePagination = true,
    onReachEndOfList = { viewModel.setEvent(LoadMore) },
    emptyParams = GenericListEmptyParams(
        title = MR.strings.no_messages, actionTitle = null,
    ),
    itemContent = { _, msg -> MessageBubble(msg) },
)
```

**Related list APIs:**
- `ContainerList` — wraps an arbitrary `LazyListScope` body (`mainContent`) with the same
  empty/error/shimmer/refresh machinery, when you build list content manually.
- `GenericMultiList` — one scroll container rendering **two** datasets back-to-back
  (main + secondary, divided), same state model.
- `GenericListItem` / `GenericCollectionItem` / `GenericStaggeredGridItem` /
  `GenericScrollListItem` — the `LazyListScope`/`LazyGridScope`/non-lazy emitters
  `GenericList` delegates to; use directly only for hand-built lists.
- `GenericListType` enum — the 6 layout modes.
- `GenericListItemUIModel` — interface exposing `isLoading` for per-item placeholder rows.

**Params objects:**
```kotlin
GenericListEmptyParams(
    icon = ic_empty_search_icon, title = no_results, subTitle? = null,
    actionTitle? = try_again, onActionClick? = null, actionBtnWidth? = null,
    isActionBtnFullWidth = false, emptyViewPadding = PaddingValues(), subTitleText? = null,
)
GenericListErrorParams(
    icon = ic_error, title = something_went_wrong, subTitle? = null,
    actionTitle? = try_again, onActionClick? = null, actionBtnWidth? = null,
)
```

> Core quirk: `stickyHeaderContent` is accepted by `GenericList` but **not actually
> rendered** today. If you need sticky headers, that's a good thing to fix/add in core.

### Empty / error / shimmer (standalone) — `components/stateViews/`, `components/shimmer/`
```kotlin
EmptyStateView(icon?, title?, subTitle?, actionTitle?, onActionClick?, isActionBtnFullWidth = false)
ErrorStateView(icon?, title? = something_went_wrong, subTitle?, actionTitle? = try_again, onActionClick?)

RectShimmerItem(width, height, shape?, colors?)         // rectangular placeholder
CircleShimmerItem(colors?)                              // circular placeholder
Modifier.shimmerLoadingAnimation(isLoadingCompleted = true, …)  // shimmer brush on any modifier chain
```

---

## 2. Dialogs — `components/dialogs/`

**Prefer triggering dialogs globally** via `coreGlobalState.*` / VM helpers (Part 1 §5) so
the app's single overlay host renders them. These composables are what that host draws; use
them directly only for a bespoke in-place dialog.

| Component | Use for |
|---|---|
| `AppDialog` / `AppTitleDialog` | Base dialog shell (toolbar + content slot). Title variant aligns title + end-close. |
| `MessageDialog` | Single-button info (body + one stroked button, default "ok"). |
| `ConfirmationDialog` | Body + end-aligned cancel/confirm **text** buttons. |
| `MessageConfirmationDialog` | Centered body + two equal-weight filled/stroked buttons. |
| `SuccessDialog` | Check icon + body + button. |
| `ChoicesDialog` | Vertical list of choices as filled buttons (`onChoiceSelected(item, index)`). |
| `PopupAdsDialog` | Full-image ad popup + close. |
| `DatePickerDialog` | Wheel date picker + OK (`onDatePicked(LocalDate)`). |
| `DialogToolbar` / `DialogTitleToolbar` | Reusable dialog headers. |

```kotlin
ConfirmationDialog(
    title = "Delete?", body = "This can't be undone.",
    positiveButtonText = "Delete", negativeButtonText = "Cancel",
    onPositiveClick = { … }, onNegativeClick = { … }, onDismiss = { … },
)
```
(`TimePickerDialog` exists but is `internal` — reach it via `coreGlobalState.timePicker(...)`.)

---

## 3. Bottom-sheet scaffolds — `components/bottomSheets/`

For building **your own** sheet content (inside a `BaseSheet`):
```kotlin
BottomSheetContainer(                       // drag handle + auto toolbar + ColumnScope content
    title? = null, startIcon = Icons.Default.Close, onStartIconClick? = …,
    endIcon? = null, endText? = null, onEndIconClick? = …, onEndTextClick? = …,
    showToolbarDivider = true,
    content = { … },
)
BottomSheetContainerWithAction(toolbarContent = { … }, content = { … })  // fully custom toolbar slot
BottomSheetInsetsContainer { … }            // applies nav-bar + IME + handle insets
BottomSheetToolbar(title?, startIcon?, endIcon?, endText?, …)            // reusable sheet header
BottomSheetBoxContainer(                     // box layout: pinned bottomContent + built-in failure state
    title?, isScrollable = false, maxHeightFraction = 0.9f, loadingFailed = false,
    onRetryClick? = …, bottomContent = { … }, mainContent = { … },
)                                            // renders SheetFailedView when loadingFailed
```

---

## 4. Ready-made picker sheets — open via `NavManager`

These are **complete, reusable sheets** (each a `BaseSheet` with its own ViewModel). You
don't build them — you open one and collect its result. **The launch + result pattern:**

```kotlin
// 1) Open it (from a VM):
navManager.navigateToBottomSheet(ItemPickerSheet(items = countryItems, selectedItem = current, canSearch = true))
// 2) Receive the typed result (in the SAME caller VM):
navManager.collectNavResult<ItemPickerSheet, PickerItem> { picked -> setState { copy(country = picked) } }
```
Internally each sheet pops itself via `goBackWithResult(source = Sheet::class.simpleName, result = …)`.

### `ItemPickerSheet` — pick one item from a list (optional search)
```kotlin
ItemPickerSheet(items: List<PickerItem>, selectedItem: PickerItem? = null, canSearch: Boolean = false)
// PickerItem is an interface — your domain model can implement it:
interface PickerItem : CommonSerializable { val key: String; val title: String }
data class PickerItemUIModel(override val key: String, override val title: String) : PickerItem
// Result: the selected PickerItem.  Collect: collectNavResult<ItemPickerSheet, PickerItem> { … }
```

### `OptionsSheet` — a tappable list of options (settings/actions menu)
```kotlin
OptionsSheet(options: List<OptionUIModel>)
data class OptionUIModel(id = 0, title: String, icon: CommonImageResource? = null,
                         imageUrl: String? = null, color: ULong? = null, hasArrow = false)
// Result: the clicked OptionUIModel.  Collect: collectNavResult<OptionsSheet, OptionUIModel> { … }
```

### `SearchableOptionsSheet` — like `OptionsSheet` + smart ranked/fuzzy search (Arabic-aware)
```kotlin
SearchableOptionsSheet(options: List<OptionUIModel>)
// Result: the clicked OptionUIModel.  Collect: collectNavResult<SearchableOptionsSheet, OptionUIModel> { … }
```

### `ImagePickerSheet` — gallery/camera image picker
```kotlin
ImagePickerSheet(allowGallery = true, allowCamera = true, fieldKey: String)
sealed class ImagePickerResult { data class ImagePicked(val bytes: ByteArray); data object Cancelled; data object ImageDeleted }
// NOTE: result is keyed by fieldKey — collect Map<String, ImagePickerResult> and read map[fieldKey]:
navManager.collectNavResult<ImagePickerSheet, Map<String, ImagePickerResult>> { m ->
    (m[myFieldKey] as? ImagePickerResult.ImagePicked)?.let { upload(it.bytes) }
}
```
(`fieldKey` lets one screen disambiguate multiple image fields.)

### Standalone option rows (not a sheet) — `components/options/`
```kotlin
OptionItem(option: OptionUIModel, onClick = { … })     // one settings-style row (icon/image + title + arrow)
OptionsList(options: List<OptionUIModel>, onItemClick = { … })   // LazyColumn of OptionItem
```

---

## 5. Tabs & pager indicators

### Tabs — `components/tabsLayout/`
Horizontal tab rows that auto-switch to scrollable past `TABS_SCROLL_MIN_COUNT` (=3) tabs.
```kotlin
data class TabItemModel(title: String, activeIcon: ImageUIModel? = null, inactiveIcon: ImageUIModel? = null)

TabsLayout(tabModels, currentPage, showIndicator = false, onTabClicked = { i -> … })   // underline-style
TabsButtonLayout(tabModels, currentPage, onTabClicked = { i -> … })                    // pill/button-style
DetailsTabsButtonLayout(tabModels, currentPage, onTabClicked = { i -> … })             // details-page pills
TabItem(title, isSelected, onClick, showIndicator, activeIcon?, inActiveIcon?, …)       // a single tab cell
```
All expose `activeBgColor`/`inactiveBgColor`/`activeTextColor`/`inactiveTextColor`/`iconSize`/`shape`.

### Pager indicators — `components/pagerIndicator/`
Bind to a Compose `PagerState`:
```kotlin
HorizontalPagerTabs(tabTitles: List<String>, pagerState, onTabClicked = { i -> … })   // scrollable pill tabs
HorizontalPagerTabItem(title, isSelected, onClick, …)                                  // a single pager pill
HorizontalPagerIndicator(pagerState, activeColor, inactiveColor, …)                    // sliding dot
HorizontalDotsIndicator(pagerState, activeColor, inactiveColor, activeSize, inActiveSize, spacing) // scaling dots
```

> The app's main 5-tab shell uses a custom `HorizontalPager` + `WesamBottomNavBar`; these
> indicators/tab rows are for *in-screen* secondary tabs (e.g. a detail page with sections).

---

## 6. Number selectors — `components/numberSelector/`
A row of selectable number cells over an `IntRange` (e.g. quantity, rating count).
```kotlin
PrimaryNumberSelector(numbers = 1..5, selectedNumber = state.qty, onNumberClicked = { … })
SecondaryNumberSelector(numbers = 1..5, selectedNumber = state.qty, onNumberClicked = { … })
PrimaryNumberItem(number, isSelected, onClick)         // single cell (primary)
SecondaryNumberItem(number, isSelected, …, onClick)    // single cell (secondary, themable colors)
```

---

## 7. Step bar & non-lazy grid
```kotlin
SecondaryStepBar(stepsCount = 4, currentStep = 2)      // animated linear progress (onboarding steps)
NonLazyGrid(columns = 3, itemCount = list.size) { index -> /* cell */ }   // fixed grid inside a Column/scroll
```

---

## 8. Wheel pickers — `components/wheelPicker/`
Inline (non-dialog) wheel pickers. For dialogs, prefer `coreGlobalState.datePicker/timePicker`
(Part 1). Public composables:
```kotlin
WheelTextPicker(texts: List<String>, rowCount, startIndex = 0, onScrollFinished = { idx -> … })
WheelDatePicker(locale, startDate, minDate, maxDate, rowCount, onSnappedDate = { date -> … })
WheelTimePicker(startTime, minTime, maxTime, timeFormat = HOUR_24, rowCount = 3, onSnappedTime = { t -> … })
WheelDateTimePicker(locale, startDateTime, …, onSnappedDateTime = { dt -> … })
// TimeFormat: HOUR_24 | AM_PM.  Style via SelectorProperties = WheelPickerDefaults.selectorProperties(...)
```
(`WheelPicker` — the generic engine — is `internal`.)

---

## 9. Web views — `components/webview/`
```kotlin
val webState = rememberNativeWebViewState(url = "https://…")
WebViewComponent(                                   // full-screen: toolbar + pull-refresh + progress
    isRefreshing = …, onRefresh = { … }, title = "Help",
    onStartIconClick = { onBackPressed() }, state = webState,
    userAgent = null, urlInterceptor = { url -> false },   // return true to consume a navigation
)
HtmlContentWebView(htmlContent = rawHtml, minHeight = 200.dp)   // render raw HTML (YouTube-friendly)
```
Lower-level expect primitives: `NativeWebView`, `NativeHtmlWebView` (+ their
`rememberNativeWebViewState` / `rememberNativeWebViewHtmlState` factories).

---

## Quick "what do I reach for?" index
- A data-driven list with loading/empty/error → **`GenericList`** (§1).
- Two lists in one scroll → `GenericMultiList`; hand-built body → `ContainerList` (§1).
- Empty/error placeholder → `EmptyStateView` / `ErrorStateView` (§1).
- Loading placeholders → `RectShimmerItem` / `CircleShimmerItem` / `.shimmerLoadingAnimation` (§1).
- Confirm / message / success / choices dialog → `coreGlobalState.*` (Part 1) or the §2 composables.
- Build a custom sheet → `BottomSheetContainer` / `BottomSheetBoxContainer` (§3).
- Pick an item / option / image / date → a ready-made **picker sheet** (§4) via `NavManager`.
- A settings/menu row → `OptionItem` / `OptionsList` (§4).
- In-screen section tabs → `TabsLayout` / `TabsButtonLayout` + a pager indicator (§5).
- Quantity / number choice → `PrimaryNumberSelector` (§6).
- Onboarding progress → `SecondaryStepBar` (§7).
- Inline date/time/text wheel → `WheelDatePicker` etc. (§8).
- Embedded web content → `WebViewComponent` / `HtmlContentWebView` (§9).

⬅️ Architecture, theme, containers, navigation → **Part 1**. Buttons, inputs, text, images,
chips → **Part 2**.
