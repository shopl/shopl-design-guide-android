package com.shopl.sdg.component.thumbnail.thumbnail

import com.shopl.sdg.component.thumbnail.SDGThumbnailState

/**
 * 첨부한 사진·동영상 한 건의 표시 상태와 버튼 동작
 *
 * @param state 이미지 표시 상태와 선택 또는 재시도 동작
 * @param showClearIcon 기본 상태에서 우측 상단 삭제 버튼 표시 여부와 클릭 동작
 * @param showLeftIcon 기본 상태에서 좌측 상단 버튼 표시 여부와 아이콘, 배경 색상 및 클릭 동작
 */
data class SDGThumbnailItem(
    val state: SDGThumbnailState,
    val showClearIcon: SDGThumbnailShowClearIcon,
    val showLeftIcon: SDGThumbnailShowLeftIcon,
)
