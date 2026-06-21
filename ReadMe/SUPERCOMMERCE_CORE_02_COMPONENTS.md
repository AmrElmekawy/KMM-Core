# superCommerceCore — Part 2: Visual Components

> Part 2 of 3. See **`SUPERCOMMERCE_CORE_01_FOUNDATIONS.md`** for architecture (base
> classes, theme, containers, navigation) and **`SUPERCOMMERCE_CORE_03_COLLECTIONS_SHEETS.md`**
> for lists, dialogs, bottom sheets, pickers, tabs.
>
> These are the everyday building blocks: **buttons, input fields, text, images, dividers,
> chips/tags, progress, snackbars, visibility animations.** Reuse them — don't hand-roll a
> `Button`/`OutlinedTextField`. **Need something the API can't express? Add an optional,
> themed parameter to the core component** (it improves the core for everyone). Only listed
> parameters that matter for usage are shown; every component also takes `modifier`.

Path root: `base/presentation/components/`. All colors/sizes default from `CoreTheme.*`.

---

## 1. Buttons — `buttons/`

Pick by **emphasis** (Primary > Secondary > Tertiary) × **style** (Filled / Stroked / Text),
plus special variants. All filled/stroked buttons share these common params:
`text: String?`, `textStyle`, `textColor`, `backgroundColor`, start/end icon as
`Painter` **or** `ImageVector` (`startIconPainter`/`startIconVector`/`endIconPainter`/`endIconVector`),
`iconColor`, `isEnabled`, `isDimmed` (looks disabled but stays clickable), `isLoading`
(shows a Lottie spinner over the label), `isSmall` (toggles small vs normal height/shape),
`onClick`.

| Component | Use for |
|---|---|
| `PrimaryFilledButton` | The main call-to-action / submit. |
| `PrimaryStrokedButton` | Secondary-priority primary action (outlined). |
| `PrimaryTextButton` | Inline link-style primary action (no container). |
| `SecondaryFilledButton` / `SecondaryStrokedButton` / `SecondaryTextButton` | Secondary emphasis. |
| `TertiaryFilledButton` / `TertiaryStrokedButton` / `TertiaryTextButton` | Low emphasis. |
| `DangerFilledButton` | Destructive action (delete/remove) — danger colors. |
| `OnSecondaryTransparentFilledButton` | Translucent button on a secondary-colored surface (no dim when disabled). |
| `TransparentStrokedButton` | Transparent bg, border only; supports `contentAlignment`. |
| `FloatingButton` | Elevated FAB-style (text + icon, raised, rounded). |
| `SocialButton` | Google/Apple login row (single leading icon, start-aligned, icon untinted). |
| `PrimaryCheckableButton` | Toggleable filter/selection chip/pill (`isChecked`, animated checked/unchecked colors). |
| `SwitchButton` | On/off toggle switch (`isChecked`, `onCheckChanged`). |

```kotlin
PrimaryFilledButton(
    text = "Continue",
    isLoading = state.submitting,
    isEnabled = state.isValid,
    startIconPainter = null,
    onClick = { viewModel.setEvent(MyEvent.Submit) },
)

PrimaryCheckableButton(text = "Unread", isChecked = filter == UNREAD, onClick = { … })

SwitchButton(isChecked = state.enabled, onCheckChanged = { viewModel.setEvent(Toggle(it)) })
```

**Text buttons** take `color` / `disabledColor` (not `backgroundColor`) and `spacing`.
**Foundation primitives** (`BaseButton`, `BaseTextButton`) exist if you need a fully custom
button — but prefer a named variant first.

---

## 2. Input fields — `inputFields/`

| Component | Use for |
|---|---|
| `PrimaryTextInputField` | The standard form text field. |
| `TertiaryTextInputField` | Tertiary-styled field (base for password/picker). |
| `PasswordInputField` | Password entry with show/hide toggle. |
| `PriceTextInputField` | Numeric price; takes/returns `Int?`, formats as currency. |
| `PickerInputField` | Read-only "select" field that opens a picker on click (chevron). |
| `InlineInputField` | Borderless inline editing (built on `BasicTextField`); bolds `@`/`#` words. |
| `LinedOtpInputField` | OTP/PIN with underline digit cells. |
| `OutlinedOtpInputField` | OTP/PIN with boxed digit cells. |

