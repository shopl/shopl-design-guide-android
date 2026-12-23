package com.shopl.sdg.template.popup.mini_list

import androidx.compose.runtime.Immutable

/**
 * [SDGMiniListPopup]의 Body 항목
 *
 * @param title Label 문구 (최대 2줄 표시 후 말줄임)
 * @param state Label 상태
 */
@Immutable
data class SDGMiniListPopupItem(
    val title: String,
    val state: SDGMiniListPopupItemState = SDGMiniListPopupItemState.Default,
)
