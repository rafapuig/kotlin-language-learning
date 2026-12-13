# Clases e interfaces selladas (`sealed class` y `sealed interface`) en Kotlin

## 1. Introducción a las jerarquías selladas

En programación orientada a objetos utilizamos la herencia y las interfaces para definir relaciones entre diferentes tipos.

Por ejemplo, podemos crear una clase base `PaymentResult` y varias clases derivadas para representar los posibles resultados de una operación de pago:

- Operación realizada correctamente.
- Operación rechazada.
- Operación pendiente.

Podríamos implementar esta jerarquía utilizando una clase abierta:

```kotlin
open class PaymentResult

class Success : PaymentResult()

class Rejected : PaymentResult()

class Pending : PaymentResult()
```

El problema es que, al ser `PaymentResult` una clase abierta, cualquier otra clase podría heredar de ella, incluso desde otros paquetes o módulos.

Por tanto, no tenemos un control completo sobre los posibles tipos derivados.

Kotlin proporciona las **clases e interfaces selladas**, que permiten definir jerarquías de tipos con un conjunto restringido de subtipos directos.

Para ello utilizamos:

- `sealed class`
- `sealed interface`

Estas declaraciones resultan especialmente útiles cuando queremos representar un conjunto cerrado de posibilidades.

Una de sus principales ventajas es que el compilador puede comprobar si hemos contemplado todos los tipos posibles al utilizar una expresión `when`.

## 2. Clases selladas (`sealed class`)

Una clase sellada es una clase cuya jerarquía de subclases directas está restringida.

Se declara utilizando la palabra reservada `sealed`:

```kotlin
sealed class PaymentResult
```

Podemos definir sus subclases:

```kotlin
sealed class PaymentResult

class Success : PaymentResult()

class Rejected : PaymentResult()

class Pending : PaymentResult()
```

En este ejemplo, `PaymentResult` representa un resultado de pago que solamente puede adoptar tres tipos:

- `Success`
- `Rejected`
- `Pending`

La jerarquía queda controlada por la declaración de la clase sellada.

### 2.1. Restricciones de las subclases

Las subclases directas de una clase sellada deben estar declaradas en el mismo paquete y módulo que la clase sellada.

No es necesario que estén en el mismo archivo.

Por ejemplo, podemos tener esta organización:

```text
src/
└── main/
    └── kotlin/
        └── payment/
            ├── PaymentResult.kt
            ├── Success.kt
            ├── Rejected.kt
            └── Pending.kt
```

Todas las clases pertenecen al paquete `payment`.

Las subclases directas pueden ser:

- Clases normales.
- Data classes.
- Objetos mediante declaraciones `object`.
- Otras clases selladas.

Por ejemplo:

```kotlin
sealed class PaymentResult

data class Success(
    val transactionId: String
) : PaymentResult()

data class Rejected(
    val reason: String
) : PaymentResult()

data object Pending : PaymentResult()
```

Hemos utilizado tres tipos diferentes de declaraciones:

- `Success` es una data class que almacena información.
- `Rejected` es otra data class que almacena información.
- `Pending` es un objeto único que no necesita almacenar información adicional.

`data object` permite declarar un objeto singleton con comportamiento de representación textual y comparación adecuado para este tipo de casos.

Si se utiliza una versión de Kotlin anterior a la compatibilidad con `data object`, podemos utilizar simplemente `object`.

### 2.2. Las clases selladas pueden tener propiedades y funciones

Una clase sellada es una clase normal en muchos aspectos.

Puede tener:

- Propiedades.
- Funciones.
- Constructores.
- Bloques `init`.
- Miembros abstractos.
- Implementaciones concretas.

Por ejemplo:

```kotlin
sealed class PaymentResult(
    val timestamp: Long
) {
    fun isRecent(): Boolean {
        return System.currentTimeMillis() - timestamp < 60_000
    }
}
```

Podemos definir subclases que invoquen el constructor de la clase sellada:

```kotlin
data class Success(
    val transactionId: String,
    val amount: Double,
    val timestamp: Long
) : PaymentResult(timestamp)

data class Rejected(
    val reason: String,
    val timestamp: Long
) : PaymentResult(timestamp)

data object Pending : PaymentResult(
    System.currentTimeMillis()
)
```

Cada subclase debe proporcionar los argumentos necesarios para inicializar la clase base.

