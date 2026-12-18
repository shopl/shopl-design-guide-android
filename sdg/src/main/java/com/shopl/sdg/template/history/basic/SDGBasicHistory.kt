package com.shopl.sdg.template.history.basic

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import com.shopl.sdg.component.avatar.SDGAvatar
import com.shopl.sdg.component.icon_label.SDGIconLabel
import com.shopl.sdg.component.icon_label.SDGIconLabelFontWeight
import com.shopl.sdg.component.icon_label.SDGIconLabelGap
import com.shopl.sdg.component.icon_label.SDGIconLabelOverflow
import com.shopl.sdg.component.icon_label.SDGIconLabelSize
import com.shopl.sdg.template.history.HistoryTimeline
import com.shopl.sdg.template.history.TimelineMinHeight
import com.shopl.sdg.template.history.TimelineWidth
import com.shopl.sdg.template.history.basic.preview.SDGBasicHistoryPreviewParameter
import com.shopl.sdg.template.history.basic.preview.SDGBasicHistoryPreviewParameterProvider
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.SDGCornerRadius
import com.shopl.sdg_common.foundation.spacing.SDGSpacing.Spacing1
import com.shopl.sdg_common.foundation.spacing.SDGSpacing.Spacing8
import com.shopl.sdg_common.foundation.spacing.SDGSpacing.Spacing10
import com.shopl.sdg_common.foundation.spacing.SDGSpacing.Spacing12
import com.shopl.sdg_common.foundation.spacing.SDGSpacing.Spacing16
import com.shopl.sdg_common.foundation.spacing.SDGSpacing.Spacing18
import com.shopl.sdg_common.foundation.spacing.SDGSpacing.Spacing20
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText

/**
 * SDG - Template - Basic History
 *
 * Dot과 Line 타임라인 기반으로 정형화된 상세 이력을 명확히 전달하는 표준 히스토리 템플릿
 *
 * @version 2.5.68
 * @param position 전체 이력에서 이 항목의 위치
 * @param dotColor 타임라인의 점 색상
 * @param header 텍스트 또는 직접 구성한 헤더
 * @param body 표준 항목 또는 직접 구성한 본문. 생략하면 헤더만 표시합니다.
 * @param marginValues 템플릿 외부 여백
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=21855-1255&m=dev">Figma</a>
 */
@Composable
fun SDGBasicHistory(
    position: SDGBasicHistoryPosition,
    dotColor: Color,
    header: SDGBasicHistoryHeader,
    body: SDGBasicHistoryBody? = null,
    marginValues: PaddingValues = PaddingValues(),
) {
    Box(
        modifier = Modifier
            .padding(marginValues)
            .fillMaxWidth()
            .heightIn(min = TimelineMinHeight),
    ) {
        Box(modifier = Modifier.matchParentSize()) {
            HistoryTimeline(
                showTopLine = position.showTopLine,
                showBottomLine = position.showBottomLine,
                dotColor = dotColor,
                modifier = Modifier.width(TimelineWidth).fillMaxHeight(),
            )
        }
        Column(modifier = Modifier.fillMaxWidth().padding(start = TimelineWidth + Spacing16)) {
            when (header) {
                is SDGBasicHistoryHeader.OnlyText -> HistoryText(
                    modifier = Modifier.padding(vertical = Spacing18 + Spacing1),
                    text = header.text,
                    typography = header.fontWeight.typography,
                    textColor = header.textColor,
                )
                is SDGBasicHistoryHeader.Custom -> header.content()
            }
            when (body) {
                is SDGBasicHistoryBody.Basic -> HistoryBody(body)
                is SDGBasicHistoryBody.Custom -> body.content()
                null -> Unit
            }
        }
    }
}

@Composable
private fun HistoryBody(body: SDGBasicHistoryBody.Basic) {
    if (body.hasSummary || body.showBodyItem is SDGBasicHistoryShowBodyItem.True) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(bottom = Spacing20),
            verticalArrangement = spacedBy(Spacing8),
        ) {
            if (body.hasSummary) {
                HistorySummary(body)
            }
            if (body.showBodyItem is SDGBasicHistoryShowBodyItem.True) {
                HistoryBodyDetail(body.showBodyItem)
            }
        }
    }
}

