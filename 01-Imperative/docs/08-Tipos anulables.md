# 8. Tipos anulables y no anulables (Null Safety)

Una de las características más importantes de Kotlin es su sistema de seguridad frente a valores nulos, conocido como *Null Safety*.

En muchos lenguajes de programación, como Java, una variable que almacena una referencia a un objeto puede contener también el valor `null`. Esto puede provocar errores cuando intentamos utilizar una referencia que realmente no apunta a ningún objeto.

Kotlin aborda este problema diferenciando entre dos categorías de tipos:

- **Tipos no anulables (*non-nullable types*):** no permiten almacenar el valor `null`.
- **Tipos anulables (*nullable types*):** permiten almacenar un valor del tipo correspondiente o el valor `null`.

Esta distinción se realiza mediante el operador `?`, que se añade al nombre del tipo.

## 8.1. Tipos no anulables

Por defecto, los tipos de Kotlin no admiten valores nulos.

Por ejemplo:

```kotlin
fun main() {
    val name: String = "Ana"
    val age: Int = 20

    println("Nombre: $name")
    println("Edad: $age")
}
```

Las variables `name` y `age` son no anulables. Esto significa que siempre deben contener un valor válido de sus respectivos tipos.

No podemos asignarles `null`:

```kotlin
fun main() {
    val name: String = "Ana"

    name = null // Error de compilación
}
```

Tampoco podemos declarar una variable no anulable sin inicializarla y utilizarla posteriormente sin asignarle antes un valor:

```kotlin
fun main() {
    val name: String

    name = "Ana"

    println(name)
}
```

El compilador comprueba que la variable tenga un valor antes de utilizarla.

## 8.2. Tipos anulables

Cuando necesitamos que una variable pueda representar la ausencia de un valor, podemos declarar su tipo como anulable utilizando el operador `?`.

La sintaxis es:

```kotlin
val variableName: Type? = value
```

Por ejemplo:

```kotlin
fun main() {
    var name: String? = "Ana"

    println(name)

    name = null

    println(name)
}
```

En este caso, `name` puede almacenar una cadena de caracteres o el valor `null`.

La diferencia entre `String` y `String?` es importante:

| Tipo | Valores permitidos |
|---|---|
| `String` | Cadenas de caracteres, pero no `null`. |
| `String?` | Cadenas de caracteres o `null`. |
| `Int` | Números enteros, pero no `null`. |
| `Int?` | Números enteros o `null`. |
| `Boolean` | `true` o `false`. |
| `Boolean?` | `true`, `false` o `null`. |

Podemos utilizar tipos anulables con los distintos tipos de datos de Kotlin:

```kotlin
fun main() {
    var name: String? = null
    var age: Int? = null
    var height: Double? = null
    var isStudent: Boolean? = null

    name = "Laura"
    age = 21
    height = 1.68
    isStudent = true

    println("Nombre: $name")
    println("Edad: $age")
    println("Altura: $height")
    println("¿Es estudiante?: $isStudent")
}
```

## 8.3. El problema de utilizar variables anulables

Una variable anulable puede contener `null`. Por tanto, antes de utilizarla como si contuviera un valor, debemos comprobar que realmente no sea nula.

Por ejemplo:

```kotlin
fun main() {
    val name: String? = "Ana"

    println(name.length) // Error de compilación
}
```

Aunque inicialmente hemos asignado `"Ana"` a `name`, su tipo sigue siendo `String?`.

El compilador no permite acceder directamente a `length` porque la variable podría contener `null`.

Esto evita que se produzcan errores al intentar acceder a propiedades o métodos de una referencia nula.

## 8.4. Comprobación de valores nulos

Una forma de trabajar con variables anulables consiste en comprobar expresamente si contienen `null`.

Podemos utilizar una condición `if`:

```kotlin
fun main() {
    val name: String? = "Ana"

    if (name != null) {
        println("Longitud del nombre: ${name.length}")
    } else {
        println("No se ha proporcionado ningún nombre")
    }
}
```

También podemos comprobar si una variable es nula:

```kotlin
fun main() {
    val name: String? = null

    if (name == null) {
        println("El nombre no está disponible")
    } else {
        println("Nombre: ${name.uppercase()}")
    }
}
```

En el bloque `else`, sabemos que `name` contiene una cadena de caracteres y podemos utilizar sus propiedades y métodos.

Esta posibilidad está relacionada con una característica de Kotlin denominada *smart cast*, que veremos en el siguiente apartado.

## 8.5. Smart casts

Un *smart cast* es un mecanismo mediante el cual el compilador de Kotlin reconoce que una variable tiene un tipo más específico después de realizar una comprobación.

