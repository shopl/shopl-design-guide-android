package com.shopl.sdg.ui.screen.template

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.shopl.sdg.scene.TemplateScene
import com.shopl.sdg.template.popup.mini_list.SDGMiniListPopup
import com.shopl.sdg.template.popup.mini_list.SDGMiniListPopupItem
import com.shopl.sdg.template.popup.mini_list.SDGMiniListPopupItemState
import com.shopl.sdg.ui.base.SDGSampleBaseScaffold
import com.shopl.sdg.ui.theme.ShoplDesignGuideTheme
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

/**
 * Label 상태(Default / Selected / Delete)와 Body 개수(1~5개)에 따른 Mini List Popup을 확인합니다.
 *
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31843-1808&m=dev">Figma</a>
 */
@Composable
internal fun MiniListPopupScreen(
    onClickBack: () -> Unit,
    onClickMenu: () -> Unit,
) {
    SDGSampleBaseScaffold(
        name = TemplateScene.Popup.MiniListPopup.displayLabel,
        description = "특정 요소(더보기 버튼 등) 가까이에 노출하여, 간단한 동작 중 하나를 선택하는 작은 리스트 형태의 팝업 템플릿",
        bodyContent = { MiniListPopupSamples() },
        onClickBack = onClickBack,
        onClickMenu = onClickMenu,
    )
}

@Composable
private fun MiniListPopupSamples() {
    var lastAction by rememberSaveable { mutableStateOf("항목을 눌러 보세요.") }
    val onClick: (SDGMiniListPopupItem) -> Unit = { lastAction = "'${it.title}' 선택" }

    Column(
        modifier = Modifier.padding(SDGSpacing.Spacing24),
        verticalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing20),
    ) {
        SDGText(
            text = lastAction,
            textColor = SDGColor.Primary400,
            typography = SDGTypography.Body2R,
        )
        MiniListPopupSample(
            label = "State: Default / Selected / Delete",
            items = persistentListOf(
                SDGMiniListPopupItem("Default"),
                SDGMiniListPopupItem("Selected", SDGMiniListPopupItemState.Selected),
                SDGMiniListPopupItem("Delete", SDGMiniListPopupItemState.Delete),
            ),
            onClick = onClick,
        )
        MiniListPopupSample(
            label = "Body 2개",
            items = persistentListOf(
                SDGMiniListPopupItem("대표 사진으로 지정"),
                SDGMiniListPopupItem("삭제", SDGMiniListPopupItemState.Delete),
            ),
            onClick = onClick,
        )
        MiniListPopupSample(
            label = "Body 5개 (최대)",
            items = persistentListOf(
                SDGMiniListPopupItem("Label 1", SDGMiniListPopupItemState.Selected),
                SDGMiniListPopupItem("Label 2"),
                SDGMiniListPopupItem("Label 3"),
                SDGMiniListPopupItem("Label 4"),
                SDGMiniListPopupItem("Label이 길어지면 최대 2줄까지 표시하고 말줄임 처리합니다."),
            ),
            onClick = onClick,
        )
    }
}

@Composable
private fun MiniListPopupSample(
    label: String,
    items: ImmutableList<SDGMiniListPopupItem>,
    onClick: (SDGMiniListPopupItem) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing8)) {
        SDGText(
            text = label,
            textColor = SDGColor.Neutral700,
            typography = SDGTypography.Body2SB,
        )
        // 흰색 팝업 영역이 구분되도록 회색 배경 위에 배치
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SDGColor.Neutral100)
                .padding(SDGSpacing.Spacing16),
        ) {
            SDGMiniListPopup(items = items, onClick = onClick)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewMiniListPopupScreen() {
    ShoplDesignGuideTheme {
        MiniListPopupScreen(onClickBack = {}, onClickMenu = {})
    }
}
