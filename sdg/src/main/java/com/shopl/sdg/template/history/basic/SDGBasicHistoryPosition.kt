package com.shopl.sdg.template.history.basic

/** 단일 이력은 FIRST, 여러 이력은 TOP부터 BOTTOM까지 순서대로 배치합니다. */
enum class SDGBasicHistoryPosition(
    internal val showTopLine: Boolean,
    internal val showBottomLine: Boolean,
) {
    FIRST(showTopLine = false, showBottomLine = false),
    TOP(showTopLine = false, showBottomLine = true),
    MIDDLE(showTopLine = true, showBottomLine = true),
    BOTTOM(showTopLine = true, showBottomLine = false),
}
