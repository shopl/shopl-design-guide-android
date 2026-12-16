package com.shopl.sdg.ui.screen.component.thumbnail

import android.graphics.drawable.LayerDrawable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toDrawable
import com.shopl.sdg.R
import com.shopl.sdg_common.foundation.SDGColor
import com.shopl.sdg_common.foundation.spacing.SDGSpacing
import com.shopl.sdg_common.foundation.typography.SDGTypography
import com.shopl.sdg_common.ui.components.SDGText

@Composable
internal fun rememberThumbnailSampleImage(): LayerDrawable {
    val context = LocalContext.current
    return remember(context) {
        LayerDrawable(
            arrayOf(
                SDGColor.Primary50.toArgb().toDrawable(),
                context.getDrawable(R.drawable.ic_launcher_foreground),
            ),
        )
    }
}

/** 단일 썸네일을 가이드 예시 크기로 배치하고 현재 상태를 함께 표시합니다. */
@Composable
internal fun ThumbnailSampleRow(
    label: String,
    thumbnail: @Composable () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(SDGSpacing.Spacing20),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(modifier = Modifier.size(70.dp)) { thumbnail() }
        SDGText(
            text = label,
            textColor = SDGColor.Neutral700,
            typography = SDGTypography.Body2R,
        )
    }
}
