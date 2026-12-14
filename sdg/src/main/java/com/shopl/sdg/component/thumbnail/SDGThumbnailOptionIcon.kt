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
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.round
import com.shopl.sdg.component.thumbnail.model.SDGThumbnailOption
import com.shopl.sdg_common.ext.clickable
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.SDGCornerRadius
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.ui.components.SDGImage
import com.shopl.sdg_resource.R

/** 썸네일 왼쪽 상단에 더보기 버튼 또는 체크 표시를 배치하고 더보기 클릭 시 버튼의 창 기준 영역을 전달한다. */
@Composable
internal fun SDGThumbnailOptionIcon(
    option: SDGThumbnailOption,
) {
    val more = option as? SDGThumbnailOption.More
    val action = if (more != null) {
        var coordinates by remember { mutableStateOf<LayoutCoordinates?>(null) }
        Modifier
            .onGloballyPositioned { coordinates = it }
            .clickable {
                coordinates?.let { button ->
                    more.onClick(IntRect(offset = button.positionInWindow().round(), size = button.size))
                }
            }
    } else {
        Modifier.semantics { selected = true }
    }

    Box(
        modifier = Modifier
            .size(SDGSpacing.Spacing24)
            .then(action),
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
    }
}
