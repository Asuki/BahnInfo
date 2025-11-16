package com.seng.bahninfo.presentation.destinationScreen.swissClock

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SwissClock() {
    Box(modifier = Modifier
        .clip(CircleShape)
        .size(40.dp)
        .background(Color.White)
        .border(border = BorderStroke(1.dp, Color.Black), shape = CircleShape)
    ){
        //SecondsHand()
        Minutes()
    }
}

@Composable
fun Minutes(){
    Canvas(modifier = Modifier.size(40.dp)) {
        val radius = size.minDimension / 2
        val center = Offset(size.width / 2, size.height / 2)
        for (minute in 0 until 60) {
            val angle = (minute * 6 - 90) * PI / 180
            val isMajor = minute % 5 == 0
            val lineLength = if (isMajor) radius * 0.18f else radius * 0.10f
            val strokeWidth = if (isMajor) 3f else 1f
            val color = if (isMajor) Color.Black else Color.Gray

            val start = Offset(
                x = center.x + (radius - lineLength) * cos(angle).toFloat(),
                y = center.y + (radius - lineLength) * sin(angle).toFloat()
            )
            val end = Offset(
                x = center.x + radius * cos(angle).toFloat(),
                y = center.y + radius * sin(angle).toFloat()
            )
            drawLine(
                color = color,
                start = start,
                end = end,
                strokeWidth = strokeWidth
            )
        }
    }
}

@Preview
@Composable
fun MinutesPreview() {
    Minutes()
}

@Composable
fun SecondsHand(
    modifier: Modifier = Modifier,
    color: Color = Color.Red,
    handWidth: Dp = 10.dp,
    handHeight: Dp = 15.dp
) {
    Column (
        modifier = modifier
            .size(width = handWidth, height = handHeight),
            //.background(Color.Transparent)
            //.padding(start = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Box(modifier = Modifier
            .fillMaxHeight()
            .background(Color.Transparent)
        ){
            Box(modifier = Modifier
                .fillMaxHeight()
                .background(Color.Blue)
                .width(3.dp)
                .offset(x = 5.dp)
            )
            Box(modifier = Modifier
                .clip(CircleShape)
                .size(5.dp)
                .background(Color.Green)
                .offset(x = -2.dp, y = 0.dp)
            ){}
        }
    }
}

@Preview
@Composable
fun SwissClockPreview() {
    SwissClock()
}

@Preview
@Composable
fun SecondsHandPreview() {
    SecondsHand()
}