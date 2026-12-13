# La clase `Any` en Kotlin

## 1. Introducción a `Any`

En Kotlin, todas las clases tienen un supertipo común llamado `Any`.

Esto significa que cualquier objeto de Kotlin puede tratarse como una instancia de `Any`, independientemente de la clase a la que pertenezca.

Por ejemplo:

```kotlin
class Person

class Product

fun main() {
    val firstObject: Any = Person()
    val secondObject: Any = Product()
    val thirdObject: Any = "Hola"
    val fourthObject: Any = 42

    println(firstObject)
    println(secondObject)
    println(thirdObject)
    println(fourthObject)
}
```

En este ejemplo, las variables tienen el mismo tipo declarado (`Any`), aunque almacenan objetos de clases diferentes.

Esto es posible porque todas esas clases tienen `Any` como supertipo común.

### 1.1. Relación con Java

En Java existe una clase equivalente denominada `Object`.

Todas las clases de Java heredan directa o indirectamente de `Object`, por lo que podemos utilizar una referencia de tipo `Object` para almacenar objetos de cualquier clase.

Java:

```java
Object firstObject = new Person();
Object secondObject = new Product();
Object thirdObject = "Hola";
Object fourthObject = 42;
```

Kotlin:

```kotlin
val firstObject: Any = Person()
val secondObject: Any = Product()
val thirdObject: Any = "Hola"
val fourthObject: Any = 42
```

La idea es muy similar, aunque existen algunas diferencias entre ambos lenguajes que veremos más adelante.

## 2. `Any` como supertipo común

Una referencia de tipo `Any` puede apuntar a objetos de diferentes clases.

Esto permite crear colecciones que contengan elementos de tipos distintos.

```kotlin
fun main() {
    val elements: List<Any> = listOf(
        "Kotlin",
        25,
        3.14,
        true
    )

    for (element in elements) {
        println(element)
    }
}
```

Salida:

```text
Kotlin
25
3.14
true
```

La colección `elements` contiene objetos de diferentes tipos:

- `String`
- `Int`
- `Double`
- `Boolean`

Todos pueden almacenarse porque son compatibles con `Any`.

Sin embargo, debemos tener en cuenta que el tipo declarado de cada elemento es `Any`.

Por tanto, solamente podemos utilizar directamente los miembros disponibles en ese tipo.

Por ejemplo:

```kotlin
fun main() {
    val element: Any = "Kotlin"

    println(element.toString())

    // println(element.length) // Error de compilación
}
```

Aunque el objeto real es un `String`, la referencia está declarada como `Any`.

La propiedad `length` pertenece a `String`, no a `Any`.

Si necesitamos acceder a ella, debemos comprobar el tipo real:

```kotlin
fun main() {
    val element: Any = "Kotlin"

    if (element is String) {
        println("Longitud: ${element.length}")
    }
}
```

Salida:

```text
Longitud: 6
```

Gracias al smart cast, Kotlin permite acceder a `length` después de comprobar que el objeto es un `String`.

### 2.1. ¿Debemos utilizar `Any` para todo?

Aunque `Any` permite almacenar objetos de cualquier clase, no significa que debamos utilizarlo como tipo general en todos nuestros programas.

Por ejemplo, si una función necesita trabajar exclusivamente con objetos `Person`, es preferible declararla así:

```kotlin
fun printPerson(person: Person) {
    println(person)
}
```

En lugar de utilizar:

```kotlin
fun printObject(value: Any) {
    println(value)
}
```

La segunda función acepta cualquier objeto, pero no puede utilizar directamente las propiedades y los métodos específicos de `Person`.

Utilizar tipos demasiado generales reduce la información que el compilador puede comprobar y puede obligarnos a realizar comprobaciones y conversiones adicionales.

Por tanto, debemos utilizar el tipo más específico que represente correctamente los objetos con los que queremos trabajar.

## 3. Métodos heredados de `Any`

La clase `Any` proporciona tres métodos que están disponibles en todas las clases de Kotlin:

- `equals()`
- `hashCode()`
- `toString()`

Estos métodos forman parte de la funcionalidad básica de cualquier objeto.

### 3.1. `toString()`

El método `toString()` devuelve una representación textual de un objeto.

Podemos utilizarlo para obtener información sobre un objeto en forma de cadena.

```kotlin
class Person {
    val name = "Ana"
    val age = 25
}

fun main() {
    val person = Person()

    println(person.toString())
}
```

