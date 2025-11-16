package com.seng.bahninfo

class DestinationDataList(val destinations: List<DestinationInfo> = emptyList()) {

    fun getDestinationsByType(type: DestinationType): List<DestinationInfo> {
        return when (type) {
            DestinationType.Current -> listOf(getCurrentDestination())
            DestinationType.IntermediateExcludeLast -> getIntermediateDestinationsExcludeLast()
            DestinationType.LastIntermediate -> getLastIntermediateDestination()
            DestinationType.Final -> listOf(getFinalDestination())
        }
    }

    private fun getCurrentDestination(): DestinationInfo = destinations.firstOrNull() ?: DestinationInfo("", "")

    private fun getIntermediateDestinations(): List<DestinationInfo> {
        return if (destinations.size <= 2) {
            emptyList()
        } else {
            destinations.subList(1, destinations.size - 1)
        }
    }

    private fun getIntermediateDestinationsExcludeLast(): List<DestinationInfo> {
        val intermediateDestinations = getIntermediateDestinations()
        return if (intermediateDestinations.size <= 1) {
            emptyList()
        } else {
            intermediateDestinations.subList(0, intermediateDestinations.size - 1)
        }
    }

    private fun getLastIntermediateDestination(): List<DestinationInfo> {
        val intermediateDestinations = getIntermediateDestinations()
        return if (intermediateDestinations.isNotEmpty()) {
            listOf( intermediateDestinations.last())
        } else {
            emptyList()
        }
    }

    private fun getFinalDestination(): DestinationInfo = destinations.lastOrNull() ?: DestinationInfo("", "")
}
