package com.shopl.sdg.component.thumbnail.model

/** 썸네일 왼쪽 상단의 옵션 버튼 표시 여부와 동작을 정의한다. */
sealed interface SDGThumbnailsShowOptionIcon {
    /** @param optionIcon 전체 목록의 인덱스별 버튼. null이면 해당 썸네일에만 버튼을 표시하지 않는다. */
    data class True(val optionIcon: (index: Int) -> SDGThumbnailOption?) : SDGThumbnailsShowOptionIcon

    data object False : SDGThumbnailsShowOptionIcon
}
