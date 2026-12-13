# Encapsulación y modificadores de visibilidad en Kotlin

## 1. Introducción a la encapsulación

La encapsulación es uno de los principios fundamentales de la programación orientada a objetos.

Consiste en agrupar dentro de una misma unidad, normalmente una clase, los datos y las operaciones que están relacionados entre sí.

Por ejemplo, una clase `BankAccount` puede contener:

- Los datos que representan una cuenta bancaria: titular y saldo.
- Las operaciones que permiten ingresar dinero, retirar dinero o consultar el saldo.

De esta forma, los elementos que forman parte de una misma entidad quedan organizados dentro de una estructura común.

Sin embargo, la encapsulación también está relacionada con el **ocultamiento de información** (*information hiding*): no todos los elementos internos de una clase deben estar necesariamente disponibles para el resto del programa.

Una clase puede decidir qué elementos expone y cuáles mantiene ocultos.

Esto permite proteger su estado interno y evitar que otras partes del programa puedan modificarlo de manera incontrolada.

### 1.1. Un ejemplo sin encapsulación

Imaginemos una clase que representa una cuenta bancaria:

```kotlin
class BankAccount {
    var balance = 1000.0
}
```

Podemos crear una cuenta y modificar directamente su saldo:

```kotlin
fun main() {
    val account = BankAccount()

    account.balance = 5000.0
    account.balance = -200.0

    println("Saldo: ${account.balance}")
}
```

El problema es que cualquier parte del programa puede modificar el saldo sin respetar ninguna regla.

Por ejemplo, podríamos asignar un saldo negativo directamente, aunque nuestra aplicación no permita esa situación.

La clase no controla cómo se modifica su propio estado.

Una de las finalidades de la encapsulación es precisamente evitar este tipo de situaciones.

---

## 2. Modificadores de visibilidad en Kotlin

Kotlin dispone de cuatro modificadores de visibilidad:

- `public`
- `private`
- `protected`
- `internal`

Estos modificadores permiten controlar desde dónde pueden utilizarse las declaraciones de un programa.

Pueden aplicarse a diferentes elementos, como clases, interfaces, funciones, propiedades y constructores.

### 2.1. public

El modificador `public` permite acceder a un elemento desde cualquier lugar donde su declaración sea accesible.

Es el modificador de visibilidad predeterminado en Kotlin.

Por tanto, cuando no especificamos ningún modificador, el elemento es público.

```kotlin
class User {
    public val name = "Ana"

    public fun showName() {
        println("Nombre: $name")
    }
}
```

Podemos utilizar sus miembros desde cualquier parte del programa:

```kotlin
fun main() {
    val user = User()

    println(user.name)
    user.showName()
}
```

Es equivalente a escribir:

```kotlin
class User {
    val name = "Ana"

    fun showName() {
        println("Nombre: $name")
    }
}
```

En la mayoría de los ejemplos de Kotlin omitiremos `public` porque es el modificador predeterminado.

### 2.2. private

El modificador `private` restringe el acceso al elemento desde el exterior de su ámbito de declaración.

Su alcance depende de dónde se utilice:

- En un miembro de una clase, solamente es accesible desde el interior de esa clase.
- En una declaración de nivel superior, solamente es accesible desde el mismo archivo.

Por ejemplo:

```kotlin
class BankAccount {
    private var balance = 1000.0

    fun showBalance() {
        println("Saldo: $balance")
    }
}
```

Podemos consultar el saldo mediante la función pública:

```kotlin
fun main() {
    val account = BankAccount()

    account.showBalance()
}
```

Pero no podemos acceder directamente a la propiedad:

```kotlin
val account = BankAccount()

// Error de compilación
// account.balance = 5000.0
```

La propiedad `balance` solamente puede utilizarse desde el interior de `BankAccount`.

De esta forma, la clase mantiene el control sobre su estado interno.

#### private en declaraciones de nivel superior

También podemos utilizar `private` fuera de las clases:

```kotlin
private const val MAX_USERS = 100

fun createUser() {
    println("Creando usuario")
}
```

La constante `MAX_USERS` solamente puede utilizarse desde el archivo donde se ha declarado.

En cambio, `createUser()` es pública porque no hemos especificado otro modificador.

### 2.3. protected

El modificador `protected` permite acceder a un miembro desde la propia clase y desde sus subclases.