Gracias a esta característica, podemos utilizar directamente las propiedades y los métodos del tipo comprobado sin necesidad de realizar una conversión explícita.

### Smart cast mediante una comprobación de nulidad

Cuando comprobamos que una variable anulable no contiene `null`, Kotlin permite utilizarla como si fuera de un tipo no anulable dentro del bloque correspondiente.

Por ejemplo:

```kotlin
fun main() {
    val name: String? = "Ana"

    if (name != null) {
        println("Longitud: ${name.length}")
        println("Nombre en mayúsculas: ${name.uppercase()}")
    }
}
```

Aunque `name` está declarada como `String?`, dentro del bloque `if` el compilador sabe que no puede contener `null`.

Por tanto, podemos acceder directamente a sus propiedades y métodos sin utilizar el operador `?.`.

El compilador realiza esta comprobación automáticamente: no necesitamos convertir explícitamente la variable de `String?` a `String`.

También podemos obtener el mismo resultado mediante una comprobación inversa:

```kotlin
fun main() {
    val name: String? = null

    if (name == null) {
        println("El nombre no está disponible")
    } else {
        println("Nombre: ${name.uppercase()}")
    }
}
```

Dentro del bloque `else`, Kotlin sabe que `name` no es nula y permite utilizar sus métodos directamente.

### Smart cast mediante una comprobación de tipo

Los smart casts no se limitan a las comprobaciones de nulidad. También pueden producirse cuando comprobamos el tipo de un valor mediante el operador `is`.

Por ejemplo:

```kotlin
fun main() {
    val value: Any = "Hola, Kotlin"

    if (value is String) {
        println("Longitud: ${value.length}")
        println(value.uppercase())
    }
}
```

En este ejemplo, `value` está declarada como `Any`, pero dentro del bloque `if` Kotlin sabe que contiene un `String` porque hemos comprobado su tipo mediante `is`.

Por tanto, podemos utilizar directamente las propiedades y los métodos de `String`.

### ¿Cuándo puede realizarse un smart cast?

Los smart casts solamente se aplican cuando el compilador puede garantizar que la variable no ha cambiado entre la comprobación y su utilización.

Esto resulta sencillo con variables locales declaradas mediante `val`, ya que no pueden reasignarse.

Sin embargo, pueden existir limitaciones con variables `var` que puedan modificarse desde otros ámbitos o que estén capturadas por lambdas.

Por ejemplo, si el compilador no puede garantizar que una variable siga teniendo el mismo valor después de una comprobación, no permitirá realizar el smart cast.

**Recuerda:** un smart cast no es una conversión que tengamos que escribir nosotros. Es una comprobación que realiza el compilador y que permite trabajar con un tipo más específico cuando puede garantizar que es seguro hacerlo.

## 8.6. El operador de llamada segura `?.`

Kotlin proporciona el operador `?.`, conocido como *safe call operator* o operador de llamada segura.

Este operador permite acceder a una propiedad o llamar a un método solamente cuando la referencia no es nula.

Si la referencia contiene `null`, la expresión devuelve `null` sin realizar la operación.

Por ejemplo:

```kotlin
fun main() {
    val name: String? = "Ana"

    val length = name?.length

    println("Longitud: $length")
}
```

El resultado será:

```text
Longitud: 3
```

Si la variable contiene `null`:

```kotlin
fun main() {
    val name: String? = null

    val length = name?.length

    println("Longitud: $length")
}
```

El resultado será:

```text
Longitud: null
```

Podemos comparar ambas formas de acceder a una propiedad:

```kotlin
name.length   // No permitido si name es String?
name?.length  // Acceso seguro
```

El operador `?.` resulta especialmente útil cuando trabajamos con cadenas de llamadas:

```kotlin
val cityName: String? = "Valencia"

val firstLetter = cityName?.uppercase()?.first()

println(firstLetter)
```

Si `cityName` contiene `null`, las operaciones posteriores tampoco se ejecutan y el resultado será `null`.

## 8.7. El operador Elvis `?:`

Otro operador importante para trabajar con valores anulables es el operador Elvis (`?:`).

Permite proporcionar un valor alternativo cuando una expresión devuelve `null`.

Su sintaxis es:

```kotlin
val result = nullableValue ?: defaultValue
```

Si la expresión situada a la izquierda de `?:` no es nula, se utiliza su valor. Si es nula, se utiliza el valor situado a la derecha.

Por ejemplo:

```kotlin
fun main() {
    val name: String? = null

    val displayName = name ?: "Usuario desconocido"

    println("Nombre: $displayName")
}
```