**`PrimaryTextInputField`** key params (all themed defaults otherwise):
```kotlin
PrimaryTextInputField(
    text: String,
    onValueChange: ((String) -> Unit)? = null,
    label: String? = null,                  // floating label (or static if isStaticLabel = true)
    placeholder: String? = null,
    error: String? = null,                  // shows animated error text + danger border
    keyboardType: KeyboardType = Text,
    imeAction: ImeAction = Next,
    singleLine: Boolean = true,
    maxLength: Int = Int.MAX_VALUE,
    maxLines: Int = Int.MAX_VALUE,
    allowDigitsOnly: Boolean = false,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    isStaticLabel: Boolean = false,
    requestFocus: Boolean = false,          // auto-focus (250ms delayed)
    startIconPainter/startIconVector, endIconPainter/endIconVector,
    onStartIconClick, onEndIconClick,
    onClick: (() -> Unit)? = null,          // for read-only/picker-style click capture
)
```

```kotlin
PasswordInputField(
    text = state.password, label = "Password", placeholder = "••••••••",
    imeAction = ImeAction.Done, error = state.passwordError,
    activePasswordIcon = …, inActivePasswordIcon = …,   // eye icons
    onValueChange = { viewModel.setEvent(PasswordChanged(it)) },
    /* + required style/color params */
)

PriceTextInputField(price = state.price, label = "Price",
    onPriceChange = { viewModel.setEvent(PriceChanged(it)) })   // it: Int? (null when empty)

PickerInputField(text = state.country ?: "", label = "Country", placeholder = "Choose",
    onClick = { viewModel.setEvent(OpenCountryPicker) })        // opens a sheet — see Part 3

LinedOtpInputField(pinCount = 6, text = state.code, requestFocus = true,
    onValueChange = { viewModel.setEvent(CodeChanged(it)) })
```

**Visual transformations** (public, reusable):
- `MaskVisualTransformation(mask, maskChar)` — fixed-mask formatting (e.g. phone);
  `getMaxAllowedLength()` returns editable slot count.
- `CurrencyAmountInputVisualTransformation(style?)` — currency formatting (used by price field).

The foundation primitive `BaseTextInputField` exposes every knob (all params required) if
you ever need a fully bespoke field.

---

## 3. Text — `texts/`

| Component | Renders |
|---|---|
| `SingleLineText` | One-line ellipsized text; optional `isUnderlined`, `isUpperCase`, no-ripple `onClick`. |
| `IconText` | Row: optional start icon + ellipsized text + optional end icon (one tint), optional bottom divider. |
| `MultipleStylesText` | A `List<Pair<SpanStyle, String>>` concatenated into one annotated string. |
| `StyledText` | Like `MultipleStylesText`, but also localizes numbers (`toLocalizedNumber()`). |
| `TextDivider` | Centered text flanked by two horizontal lines ("— OR —"). |

```kotlin
SingleLineText(text = agent.name, style = CoreTheme.typography.bodyLarge)
IconText(text = "Settings", startIconPainter = icSettings, showDivider = true)
TextDivider(text = "OR")
StyledText(styledTextList = listOf(
    CoreTheme.typography.bodyMedium.toSpanStyle() to "Total: ",
    CoreTheme.typography.titleBold.toSpanStyle()  to "120 EGP",
))
```

For plain multi-line body text, a raw `Text(..., style = CoreTheme.typography.bodyMedium)`
is fine — there's no wrapper mandated for it.

---

## 4. Images — `images/`

All are Coil-3 backed and accept a `url: String?` **or** an `ImageUIModel`, plus
placeholder/error/fallback (`Painter` or `ImageVector`), `shape`, `border`, `elevation`,
`bgColor`, `contentScale`, `colorFilter`, `crossFade`.

| Component | Use for |
|---|---|
| `AppImage` | The base async image (default `ContentScale.FillBounds`). |
| `UniversalImage` | Auto-routes `.gif` URLs to animated GIF, else `AppImage`. |
| `GrayAppImage` | `AppImage` with gray placeholder + `ContentScale.Crop`. |
| `WhiteAppImage` | `AppImage` with white placeholder + `ContentScale.Crop`. |
| `ColorImage` | A box filled with a solid color (swatch/placeholder). |
| `GifImage` | Local asset GIF (`AssetResource`). |
| `RemoteGifImage` | Remote animated GIF from URL. |