Por tanto, está especialmente relacionado con la herencia.

```kotlin
open class Animal {
    protected val name = "Animal"

    protected fun makeSound() {
        println("Emitiendo sonido")
    }
}
```

Una clase derivada puede acceder a esos miembros:

```kotlin
class Dog : Animal() {
    fun showInformation() {
        println("Nombre: $name")
        makeSound()
    }
}
```

Utilización:

```kotlin
fun main() {
    val dog = Dog()

    dog.showInformation()
}
```

Sin embargo, no podemos acceder a los miembros protegidos directamente desde fuera:

```kotlin
val dog = Dog()

// Error de compilación
// println(dog.name)

// Error de compilación
// dog.makeSound()
```

Es importante destacar que `protected` no significa que el miembro sea accesible desde cualquier clase del mismo paquete.

En Kotlin, su acceso está relacionado con la herencia, no con la pertenencia a un paquete.

### 2.4. internal

El modificador `internal` permite acceder a una declaración desde cualquier parte del mismo módulo.

Un módulo es una unidad de compilación de Kotlin. En un proyecto habitual puede corresponder, por ejemplo, a un módulo de Gradle.

```kotlin
internal class DatabaseManager {
    internal fun connect() {
        println("Conectando con la base de datos")
    }
}
```

Podemos utilizar esta clase desde cualquier archivo del mismo módulo:

```kotlin
fun main() {
    val manager = DatabaseManager()
    manager.connect()
}
```

Sin embargo, el acceso no estará permitido desde otro módulo independiente.

Este modificador resulta útil cuando queremos que una clase o función esté disponible dentro de un módulo, pero no forme parte de la API pública que ofrecemos al resto de módulos.

---

## 3. Comparación de los modificadores de visibilidad

Podemos resumir su funcionamiento de la siguiente manera:

| Modificador | Acceso |
|---|---|
| `public` | Desde cualquier lugar donde la declaración sea accesible. |
| `private` | Dentro de la clase o del archivo, según dónde se declare. |
| `protected` | Dentro de la clase y sus subclases. |
| `internal` | Desde cualquier lugar del mismo módulo. |

Hay algunas diferencias importantes respecto a Java.

### 3.1. Kotlin frente a Java

Java dispone de cuatro niveles de acceso:

- `public`
- `private`
- `protected`
- Visibilidad de paquete, cuando no se especifica ningún modificador.

Kotlin utiliza `internal` en lugar de la visibilidad de paquete de Java.

La diferencia es importante:

- En Java, la visibilidad predeterminada permite acceder a los miembros desde las clases del mismo paquete.
- En Kotlin, la visibilidad predeterminada es `public`.
- En Kotlin, `internal` restringe el acceso al módulo, no al paquete.

Además, Kotlin no dispone de un modificador de visibilidad equivalente al acceso de paquete de Java.

| Java | Kotlin |
|---|---|
| `public` | `public` |
| `private` | `private` |
| `protected` | `protected` |
| Sin modificador: acceso de paquete | Sin modificador: `public` |
| No existe equivalente directo a `internal` | `internal` |

---

## 4. Encapsulación de propiedades

Una de las características más interesantes de Kotlin es que permite controlar el acceso a las propiedades mediante sus getters y setters.

Recordemos que, a diferencia de Java, Kotlin permite declarar propiedades directamente.

```kotlin
class User {
    var name = "Ana"
}
```

Aunque aparentemente estamos accediendo directamente a una variable, Kotlin proporciona automáticamente los mecanismos de acceso correspondientes.

En una propiedad mutable (`var`) se generan:

- Un getter para obtener su valor.
- Un setter para modificarlo.

En una propiedad de solo lectura (`val`) solamente se genera un getter.

Podemos controlar la visibilidad de estos accesores.

### 4.1. Setter privado

Imaginemos que queremos permitir consultar una propiedad, pero no modificarla desde fuera de la clase.

Podemos declarar una propiedad mutable con un setter privado:

```kotlin
class BankAccount {
    var balance = 1000.0
        private set
}
```

Desde fuera de la clase podemos consultar el saldo:

```kotlin
fun main() {
    val account = BankAccount()

    println("Saldo: ${account.balance}")
}
```

Pero no podemos modificarlo directamente:

```kotlin
val account = BankAccount()

// Error de compilación
// account.balance = 5000.0
```

