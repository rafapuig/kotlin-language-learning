package coroutines.structured_concurrency.cancellation.resources

import coroutines.log

class FakeDataBaseConnection : AutoCloseable {

    fun write(data: String) = println("Escribiendo $data")

    override fun close() {
        log("Cerrando!")
    }

}