También puede heredar las propiedades y funciones definidas en ella.

### 2.3. Constructores de las clases selladas

Las clases selladas pueden tener constructores primarios y secundarios.

Sin embargo, sus constructores no pueden ser públicos ni internos.

Pueden ser `protected` (visibilidad predeterminada) o `private`.

Por ejemplo:

```kotlin
sealed class PaymentResult(
    val code: Int
) {
    protected constructor() : this(0)
}
```

La visibilidad de los constructores permite controlar cómo se inicializan las subclases.

No obstante, normalmente basta con utilizar el constructor primario de la clase sellada.

## 3. Jerarquías con varios niveles

Una jerarquía sellada puede contener varios niveles de herencia.

Por ejemplo:

```kotlin
sealed class PaymentResult

sealed class PaymentError : PaymentResult()

data class NetworkError(
    val message: String
) : PaymentError()

data class ValidationError(
    val field: String
) : PaymentError()

data class Success(
    val transactionId: String
) : PaymentResult()
```

La jerarquía sería:

```text
PaymentResult
├── PaymentError
│   ├── NetworkError
│   └── ValidationError
└── Success
```

Observamos que `PaymentError` también es una clase sellada.

Esto permite agrupar determinados subtipos y construir jerarquías más organizadas.

Las restricciones de las clases selladas se aplican a sus subclases directas. Las subclases indirectas pueden estar declaradas en otros lugares, siempre que respeten las reglas de herencia de su clase intermedia.

Por ejemplo, si `PaymentError` es sellada, sus subclases directas también deben respetar las restricciones de declaración correspondientes.

## 4. Interfaces selladas (`sealed interface`)

Kotlin también permite declarar interfaces selladas.

Su finalidad es similar a la de las clases selladas, pero con las características propias de las interfaces.

La sintaxis es:

```kotlin
sealed interface PaymentResult
```

Podemos implementar la interfaz mediante diferentes clases:

```kotlin
sealed interface PaymentResult

data class Success(
    val transactionId: String
) : PaymentResult

data class Rejected(
    val reason: String
) : PaymentResult

data object Pending : PaymentResult
```

Al igual que sucede con las clases selladas, las implementaciones directas están restringidas al mismo paquete y módulo.

### 4.1. Diferencias respecto a las clases selladas

Una interfaz sellada no tiene estado de instancia propio ni constructores.

Sin embargo, puede declarar:

- Propiedades abstractas.
- Funciones abstractas.
- Funciones con implementación.
- Propiedades calculadas.

Por ejemplo:

```kotlin
sealed interface PaymentResult {
    val timestamp: Long

    fun isRecent(): Boolean {
        return System.currentTimeMillis() - timestamp < 60_000
    }
}

data class Success(
    val transactionId: String,
    override val timestamp: Long
) : PaymentResult

data class Rejected(
    val reason: String,
    override val timestamp: Long
) : PaymentResult
```

Las clases que implementan la interfaz deben proporcionar una implementación de la propiedad abstracta `timestamp`.

La función `isRecent()` dispone de una implementación común que pueden utilizar todas las clases.

### 4.2. Implementar varias interfaces

Una ventaja de las interfaces selladas es que pueden combinarse con otras interfaces.

Por ejemplo:

```kotlin
interface Identifiable {
    val id: String
}

sealed interface PaymentResult

data class Success(
    override val id: String,
    val amount: Double
) : PaymentResult, Identifiable

data class Rejected(
    override val id: String,
    val reason: String
) : PaymentResult, Identifiable
```

Las clases `Success` y `Rejected` implementan tanto `PaymentResult` como `Identifiable`.

Esto permite combinar una jerarquía cerrada con otras abstracciones.

## 5. Utilizar jerarquías selladas con `when`

Una de las principales ventajas de las clases e interfaces selladas aparece al utilizarlas con expresiones `when`.

El compilador conoce todos los subtipos directos e indirectos posibles de una jerarquía sellada.

Por tanto, puede comprobar si hemos contemplado todos los casos.

Veamos un ejemplo:

```kotlin
sealed class PaymentResult

data class Success(
    val transactionId: String
) : PaymentResult()

data class Rejected(
    val reason: String
) : PaymentResult()

data object Pending : PaymentResult
```

Podemos procesar los resultados mediante `when`:

