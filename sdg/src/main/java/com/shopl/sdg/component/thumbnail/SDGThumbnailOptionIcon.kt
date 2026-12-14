package com.shopl.sdg.component.thumbnail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailOption
import com.shopl.sdg.template.popup.mini_list.SDGMiniListPopup
import com.shopl.sdg_common.ext.clickable
import com.shopl.sdg_common.ext.shadow
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.SDGCornerRadius
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.ui.components.SDGImage
import com.shopl.sdg_resource.R

/** 썸네일 왼쪽 상단에 더보기 메뉴를 열 수 있는 버튼 또는 체크 표시를 배치한다. */
@Composable
internal fun SDGThumbnailOptionIcon(
    thumbnailId: String,
    option: SDGThumbnailOption,
) {
    val more = option as? SDGThumbnailOption.More
    var expanded by remember(thumbnailId, more != null) { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .size(SDGSpacing.Spacing24)
            .then(
                if (more != null) {
                    Modifier.clickable { expanded = true }
                } else {
                    Modifier.semantics { selected = true }
                },
            ),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(SDGSpacing.Spacing16)
                .background(
                    color = if (more != null) SDGColor.Neutral900_a10 else SDGColor.Neutral900,
                    shape = SDGCornerRadius.BoxRadius.Radius8,
                ),
            contentAlignment = Alignment.Center,
        ) {
            SDGImage(
                modifier = Modifier.size(14.dp),
                resId = if (more != null) R.drawable.ic_more else R.drawable.ic_common_check_s,
                color = SDGColor.Neutral0,
            )
        }

        if (more != null && expanded) {
            Popup(
                popupPositionProvider = ThumbnailMenuPositionProvider,
                onDismissRequest = { expanded = false },
                properties = PopupProperties(focusable = true),
            ) {
                Box(modifier = Modifier.shadow(shape = SDGCornerRadius.BoxRadius.Radius12)) {
                    SDGMiniListPopup(
                        items = more.items,
                        onClick = { item ->
                            expanded = false
                            more.onClick(item)
                        },
                    )
                }
            }
        }
    }
}

private object ThumbnailMenuPositionProvider : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize,
    ): IntOffset {
        val x = when (layoutDirection) {
            LayoutDirection.Ltr -> anchorBounds.left
            LayoutDirection.Rtl -> anchorBounds.right - popupContentSize.width
        }
        val y = if (anchorBounds.bottom + popupContentSize.height <= windowSize.height) {
            anchorBounds.bottom
        } else {
            anchorBounds.top - popupContentSize.height
        }
        return IntOffset(
            x = x.coerceIn(0, (windowSize.width - popupContentSize.width).coerceAtLeast(0)),
            y = y.coerceAtLeast(0),
        )
    }
}
