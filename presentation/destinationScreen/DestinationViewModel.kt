package com.seng.bahninfo.presentation.destinationScreen

import androidx.lifecycle.ViewModel
import com.seng.bahninfo.DestinationDataList
import com.seng.bahninfo.DestinationInfo

class DestinationViewModel: ViewModel() {
    val destinations = DestinationDataList(destinations = getMockDestinations())
    val railWayId = "S7"

    fun getMockDestinations(): List<DestinationInfo> = listOf(
        DestinationInfo(time = "20:09", destinationName = "Rapperswill SG"),
        DestinationInfo(time = "20:12", destinationName = "Kempraten"),
        DestinationInfo(time = "20:15", destinationName = "Feldbach"),
        DestinationInfo(time = "20:19", destinationName = "Uerikon"),
        DestinationInfo(time = "20:22", destinationName = "Stäfa"),
        DestinationInfo(time = "20:42", destinationName = "Tiefenbrunnen")
    )
}