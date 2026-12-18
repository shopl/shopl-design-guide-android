package com.shopl.sdg.template.history.basic

import androidx.compose.runtime.Composable

/** 선택형 레이블과 자유롭게 구성하는 상세 영역 */
sealed interface SDGBasicHistoryShowBodyItem {
    data class True(
        val showLabel: SDGBasicHistoryShowBodyDetailLabel = SDGBasicHistoryShowBodyDetailLabel.False,
        val content: @Composable () -> Unit,
    ) : SDGBasicHistoryShowBodyItem

    data object False : SDGBasicHistoryShowBodyItem
}
