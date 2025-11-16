package com.seng.bahninfo.presentation.destinationScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seng.bahninfo.DestinationDataList
import com.seng.bahninfo.DestinationInfo
import com.seng.bahninfo.DestinationType
import com.seng.bahninfo.presentation.destinationScreen.timeLine.TimeLineElement
import com.seng.bahninfo.presentation.destinationScreen.uiData.DestinationNameStyle
import com.seng.bahninfo.presentation.destinationScreen.uiData.LineData
import com.seng.bahninfo.presentation.destinationScreen.uiData.LineStyle
import com.seng.bahninfo.presentation.destinationScreen.uiData.TimeLineData
import com.seng.bahninfo.presentation.destinationScreen.uiData.TimeLineDotData
import com.seng.bahninfo.ui.theme.BahnInfoTheme
import com.seng.bahninfo.ui.theme.BaseBlue
import com.seng.bahninfo.ui.theme.destinationLeftSide
import com.seng.bahninfo.ui.theme.destinationTitleSize

@Composable
fun DestinationScreen(
    viewModel: DestinationViewModel,
    modifier: Modifier
) {
    DestinationList(
        destinations = viewModel.destinations,
        railWayId = viewModel.railWayId
    )
}

@Preview
@Composable
fun DestinationScreenPreview() {
    DestinationScreen(viewModel = DestinationViewModel(), modifier = Modifier)
}

@Composable
fun DestinationList(
    destinations: DestinationDataList,
    railWayId: String
) {
    Column(
        Modifier
            .background(Color.White)
    ) {
        Row {
            Spacer(Modifier.width(50.dp))
            DestinationType.Current.toDestinationInfoList(destinations)

            Column(Modifier.verticalScroll(rememberScrollState())) {
                CurrentDestinationHeader(
                    railWayId = railWayId,
                    destinationInfo = DestinationType.Current.toDestinationItem(destinations)
                )

                DestinationType.IntermediateExcludeLast.toDestinationInfoList(destinations)
                    .forEach { destination ->
                        DestinationItem(destinationInfo = destination)
                    }

                LastIntermediateDestination(
                    destinationInfo = DestinationType.LastIntermediate.toDestinationItem(
                        destinations
                    )
                )
            }
        }
        FinalDestinationItem(DestinationType.Final.toDestinationItem(destinations))
    }
}

private fun DestinationType.toDestinationInfoList(destinations: DestinationDataList): List<DestinationInfo> {
    return destinations.getDestinationsByType(this)
}

private fun DestinationType.toDestinationItem(destinations: DestinationDataList): DestinationInfo {
    return destinations.getDestinationsByType(this).first()
}

@Composable
fun DestinationItem(
    modifier: Modifier = Modifier,
    destinationNameStyle: DestinationNameStyle = DestinationNameStyle(),
    destinationInfo: DestinationInfo,
    showTimeLeft: Boolean = true,
    timeLineData: TimeLineData = TimeLineData()
) {
    val timeWidth: Dp = 50.dp

    Row (
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 0.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (showTimeLeft) {
            Box(modifier = Modifier.width(timeWidth)) {
                Text(text = destinationInfo.time)
            }
        }

        TimeLineElement(data = timeLineData)

        Column {
            DestinationName(destinationInfo.destinationName, destinationNameStyle)
            if (!showTimeLeft) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text ="Abfahrt ${destinationInfo.time}",
                    color = destinationNameStyle.textColor
                )
            }
        }
    }
}

@Composable
fun DestinationName(
    name: String,
    style: DestinationNameStyle = DestinationNameStyle()
) {
    Text(
        text = name,
        fontSize = style.titleSize,
        fontWeight = style.fontWeight,
        color = style.textColor
    )
}

@Composable
fun CurrentDestinationHeader(
    railWayId: String, destinationInfo: DestinationInfo
) {
    Row {
        Box(
            Modifier
                .padding(start = 10.dp, top = 10.dp)
        ) {
            Text(
                text = railWayId,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.offset(x = (-40).dp)
            )
        }
        Box(modifier = Modifier
            .fillMaxWidth()
            .background(BaseBlue)
            .offset(x = (-6).dp)
        ){
            DestinationItem(
                destinationInfo = destinationInfo,
                showTimeLeft = false,
                destinationNameStyle = DestinationNameStyle(
                    textColor = Color.White,
                    titleSize = 28.sp,
                    fontWeight = FontWeight.Bold
                ),
                timeLineData = TimeLineData(
                    topLineData = LineData(style = LineStyle.None),
                    dotData = TimeLineDotData(dotSize = 26.dp, shouldShowInnerBullet = false)
                )
            )
        }
    }
}

@Composable
fun CurrentDestinationItem(destinationInfo: DestinationInfo) {
    val timeLineDotData = TimeLineDotData(dotSize = 26.dp, shouldShowInnerBullet = false)
    val topLineData = LineData(style = LineStyle.None)
    val bottomLineData = LineData(height = 40.dp)

    Column(Modifier.background(BaseBlue)) {
        DestinationItem(
            modifier = Modifier,
            destinationInfo = destinationInfo,
            destinationNameStyle = DestinationNameStyle(
                textColor = Color.White,
                titleSize = destinationTitleSize,
                fontWeight = FontWeight.Bold
            ),
            timeLineData = TimeLineData(
                dotData = timeLineDotData,
                topLineData = topLineData,
                bottomLineData = bottomLineData
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HeaderPreview() {
    BahnInfoTheme {
        CurrentDestinationItem(
            DestinationInfo(
                time = "",
                destinationName = "First Destination"
            )
        )
    }
}

@Composable
fun LastIntermediateDestination(destinationInfo: DestinationInfo) {
    DestinationItem(
        destinationInfo = destinationInfo,
        timeLineData = TimeLineData(
            bottomLineData = LineData(style = LineStyle.Dotted)
        )
    )
}

@Composable
fun FinalDestinationItem(destinationInfo: DestinationInfo) {
    val timeLineDotData = TimeLineDotData(dotSize = 26.dp, shouldShowInnerBullet = false)
    val topLineData = LineData(style = LineStyle.Dotted)
    val bottomLineData = LineData(style = LineStyle.None)


    DestinationItem(
        modifier = Modifier
            .background(Color.LightGray)
            .padding(start = destinationLeftSide)
            .offset(x = (-13).dp),
        destinationInfo = destinationInfo,
        timeLineData = TimeLineData(
            dotData = timeLineDotData,
            topLineData = topLineData,
            bottomLineData = bottomLineData
        ),
        destinationNameStyle = DestinationNameStyle(
            textColor = Color.Black,
            titleSize = destinationTitleSize,
            fontWeight = FontWeight.Bold
        )
    )
}

@Preview(showBackground = true)
@Composable
fun BottomPreview() {
    BahnInfoTheme {
        FinalDestinationItem(
            DestinationInfo(
                time = "12:55",
                destinationName = "Final Destination"
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ItemPreview() {
    BahnInfoTheme {
        DestinationItem(
            modifier = Modifier,
            destinationInfo = DestinationInfo(
                time = "12:34",
                destinationName = "Sample Destination"
            )
        )
    }
}