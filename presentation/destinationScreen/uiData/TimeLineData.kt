package com.seng.bahninfo.presentation.destinationScreen.uiData

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.seng.bahninfo.ui.theme.TimeLineGray
import com.seng.bahninfo.ui.theme.timelineLineHeight

data class TimeLineData(
    val dotData: TimeLineDotData = TimeLineDotData(),
    val topLineData: LineData = LineData(),
    val bottomLineData: LineData = LineData()
)

data class TimeLineDotData(
    val shouldShowInnerBullet: Boolean = true,
    val dotSize: Dp = 20.dp
)

data class LineData(
    val style: LineStyle = LineStyle.Solid,
    val height: Dp = timelineLineHeight,
    val color: Color = TimeLineGray,
    val dotSize: Dp = 5.dp
)