La implementación heredada de `Any` no muestra automáticamente las propiedades de la clase.

En este caso, la salida tendrá una representación similar a:

```text
Person@5a07e868
```

El texto concreto depende de la implementación y de la ejecución.

Normalmente, esta representación no resulta especialmente útil para mostrar información de nuestros objetos.

Podemos sobrescribir `toString()` para proporcionar una representación más descriptiva.

```kotlin
class Person {
    val name = "Ana"
    val age = 25

    override fun toString(): String {
        return "Person(name='$name', age=$age)"
    }
}

fun main() {
    val person = Person()

    println(person.toString())
}
```

Salida:

```text
Person(name='Ana', age=25)
```

También podemos omitir la llamada explícita a `toString()` cuando utilizamos interpolación de cadenas:

```kotlin
println("Persona: $person")
```

Kotlin utiliza automáticamente la representación textual del objeto.

**¿Cuándo resulta útil sobrescribir `toString()`?**

- Para facilitar la depuración.
- Para mostrar información de un objeto.
- Para obtener representaciones legibles en registros (*logs*).
- Para inspeccionar el estado de un objeto durante el desarrollo.

### 3.2. `equals()`

El método `equals()` permite comparar dos objetos para determinar si son iguales según el criterio definido por su clase.

La implementación heredada de `Any` utiliza igualdad referencial: considera iguales dos referencias cuando apuntan al mismo objeto.

Por ejemplo:

```kotlin
class Person(val name: String)

fun main() {
    val firstPerson = Person("Ana")
    val secondPerson = Person("Ana")

    println(firstPerson.equals(secondPerson))
}
```

Salida:

```text
false
```

Aunque ambos objetos contienen el mismo nombre, son dos instancias diferentes.

La implementación heredada de `equals()` no compara automáticamente sus propiedades.

Podemos sobrescribir este método para establecer qué significa que dos objetos de nuestra clase sean iguales.

```kotlin
class Person(val name: String) {
    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        if (other !is Person) {
            return false
        }

        return name == other.name
    }
}

fun main() {
    val firstPerson = Person("Ana")
    val secondPerson = Person("Ana")
    val thirdPerson = Person("Luis")

    println(firstPerson.equals(secondPerson))
    println(firstPerson.equals(thirdPerson))
}
```

Salida:

```text
true
false
```

En esta implementación:

1. Comprobamos si ambas referencias apuntan al mismo objeto mediante `===`.
2. Comprobamos que el otro objeto sea compatible con `Person`.
3. Comparamos los nombres.

Si los nombres coinciden, consideramos que los objetos son iguales.

Observa que el parámetro `other` tiene tipo `Any?`.

Esto se debe a que `equals()` debe poder recibir cualquier objeto, incluido `null`, para determinar si es igual al objeto actual.

### 3.3. `hashCode()`

El método `hashCode()` devuelve un valor entero que representa el objeto y que se utiliza, entre otros casos, en estructuras de datos basadas en tablas hash.

Por ejemplo, las colecciones `HashSet` y `HashMap` utilizan los métodos `hashCode()` y `equals()` para localizar y comparar elementos.

Podemos consultar el código hash de un objeto:

```kotlin
class Person(val name: String)

fun main() {
    val firstPerson = Person("Ana")

    println(firstPerson.hashCode())
}
```

El valor concreto depende de la implementación y de la ejecución.

Si sobrescribimos `equals()`, debemos prestar especial atención a `hashCode()`.

**Existe una regla fundamental:**

> Si dos objetos son iguales según `equals()`, deben devolver el mismo valor mediante `hashCode()`.

No es obligatorio que dos objetos diferentes tengan códigos hash diferentes. Pueden existir colisiones.

Sin embargo, dos objetos que se consideran iguales deben tener necesariamente el mismo código hash.

Veamos cómo implementar ambos métodos correctamente:

```kotlin
class Person(val name: String) {
    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        if (other !is Person) {
            return false
        }

        return name == other.name
    }

    override fun hashCode(): Int {
        return name.hashCode()
    }
}

fun main() {
    val firstPerson = Person("Ana")
    val secondPerson = Person("Ana")

    println(firstPerson == secondPerson)
    println(firstPerson.hashCode() == secondPerson.hashCode())
}
```

Salida:

```text
true
true
```

Como ambos objetos tienen el mismo nombre, nuestra implementación los considera iguales y genera el mismo código hash.

