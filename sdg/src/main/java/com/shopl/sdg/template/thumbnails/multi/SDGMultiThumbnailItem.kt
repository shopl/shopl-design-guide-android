package com.shopl.sdg.template.thumbnails.multi

import androidx.compose.ui.graphics.Color
import com.shopl.sdg.component.thumbnail.SDGThumbnailState
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowClearIcon
import com.shopl.sdg.component.thumbnail.thumbnail.SDGThumbnailShowLeftIcon
import com.shopl.sdg_common.foundation.SDGColor

/**
 * 첨부한 사진·동영상 한 건의 표시 상태와 버튼 동작
 *
 * @param state 이미지 표시 상태와 선택 또는 재시도 동작
 * @param showClearIcon 우측 상단 삭제 버튼 표시 여부와 클릭 동작
 * @param showLeftIcon 좌측 상단 버튼 표시 여부와 아이콘, 배경 색상 및 클릭 동작
 * @param playIconColor 동영상 재생 아이콘 색상
 */
data class SDGMultiThumbnailItem(
    val state: SDGThumbnailState,
    val showClearIcon: SDGThumbnailShowClearIcon,
    val showLeftIcon: SDGThumbnailShowLeftIcon,
    val playIconColor: Color = SDGColor.Neutral0,
)
