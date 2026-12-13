# Clases anidadas e internas (`nested` e `inner`) en Kotlin

## 1. Introducción

En Kotlin podemos declarar una clase dentro de otra clase.

Esta posibilidad permite organizar mejor el código cuando una clase está estrechamente relacionada con otra y no tiene demasiado sentido utilizarla de manera independiente.

Por ejemplo, podemos tener una clase `Computer` que contiene otra clase `Processor`, o una clase `Person` que contiene una clase `Address`.

```kotlin
class Computer {
    class Processor {
        fun start() {
            println("Procesador iniciado")
        }
    }
}
```

En este ejemplo, `Processor` está declarada dentro de `Computer`.

A este tipo de declaración se le denomina **clase anidada** (*nested class*).

Kotlin también permite declarar clases internas (*inner classes*), que presentan una diferencia importante: pueden acceder a los miembros de una instancia de la clase que las contiene.

Vamos a estudiar ambas posibilidades.

## 2. Clases anidadas (`nested`)

Una clase anidada es una clase declarada dentro de otra clase sin utilizar la palabra reservada `inner`.

Por ejemplo:

```kotlin
class Computer {
    class Processor {
        fun start() {
            println("Procesador iniciado")
        }
    }
}
```

La clase `Processor` está declarada dentro de `Computer`, pero no necesita una instancia de `Computer` para existir.

Podemos crear un objeto de la clase anidada utilizando el nombre de la clase contenedora:

```kotlin
fun main() {
    val processor = Computer.Processor()

    processor.start()
}
```

Salida:

```text
Procesador iniciado
```

Observa que utilizamos:

```kotlin
Computer.Processor()
```

No necesitamos crear previamente un objeto `Computer`.

### 2.1. Acceso a los miembros de la clase contenedora

Una clase anidada no tiene acceso directo a los miembros de una instancia de la clase que la contiene.

Por ejemplo:

```kotlin
class Computer(
    val brand: String
) {
    class Processor {
        fun showBrand() {
            // Error: no existe una instancia de Computer
            // desde la que acceder a brand.
        }
    }
}
```

La clase `Processor` no dispone de una referencia implícita a ningún objeto `Computer`.

Por tanto, no puede acceder directamente a su propiedad `brand`.

Sin embargo, podemos proporcionar explícitamente la información que necesita mediante un parámetro:

```kotlin
class Computer(
    val brand: String
) {
    class Processor {
        fun showBrand(brand: String) {
            println("Fabricante: $brand")
        }
    }
}

fun main() {
    val computer = Computer("Lenovo")
    val processor = Computer.Processor()

    processor.showBrand(computer.brand)
}
```

Salida:

```text
Fabricante: Lenovo
```

En este caso, `Processor` sigue siendo independiente de cualquier instancia de `Computer`. Simplemente recibe el dato que necesita.

### 2.2. Acceso a miembros estáticos y objetos asociados

Una clase anidada tampoco necesita una instancia externa para acceder a miembros que pertenecen a la propia clase contenedora y que pueden utilizarse sin una instancia.

En Kotlin podemos encontrar este tipo de miembros dentro de un `companion object`.

Por ejemplo:

```kotlin
class Computer(
    val brand: String
) {
    companion object {
        const val CATEGORY = "Hardware"
    }

    class Processor {
        fun showCategory() {
            println(Computer.CATEGORY)
        }
    }
}

fun main() {
    val processor = Computer.Processor()

    processor.showCategory()
}
```

Salida:

```text
Hardware
```

La clase anidada puede acceder a `Computer.CATEGORY` porque pertenece al `companion object` y no depende del estado de una instancia concreta de `Computer`.

## 3. Clases internas (`inner`)

Las clases internas son clases declaradas dentro de otra clase utilizando la palabra reservada `inner`.

Por ejemplo:

```kotlin
class Computer(
    val brand: String
) {
    inner class Processor {
        fun showBrand() {
            println("Fabricante: $brand")
        }
    }
}
```

La diferencia fundamental respecto a una clase anidada es que una clase interna mantiene una referencia implícita a una instancia de la clase que la contiene.

Gracias a ello, puede acceder directamente a sus propiedades y funciones, incluso cuando estas no son públicas, siempre que se respeten las reglas de visibilidad.

En el ejemplo, `Processor` puede acceder directamente a `brand`.

### 3.1. Crear objetos de una clase interna

Para crear un objeto de una clase interna necesitamos disponer de una instancia de la clase contenedora.

Por ejemplo:

```kotlin
fun main() {
    val computer = Computer("Lenovo")

    val processor = computer.Processor()

    processor.showBrand()
}
```

Salida:

```text
Fabricante: Lenovo
```

Observa la sintaxis:

```kotlin
computer.Processor()
```

En lugar de utilizar el nombre de la clase contenedora, utilizamos una instancia concreta.

Esto es necesario porque el objeto `Processor` debe quedar asociado a un objeto `Computer`.

### 3.2. Acceso a propiedades y funciones de la instancia externa

Una clase interna puede acceder a los miembros de la instancia externa.

