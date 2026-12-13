package coroutines.intro1

@JvmInline
value class UserID(val value: Int)
data class UserData(val id: UserID, val name: String)
data class Credentials(val username: String, val password: String)

private fun login(credentials: Credentials): UserID {
    println("Intentando autenticar a ${credentials.username}...")
    // Tiempo esperando a un servicio de autenticación de red
    Thread.sleep(1000)
    println("Autenticado")
    return UserID(1)
}

private fun loadUserData(userID: UserID): UserData  {
    println("Cargando datos del usuario ${userID.value}")
    // Tiempo esperando a una Conexión a una BBDD
    Thread.sleep(2000)
    println("Datos del usuario ${userID.value} obtenidos")
    return UserData(userID, "Perico Palotes")
}

private fun showData(userData: UserData) {
    println("Usuario ${userData.id.value}: ${userData.name}")
}

private fun showUserInfo(credentials: Credentials) {
    val userID = login(credentials)
    val userData = loadUserData(userID)
    showData(userData)
}

fun main() {
    showUserInfo(Credentials("perico","palotes"))
}