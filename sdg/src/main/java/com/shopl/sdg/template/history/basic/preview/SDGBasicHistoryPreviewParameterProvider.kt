package com.shopl.sdg.template.history.basic.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.shopl.sdg.template.history.basic.SDGBasicHistoryBody
import com.shopl.sdg.template.history.basic.SDGBasicHistoryHeader
import com.shopl.sdg.template.history.basic.SDGBasicHistoryPosition
import com.shopl.sdg.template.history.basic.SDGBasicHistoryShowBodyDetailLabel
import com.shopl.sdg.template.history.basic.SDGBasicHistoryShowBodyItem
import com.shopl.sdg.template.history.basic.SDGBasicHistoryShowMainText
import com.shopl.sdg.template.history.basic.SDGBasicHistoryShowStatus
import com.shopl.sdg.template.history.basic.SDGBasicHistoryShowUserInfo
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText
import com.shopl.sdg_resource.R

internal class SDGBasicHistoryPreviewParameterProvider : PreviewParameterProvider<SDGBasicHistoryPreviewParameter> {
    override val values = sequenceOf(
        기본_전체_항목(),
        단일_헤더(),
        기본_배경_없음_말줄임(),
        간단_사용자_정보(background = true),
        간단_사용자_정보(background = false),
        상세_레이블_없음(),
        커스텀_헤더와_본문(),
    )

    private fun 기본_전체_항목() = SDGBasicHistoryPreviewParameter(
        position = SDGBasicHistoryPosition.MIDDLE,
        header = SDGBasicHistoryHeader.OnlyText("Header Text"),
        body = SDGBasicHistoryBody.Basic(
            showMainText = SDGBasicHistoryShowMainText.True("Main Text"),
            showStatus = SDGBasicHistoryShowStatus.True("Status"),
            showUserInfo = SDGBasicHistoryShowUserInfo.True(
                type = SDGBasicHistoryShowUserInfo.True.Type.Basic(subData = "Sub Data"),
                userName = "User Name",
                iconResId = R.drawable.admin_badge,
            ),
            showBodyItem = SDGBasicHistoryShowBodyItem.True(
                showLabel = SDGBasicHistoryShowBodyDetailLabel.True("Label(Optional)"),
            ) {
                SDGText(text = "Body Detail", typography = SDGTypography.Body2R, textColor = SDGColor.Neutral700)
            },
        ),
    )

    private fun 단일_헤더() = SDGBasicHistoryPreviewParameter(
        position = SDGBasicHistoryPosition.FIRST,
        header = SDGBasicHistoryHeader.OnlyText("이력 등록", fontWeight = SDGBasicHistoryHeader.FontWeight.Bold),
    )

    private fun 기본_배경_없음_말줄임() = SDGBasicHistoryPreviewParameter(
        position = SDGBasicHistoryPosition.TOP,
        dotColor = SDGColor.Primary300,
        header = SDGBasicHistoryHeader.OnlyText("담당자 변경", textColor = SDGColor.Primary300),
        body = SDGBasicHistoryBody.Basic(
            showUserInfo = SDGBasicHistoryShowUserInfo.True(
                type = SDGBasicHistoryShowUserInfo.True.Type.Basic(
                    subData = "서울 본사 > 국내 사업본부 > 수도권 영업지원팀 > 강남 제1지점",
                ),
                userName = "이름이 긴 사용자 홍길동 (Hong Gildong, Sales Operations)",
                background = false,
            ),
        ),
    )

    private fun 간단_사용자_정보(background: Boolean) = SDGBasicHistoryPreviewParameter(
        position = SDGBasicHistoryPosition.BOTTOM,
        header = SDGBasicHistoryHeader.OnlyText("확인 완료"),
        body = SDGBasicHistoryBody.Basic(
            showUserInfo = SDGBasicHistoryShowUserInfo.True(
                type = SDGBasicHistoryShowUserInfo.True.Type.Simple,
                userName = "김민수",
                background = background,
                iconResId = R.drawable.admin_badge,
            ),
        ),
    )

    private fun 상세_레이블_없음() = SDGBasicHistoryPreviewParameter(
        position = SDGBasicHistoryPosition.FIRST,
        header = SDGBasicHistoryHeader.OnlyText("근무 시간 변경"),
        body = SDGBasicHistoryBody.Basic(
            showBodyItem = SDGBasicHistoryShowBodyItem.True {
                SDGText(
                    text = "09:00 – 18:00\n10:00 – 19:00",
                    typography = SDGTypography.Body1R,
                    textColor = SDGColor.Neutral700,
                )
            },
        ),
    )

    private fun 커스텀_헤더와_본문() = SDGBasicHistoryPreviewParameter(
        position = SDGBasicHistoryPosition.FIRST,
        header = SDGBasicHistoryHeader.Custom {
            SDGText(text = "승인", typography = SDGTypography.Body1SB, textColor = SDGColor.Primary300)
        },
        body = SDGBasicHistoryBody.Custom {
            SDGText(text = "근무 일정이 변경되었습니다.", typography = SDGTypography.Body2R, textColor = SDGColor.Neutral700)
        },
    )
}