```kotlin
fun processPayment(result: PaymentResult) {
    when (result) {
        is Success -> {
            println("Pago realizado: ${result.transactionId}")
        }

        is Rejected -> {
            println("Pago rechazado: ${result.reason}")
        }

        Pending -> {
            println("Pago pendiente")
        }
    }
}
```

No necesitamos utilizar una rama `else`.

El compilador sabe que solamente existen esos tres tipos posibles y hemos contemplado todos ellos.

Podemos utilizar la función de la siguiente manera:

```kotlin
fun main() {
    val result: PaymentResult = Success("TX-2026-001")

    processPayment(result)
}
```

Salida:

```text
Pago realizado: TX-2026-001
```

### 5.1. Acceso a las propiedades de cada subtipo

Cuando utilizamos `is` en una rama de `when`, Kotlin realiza una comprobación de tipo y aplica un smart cast.

Por ejemplo:

```kotlin
is Success -> {
    println(result.transactionId)
}
```

Dentro de esa rama, Kotlin sabe que `result` es de tipo `Success`.

Por tanto, podemos acceder directamente a `transactionId`.

No necesitamos realizar una conversión explícita.

### 5.2. Qué ocurre cuando añadimos un nuevo subtipo

Imaginemos que incorporamos un nuevo resultado:

```kotlin
data class Cancelled(
    val reason: String
) : PaymentResult()
```

Ahora la jerarquía tiene cuatro posibilidades:

- `Success`
- `Rejected`
- `Pending`
- `Cancelled`

Si mantenemos la expresión `when` anterior, el compilador nos avisará de que no contempla todos los casos.

Tendremos que añadir una rama:

```kotlin
fun processPayment(result: PaymentResult) {
    when (result) {
        is Success -> {
            println("Pago realizado: ${result.transactionId}")
        }

        is Rejected -> {
            println("Pago rechazado: ${result.reason}")
        }

        Pending -> {
            println("Pago pendiente")
        }

        is Cancelled -> {
            println("Pago cancelado: ${result.reason}")
        }
    }
}
```

Esta comprobación es especialmente útil en aplicaciones que tienen muchos lugares donde se procesan los mismos tipos de resultados.

Si ampliamos la jerarquía, el compilador nos ayuda a localizar las expresiones `when` que necesitan actualizarse.

### 5.3. Utilizar `else`

También podemos utilizar una rama `else`:

```kotlin
fun processPayment(result: PaymentResult) {
    when (result) {
        is Success -> println("Pago realizado")
        is Rejected -> println("Pago rechazado")
        else -> println("Otro resultado")
    }
}
```

En este caso no es obligatorio contemplar individualmente todos los subtipos.

Sin embargo, si queremos aprovechar la comprobación de exhaustividad de las jerarquías selladas, suele ser preferible enumerar todos los casos.

De esta manera, si añadimos un nuevo subtipo, el compilador nos avisará de que debemos revisar el código.

## 6. Diferencias entre `sealed class` y `sealed interface`

Ambas declaraciones permiten definir jerarquías restringidas, pero tienen diferencias importantes.

| Característica | `sealed class` | `sealed interface` |
|---|---|---|
| Puede tener constructores | Sí | No |
| Puede tener estado propio de instancia | Sí | No |
| Puede declarar propiedades abstractas | Sí | Sí |
| Puede declarar funciones con implementación | Sí | Sí |
| Puede heredar de otra clase | Solo una clase base | No hereda de clases |
| Puede combinarse con otras interfaces | Sí | Sí |
| Permite jerarquías restringidas | Sí | Sí |

La elección depende de cómo queramos modelar la jerarquía.

Utilizaremos una clase sellada cuando necesitemos compartir estado, constructores o una implementación común basada en una clase.

Utilizaremos una interfaz sellada cuando queramos definir una familia restringida de tipos que puedan implementar también otras interfaces o heredar de clases diferentes.

## 7. Enumeraciones frente a jerarquías selladas

Las enumeraciones (`enum class`) y las jerarquías selladas permiten representar conjuntos limitados de posibilidades.

Sin embargo, resuelven problemas diferentes.

### 7.1. Enumeraciones: un conjunto fijo de constantes

Una enumeración define un conjunto de constantes que son instancias de una misma clase enumerada.

Por ejemplo:

```kotlin
enum class TrafficLight {
    RED,
    YELLOW,
    GREEN
}
```

