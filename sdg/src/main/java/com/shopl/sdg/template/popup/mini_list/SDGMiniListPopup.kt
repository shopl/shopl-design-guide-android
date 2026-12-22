package com.shopl.sdg.template.popup.mini_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.shopl.sdg_common.ext.clickable
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.SDGCornerRadius
import com.shopl.sdg_common.foundation.spacing.SDGSpacing.Spacing12
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

/**
 * SDG - Popup - Mini List Popup
 *
 * 특정 요소(더보기 버튼 등) 가까이에 노출하여, 간단한 동작 중 하나를 선택하는 작은 리스트 형태의 팝업 템플릿
 *
 * @version 2.5.70
 *
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31843-1808&m=dev">Figma</a>
 */
@Composable
fun SDGMiniListPopup(
    items: ImmutableList<SDGMiniListPopupBodyItemText>,
    onClick: (itemText: SDGMiniListPopupBodyItemText) -> Unit
) {
    Column(
        modifier = Modifier
            .width(POPUP_WIDTH)
            .clip(shape = SDGCornerRadius.BoxRadius.Radius12)
            .background(color = SDGColor.Neutral0)
    ) {
        items.forEachIndexed { index, item ->
            SDGMiniListPopupBodyItem(
                itemText = item,
                onClick = onClick,
                modifier = Modifier.fillMaxWidth()
            )

            if (index != items.lastIndex) {
                HorizontalDivider(color = SDGColor.Neutral200)
            }
        }
    }
}

@Composable
private fun SDGMiniListPopupBodyItem(
    itemText: SDGMiniListPopupBodyItemText,
    onClick: (itemText: SDGMiniListPopupBodyItemText) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.height(ITEM_HEIGHT)) {
        SDGText(
            text = itemText.title,
            textColor = itemText.textColor,
            maxLines = ITEM_MAX_LINES,
            overflow = TextOverflow.Ellipsis,
            typography = SDGTypography.Body1R,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick(itemText) }
                .padding(horizontal = Spacing12)
                .align(Alignment.Center),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewSDGMiniListPopup() {
    Box(
        modifier = Modifier
            .background(SDGColor.Neutral700)
            .padding(Spacing12)
    ) {
        SDGMiniListPopup(
            items = persistentListOf(
                SDGMiniListPopupBodyItemText.Default("수정"),
                SDGMiniListPopupBodyItemText.Selected("선택된 항목"),
                SDGMiniListPopupBodyItemText.Delete("삭제"),
            ),
            onClick = {}
        )
    }
}

private val POPUP_WIDTH = 200.dp
private val ITEM_HEIGHT = 48.dp
private const val ITEM_MAX_LINES = 2