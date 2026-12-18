package com.shopl.sdg.template.history.basic

/** 상세 박스 안에서 내용 위에 표시하는 레이블 */
sealed interface SDGBasicHistoryShowBodyDetailLabel {
    data class True(val label: String) : SDGBasicHistoryShowBodyDetailLabel

    data object False : SDGBasicHistoryShowBodyDetailLabel
}