El resultado será:

```text
Nombre: Usuario desconocido
```

Si `name` contiene una cadena, se utilizará esa cadena en lugar del valor alternativo.

También podemos combinar el operador Elvis con el operador de llamada segura:

```kotlin
fun main() {
    val name: String? = null

    val length = name?.length ?: 0

    println("Longitud: $length")
}
```

En este caso:

1. `name?.length` intenta obtener la longitud de la cadena.
2. Si `name` es nula, la expresión devuelve `null`.
3. El operador Elvis sustituye ese resultado por `0`.

Por tanto, `length` siempre tendrá un valor de tipo `Int`, nunca `null`.

## 8.8. El operador de aserción de no nulidad `!!`

Kotlin también proporciona el operador `!!`, conocido como *not-null assertion operator*.

Este operador indica al compilador que estamos seguros de que una referencia anulable no contiene `null`.

Por ejemplo:

```kotlin
fun main() {
    val name: String? = "Ana"

    println(name!!.length)
}
```

El operador `!!` permite acceder a `length` como si `name` fuera no anulable.

Sin embargo, debemos tener cuidado: si la variable contiene `null`, se producirá una excepción `NullPointerException` durante la ejecución.

```kotlin
fun main() {
    val name: String? = null

    println(name!!.length) // NullPointerException
}
```

Por tanto, debemos evitar el uso de `!!` siempre que exista una alternativa más segura.

Es preferible utilizar comprobaciones explícitas, el operador `?.` o el operador Elvis.

## 8.9. La función `let`

Kotlin proporciona la función de extensión `let`, que permite ejecutar un bloque de código utilizando un objeto como argumento.

Su sintaxis básica es:

```kotlin
object.let { parameter ->
    // Código que utiliza parameter
}
```

El bloque recibe el objeto mediante un parámetro. Si no indicamos el nombre de ese parámetro, Kotlin utiliza implícitamente `it`.

Por ejemplo:

```kotlin
fun main() {
    val name = "Ana"

    name.let {
        println("Nombre: $it")
        println("Longitud: ${it.length}")
    }
}
```

En este caso, `it` representa el valor de `name` dentro del bloque de `let`.

Podemos escribir el mismo ejemplo utilizando un nombre explícito:

```kotlin
fun main() {
    val name = "Ana"

    name.let { value ->
        println("Nombre: $value")
        println("Longitud: ${value.length}")
    }
}
```

### Combinación de `let` con el operador `?.`

Una de las aplicaciones más habituales de `let` consiste en combinarla con el operador de llamada segura `?.`.

Cuando utilizamos `nullableValue?.let { ... }`, el bloque solamente se ejecuta si `nullableValue` no es nulo.

Por ejemplo:

```kotlin
fun main() {
    val name: String? = "Ana"

    name?.let {
        println("Nombre: $it")
        println("Longitud: ${it.length}")
    }
}
```

Si `name` contiene `null`, el bloque de `let` no se ejecuta.

Si contiene una cadena, el bloque recibe ese valor y podemos trabajar con él.

Dentro de `let` podemos utilizar el parámetro implícito `it` o declarar un parámetro con el nombre que queramos.

También podemos utilizar directamente la variable original cuando el compilador puede garantizar que sigue siendo no nula. Esto está relacionado con los smart casts que hemos estudiado en el apartado anterior.

Por ejemplo:

```kotlin
fun main() {
    val name: String? = "Ana"

    name?.let {
        println("Nombre: $name")
        println("Longitud: ${name.length}")
        println("Mayúsculas: ${name.uppercase()}")
    }
}
```

En este caso, dentro del bloque de `let`, Kotlin sabe que `name` no es nula porque la llamada segura garantiza que el bloque solamente se ejecuta cuando contiene un valor.

Por tanto, podemos utilizar directamente `name` como un `String` no anulable.

También podríamos utilizar `it`:

```kotlin
name?.let {
    println("Nombre: $it")
    println("Longitud: ${it.length}")
}
```

Ambas formas son válidas en este ejemplo.

La diferencia es que `it` representa explícitamente el valor recibido como parámetro por la lambda, mientras que `name` es la variable original, cuyo uso como no anulable dentro del bloque depende de que el compilador pueda realizar el smart cast.

**Importante:** este comportamiento depende de que el compilador pueda garantizar que la variable no cambia durante la ejecución del bloque. Es más sencillo cuando trabajamos con variables `val`. Con determinadas variables `var`, especialmente si pueden modificarse desde otros ámbitos, el smart cast puede no estar disponible.

