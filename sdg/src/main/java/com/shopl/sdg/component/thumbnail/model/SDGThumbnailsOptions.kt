package com.shopl.sdg.component.thumbnail.model

/**
 * @param showCount 전체 5개 이상인 한 줄 목록에서 네 번째 썸네일에 +N을 표시할지 여부
 * @param count +N에 표시할 양수. 생략하면 네 번째 썸네일부터 남은 개수를 사용하며 최대 +999로 표시한다.
 * @param optionIcon 전체 목록의 인덱스별 옵션 아이콘. null이면 표시하지 않는다.
 */
data class SDGThumbnailsOptions(
    val showCount: Boolean = false,
    val count: Int? = null,
    val optionIcon: (index: Int) -> SDGThumbnailOption? = { null },
) {
    init {
        require(count == null || count > 0) { "썸네일 표시 개수는 양수여야 합니다." }
    }
}