@Composable
private fun HistorySummary(body: SDGBasicHistoryBody.Basic) {
    Column(verticalArrangement = spacedBy(Spacing10)) {
        if (body.showMainText is SDGBasicHistoryShowMainText.True) {
            HistoryText(
                text = body.showMainText.text,
                typography = SDGTypography.Body1R,
                textColor = SDGColor.Neutral700,
            )
        }
        if (body.showStatus is SDGBasicHistoryShowStatus.True) {
            SDGIconLabel(
                label = body.showStatus.label,
                labelColor = body.showStatus.labelColor,
                size = SDGIconLabelSize.Medium,
                fontWeight = SDGIconLabelFontWeight.Normal,
                gap = SDGIconLabelGap.Spacing4,
                onClick = null,
                labelOverflow = SDGIconLabelOverflow.Full,
                leftIc = body.showStatus.leftIc,
            )
        }
        if (body.showUserInfo is SDGBasicHistoryShowUserInfo.True) {
            HistoryUserInfo(body.showUserInfo)
        }
    }
}

@Composable
private fun HistoryUserInfo(userInfo: SDGBasicHistoryShowUserInfo.True) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (userInfo.background) {
                    Modifier
                        .background(SDGColor.Neutral50, SDGCornerRadius.BoxRadius.Radius12)
                        .padding(horizontal = Spacing12, vertical = Spacing10)
                } else Modifier,
            ),
        horizontalArrangement = spacedBy(Spacing8),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SDGAvatar(
            avatarSize = userInfo.type.avatarSize,
            userRegImg = userInfo.userRegImg,
            iconResId = userInfo.iconResId,
            iconColor = userInfo.iconColor,
        )
        Column(modifier = Modifier.weight(1f)) {
            HistoryText(
                text = userInfo.userName,
                typography = SDGTypography.Body2R,
                textColor = SDGColor.Neutral700,
                singleLine = true,
            )
            if (userInfo.type is SDGBasicHistoryShowUserInfo.True.Type.Basic) {
                HistoryText(
                    text = userInfo.type.subData,
                    typography = SDGTypography.Body3R,
                    textColor = SDGColor.Neutral500,
                    singleLine = true,
                )
            }
        }
    }
}

@Composable
private fun HistoryBodyDetail(detail: SDGBasicHistoryShowBodyItem.True) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, SDGColor.Neutral150, SDGCornerRadius.BoxRadius.Radius12)
            .padding(Spacing10),
        verticalArrangement = spacedBy(Spacing16),
    ) {
        if (detail.showLabel is SDGBasicHistoryShowBodyDetailLabel.True) {
            HistoryText(
                text = detail.showLabel.label,
                typography = SDGTypography.Body3R,
                textColor = SDGColor.Neutral600,
            )
        }
        Box(modifier = Modifier.fillMaxWidth()) {
            detail.content()
        }
    }
}

@Composable
private fun HistoryText(
    text: String,
    typography: SDGTypography,
    textColor: Color,
    modifier: Modifier = Modifier,
    singleLine: Boolean = false,
) {
    SDGText(
        modifier = modifier
            .heightIn(min = typography.style.lineHeight.value.dp)
            .wrapContentHeight(),
        text = text,
        typography = typography,
        textColor = textColor,
        maxLines = if (singleLine) 1 else Int.MAX_VALUE,
        overflow = if (singleLine) TextOverflow.Ellipsis else TextOverflow.Clip,
    )
}

@Preview(showBackground = true, widthDp = 300)
@Preview(showBackground = true, widthDp = 375)
@Composable
private fun PreviewSDGBasicHistory(
    @PreviewParameter(SDGBasicHistoryPreviewParameterProvider::class)
    parameter: SDGBasicHistoryPreviewParameter,
) {
    SDGBasicHistory(
        position = parameter.position,
        dotColor = parameter.dotColor,
        header = parameter.header,
        body = parameter.body,
    )
}
