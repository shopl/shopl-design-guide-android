package com.shopl.sdg.template.popup.toast

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.SDGCornerRadius
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGImage
import com.shopl.sdg_common.ui.components.SDGText
import com.shopl.sdg_resource.R

/**
 * SDG - Popup - Toast
 *
 * 화면 하단에 잠시 노출하여, 작업 결과나 안내 메시지를 짧게 알려주는 팝업 컴포넌트
 *
 * 호출부에서 화면 하단에 정렬해 사용합니다. 기본 [marginValues]는 위치 가이드(좌우 28, 하단 20)를 따릅니다.
 * 노출 시간·자동 사라짐 등 동작 규칙은 가이드에 정의되지 않아 호출부에서 관리합니다.
 *
 * @version 2.4.65
 *
 * @param label 작업 결과나 안내 내용을 보여주는 문구. 줄임 없이 전체 문구를 보여주며 길어지면 줄바꿈합니다.
 * @param showIcon 아이콘 노출 여부
 * @param iconResId 아이콘 리소스 (기본: ic_common_check_s)
 * @param marginValues 토스트 바깥 여백
 *
 * @see <a href="https://www.figma.com/design/qWVshatQ9eqoIn4fdEZqWy/SDG?node-id=31027-880">Figma</a>
 */
@Composable
fun SDGToast(
    label: String,
    showIcon: Boolean = true,
    @DrawableRes iconResId: Int = R.drawable.ic_common_check_s,
    marginValues: PaddingValues = SDGToastDefaults.MarginValues,
) {
    Row(
        modifier = Modifier
            .padding(marginValues)
            .fillMaxWidth()
            // 노출되면 TalkBack이 문구를 읽도록 알린다.
            .semantics { liveRegion = LiveRegionMode.Polite }
            .background(
                color = SDGToastDefaults.BackgroundColor,
                shape = SDGCornerRadius.BoxRadius.Radius16,
            )
            .padding(
                horizontal = SDGSpacing.Spacing20,
                vertical = SDGSpacing.Spacing16,
            ),
        horizontalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing4),
        verticalAlignment = Alignment.Top,
    ) {
        if (showIcon) {
            SDGImage(
                modifier = Modifier.size(SDGToastDefaults.IconSize),
                resId = iconResId,
                color = SDGColor.Neutral0,
            )
        }
        SDGText(
            modifier = Modifier.weight(1f, true),
            text = label,
            typography = SDGTypography.Body1R,
            textColor = SDGColor.Neutral0,
        )
    }
}

private object SDGToastDefaults {
    // 디자인 지정색 Special/BK-70(#000000, Opacity 70%)과 같은 이름의 SDGColor 토큰이 없어 내부에 고정한다.
    // 값이 같은 Neutral900_a70은 다른 의미 계열의 토큰이므로 대체하지 않는다.
    private const val BACKGROUND_ALPHA = 0.7f

    val BackgroundColor = Color.Black.copy(alpha = BACKGROUND_ALPHA)
    val IconSize = 20.dp
    val MarginValues = PaddingValues(
        start = SDGSpacing.Spacing28,
        end = SDGSpacing.Spacing28,
        bottom = SDGSpacing.Spacing20,
    )
}

@Preview(showBackground = true)
@Composable
private fun PreviewSDGToast(
    @PreviewParameter(SDGToastPreviewParameterProvider::class)
    parameter: SDGToastPreviewParameter
) {
    with(parameter) {
        SDGToast(
            label = label,
            showIcon = showIcon,
        )
    }
}
