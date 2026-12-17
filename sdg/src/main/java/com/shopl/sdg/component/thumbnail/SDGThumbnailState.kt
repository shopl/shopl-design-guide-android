package com.shopl.sdg.component.thumbnail

import androidx.compose.ui.graphics.Color
import com.shopl.sdg_common.foundation.SDGColor

/** 단일 썸네일의 이미지 표시 상태와 선택 동작 */
sealed interface SDGThumbnailState {

    /**
     * @param imageModel 썸네일 이미지의 URL, URI 또는 리소스 ID
     * @param showPlayIcon 동영상 재생 아이콘 표시 여부
     * @param playIconColor 동영상 재생 아이콘 색상
     * @param onClick 사진 뷰어 또는 동영상 플레이어를 여는 동작
     */
    data class Default(
        val imageModel: Any,
        val showPlayIcon: Boolean = false,
        val playIconColor: Color = SDGColor.Neutral0,
        val onClick: () -> Unit,
    ) : SDGThumbnailState

    /** @param onClick 이미지 조회를 다시 요청하는 동작 */
    data class Retry(val onClick: () -> Unit) : SDGThumbnailState

    /** 표시할 이미지가 없는 상태 */
    data object Empty : SDGThumbnailState
}