El setter es privado, por lo que solamente puede utilizarse desde el interior de `BankAccount`.

La propia clase sí puede modificar la propiedad:

```kotlin
class BankAccount {
    var balance = 1000.0
        private set

    fun deposit(amount: Double) {
        balance += amount
    }
}
```

Utilización:

```kotlin
fun main() {
    val account = BankAccount()

    account.deposit(250.0)

    println("Saldo: ${account.balance}")
}
```

Este mecanismo permite exponer una propiedad para su consulta, pero mantener bajo control su modificación.

### 4.2. Getters y setters con visibilidad diferente

La visibilidad del getter y del setter puede ser diferente.

Por ejemplo:

```kotlin
class User {
    var name = "Ana"
        private set
}
```

El getter es público y el setter privado.

También podríamos declarar una propiedad con ambos accesores privados:

```kotlin
class User {
    private var password = ""
}
```

En este caso, la propiedad solamente puede utilizarse desde el interior de la clase.

### 4.3. Relación con Java

En Java es habitual implementar este control mediante métodos de acceso.

Por ejemplo:

```java
public class BankAccount {
    private double balance = 1000.0;

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }
}
```

La propiedad `balance` es privada y se proporciona un método público para consultar su valor.

Kotlin permite expresar una solución equivalente de forma más concisa:

```kotlin
class BankAccount {
    var balance = 1000.0
        private set

    fun deposit(amount: Double) {
        balance += amount
    }
}
```

No necesitamos escribir manualmente el getter ni el setter.

El compilador genera los accesores correspondientes y aplica las restricciones de visibilidad que hemos indicado.

---

## 5. Encapsulación y protección del estado interno

Uno de los objetivos más importantes de la encapsulación es impedir que el estado de un objeto pueda modificarse de cualquier manera.

No basta con ocultar propiedades: también debemos ofrecer operaciones que respeten las reglas de la entidad que estamos representando.

Veamos un ejemplo más completo.

### 5.1. Una cuenta bancaria encapsulada

```kotlin
class BankAccount(
    val owner: String,
    initialBalance: Double
) {
    var balance: Double = initialBalance
        private set

    init {
        require(initialBalance >= 0) {
            "El saldo inicial no puede ser negativo"
        }
    }

    fun deposit(amount: Double) {
        require(amount > 0) {
            "El importe debe ser positivo"
        }

        balance += amount
    }

    fun withdraw(amount: Double) {
        require(amount > 0) {
            "El importe debe ser positivo"
        }

        require(amount <= balance) {
            "Saldo insuficiente"
        }

        balance -= amount
    }

    fun showBalance() {
        println("Titular: $owner")
        println("Saldo: $balance euros")
    }
}
```

Utilización:

```kotlin
fun main() {
    val account = BankAccount("Ana", 1000.0)

    account.deposit(250.0)
    account.withdraw(100.0)

    account.showBalance()
}
```

La clase controla cómo puede modificarse el saldo.

Desde fuera podemos consultar `balance`, pero no asignarle directamente un valor.

Además, las operaciones `deposit()` y `withdraw()` comprueban que las cantidades sean válidas.

De esta manera, el objeto mantiene las reglas que deben cumplirse durante su utilización.

### 5.2. ¿Qué ocurriría sin encapsulación?

Si la propiedad `balance` fuera pública y modificable, podríamos escribir:

```kotlin
account.balance = -5000.0
```

Esto permitiría crear un estado que no debería ser válido para nuestra cuenta bancaria.

La encapsulación evita que el código externo pueda saltarse las reglas establecidas por la clase.

Es importante comprender que la clase no debe limitarse a almacenar información. También debe responsabilizarse de mantener la coherencia de su propio estado.

---

## 6. Visibilidad de constructores

Los modificadores de visibilidad también pueden aplicarse a los constructores.

Esto permite controlar quién puede crear instancias de una clase.

Por ejemplo, podemos declarar un constructor privado:

```kotlin
class Database private constructor() {
    fun connect() {
        println("Conectando con la base de datos")
    }
}
```

Desde fuera de la clase no podemos crear objetos mediante ese constructor:

```kotlin
// Error de compilación
// val database = Database()
```

Esta técnica puede resultar útil cuando queremos controlar la creación de instancias.

