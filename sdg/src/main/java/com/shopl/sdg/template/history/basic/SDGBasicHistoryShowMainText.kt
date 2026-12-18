package com.shopl.sdg.template.history.basic

/** 이력의 주요 내용 */
sealed interface SDGBasicHistoryShowMainText {
    data class True(val text: String) : SDGBasicHistoryShowMainText

    data object False : SDGBasicHistoryShowMainText
}
