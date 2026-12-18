package com.shopl.sdg.ui.screen.template

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.shopl.sdg.scene.TemplateScene
import com.shopl.sdg.template.checkbox_label.SDGCheckboxLabel
import com.shopl.sdg.template.checkbox_label.SDGCheckboxLabelSelectType
import com.shopl.sdg.template.checkbox_label.SDGCheckboxLabelState
import com.shopl.sdg.template.history.basic.SDGBasicHistory
import com.shopl.sdg.template.history.basic.SDGBasicHistoryBody
import com.shopl.sdg.template.history.basic.SDGBasicHistoryHeader
import com.shopl.sdg.template.history.basic.SDGBasicHistoryPosition
import com.shopl.sdg.template.history.basic.SDGBasicHistoryShowBodyDetailLabel
import com.shopl.sdg.template.history.basic.SDGBasicHistoryShowBodyItem
import com.shopl.sdg.template.history.basic.SDGBasicHistoryShowMainText
import com.shopl.sdg.template.history.basic.SDGBasicHistoryShowStatus
import com.shopl.sdg.template.history.basic.SDGBasicHistoryShowUserInfo
import com.shopl.sdg.ui.base.SDGSampleBaseGuideLinesContent
import com.shopl.sdg.ui.base.SDGSampleBaseScaffold
import com.shopl.sdg.ui.theme.ShoplDesignGuideTheme
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText
import com.shopl.sdg_resource.R
import kotlinx.collections.immutable.persistentListOf

/** Template > Basic History에서 타임라인과 사용자 정보의 표시 옵션을 비교합니다. */
@Composable
internal fun BasicHistoryScreen(
    onClickBack: () -> Unit,
    onClickMenu: () -> Unit,
) {
    SDGSampleBaseScaffold(
        name = TemplateScene.BasicHistory.displayLabel,
        description = "Dot과 Line 타임라인 기반으로 정형화된 상세 이력을 명확히 전달하는 표준 히스토리 템플릿",
        bodyContent = { BasicHistorySamples() },
        onClickBack = onClickBack,
        onClickMenu = onClickMenu,
        usageGuideLinesContent = {
            SDGSampleBaseGuideLinesContent(
                guideLineDescriptions = persistentListOf("History의 Width는 정해진 가용 범위 내에서 가변합니다."),
            )
        },
    )
}

@Composable
private fun BasicHistorySamples() {
    var background by rememberSaveable { mutableStateOf(true) }
    var longText by rememberSaveable { mutableStateOf(false) }

    Column(modifier = Modifier.padding(SDGSpacing.Spacing16)) {
        Row {
            HistoryOption("사용자 배경", background) { background = !background }
            HistoryOption("긴 텍스트", longText) { longText = !longText }
        }
        SDGBasicHistory(
            position = SDGBasicHistoryPosition.TOP,
            dotColor = SDGColor.Primary300,
            header = SDGBasicHistoryHeader.OnlyText(
                text = "12월 18일 10:30",
                textColor = SDGColor.Primary300,
                fontWeight = SDGBasicHistoryHeader.FontWeight.Bold,
            ),
            body = SDGBasicHistoryBody.Basic(
                showMainText = SDGBasicHistoryShowMainText.True("근무 시간 변경이 승인되었습니다."),
                showStatus = SDGBasicHistoryShowStatus.True("승인 완료", labelColor = SDGColor.GreenG),
                showUserInfo = SDGBasicHistoryShowUserInfo.True(
                    type = SDGBasicHistoryShowUserInfo.True.Type.Basic(
                        subData = if (longText) {
                            "서울 본사 > 국내 사업본부 > 수도권 영업지원팀 > 강남 제1지점 고객지원센터"
                        } else {
                            "영업지원팀"
                        },
                    ),
                    userName = if (longText) "김지수 (Jisoo Kim, Seoul Metropolitan Sales Operations)" else "김지수",
                    background = background,
                    iconResId = R.drawable.admin_badge,
                ),
                showBodyItem = SDGBasicHistoryShowBodyItem.True(
                    showLabel = SDGBasicHistoryShowBodyDetailLabel.True("변경된 근무 시간"),
                ) {
                    SDGText(text = "10:00 – 19:00", typography = SDGTypography.Body1R, textColor = SDGColor.Neutral700)
                },
            ),
        )
        SDGBasicHistory(
            position = SDGBasicHistoryPosition.MIDDLE,
            dotColor = SDGColor.Neutral300,
            header = SDGBasicHistoryHeader.OnlyText("12월 18일 09:15"),
            body = SDGBasicHistoryBody.Basic(
                showMainText = SDGBasicHistoryShowMainText.True("근무 시간 변경을 요청했습니다."),
                showUserInfo = SDGBasicHistoryShowUserInfo.True(
                    type = SDGBasicHistoryShowUserInfo.True.Type.Simple,
                    userName = if (longText) "박민수 (Minsu Park, Seoul Metropolitan Sales Operations)" else "박민수",
                    background = background,
                ),
                showBodyItem = SDGBasicHistoryShowBodyItem.True {
                    SDGText(
                        text = "오전 외부 미팅으로 출근 시간을 한 시간 늦추고 싶습니다.",
                        typography = SDGTypography.Body2R,
                        textColor = SDGColor.Neutral700,
                    )
                },
            ),
        )
        SDGBasicHistory(
            position = SDGBasicHistoryPosition.BOTTOM,
            dotColor = SDGColor.Neutral300,
            header = SDGBasicHistoryHeader.OnlyText("12월 17일 18:00 · 근무 일정 등록"),
        )
        SingleHistorySample()
    }
}

@Composable
private fun HistoryOption(label: String, selected: Boolean, onClick: () -> Unit) {
    SDGCheckboxLabel(
        label = label,
        state = if (selected) SDGCheckboxLabelState.Selected else SDGCheckboxLabelState.Default,
        selectType = SDGCheckboxLabelSelectType.Normal,
        onClick = onClick,
        marginValues = PaddingValues(
            end = SDGSpacing.Spacing16,
            top = SDGSpacing.Spacing8,
            bottom = SDGSpacing.Spacing8,
        ),
    )
}

@Composable
private fun SingleHistorySample() {
    SDGBasicHistory(
        position = SDGBasicHistoryPosition.FIRST,
        dotColor = SDGColor.GreenG,
        header = SDGBasicHistoryHeader.Custom {
            SDGText(
                modifier = Modifier.padding(vertical = SDGSpacing.Spacing18),
                text = "12월 근무 일정",
                typography = SDGTypography.Body1SB,
                textColor = SDGColor.Neutral700,
            )
        },
        body = SDGBasicHistoryBody.Custom {
            SDGText(
                text = "모든 일정이 확정되었습니다.",
                typography = SDGTypography.Body2R,
                textColor = SDGColor.Neutral600,
            )
        },
        marginValues = PaddingValues(vertical = SDGSpacing.Spacing16),
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewBasicHistoryScreen() {
    ShoplDesignGuideTheme {
        BasicHistoryScreen(onClickBack = {}, onClickMenu = {})
    }
}
