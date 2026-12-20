package operations.intermediate.buffering

import coroutines.log
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.runBlocking

/**
 * getAllUsersID (upstream flow) --> map --> downstream flow
 *
 * El código que produce IDs de usuario emite un ID y no continua hasta
 * que el downstream flow ha terminado de procesar el elemento emitido
 *
 * Si se pudiera producir / emitir elementos sin tener que esperar
 * al recolector que los procese se aceleraría la ejecución del flow.
 *
 * Esto es lo que hace el operador buffer
 */

fun main() {

    val userProfilesFlow = getAllUserIds()
        .onStart {
            log("Obteniendo perfiles de usuarios...")
        }
        .map { userId ->
            getProfileFromNetwork(userId)
        }

    /**
     * Procesar un elemento individual tarda 0.2 (BBDD) + 1 (API) = 1.2 segundos
     */
    runBlocking {
        userProfilesFlow.collect { profile ->
            log("$profile obtenido !")
        }
    }

}