package com.seng.bahninfo.presentation.destinationScreen.timeLine

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.seng.bahninfo.presentation.destinationScreen.uiData.LineData
import com.seng.bahninfo.presentation.destinationScreen.uiData.LineStyle

@Composable
fun TimeLineLine(
    data: LineData = LineData()
    ) {
    when (data.style) {
        LineStyle.Solid -> SolidLine(height = data.height, color = data.color)
        LineStyle.Dotted -> DashedLine(
            height = data.height,
            color = data.color,
            dotSize = data.dotSize
        )
        else -> EmptyLine(height = data.height)
    }
}

@Composable
fun EmptyLine(height: Dp) {
    Spacer(Modifier.height(height))
}

@Composable
fun SolidLine(
    height: Dp,
    color: Color
){
    Box(
        Modifier
            .clip(RectangleShape)
            .background(color)
            .height(height)
            .width(5.dp),
        contentAlignment = Alignment.Center
    ) {}
}

@Composable
fun DashedLine(
    height: Dp,
    color: Color,
    dotSize: Dp
){
    Canvas(
        Modifier.height(height)
    ) {
        drawLine(
            color = color,
            start = Offset(0f, -28f),
            end = Offset(0f, 0f + size.height),
            strokeWidth = dotSize.toPx(),
            cap = StrokeCap.Round,
            pathEffect = PathEffect.dashPathEffect(
                intervals = floatArrayOf(
                    0f,
                    10.dp.toPx(),
                ),
            ),
        )
    }
}