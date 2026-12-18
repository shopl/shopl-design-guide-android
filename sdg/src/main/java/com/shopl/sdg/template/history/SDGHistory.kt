package com.shopl.sdg.template.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.shopl.sdg.template.history.basic.SDGBasicHistory
import com.shopl.sdg.template.history.basic.SDGBasicHistoryBody
import com.shopl.sdg.template.history.basic.SDGBasicHistoryHeader
import com.shopl.sdg.template.history.basic.SDGBasicHistoryPosition
import com.shopl.sdg.template.profile.SDGProfileSecond
import com.shopl.sdg_common.enums.DisplayType
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.SDGCornerRadius
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText

enum class HistoryPosition {
    FIRST, MIDDLE, LAST, SOLO
}

private fun HistoryPosition.toBasicHistoryPosition() = when (this) {
    HistoryPosition.FIRST -> SDGBasicHistoryPosition.TOP
    HistoryPosition.MIDDLE -> SDGBasicHistoryPosition.MIDDLE
    HistoryPosition.LAST -> SDGBasicHistoryPosition.BOTTOM
    HistoryPosition.SOLO -> SDGBasicHistoryPosition.FIRST
}

/** 기존 역할별 배지와 아바타 클릭 동작을 유지하는 사용자 이력입니다. */
@Deprecated("SDGBasicHistory를 사용하세요. 역할별 배지와 아바타 클릭이 필요하면 SDGBasicHistoryBody.Custom으로 구성하세요.")
@Suppress("DEPRECATION")
@Composable
fun SDGHistoryHeader01(
    roleType: String,
    userRegImg: String?,
    userName: String,
    groupName: String,
    date: String,
    history: String,
    textColor: Color,
    backgroundColor: Color,
    historyPosition: HistoryPosition,
    onClickAvatar: () -> Unit,
    horizontalPadding: Dp = 0.dp
) {
    Box(modifier = Modifier.background(SDGColor.Neutral0)) {
        SDGBasicHistory(
            position = historyPosition.toBasicHistoryPosition(),
            dotColor = SDGColor.Neutral300,
            header = SDGBasicHistoryHeader.OnlyText(text = date),
            body = SDGBasicHistoryBody.Custom {
                HistoryTitle(text = history, textColor = textColor)
                SDGProfileSecond(
                    roleType = roleType,
                    userRegImg = userRegImg,
                    userName = userName,
                    groupName = groupName,
                    backgroundColor = backgroundColor,
                    paddingValues = PaddingValues(
                        vertical = SDGSpacing.Spacing10,
                        horizontal = SDGSpacing.Spacing12,
                    ),
                    radius = SDGCornerRadius.Radius12,
                    onClickAvatar = onClickAvatar,
                )
            },
            marginValues = PaddingValues(horizontal = horizontalPadding),
        )
    }
}

/** 기존 제목 색상과 호출부에서 구성한 본문을 유지하는 이력입니다. */
@Deprecated("SDGBasicHistory와 SDGBasicHistoryBody.Custom을 사용하세요.")
@Composable
fun SDGHistoryHeader(
    circleColor: Color = SDGColor.Neutral300,
    date: String,
    title: String,
    titleColor: Color,
    historyPosition: HistoryPosition,
    body: @Composable () -> Unit,
    horizontalPadding: Dp = 0.dp
) {
    Box(modifier = Modifier.background(SDGColor.Neutral0)) {
        SDGBasicHistory(
            position = historyPosition.toBasicHistoryPosition(),
            dotColor = circleColor,
            header = SDGBasicHistoryHeader.OnlyText(text = date),
            body = SDGBasicHistoryBody.Custom {
                HistoryTitle(text = title, textColor = titleColor)
                body()
            },
            marginValues = PaddingValues(horizontal = horizontalPadding),
        )
    }
}

@Composable
private fun HistoryTitle(text: String, textColor: Color) {
    SDGText(
        modifier = Modifier.padding(bottom = SDGSpacing.Spacing10),
        text = text,
        typography = SDGTypography.Body1R,
        textColor = textColor,
    )
}

@Composable
fun SDGHistoryTop(
    modifier: Modifier = Modifier
) {
    Spacer(
        modifier = modifier
            .height(20.dp)
            .fillMaxWidth()
            .background(
                color = SDGColor.Neutral0,
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
            )
    )
}

@Composable
fun SDGHistoryBottom(
    modifier: Modifier = Modifier
) {
    Spacer(
        modifier = modifier
            .height(20.dp)
            .fillMaxWidth()
            .background(
                color = SDGColor.Neutral0,
                shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)
            )
    )
}

