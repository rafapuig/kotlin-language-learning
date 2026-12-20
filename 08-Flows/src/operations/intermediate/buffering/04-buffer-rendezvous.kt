package operations.intermediate.buffering

import coroutines.log
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.runBlocking

/**
 * Mediante el parámetro [onBufferOverflow] de [buffer]
 */

fun main() = runBlocking {

    getAllUserIds()
        .onStart {
            log("Obteniendo perfiles de usuarios...")
        }
        .buffer(
            Channel.RENDEZVOUS,
            onBufferOverflow = BufferOverflow.SUSPEND
        )
        .map { userId ->
            log("📥 ID: $userId obtenido !")
            getProfileFromNetwork(userId)
        }
        .collect { profile ->
            log("$profile obtenido !")
        }
}
