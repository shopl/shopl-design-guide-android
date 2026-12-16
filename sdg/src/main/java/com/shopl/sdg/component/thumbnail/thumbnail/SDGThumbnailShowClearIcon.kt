package com.shopl.sdg.component.thumbnail.thumbnail

/** 첨부한 사진·동영상의 우측 상단 삭제 버튼 */
sealed interface SDGThumbnailShowClearIcon {
    data class True(val onClick: () -> Unit) : SDGThumbnailShowClearIcon
    data object False : SDGThumbnailShowClearIcon
}