### ¿Cuándo utilizar cada mecanismo?

| Mecanismo | Uso |
|---|---|
| Smart cast | Permite utilizar una variable con un tipo más específico después de comprobarlo. |
| `let` | Ejecuta un bloque de código sobre un objeto y permite trabajar con él mediante un parámetro. |
| `?.let { ... }` | Ejecuta el bloque solamente si el objeto no es nulo. |

Podemos utilizar una comprobación explícita:

```kotlin
if (name != null) {
    println(name.uppercase())
}
```

O combinar el operador de llamada segura con `let`:

```kotlin
name?.let {
    println(it.uppercase())
}
```

Ambas construcciones permiten trabajar de forma segura con valores anulables, aunque tienen una estructura diferente.

En general, conviene utilizar la construcción que resulte más clara en cada situación.

## 8.10. Resumen de los operadores de Null Safety

| Operador | Nombre | Función |
|---|---|---|
| `?` | Nullable type | Declara un tipo que admite `null`. |
| `?.` | Safe call | Accede a una propiedad o método solamente si la referencia no es nula. |
| `?:` | Elvis operator | Proporciona un valor alternativo cuando el resultado es `null`. |
| `!!` | Not-null assertion | Fuerza el tratamiento de una referencia como no nula. |

Ejemplo que combina varios de estos conceptos:

```kotlin
fun main() {
    val name: String? = null

    val displayName = name ?: "Usuario desconocido"
    val nameLength = name?.length ?: 0

    println("Nombre: $displayName")
    println("Longitud: $nameLength")
}
```

Resultado:

```text
Nombre: Usuario desconocido
Longitud: 0
```

## 8.11. Diferencias entre Java y Kotlin

En Java, cualquier referencia a un objeto puede contener `null`, independientemente de cómo se declare:

```java
String name = null;
```

El compilador de Java no impide que posteriormente intentemos acceder a sus propiedades o métodos sin comprobar previamente si la referencia es nula.

En Kotlin, en cambio, debemos indicar expresamente si un tipo admite valores nulos:

```kotlin
val name: String = "Ana"
val nickname: String? = null
```

Esta distinción permite que el compilador detecte muchos posibles errores relacionados con referencias nulas antes de ejecutar el programa.

**Recuerda:**

- Los tipos de Kotlin son no anulables por defecto.
- Para permitir valores nulos debemos añadir `?` al tipo.
- No podemos acceder directamente a propiedades o métodos de una referencia anulable.
- `?.` permite realizar llamadas seguras.
- `?:` permite proporcionar un valor alternativo.
- `!!` fuerza el acceso, pero puede provocar una `NullPointerException`.
- Los smart casts permiten utilizar un tipo más específico después de realizar una comprobación que el compilador puede garantizar.
- Siempre que sea posible, debemos preferir las alternativas seguras frente a `!!`.

## 8.12. Tipos plataforma (*Platform Types*)

Hasta ahora hemos visto que Kotlin distingue entre tipos anulables y no anulables. Sin embargo, existe una situación especial cuando trabajamos con código Java desde Kotlin.

Java no incorpora de forma nativa un sistema de tipos anulables y no anulables equivalente al de Kotlin. En Java, cualquier variable que almacene una referencia a un objeto puede contener `null`, aunque no se indique expresamente.

Por ejemplo, en Java podemos declarar:

```java
public class User {
    public String getName() {
        return null;
    }
}
```

Cuando Kotlin utiliza una clase Java que no proporciona información sobre la nulabilidad de sus referencias, el compilador no puede saber si un método devuelve una referencia que puede ser nula o si siempre devuelve un valor.

En estos casos, Kotlin utiliza los denominados **tipos plataforma (*platform types*)**.

### ¿Qué es un tipo plataforma?

Un tipo plataforma es un tipo procedente de código Java cuya nulabilidad no está especificada o no puede determinarse con suficiente precisión.

Por ejemplo, si Kotlin utiliza el método `getName()` de la clase Java anterior, no puede saber si el resultado debe tratarse como `String` o como `String?`.

Por tanto, permite que el programador decida cómo quiere tratar ese valor.

Supongamos que tenemos la siguiente clase Java:

```java
public class User {
    public String getName() {
        return null;
    }
}
```

Desde Kotlin podemos utilizarla de esta manera:

```kotlin
fun main() {
    val user = User()

    val name = user.name

    println(name)
}
```

La propiedad `name` procede de un método Java cuyo tipo no tiene información sobre su nulabilidad.

El compilador de Kotlin permite utilizar el resultado sin exigir que indiquemos si puede ser nulo o no.

