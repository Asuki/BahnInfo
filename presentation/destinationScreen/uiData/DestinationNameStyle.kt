package com.seng.bahninfo.presentation.destinationScreen.uiData

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.seng.bahninfo.DestinationInfo

data class DestinationNameStyle(
    val textColor: Color = Color.Black,
    val titleSize: TextUnit = 16.sp,
    val fontWeight: FontWeight = FontWeight.Normal
)