@Preview
@Suppress("DEPRECATION")
@Composable
private fun PrevHistoryHeader() {
    Surface() {
        Column(
            Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            SDGHistoryHeader01(
                roleType = "2",
                userRegImg = null,
                userName = "Gren",
                groupName = "Android",
                date = "2023.02.10(금) 11:00",
                history = "초대 완료",
                textColor = SDGColor.Neutral700,
                backgroundColor = SDGColor.Neutral50,
                historyPosition = HistoryPosition.FIRST,
                onClickAvatar = {}
            )
            SDGHistoryHeader01(
                roleType = "2",
                userRegImg = null,
                userName = "Gren",
                groupName = "Android",
                date = "2023.02.10(금) 11:00",
                history = "초대 완료",
                textColor = SDGColor.Neutral700,
                backgroundColor = SDGColor.Neutral50,
                historyPosition = HistoryPosition.MIDDLE,
                onClickAvatar = {}
            )
            SDGHistoryHeader01(
                roleType = "2",
                userRegImg = null,
                userName = "Gren",
                groupName = "Android",
                date = "2023.02.10(금) 11:00",
                history = "초대 완료",
                textColor = SDGColor.Neutral700,
                backgroundColor = SDGColor.Neutral50,
                historyPosition = HistoryPosition.LAST,
                onClickAvatar = {}
            )
            SDGHistoryHeader01(
                roleType = "2",
                userRegImg = null,
                userName = "Gren",
                groupName = "Android",
                date = "2023.02.10(금) 11:00",
                history = "초대 완료",
                textColor = SDGColor.Neutral700,
                backgroundColor = SDGColor.Neutral50,
                historyPosition = HistoryPosition.SOLO,
                onClickAvatar = {}
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Preview
@Suppress("DEPRECATION")
@Composable
private fun PrevHistory() {
    Surface() {
        Column(
            Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            SDGHistoryHeader(
                date = "11:00",
                title = "기본 근무 일정 변경에 의해 스케줄 변경됨",
                titleColor = SDGColor.Neutral700,
                historyPosition = HistoryPosition.SOLO,
                body = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = SDGColor.Neutral50,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(
                                vertical = 10.dp,
                                horizontal = 12.dp
                            ),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        SDGProfileSecond(
                            roleType = "2",
                            userRegImg = null,
                            userName = "Gren",
                            groupName = "Android",
                            backgroundColor = SDGColor.Transparent,
                            profileType = DisplayType.NORMAL,
                        )
                        SDGProfileSecond(
                            roleType = "2",
                            userRegImg = null,
                            userName = "Gren",
                            groupName = "Android",
                            backgroundColor = SDGColor.Transparent,
                            profileType = DisplayType.NORMAL,
                        )
                        SDGProfileSecond(
                            roleType = "2",
                            userRegImg = null,
                            userName = "Gren",
                            groupName = "Android",
                            backgroundColor = SDGColor.Transparent,
                            profileType = DisplayType.NORMAL,
                        )
                        SDGProfileSecond(
                            roleType = "2",
                            userRegImg = null,
                            userName = "Gren",
                            groupName = "Android",
                            backgroundColor = SDGColor.Transparent,
                            profileType = DisplayType.NORMAL,
                        )
                        SDGProfileSecond(
                            roleType = "2",
                            userRegImg = null,
                            userName = "Gren",
                            groupName = "Android",
                            backgroundColor = SDGColor.Transparent,
                            profileType = DisplayType.NORMAL,
                        )
                        SDGProfileSecond(
                            roleType = "2",
                            userRegImg = null,
                            userName = "Gren",
                            groupName = "Android",
                            backgroundColor = SDGColor.Transparent,
                            profileType = DisplayType.NORMAL,
                        )
                        SDGProfileSecond(
                            roleType = "2",
                            userRegImg = null,
                            userName = "Gren",
                            groupName = "Android",
                            backgroundColor = SDGColor.Transparent,
                            profileType = DisplayType.NORMAL,
                        )
                        SDGProfileSecond(
                            roleType = "2",
                            userRegImg = null,
                            userName = "Gren",
                            groupName = "Android",
                            backgroundColor = SDGColor.Transparent,
                            profileType = DisplayType.NORMAL,
                        )
                        SDGProfileSecond(
                            roleType = "2",
                            userRegImg = null,
                            userName = "Gren",
                            groupName = "Android",
                            backgroundColor = SDGColor.Transparent,
                            profileType = DisplayType.NORMAL,
                        )
                        SDGProfileSecond(
                            roleType = "2",
                            userRegImg = null,
                            userName = "Gren",
                            groupName = "Android",
                            backgroundColor = SDGColor.Transparent,
                            profileType = DisplayType.NORMAL,
                        )
                    }
                },
            )
        }
    }
}