### ¿Cómo se representan los tipos plataforma?

En los mensajes del compilador y en la información que muestra IntelliJ IDEA, los tipos plataforma pueden aparecer representados mediante un signo de exclamación (`!`) después del tipo.

Por ejemplo:

| Representación | Significado |
|---|---|
| `String!` | Puede tratarse como `String` o como `String?`. |
| `Int!` | Representación de un tipo plataforma correspondiente a una referencia Java de tipo `Integer`. |

Es importante destacar que `String!` no es una sintaxis que podamos escribir en nuestro código Kotlin. Es una representación utilizada por las herramientas de desarrollo para indicar que la nulabilidad del tipo no está determinada.

### Tratamiento de un tipo plataforma como anulable

Podemos asignar el resultado de una expresión de tipo plataforma a una variable anulable.

Por ejemplo:

```kotlin
fun main() {
    val user = User()

    val name: String? = user.name

    if (name != null) {
        println("Nombre: ${name.uppercase()}")
    } else {
        println("El usuario no tiene nombre")
    }
}
```

Esta opción es segura porque estamos admitiendo expresamente que el valor recibido puede ser `null`.

### Tratamiento de un tipo plataforma como no anulable

También podemos asignar el resultado a una variable no anulable:

```kotlin
fun main() {
    val user = User()

    val name: String = user.name

    println(name.uppercase())
}
```

El compilador permite esta asignación porque el tipo de origen es un tipo plataforma.

Sin embargo, si el método Java devuelve realmente `null`, se producirá una excepción `NullPointerException` durante la ejecución.

Kotlin puede insertar comprobaciones adicionales para impedir que un valor nulo termine almacenándose en una variable no anulable, pero esto no garantiza que la operación sea segura: la excepción puede producirse al recibir o utilizar el valor.

Por tanto, tratar un tipo plataforma como no anulable implica asumir la responsabilidad de que el valor recibido nunca será `null`.

### Anotaciones de nulabilidad en Java

Para evitar esta ambigüedad, Java puede utilizar anotaciones que indiquen expresamente si una referencia admite valores nulos.

Por ejemplo, utilizando las anotaciones de JetBrains:

```java
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class User {

    @NotNull
    public String getName() {
        return "Ana";
    }

    @Nullable
    public String getNickname() {
        return null;
    }
}
```

Cuando Kotlin utiliza estos métodos, puede conocer la nulabilidad de sus resultados:

```kotlin
fun main() {
    val user = User()

    val name: String = user.name
    val nickname: String? = user.nickname

    println("Nombre: ${name.uppercase()}")

    if (nickname != null) {
        println("Apodo: ${nickname.uppercase()}")
    }
}
```

En este caso:

- `getName()` está anotado con `@NotNull`, por lo que Kotlin lo interpreta como un tipo no anulable.
- `getNickname()` está anotado con `@Nullable`, por lo que Kotlin lo interpreta como un tipo anulable.

Las anotaciones permiten que Kotlin aplique sus comprobaciones habituales de Null Safety incluso cuando utiliza código Java.

### Importancia de los tipos plataforma en Android

Los tipos plataforma son especialmente importantes en el desarrollo Android porque buena parte de las API del framework Android están escritas en Java.

Por tanto, al utilizar determinadas clases y métodos del framework desde Kotlin, podemos encontrarnos con tipos plataforma.

Esto significa que no debemos dar por supuesto que un valor procedente de una API Java es siempre no nulo, aunque el compilador permita utilizarlo como tal.

Cuando no conozcamos con certeza su nulabilidad, es recomendable tratarlo como anulable y realizar las comprobaciones correspondientes.

### Resumen

Los tipos plataforma permiten mantener la interoperabilidad entre Java y Kotlin, pero introducen una excepción a las garantías habituales de Null Safety.

Recuerda:

- Aparecen principalmente al utilizar declaraciones Java cuya nulabilidad no está especificada.
- El compilador no puede determinar si el valor puede ser `null`.
- Podemos tratarlos como tipos anulables o no anulables.
- La representación `T!` indica que el tipo puede interpretarse como `T` o `T?`.
- `T!` es una representación informativa, no una sintaxis que podamos escribir en Kotlin.
- Si tratamos un tipo plataforma como no anulable y el valor real es `null`, podemos provocar una `NullPointerException`.
- Las anotaciones de nulabilidad en Java permiten a Kotlin conocer si una referencia es anulable o no.

La documentación oficial desarrolla este comportamiento en el apartado [Calling Java from Kotlin: Null-safety and platform types](https://kotlinlang.org/docs/java-interop.html).