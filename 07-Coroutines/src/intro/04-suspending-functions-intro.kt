package coroutines.intro4

import coroutines.intro.Credentials
import coroutines.intro.UserData
import coroutines.intro.UserID
import kotlinx.coroutines.*
import kotlinx.coroutines.test.setMain
import kotlin.coroutines.ContinuationInterceptor
import kotlin.coroutines.CoroutineContext
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

private suspend fun login(credentials: Credentials): UserID {
    withContext(Dispatchers.Main) {
        println("Intentando autenticar a ${credentials.username}...")
    }

    // Tiempo esperando a un servicio de autenticación de red
    delay(2.seconds)

    withContext(Dispatchers.Main) {
        println("\nAutenticado")
    }
    return UserID(1)
}

private suspend fun loadUserData(userID: UserID): UserData {
    withContext(Dispatchers.Main) {
        println("Cargando datos del usuario ${userID.value}...")
    }

    // Tiempo esperando a una Conexión a una BBDD
    delay(4.seconds)

    withContext(Dispatchers.Main) {
        println("\nDatos del usuario ${userID.value} obtenidos")
    }
    return UserData(userID, "Perico Palotes")
}

private fun showData(userData: UserData) {
    println("Usuario ${userData.id.value}: ${userData.name}")
}

private suspend fun showUserInfo(credentials: Credentials) {
    val userID = withTimeout(3.seconds) { login(credentials) }
    val userData = withTimeout(timeout = 5.seconds) { loadUserData(userID) }
    showData(userData)
}

private val CoroutineContext.dispatcher
    get() = this[ContinuationInterceptor] as CoroutineDispatcher


@OptIn(ExperimentalCoroutinesApi::class)
fun main(): Unit = runBlocking {

    val mainThreadDispatcher = coroutineContext.dispatcher
    Dispatchers.setMain(mainThreadDispatcher)

    /**
     * La función launch crea una corrutina
     * dentro de una corrutina se puede llamar a funciones suspendedoras
     */
    val job = launch(Dispatchers.IO) {
        try {
            showUserInfo(Credentials("perico", "palotes"))
        } catch (e: TimeoutCancellationException) {
            withContext(Dispatchers.Main) {
                IO.println("\nSe acabo el tiempo!!!")
            }
        }
    }

    delay(1.milliseconds)
    //yield()

    do {
        print("*")
        delay(200.milliseconds)
        //job.ensureActive()
    } while (job.isActive)

}