Si sobrescribimos `equals()`, normalmente también debemos sobrescribir `hashCode()` utilizando los mismos datos que determinan la igualdad.

## 4. Igualdad estructural e igualdad referencial

En Kotlin existen dos operadores para comparar objetos:

- `==`: igualdad estructural.
- `===`: igualdad referencial.

Es importante comprender que no realizan la misma comprobación.

### 4.1. Igualdad estructural: `==`

El operador `==` comprueba si dos objetos son iguales según su implementación de `equals()`.

En realidad, Kotlin traduce esta operación en una comparación segura mediante `equals()`.

Por tanto:

```kotlin
firstPerson == secondPerson
```

Es conceptualmente equivalente a:

```kotlin
firstPerson?.equals(secondPerson) ?: (secondPerson === null)
```

No debemos confundir la igualdad estructural con la comparación directa de las referencias.

Veamos un ejemplo:

```kotlin
class Person(val name: String) {
    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        if (other !is Person) {
            return false
        }

        return name == other.name
    }

    override fun hashCode(): Int {
        return name.hashCode()
    }
}

fun main() {
    val firstPerson = Person("Ana")
    val secondPerson = Person("Ana")

    println(firstPerson == secondPerson)
}
```

Salida:

```text
true
```

Los objetos son diferentes, pero se consideran iguales según la implementación de `equals()`.

### 4.2. Igualdad referencial: `===`

El operador `===` comprueba si dos referencias apuntan exactamente al mismo objeto.

```kotlin
class Person(val name: String)

fun main() {
    val firstPerson = Person("Ana")
    val secondPerson = Person("Ana")
    val thirdPerson = firstPerson

    println(firstPerson === secondPerson)
    println(firstPerson === thirdPerson)
}
```

Salida:

```text
false
true
```

Las referencias `firstPerson` y `secondPerson` apuntan a objetos diferentes.

Sin embargo, `thirdPerson` es una segunda referencia al mismo objeto que `firstPerson`.

### 4.3. Comparación de ambos operadores

| Operador | Qué compara | Método relacionado |
|---|---|---|
| `==` | Igualdad estructural. | `equals()` |
| `===` | Identidad del objeto. | Ninguno; compara referencias. |

En general:

- Utilizamos `==` cuando queremos comprobar si dos objetos tienen el mismo valor o contenido según su definición de igualdad.
- Utilizamos `===` cuando necesitamos comprobar si dos referencias apuntan exactamente a la misma instancia.

En Java, el operador `==` compara referencias cuando se utiliza con objetos, mientras que `equals()` permite definir la igualdad lógica.

Java:

```java
firstPerson == secondPerson
firstPerson.equals(secondPerson)
```

Kotlin:

```kotlin
firstPerson === secondPerson
firstPerson == secondPerson
```

Esta es una diferencia sintáctica importante entre ambos lenguajes.

## 5. Diferencia entre `Any` y `Any?`

En Kotlin debemos distinguir entre los tipos que admiten valores nulos y los que no.

`Any` es un tipo no nullable.

Por tanto, una variable declarada como `Any` no puede contener `null`.

```kotlin
val firstValue: Any = "Kotlin"
val secondValue: Any = 25

// Error de compilación
// val thirdValue: Any = null
```

Si queremos permitir que una variable contenga cualquier objeto o `null`, debemos utilizar `Any?`.

```kotlin
val firstValue: Any? = "Kotlin"
val secondValue: Any? = 25
val thirdValue: Any? = null
```

La diferencia es la misma que encontramos en cualquier otro tipo nullable de Kotlin.

| Tipo | ¿Admite `null`? |
|---|---|
| `Any` | No |
| `Any?` | Sí |

### 5.1. Utilización de `Any?`

Podemos utilizar `Any?` cuando una función necesita aceptar cualquier objeto, pero también debe permitir que no se proporcione ninguno.

```kotlin
fun printValue(value: Any?) {
    if (value != null) {
        println("Valor: $value")
    } else {
        println("No se ha proporcionado ningún valor")
    }
}

fun main() {
    printValue("Kotlin")
    printValue(25)
    printValue(null)
}
```

Salida:

```text
Valor: Kotlin
Valor: 25
No se ha proporcionado ningún valor
```

Observa que, al utilizar `Any?`, debemos tener en cuenta la posibilidad de que el valor sea `null`.

Podemos aprovechar los operadores de seguridad frente a nulos que ya conocemos:

