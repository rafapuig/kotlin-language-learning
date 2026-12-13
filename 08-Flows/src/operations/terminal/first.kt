package operations.terminal

import coroutines.log
import operations.intermediate.getTemperatures
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val firstReadTemp =
        _root_ide_package_.operations.intermediate.getTemperatures()
            .first()

    log(firstReadTemp)
}