```kotlin
AppImage(
    url = agent.avatarUrl,
    placeholderVector = Icons.Default.Person,
    shape = CoreTheme.shapes.circle,
    contentScale = ContentScale.Crop,
    modifier = Modifier.size(40.dp),
)
ColorImage(color = Color(0xFF0055FF), modifier = Modifier.size(40.dp).clip(CoreShapes.circle))
```

> For a chat avatar with **initials over a brand color** (no URL), compose a `Box` with a
> `ColorImage`/`background(colorHex)` + a centered `SingleLineText(initials)` — there's no
> dedicated "avatar" component yet, so this is a good candidate to **add to core** if it
> recurs.

---

## 5. Dividers — `dividers/`

⚠️ **Names are inverted vs. orientation** (a known core quirk):
- `HorizontalDivider(color = …)` → fills **height** (a vertical line between side-by-side content).
- `VerticalDivider(color = …)` → fills **width** (a horizontal line between stacked rows).

So for the usual horizontal rule between list rows, use **`VerticalDivider`**.

---

## 6. Chips & tags — `chips/`, `tagsList/`

```kotlin
ChipCard(                                   // a single rounded, bordered chip
    txtTitle = "New", txtColor = …, txtStyle = …,
    backgroundColor = …, borderStroke = BorderStroke(1.dp, …),
    startIconVectorRes = null, endIconVectorRes = null,
    isLoading = false, shape = RoundedCornerShape(50.dp), onClick = { … },
)

data class TagUIModel(id: Int?, title: String?, startIconVectorRes?, endIconVectorRes?, isSelected = false)
fun List<TagUIModel>.selectTags(selectedIds: List<Int>): List<TagUIModel>   // helper

TagItem(item = tag, isSelected = tag.isSelected, onClick = { … })           // one tag (animated select)
TagsList(tags = tags, onItemClick = { i, t -> … },                          // FlowRow of tags
         horizontalArrangement = …, verticalArrangement = …)
TagsListSection(sectionTitle = "Filters", tags = tags, onTagClick = { i, t -> … })  // titled TagsList
```
`TagItem`/`TagsList`/`TagsListSection` expose full selected/unselected color + text-style +
border + shape params for theming.

---

## 7. Progress indicators — `progress/`

| Component | Use for |
|---|---|
| `LottieProgressIndicator` | Full Lottie loader; `isBlocking` blocks touches behind it. |
| `PrimaryProgressIndicator` / `SecondaryProgressIndicator` | Themed circular spinner; `isBlocking`. |
| `SmallProgressIndicator` | Compact inline centered spinner. |
| `ProgressIndicator` | Base circular spinner (`color`, `isBlocking`, `size`, `strokeWidth`). |

Most full-screen loading should go through `executeCatching` + `LoadingType` (Part 1); use
these inline (e.g. a footer spinner, a button-area loader).

---

## 8. Snackbars — `snackBar/`

Usually triggered globally via `coreGlobalState.snackBar(...)` / `viewModel.showSuccess(...)`
(Part 1). The composables exist if you need to place one manually:
```kotlin
ErrorSnackBar(text = "Something went wrong", onClick = { … })
SuccessSnackBar(text = "Saved", onClick = { … })
AppSnackBar(text, icon, background, color, addStatusBarPadding = false, onClick = …)  // base
```

---

## 9. Visibility animations — `visibilities/`

```kotlin
FadeVisibility(visible = state.showBanner, duration = 500) { /* content */ }
TopSlideVisibility(visible = state.typing, duration = 200) { /* slides from top edge */ }
```
Thin wrappers over `AnimatedVisibility` — use for showing/hiding banners, typing
indicators, inline errors, etc.

---

## Quick "what do I reach for?" index
- A tappable action → a **Button** (§1) by emphasis+style.
- Text entry → an **Input field** (§2).
- A label / one-liner → `SingleLineText`; icon+text row → `IconText` (§3).
- A remote/avatar image → `AppImage`/`UniversalImage` (§4).
- A separator line → `VerticalDivider` (horizontal rule!) (§5).
- A pill / filter chip → `PrimaryCheckableButton` (§1) or `TagItem`/`TagsList` (§6).
- Inline loading → `SmallProgressIndicator` (§7); blocking → `executeCatching` (Part 1).
- A transient message → `showSuccess` / `coreGlobalState.snackBar` (§8, Part 1).
- Show/hide with motion → `FadeVisibility` / `TopSlideVisibility` (§9).

➡️ Lists, dialogs, bottom sheets, pickers, tabs, web views are in **Part 3**.
