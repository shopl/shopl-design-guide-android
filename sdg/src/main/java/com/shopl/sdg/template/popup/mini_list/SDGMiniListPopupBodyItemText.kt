package com.shopl.sdg.template.popup.mini_list

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color
import com.shopl.sdg_common.foundation.SDGColor

/**
 * Mini List Popup의 각 Body에 표시하는 Label과 상태(State)
 *
 * - [Default]: 기본 상태, Label [SDGColor.Neutral700]
 * - [Selected]: 현재 선택된 항목을 표시하는 상태, Label [SDGColor.Primary300]
 * - [Delete]: 삭제처럼 주의가 필요한 동작을 표시하는 상태, Label [SDGColor.Red300]
 */
@Immutable
sealed class SDGMiniListPopupBodyItemText(
    open val textColor: Color,
) {
    abstract val title: String

    data class Default(
        override val title: String,
    ) : SDGMiniListPopupBodyItemText(textColor = SDGColor.Neutral700)

    data class Selected(
        override val title: String,
    ) : SDGMiniListPopupBodyItemText(textColor = SDGColor.Primary300)

    data class Delete(
        override val title: String,
    ) : SDGMiniListPopupBodyItemText(textColor = SDGColor.Red300)
}