```kotlin
class Person(
    val name: String,
    private val age: Int
) {
    inner class Profile {
        fun showInformation() {
            println("Nombre: $name")
            println("Edad: $age")
        }
    }
}

fun main() {
    val person = Person("Ana", 25)

    val profile = person.Profile()

    profile.showInformation()
}
```

Salida:

```text
Nombre: Ana
Edad: 25
```

La clase interna puede acceder incluso a la propiedad privada `age`.

Esto se debe a que las clases anidadas e internas tienen acceso a los miembros de la clase que las contiene, respetando las reglas de visibilidad del lenguaje.

### 3.3. Acceder a la instancia externa mediante `this@`

En ocasiones podemos necesitar hacer referencia explícita al objeto externo.

Kotlin permite hacerlo mediante la sintaxis:

```kotlin
this@NombreClase
```

Por ejemplo:

```kotlin
class Person(
    val name: String
) {
    inner class Profile {
        val name = "Perfil"

        fun showNames() {
            println("Nombre del perfil: $name")
            println("Nombre de la persona: ${this@Person.name}")
        }
    }
}

fun main() {
    val person = Person("Ana")
    val profile = person.Profile()

    profile.showNames()
}
```

Salida:

```text
Nombre del perfil: Perfil
Nombre de la persona: Ana
```

En este ejemplo tenemos dos propiedades llamadas `name`:

- `Profile.name`, que pertenece a la clase interna.
- `Person.name`, que pertenece a la instancia externa.

La expresión `this@Person.name` permite acceder explícitamente a la propiedad de la clase contenedora.

También podemos utilizar `this@Person` para invocar funciones de la instancia externa.

## 4. Diferencias entre `nested` e `inner`

La diferencia principal es la relación que mantienen con una instancia de la clase contenedora.

| Característica | Clase anidada (`nested`) | Clase interna (`inner`) |
|---|---|---|
| Declaración | `class` dentro de otra clase. | `inner class` dentro de otra clase. |
| Referencia implícita a la instancia externa | No. | Sí. |
| Acceso directo al estado de una instancia externa | No. | Sí. |
| Creación de objetos | `Outer.Nested()` | `outer.Inner()` |
| Necesita una instancia externa | No. | Sí. |

Podemos resumirlo de la siguiente manera:

- Una clase `nested` está relacionada estructuralmente con otra clase, pero es independiente de sus instancias.
- Una clase `inner` está vinculada a una instancia concreta de la clase que la contiene.

## 5. Comparación con Java

Java también permite declarar clases dentro de otras clases, pero distingue entre clases anidadas estáticas y clases internas.

### 5.1. Clases anidadas en Kotlin y Java

En Java, una clase anidada declarada con `static` no necesita una instancia de la clase contenedora.

```java
public class Computer {

    public static class Processor {

        public void start() {
            System.out.println("Procesador iniciado");
        }
    }
}
```

Para crear un objeto:

```java
Computer.Processor processor =
        new Computer.Processor();

processor.start();
```

En Kotlin, la declaración equivalente es una clase anidada sin `inner`:

```kotlin
class Computer {
    class Processor {
        fun start() {
            println("Procesador iniciado")
        }
    }
}
```

Y su creación:

```kotlin
val processor = Computer.Processor()
```

Por tanto:

| Java | Kotlin |
|---|---|
| `static class Nested` | `class Nested` |
| `class Inner` | `inner class Inner` |

Esta diferencia es importante porque en Kotlin las clases anidadas son independientes de las instancias externas por defecto.

En Java, las clases anidadas no estáticas mantienen una referencia implícita a la instancia externa.

### 5.2. Clases internas en Java y Kotlin

Veamos un ejemplo de clase interna en Java:

```java
public class Computer {

    private final String brand;

    public Computer(String brand) {
        this.brand = brand;
    }

    public class Processor {

        public void showBrand() {
            System.out.println("Fabricante: " + brand);
        }
    }
}
```

Para crear el objeto interno necesitamos una instancia de `Computer`:

```java
Computer computer = new Computer("Lenovo");

Computer.Processor processor =
        computer.new Processor();

processor.showBrand();
```

En Kotlin, el comportamiento equivalente se expresa mediante `inner`:

```kotlin
class Computer(
    private val brand: String
) {
    inner class Processor {
        fun showBrand() {
            println("Fabricante: $brand")
        }
    }
}
```

Y su creación es más sencilla:

```kotlin
val computer = Computer("Lenovo")
val processor = computer.Processor()

processor.showBrand()
```

Observamos que Kotlin utiliza `inner` para indicar explícitamente que la clase mantiene una referencia a la instancia externa.

## 6. Clases anidadas dentro de otras clases

Podemos anidar varias clases, no solamente dos niveles.

Por ejemplo:

```kotlin
class Computer {
    class Processor {
        class Core {
            fun start() {
                println("Núcleo iniciado")
            }
        }
    }
}

fun main() {
    val core = Computer.Processor.Core()

    core.start()
}
```

Salida:

```text
Núcleo iniciado
```

Cada clase está declarada dentro de la anterior, pero ninguna mantiene una referencia implícita a las instancias de las clases que la contienen.

