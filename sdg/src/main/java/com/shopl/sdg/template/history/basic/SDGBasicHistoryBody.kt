package com.shopl.sdg.template.history.basic

import androidx.compose.runtime.Composable

/** 표준 항목을 선택해 표시하거나 본문 전체를 직접 구성합니다. */
sealed interface SDGBasicHistoryBody {
    data class Basic(
        val showMainText: SDGBasicHistoryShowMainText = SDGBasicHistoryShowMainText.False,
        val showStatus: SDGBasicHistoryShowStatus = SDGBasicHistoryShowStatus.False,
        val showUserInfo: SDGBasicHistoryShowUserInfo = SDGBasicHistoryShowUserInfo.False,
        val showBodyItem: SDGBasicHistoryShowBodyItem = SDGBasicHistoryShowBodyItem.False,
    ) : SDGBasicHistoryBody {
        internal val hasSummary
            get() = showMainText is SDGBasicHistoryShowMainText.True ||
                showStatus is SDGBasicHistoryShowStatus.True ||
                showUserInfo is SDGBasicHistoryShowUserInfo.True
    }

    data class Custom(val content: @Composable () -> Unit) : SDGBasicHistoryBody
}
