package com.shopl.sdg.template.popup.mini_list

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import com.shopl.sdg_common.foundation.SDGColor

/**
 * 신규 Mini List Popup API와의 하위 호환성을 위한 레거시 항목 타입입니다.
 *
 * 하위 타입을 추가하면 이 타입을 `when`으로 분기하는 기존 호출부가 컴파일되지 않으므로 변경하지 않습니다.
 * Selected 상태가 필요하면 [SDGMiniListPopupItem]과 [SDGMiniListPopupItemState]를 사용하세요.
 */
@Deprecated(
    message = "SDGMiniListPopupItem과 SDGMiniListPopupItemState를 사용하는 신규 SDGMiniListPopup API를 사용하세요.",
)
@Immutable
sealed class SDGMiniListPopupBodyItemText(
    open val textColor: Color,
) {
    abstract val title: String

    data class Default(
        override val title: String,
    ) : SDGMiniListPopupBodyItemText(textColor = SDGColor.Neutral700)

    data class Delete(
        override val title: String,
    ) : SDGMiniListPopupBodyItemText(textColor = SDGColor.Red300)
}