```kotlin
fun printValue(value: Any?) {
    println(value?.toString() ?: "Sin valor")
}
```

## 6. Relación entre `Any` y la jerarquía de tipos de Kotlin

En Kotlin, todas las clases tienen `Any` como supertipo común.

Sin embargo, debemos distinguir entre los tipos que representan objetos y los tipos que representan valores que pueden ser nulos.

De forma simplificada:

```text
Any
 ├── String
 ├── Number
 │    ├── Int
 │    ├── Double
 │    ├── Float
 │    └── ...
 ├── Boolean
 ├── Char
 ├── Person
 └── Product
```

Esta representación es conceptual y no muestra todos los detalles de la jerarquía de tipos.

Por ejemplo, `Int` y `Double` tienen `Number` como supertipo, mientras que `String`, `Boolean` y nuestras propias clases tienen `Any` como supertipo.

También debemos recordar que `Any` no es el supertipo de los tipos nullable en su totalidad: `Any?` es el tipo que admite cualquier valor, incluido `null`.

En términos generales:

- `Any` representa cualquier valor no nulo.
- `Any?` representa cualquier valor, incluido `null`.

## 7. Comparación con Java

La clase `Any` de Kotlin cumple una función similar a `Object` de Java, pero existen algunas diferencias importantes.

### 7.1. `Any` frente a `Object`

Java:

```java
Object value = "Kotlin";
```

Kotlin:

```kotlin
val value: Any = "Kotlin"
```

Ambos tipos permiten almacenar referencias a objetos de diferentes clases.

Sin embargo, en Kotlin `Any` no admite `null`, mientras que las referencias de tipo `Object` en Java sí pueden contenerlo.

Para representar ese comportamiento en Kotlin utilizamos `Any?`.

### 7.2. Métodos comunes

Java y Kotlin disponen de los métodos:

- `equals()`
- `hashCode()`
- `toString()`

Su finalidad es equivalente:

| Método | Finalidad |
|---|---|
| `equals()` | Comprobar la igualdad lógica de dos objetos. |
| `hashCode()` | Obtener el código hash del objeto. |
| `toString()` | Obtener una representación textual del objeto. |

En ambos lenguajes podemos sobrescribir estos métodos para adaptarlos a nuestras clases.

### 7.3. Diferencias en los tipos primitivos

En Java existen tipos primitivos como `int`, `double` o `boolean`, que no son objetos y no heredan de `Object`.

Por ejemplo:

```java
int number = 25;
```

Sin embargo, Java permite utilizar sus clases envoltorio (*wrapper classes*) cuando necesita trabajar con valores como objetos:

```java
Object value = Integer.valueOf(25);
```

Kotlin presenta una abstracción más uniforme.

Podemos asignar directamente un valor de tipo `Int` a una referencia de tipo `Any`:

```kotlin
val value: Any = 25
```

El compilador y la plataforma JVM gestionan las representaciones necesarias.

En la JVM, los tipos numéricos de Kotlin pueden utilizar representaciones primitivas o referencias a objetos según el contexto. Por tanto, no debemos interpretar que cada valor `Int` se almacena necesariamente como un objeto `Integer`.

---

## 8. Resumen

`Any` es el supertipo común de todas las clases de Kotlin.

Sus características principales son:

- Todas las clases de Kotlin heredan directa o indirectamente de `Any`.
- Permite utilizar una referencia común para almacenar objetos de diferentes clases.
- Es equivalente, en términos generales, a `Object` de Java.
- Es un tipo no nullable.
- `Any?` permite representar cualquier valor, incluido `null`.

La clase `Any` proporciona tres métodos fundamentales:

- `equals()`: permite definir la igualdad lógica entre objetos.
- `hashCode()`: devuelve el código hash utilizado por determinadas estructuras de datos.
- `toString()`: proporciona una representación textual del objeto.

También hemos estudiado dos formas de comparar objetos:

- `==`: comprueba la igualdad estructural mediante `equals()`.
- `===`: comprueba si dos referencias apuntan al mismo objeto.

Cuando sobrescribimos `equals()`, debemos respetar el contrato de `hashCode()`: dos objetos iguales deben producir el mismo código hash.

En el siguiente apartado estudiaremos las **data classes**, una característica de Kotlin que simplifica considerablemente la creación de clases destinadas principalmente a almacenar datos y que proporciona automáticamente implementaciones de varios de estos métodos.