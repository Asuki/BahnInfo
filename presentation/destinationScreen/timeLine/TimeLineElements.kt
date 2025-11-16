package com.seng.bahninfo.presentation.destinationScreen.timeLine

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.seng.bahninfo.presentation.destinationScreen.uiData.LineStyle
import com.seng.bahninfo.presentation.destinationScreen.uiData.TimeLineData
import com.seng.bahninfo.presentation.destinationScreen.uiData.TimeLineDotData
import com.seng.bahninfo.ui.theme.BahnInfoTheme
import com.seng.bahninfo.ui.theme.TimeLineGray

@Composable
fun TimeLineElement(
    data: TimeLineData = TimeLineData()
) {
    Column(
        Modifier
            .padding(horizontal = 12.dp)
            .wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TimeLineLine(data = data.topLineData)
        TimeLinePoint(data = data.dotData)
        TimeLineLine(data = data.bottomLineData)
    }
}

@Composable
fun TimeLinePoint(data: TimeLineDotData = TimeLineDotData()) {
    Box(
        Modifier
            .size(data.dotSize)
            .clip(CircleShape)
            .border(width = 4.dp, color = TimeLineGray, shape = CircleShape)
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        if (data.shouldShowInnerBullet) {
            Box(
                modifier = Modifier
                    .size(5.dp)
                    .clip(CircleShape)
                    .background(TimeLineGray)
            )
        }
    }
}

@Preview
@Composable
fun DestinationBulletPreview() {
    BahnInfoTheme {
        TimeLineElement()
    }
}