Si queremos establecer una relación con una instancia externa, debemos utilizar `inner` en la clase correspondiente.

Por ejemplo:

```kotlin
class Computer(
    val brand: String
) {
    inner class Processor {
        inner class Core {
            fun showBrand() {
                println("Fabricante: $brand")
            }
        }
    }
}

fun main() {
    val computer = Computer("Lenovo")
    val processor = computer.Processor()
    val core = processor.Core()

    core.showBrand()
}
```

Salida:

```text
Fabricante: Lenovo
```

En este caso, `Processor` mantiene una referencia a `Computer`, y `Core` mantiene una referencia a `Processor`. Gracias a esa relación, `Core` puede acceder también a la propiedad `brand` de `Computer`.

## 7. Clases anidadas dentro de interfaces

Kotlin también permite declarar clases dentro de interfaces.

Por ejemplo:

```kotlin
interface Repository {
    class Configuration(
        val url: String,
        val timeout: Int
    )
}
```

Podemos crear objetos de esa clase sin necesidad de implementar la interfaz:

```kotlin
fun main() {
    val configuration = Repository.Configuration(
        url = "https://example.com",
        timeout = 30
    )

    println(configuration.url)
    println(configuration.timeout)
}
```

Salida:

```text
https://example.com
30
```

La clase `Configuration` pertenece al espacio de nombres de `Repository`, pero no necesita una instancia de ninguna implementación de esa interfaz.

Esta posibilidad resulta útil para agrupar tipos auxiliares relacionados con una abstracción.

En Kotlin, las clases declaradas dentro de interfaces son anidadas y no pueden declararse como `inner`.

## 8. ¿Cuándo utilizar `nested` y cuándo `inner`?

No debemos utilizar clases internas simplemente porque una clase esté declarada dentro de otra.

La elección depende de si necesitamos mantener una referencia a una instancia externa.

### 8.1. Utilizar `nested`

Una clase anidada resulta adecuada cuando:

- Queremos agrupar una clase relacionada con otra.
- No necesitamos acceder al estado de una instancia externa.
- Queremos que la clase pueda crearse sin disponer de un objeto contenedor.
- La clase representa un tipo auxiliar independiente.

Por ejemplo:

```kotlin
class NetworkClient {
    class Configuration(
        val host: String,
        val port: Int
    )
}
```

La configuración puede crearse independientemente de cualquier instancia de `NetworkClient`.

```kotlin
val configuration = NetworkClient.Configuration(
    host = "localhost",
    port = 8080
)
```

### 8.2. Utilizar `inner`

Una clase interna resulta adecuada cuando:

- Necesita acceder al estado de una instancia externa.
- Su funcionamiento depende de un objeto contenedor concreto.
- Tiene sentido que cada objeto interno esté asociado a una instancia externa.

Por ejemplo:

```kotlin
class Account(
    val owner: String,
    private var balance: Double
) {
    inner class Transaction {
        fun deposit(amount: Double) {
            if (amount > 0) {
                balance += amount
                println("Nuevo saldo: $balance euros")
            }
        }
    }
}

fun main() {
    val account = Account("Ana", 500.0)
    val transaction = account.Transaction()

    transaction.deposit(100.0)
}
```

Salida:

```text
Nuevo saldo: 600.0 euros
```

La clase `Transaction` necesita acceder al saldo de una cuenta concreta. Por eso tiene sentido declararla como `inner`.

### 8.3. Precaución con las referencias externas

Una clase interna mantiene una referencia a su instancia externa.

Esto significa que mientras exista una referencia al objeto interno, también puede mantenerse accesible la instancia externa.

En aplicaciones Android, por ejemplo, debemos tener cuidado con las clases internas que pueden sobrevivir al ciclo de vida de una `Activity`, porque podrían mantener una referencia a ella e impedir que sea liberada por el recolector de basura.

No significa que debamos evitar siempre `inner`, sino que debemos utilizarlo cuando realmente necesitamos esa relación.

---

## 9. Resumen

Kotlin permite declarar clases dentro de otras clases para organizar mejor el código y agrupar tipos relacionados.

Existen dos posibilidades principales:

**Clases anidadas (`nested`):**

- Se declaran mediante `class` dentro de otra clase.
- No mantienen una referencia implícita a una instancia externa.
- Pueden crearse utilizando `Outer.Nested()`.
- Son el comportamiento predeterminado en Kotlin.

**Clases internas (`inner`):**

- Se declaran mediante `inner class`.
- Mantienen una referencia implícita a una instancia externa.
- Pueden acceder directamente a los miembros de esa instancia.
- Se crean mediante `outer.Inner()`.
- Permiten utilizar `this@Outer` para referirse explícitamente al objeto contenedor.

En cuanto a Java:

- Una clase anidada `static` de Java equivale conceptualmente a una clase `nested` de Kotlin.
- Una clase interna no estática de Java equivale conceptualmente a una clase `inner` de Kotlin.

La regla fundamental es sencilla:

> Si una clase necesita acceder al estado de una instancia concreta de la clase que la contiene, podemos declararla como `inner`. Si no necesita esa relación, una clase anidada normal suele ser suficiente.