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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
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
 * Body는 최대 5개까지 노출하는 것을 권장합니다. (Figma `Show Body 1~5`)
 *
 * @param items Body 항목 목록. 항목별 Label 상태는 [SDGMiniListPopupItemState]로 지정합니다.
 * @param onClick 항목 선택 시 호출됩니다.
 *
 * @version 2.5.70
 *
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31843-1808&m=dev">Figma</a>
 */
// 레거시 SDGMiniListPopup과 JVM 시그니처(ImmutableList, Function1)가 같아 이름을 구분합니다.
@JvmName("SDGMiniListPopupWithItemState")
@Composable
fun SDGMiniListPopup(
    items: ImmutableList<SDGMiniListPopupItem>,
    onClick: (item: SDGMiniListPopupItem) -> Unit,
) {
    MiniListPopupContainer(
        count = items.size,
        title = { index -> items[index].title },
        labelColor = { index -> items[index].state.labelColor },
        isSelected = { index -> items[index].state == SDGMiniListPopupItemState.Selected },
        onClick = { index -> onClick(items[index]) },
    )
}

/**
 * 신규 Mini List Popup API와의 하위 호환성을 위한 레거시 API입니다.
 */
@Deprecated(
    message = "SDGMiniListPopupItem 목록을 받는 신규 SDGMiniListPopup API를 사용하세요.",
)
@Suppress("DEPRECATION")
@Composable
fun SDGMiniListPopup(
    items: ImmutableList<SDGMiniListPopupBodyItemText>,
    onClick: (itemText: SDGMiniListPopupBodyItemText) -> Unit
) {
    MiniListPopupContainer(
        count = items.size,
        title = { index -> items[index].title },
        labelColor = { index -> items[index].textColor },
        isSelected = { false },
        onClick = { index -> onClick(items[index]) },
    )
}

@Composable
private fun MiniListPopupContainer(
    count: Int,
    title: (index: Int) -> String,
    labelColor: (index: Int) -> Color,
    isSelected: (index: Int) -> Boolean,
    onClick: (index: Int) -> Unit,
) {
    Column(
        modifier = Modifier
            .width(POPUP_WIDTH)
            .clip(shape = SDGCornerRadius.BoxRadius.Radius12)
            .background(color = SDGColor.Neutral0)
    ) {
        repeat(count) { index ->
            MiniListPopupBodyItem(
                title = title(index),
                labelColor = labelColor(index),
                isSelected = isSelected(index),
                onClick = { onClick(index) },
                modifier = Modifier.fillMaxWidth()
            )

            if (index != count - 1) {
                HorizontalDivider(color = SDGColor.Neutral200)
            }
        }
    }
}

@Composable
private fun MiniListPopupBodyItem(
    title: String,
    labelColor: Color,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.height(ITEM_HEIGHT)) {
        SDGText(
            text = title,
            textColor = labelColor,
            maxLines = ITEM_MAX_LINES,
            overflow = TextOverflow.Ellipsis,
            typography = SDGTypography.Body1R,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                // 선택 상태는 색상만으로 구분되므로 TalkBack에도 전달합니다.
                .then(if (isSelected) Modifier.semantics { selected = true } else Modifier)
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
                SDGMiniListPopupItem("수정"),
                SDGMiniListPopupItem("선택된 항목", SDGMiniListPopupItemState.Selected),
                SDGMiniListPopupItem("삭제", SDGMiniListPopupItemState.Delete),
            ),
            onClick = {}
        )
    }
}

private val POPUP_WIDTH = 200.dp
private val ITEM_HEIGHT = 48.dp
private const val ITEM_MAX_LINES = 2
