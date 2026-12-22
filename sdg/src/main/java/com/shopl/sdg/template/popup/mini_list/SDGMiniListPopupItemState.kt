package com.shopl.sdg.template.popup.mini_list

import androidx.compose.ui.graphics.Color
import com.shopl.sdg_common.foundation.SDGColor

/**
 * [SDGMiniListPopupItem] Label 상태
 *
 * - [Default]: 기본 상태, Label [SDGColor.Neutral700]
 * - [Selected]: 현재 선택된 항목을 표시하는 상태, Label [SDGColor.Primary300]
 * - [Delete]: 삭제처럼 주의가 필요한 동작을 표시하는 상태, Label [SDGColor.Red300]
 */
enum class SDGMiniListPopupItemState {
    Default,
    Selected,
    Delete,
}

internal val SDGMiniListPopupItemState.labelColor: Color
    get() = when (this) {
        SDGMiniListPopupItemState.Default -> SDGColor.Neutral700
        SDGMiniListPopupItemState.Selected -> SDGColor.Primary300
        SDGMiniListPopupItemState.Delete -> SDGColor.Red300
    }