Cada constante representa un valor del mismo tipo.

Podemos asociar propiedades a cada constante, pero todas comparten la estructura definida por la enumeración.

### 7.2. Clases selladas: diferentes tipos de datos

Una jerarquía sellada permite representar diferentes tipos de objetos, cada uno con sus propias propiedades y comportamientos.

Por ejemplo:

```kotlin
sealed class NetworkResult

data class Success(
    val data: String
) : NetworkResult()

data class Error(
    val message: String,
    val code: Int
) : NetworkResult()

data object Loading : NetworkResult()
```

Observamos que cada subtipo puede tener una estructura diferente:

- `Success` contiene los datos recibidos.
- `Error` contiene un mensaje y un código.
- `Loading` no necesita propiedades adicionales.

Esto sería más complicado de representar mediante una enumeración.

### 7.3. Comparación

| Característica | `enum class` | Jerarquía sellada |
|---|---|---|
| Conjunto de posibilidades | Constantes de una misma enumeración. | Subtipos de una clase o interfaz. |
| Estructura de cada valor | Compartida por todas las constantes. | Puede variar entre subtipos. |
| Propiedades diferentes por caso | No directamente como propiedades propias de cada constante. | Sí. |
| Comportamiento específico | Sí, cada constante puede sobrescribir funciones. | Sí, cada subtipo puede implementar comportamientos diferentes. |
| Uso con `when` | Comprobación de exhaustividad. | Comprobación de exhaustividad. |

Como regla general:

- Utilizaremos `enum class` cuando necesitemos representar un conjunto de valores constantes de la misma naturaleza.
- Utilizaremos jerarquías selladas cuando necesitemos representar diferentes tipos de situaciones, cada una con sus propios datos o comportamientos.

## 8. Ejemplos prácticos

Vamos a ver algunos escenarios habituales donde las jerarquías selladas resultan especialmente útiles.

### 8.1. Estados de una operación

Podemos representar los diferentes estados de una operación:

```kotlin
sealed interface OperationState {
    data object NotStarted : OperationState

    data object Running : OperationState

    data class Completed(
        val result: String
    ) : OperationState

    data class Failed(
        val message: String
    ) : OperationState
}
```

Cada estado puede contener información diferente.

Por ejemplo, un estado `Completed` almacena el resultado de la operación, mientras que `Failed` almacena el mensaje de error.

Podemos procesarlos mediante `when`:

```kotlin
fun showState(state: OperationState) {
    when (state) {
        OperationState.NotStarted -> {
            println("La operación no ha comenzado")
        }

        OperationState.Running -> {
            println("La operación está en curso")
        }

        is OperationState.Completed -> {
            println("Resultado: ${state.result}")
        }

        is OperationState.Failed -> {
            println("Error: ${state.message}")
        }
    }
}
```

### 8.2. Resultados de una petición

Otro ejemplo habitual es representar el resultado de una petición a un servicio.

```kotlin
sealed class ApiResult

data class ApiSuccess(
    val data: String
) : ApiResult()

data class ApiError(
    val message: String,
    val statusCode: Int
) : ApiResult()

data object ApiLoading : ApiResult()
```

Podemos definir una función que procese el resultado:

```kotlin
fun handleResult(result: ApiResult) {
    when (result) {
        is ApiSuccess -> {
            println("Datos recibidos: ${result.data}")
        }

        is ApiError -> {
            println("Error ${result.statusCode}: ${result.message}")
        }

        ApiLoading -> {
            println("Cargando información...")
        }
    }
}
```

Cada tipo representa una situación diferente y contiene únicamente la información que necesita.

Este patrón es especialmente frecuente en aplicaciones Android para representar estados de carga, éxito y error.

### 8.3. Eventos de una aplicación

También podemos utilizar interfaces selladas para representar eventos.

```kotlin
sealed interface UserEvent {
    data class Login(
        val username: String
    ) : UserEvent

    data object Logout : UserEvent

    data class UpdateProfile(
        val username: String,
        val email: String
    ) : UserEvent
}
```

Podemos procesar cada evento:

```kotlin
fun handleEvent(event: UserEvent) {
    when (event) {
        is UserEvent.Login -> {
            println("Inicio de sesión: ${event.username}")
        }

        UserEvent.Logout -> {
            println("Cierre de sesión")
        }

        is UserEvent.UpdateProfile -> {
            println("Actualización del perfil de ${event.username}")
            println("Nuevo correo: ${event.email}")
        }
    }
}
```

