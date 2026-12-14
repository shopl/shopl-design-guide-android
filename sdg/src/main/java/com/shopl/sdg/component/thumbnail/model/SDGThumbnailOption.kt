package com.shopl.sdg.component.thumbnail.model

import androidx.compose.ui.unit.IntRect

/** 썸네일 왼쪽 상단에 표시하는 더보기 버튼 또는 체크 버튼. */
sealed interface SDGThumbnailOption {
    /** @param onClick 더보기 버튼을 누르면 창 기준 버튼 영역을 픽셀 단위로 전달한다. */
    data class More(val onClick: (boundsInWindow: IntRect) -> Unit) : SDGThumbnailOption

    /** @param onClick 체크 버튼을 눌렀을 때 호출할 동작. */
    data class Check(val onClick: () -> Unit) : SDGThumbnailOption
}
