package com.shopl.sdg.component.thumbnail.model

/** 썸네일 왼쪽 상단에 표시하는 더보기 버튼 또는 선택 표시. */
sealed interface SDGThumbnailOption {
    data class More(val onClick: () -> Unit) : SDGThumbnailOption
    data object Check : SDGThumbnailOption
}
