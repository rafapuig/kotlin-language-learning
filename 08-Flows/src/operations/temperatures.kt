package operations

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.onEach
import kotlin.time.Duration.Companion.milliseconds

fun readTemperature() = (-10..35).random()

val temperatureFlow =
    generateSequence { readTemperature() }
        .asFlow()
        .onEach { delay(300.milliseconds) }