Por ejemplo, en el patrón Singleton utilizamos una declaración `object` en Kotlin, mientras que en Java es habitual recurrir a un constructor privado y una instancia estática.

También podemos utilizar constructores privados junto con métodos factoría, como vimos en el apartado anterior.

### 6.1. Constructores secundarios con visibilidad

Los constructores secundarios también pueden tener modificadores de visibilidad:

```kotlin
class User private constructor(
    val name: String
) {
    constructor() : this("Invitado")
}
```

En este ejemplo:

- El constructor primario es privado.
- El constructor secundario es público.
- Desde fuera podemos crear usuarios utilizando el constructor sin argumentos.
- No podemos invocar directamente el constructor primario.

La visibilidad permite controlar qué mecanismos de creación están disponibles para el código externo.

---

## 7. Visibilidad de clases y declaraciones de nivel superior

Los modificadores de visibilidad no se limitan a las propiedades y funciones miembro.

También pueden aplicarse a clases, interfaces y otras declaraciones.

Por ejemplo:

```kotlin
private class InternalHelper {
    fun execute() {
        println("Ejecutando operación interna")
    }
}
```

Esta clase solamente es accesible desde el archivo en el que se ha declarado.

También podemos utilizar `internal`:

```kotlin
internal class Repository {
    fun loadData() {
        println("Cargando datos")
    }
}
```

La clase será accesible desde cualquier parte del mismo módulo, pero no desde otros módulos.

Esto permite organizar el código y definir qué elementos forman parte de la API pública de un módulo.

### 7.1. Visibilidad de clases anidadas

Las clases declaradas dentro de otras clases también pueden tener modificadores de visibilidad.

Por ejemplo:

```kotlin
class User {
    private class Credentials {
        val username = "admin"
        val password = "1234"
    }

    fun authenticate() {
        val credentials = Credentials()

        println("Autenticando a ${credentials.username}")
    }
}
```

La clase `Credentials` solamente puede utilizarse desde el interior de `User`.

La clase exterior puede acceder a sus miembros privados.

Más adelante estudiaremos con mayor profundidad las clases anidadas y las clases internas.

---

## 8. Recomendaciones de diseño

Los modificadores de visibilidad no deben utilizarse arbitrariamente.

Es conveniente diseñar las clases para que expongan únicamente lo que necesitan utilizar otras partes del programa.

Podemos seguir algunas recomendaciones:

1. Utilizar `private` para los detalles internos que no deban ser accesibles desde fuera.
2. Exponer mediante propiedades o funciones públicas únicamente las operaciones necesarias.
3. Utilizar setters privados cuando queramos permitir consultar una propiedad, pero controlar su modificación.
4. Utilizar `protected` cuando una propiedad o función deba estar disponible para las subclases, pero no para el código externo.
5. Utilizar `internal` para declaraciones que deban compartirse dentro de un módulo, pero no formar parte de su API pública.
6. Evitar exponer directamente el estado interno de los objetos cuando eso permita crear situaciones incoherentes.

En general, es preferible comenzar con una visibilidad restrictiva y ampliar el acceso únicamente cuando exista una necesidad real.

Esto facilita el mantenimiento y reduce las dependencias entre las diferentes partes del programa.

---

## 9. Resumen

La encapsulación permite agrupar datos y operaciones relacionados dentro de una misma unidad, normalmente una clase. También está relacionada con el ocultamiento de información y el control del acceso al estado interno.

Kotlin dispone de cuatro modificadores de visibilidad:

| Modificador | Significado |
|---|---|
| `public` | Accesible desde cualquier lugar donde la declaración sea accesible. |
| `private` | Accesible solamente desde su ámbito privado. |
| `protected` | Accesible desde la clase y sus subclases. |
| `internal` | Accesible desde el mismo módulo. |

Además, Kotlin permite controlar la visibilidad de los accesores de las propiedades:

```kotlin
class User {
    var name = "Ana"
        private set
}
```

Esto permite consultar una propiedad desde fuera de la clase, pero impedir que se modifique directamente.

La idea fundamental es que cada objeto debe mantener el control sobre su propio estado y ofrecer operaciones que permitan utilizarlo respetando las reglas establecidas por su clase.

**La encapsulación no consiste únicamente en ocultar datos: consiste en organizar y proteger el funcionamiento interno de los objetos, exponiendo una interfaz clara y controlada para utilizarlos.**