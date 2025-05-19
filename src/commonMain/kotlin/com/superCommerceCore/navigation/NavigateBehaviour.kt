package com.superCommerceCore.navigation

import com.superCommerceCore.util.CommonSerializable


enum class NavigateBehaviour : CommonSerializable {
    Normal,
    ReplaceIfCurrent,
    KeepIfCurrent
}