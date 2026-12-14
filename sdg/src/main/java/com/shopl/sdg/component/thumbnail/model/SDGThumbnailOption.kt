package com.shopl.sdg.component.thumbnail.model

import androidx.compose.ui.unit.IntRect

/** 썸네일 왼쪽 상단에 표시하는 더보기 버튼 또는 선택 표시. */
sealed interface SDGThumbnailOption {
    /** @param onClick 더보기 버튼을 누르면 창 기준 버튼 영역을 픽셀 단위로 전달한다. */
    data class More(val onClick: (boundsInWindow: IntRect) -> Unit) : SDGThumbnailOption

    data object Check : SDGThumbnailOption
}
