package com.shopl.sdg.component.thumbnail.thumbnail

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntRect

/** 첨부용 썸네일의 좌측 상단 버튼 */
sealed interface SDGThumbnailShowLeftIcon {
    /**
     * @param iconResId 버튼에 표시할 SDG 아이콘
     * @param iconColor 아이콘 색상. null이면 리소스 색상을 유지합니다.
     * @param backgroundColor 원형 배경 색상
     * @param onClick 클릭 시 팝업 위치 기준으로 사용할 버튼의 윈도우 좌표(px)를 전달합니다.
     */
    data class True(
        @param:DrawableRes val iconResId: Int,
        val iconColor: Color?,
        val backgroundColor: Color,
        val onClick: (boundsInWindow: IntRect) -> Unit,
    ) : SDGThumbnailShowLeftIcon

    data object False : SDGThumbnailShowLeftIcon
}
