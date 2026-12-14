package com.shopl.sdg.component.thumbnail.model

/** 한 줄 목록에서 네 번째 썸네일에 표시하는 +N 오버레이를 설정한다. */
sealed interface SDGThumbnailsShowCount {
    /** @param count 생략하면 네 번째부터 남은 개수를 표시한다. 0 이하는 숨기고 최대 +999까지 표시한다. */
    data class True(val count: Int? = null) : SDGThumbnailsShowCount

    data object False : SDGThumbnailsShowCount
}
