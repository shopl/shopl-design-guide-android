package com.shopl.sdg.component.thumbnail.model

import com.shopl.sdg.template.popup.mini_list.SDGMiniListPopupBodyItemText
import kotlinx.collections.immutable.PersistentList

/** 썸네일 왼쪽 상단에 표시하는 더보기 메뉴 또는 선택 표시. */
sealed interface SDGThumbnailOption {
    /**
     * @param items 더보기 아이콘을 눌렀을 때 Mini List Popup에 표시할 메뉴
     * @param onClick 선택한 메뉴를 전달하는 콜백
     */
    data class More(
        val items: PersistentList<SDGMiniListPopupBodyItemText>,
        val onClick: (item: SDGMiniListPopupBodyItemText) -> Unit,
    ) : SDGThumbnailOption {
        init {
            require(items.isNotEmpty()) { "더보기 메뉴는 한 개 이상이어야 합니다." }
        }
    }

    data object Check : SDGThumbnailOption
}
