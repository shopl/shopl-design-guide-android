package com.shopl.sdg.template.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.spacing.SDGSpacing.Spacing4

/** Basic History와 Custom History에서 이력의 위치에 맞춰 점과 위아래 연결선을 표시합니다. */
@Composable
internal fun HistoryTimeline(
    showTopLine: Boolean,
    showBottomLine: Boolean,
    dotColor: Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TimelineLine(
            visible = showTopLine,
            modifier = Modifier.height(TopLineHeight),
        )
        Spacer(modifier = Modifier.height(Spacing4))
        Box(
            modifier = Modifier
                .size(DotSize)
                .background(dotColor, CircleShape),
        )
        Spacer(modifier = Modifier.height(Spacing4))
        TimelineLine(
            visible = showBottomLine,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
internal fun TimelineLine(
    visible: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .width(LineWidth)
            .then(if (visible) Modifier.background(SDGColor.Neutral200) else Modifier),
    )
}

private val DotSize = 8.dp
private val LineWidth = 1.dp
internal val TimelineWidth = 16.dp
private val TopLineHeight = 20.dp
internal val TimelineMinHeight = TopLineHeight + Spacing4 + DotSize + Spacing4
