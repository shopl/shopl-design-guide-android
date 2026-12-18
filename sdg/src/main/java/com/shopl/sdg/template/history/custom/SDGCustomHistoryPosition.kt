package com.shopl.sdg.template.history.custom

/** 단일 이력은 FIRST, 여러 이력은 TOP부터 BOTTOM까지 순서대로 배치합니다. */
enum class SDGCustomHistoryPosition(
    val showTopLine: Boolean,
    val showBottomLine: Boolean,
) {
    FIRST(showTopLine = false, showBottomLine = false),
    TOP(showTopLine = false, showBottomLine = true),
    MIDDLE(showTopLine = true, showBottomLine = true),
    BOTTOM(showTopLine = true, showBottomLine = false),
    ;

    companion object {
        @Deprecated(
            message = "LAST 대신 BOTTOM을 사용하세요.",
            replaceWith = ReplaceWith("SDGCustomHistoryPosition.BOTTOM"),
        )
        @JvmField
        val LAST: SDGCustomHistoryPosition = BOTTOM
    }
}
