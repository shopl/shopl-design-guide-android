package com.shopl.sdg.component.thumbnail.model

/** 썸네일 왼쪽 상단의 옵션 버튼 표시 여부와 동작을 정의한다. */
sealed interface SDGThumbnailsShowOptionIcon {
    data class True(val optionIcon: SDGThumbnailOption) : SDGThumbnailsShowOptionIcon

    data object False : SDGThumbnailsShowOptionIcon
}
