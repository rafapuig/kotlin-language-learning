package operations.terminal

import coroutines.log
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import operations.temperatureFlow

fun main() = runBlocking {

    val firstReadTemp = temperatureFlow.first()

    log(firstReadTemp)
}