Cada evento tiene una estructura diferente, pero todos pertenecen a la misma jerarquía.

## 9. Comparación con Java

Java incorporó las clases selladas a partir de Java 17.

Por tanto, también permite restringir las clases que pueden heredar de una clase o implementar una interfaz.

Sin embargo, la sintaxis y algunos detalles de funcionamiento son diferentes.

### 9.1. Clases selladas en Java

En Java utilizamos `sealed` y la cláusula `permits` para indicar qué clases pueden heredar directamente de la clase sellada.

Por ejemplo:

```java
public sealed class PaymentResult
        permits Success, Rejected, Pending {
}
```

Las subclases deben declararse como `final`, `sealed` o `non-sealed`.

```java
public final class Success extends PaymentResult {
    private final String transactionId;

    public Success(String transactionId) {
        this.transactionId = transactionId;
    }
}
```

```java
public final class Rejected extends PaymentResult {
    private final String reason;

    public Rejected(String reason) {
        this.reason = reason;
    }
}
```

```java
public final class Pending extends PaymentResult {
}
```

En Kotlin, la declaración es más sencilla:

```kotlin
sealed class PaymentResult

data class Success(
    val transactionId: String
) : PaymentResult()

data class Rejected(
    val reason: String
) : PaymentResult()

data object Pending : PaymentResult()
```

No necesitamos indicar explícitamente las subclases permitidas mediante `permits`.

Kotlin utiliza las restricciones de paquete y módulo para controlar las subclases directas.

### 9.2. Interfaces selladas en Java

Java también permite declarar interfaces selladas:

```java
public sealed interface PaymentResult
        permits Success, Rejected {
}
```

Las clases que las implementan deben respetar igualmente las reglas de herencia sellada de Java.

En Kotlin:

```kotlin
sealed interface PaymentResult

data class Success(
    val transactionId: String
) : PaymentResult

data class Rejected(
    val reason: String
) : PaymentResult
```

### 9.3. Diferencias principales

| Característica | Kotlin | Java |
|---|---|---|
| Clase sellada | `sealed class` | `sealed class` |
| Interfaz sellada | `sealed interface` | `sealed interface` |
| Declaración de subtipos permitidos | Restricciones de paquete y módulo. | `permits`. |
| Restricciones de las subclases | Deben respetar las reglas de la jerarquía sellada. | Deben ser `final`, `sealed` o `non-sealed`. |
| Comprobación de `when` | Exhaustividad para jerarquías selladas. | No existe una construcción equivalente a `when` con esa misma comprobación. |

Java también permite utilizar patrones de tipo en `switch` en versiones modernas, con comprobación de exhaustividad en determinados contextos.

La idea general es la misma en ambos lenguajes: restringir una jerarquía para conocer sus posibles subtipos.

---

## 10. Resumen

Las clases e interfaces selladas permiten definir jerarquías de tipos con un conjunto restringido de subtipos directos.

En Kotlin disponemos de dos declaraciones:

**`sealed class`:**

- Define una clase base sellada.
- Puede tener constructores.
- Puede almacenar propiedades y estado.
- Puede incluir funciones abstractas y concretas.
- Sus subclases directas están restringidas al mismo paquete y módulo.

**`sealed interface`:**

- Define una interfaz sellada.
- No tiene constructores ni estado de instancia propio.
- Puede declarar propiedades y funciones.
- Puede combinarse con otras interfaces y clases.
- Sus implementaciones directas están restringidas al mismo paquete y módulo.

Una de sus principales ventajas es su integración con `when`:

- El compilador conoce los subtipos posibles.
- Puede comprobar que hemos contemplado todos los casos.
- Si añadimos un nuevo subtipo, puede avisarnos de que debemos actualizar las expresiones `when` que ya no sean exhaustivas.

Por último, debemos distinguir entre enumeraciones y jerarquías selladas:

- `enum class` representa un conjunto fijo de constantes de un mismo tipo.
- `sealed class` y `sealed interface` permiten representar diferentes tipos de situaciones, con propiedades y comportamientos propios.

Las jerarquías selladas son especialmente útiles para representar estados, resultados, eventos y cualquier conjunto cerrado de alternativas que necesitemos procesar de forma segura.