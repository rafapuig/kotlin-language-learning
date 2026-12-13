# 9. Entrada y salida por consola, interpolación y formateo de cadenas

## 9.1. Introducción

En Kotlin podemos interactuar con el usuario mediante la consola. Para ello disponemos de funciones que permiten mostrar información por pantalla y leer los datos que introduce el usuario.

Además, Kotlin incorpora una característica muy útil para construir cadenas de texto: la **interpolación de cadenas** (*String Templates*). Gracias a ella podemos insertar directamente variables y expresiones dentro de una cadena.

Por otra parte, también podemos controlar cómo se representan los valores mediante el **formateo de cadenas**, por ejemplo, para mostrar números decimales con un número determinado de cifras.

En este tema estudiaremos:

- Mostrar información por consola.
- Leer datos introducidos por el usuario.
- Construir cadenas mediante interpolación.
- Formatear cadenas y valores numéricos.

---

## 9.2. Salida por consola

Kotlin proporciona dos funciones principales para mostrar información por consola:

- `print()`: muestra el contenido sin añadir un salto de línea al final.
- `println()`: muestra el contenido y añade un salto de línea.

### Función `print()`

Permite mostrar información sin pasar automáticamente a la siguiente línea.

```kotlin
fun main() {
    print("Hola ")
    print("mundo")
}
```

Salida:

```text
Hola mundo
```

Las dos llamadas a `print()` escriben su contenido en la misma línea.

### Función `println()`

Muestra el contenido y, a continuación, pasa a la siguiente línea.

```kotlin
fun main() {
    println("Hola")
    println("mundo")
}
```

Salida:

```text
Hola
mundo
```

También podemos utilizar `println()` sin argumentos para introducir una línea en blanco.

```kotlin
fun main() {
    println("Primer mensaje")
    println()
    println("Segundo mensaje")
}
```

Salida:

```text
Primer mensaje

Segundo mensaje
```

### Mostrar diferentes tipos de datos

Ambas funciones permiten mostrar valores de distintos tipos.

```kotlin
fun main() {
    val name = "Laura"
    val age = 22
    val height = 1.68
    val isStudent = true

    println(name)
    println(age)
    println(height)
    println(isStudent)
}
```

Kotlin convierte automáticamente los valores para representarlos como texto.

También podemos mostrar varios valores en una misma llamada, aunque debemos tener en cuenta que `print()` y `println()` separan sus argumentos mediante espacios.

```kotlin
fun main() {
    val name = "Laura"
    val age = 22

    println("Nombre:", name, "Edad:", age)
}
```

Salida:

```text
Nombre: Laura Edad: 22
```

---

## 9.3. Entrada por consola

Para leer información introducida por el usuario podemos utilizar la función `readln()`.

Esta función lee una línea completa de la entrada estándar y devuelve su contenido como una cadena de tipo `String`.

```kotlin
fun main() {
    print("Introduce tu nombre: ")
    val name = readln()

    println("Hola")
    println(name)
}
```

Si el usuario introduce:

```text
María
```

La salida será:

```text
Introduce tu nombre: María
Hola
María
```

Es importante recordar que `readln()` siempre devuelve una cadena, independientemente de lo que introduzca el usuario.

### Leer valores numéricos

Si necesitamos leer un número, debemos convertir la cadena obtenida al tipo correspondiente.

Para ello podemos utilizar los métodos de conversión que ya conocemos:

- `toInt()`
- `toLong()`
- `toFloat()`
- `toDouble()`

Por ejemplo:

```kotlin
fun main() {
    print("Introduce tu edad: ")
    val age = readln().toInt()

    print("Introduce tu altura en metros: ")
    val height = readln().toDouble()

    println("Edad: $age")
    println("Altura: $height metros")
}
```

Si el usuario introduce un texto que no representa un número válido, la conversión puede provocar una excepción `NumberFormatException`.

Por ejemplo, si se introduce `veinte` cuando se espera un entero, la llamada a `toInt()` no podrá realizar la conversión.

### Leer una entrada que puede no estar disponible

También existe la función `readlnOrNull()`, que permite leer una línea y devuelve:

- Una cadena (`String`) si se ha podido leer una línea.
- `null` si se ha alcanzado el final de la entrada sin disponer de más datos.

```kotlin
fun main() {
    print("Introduce tu nombre: ")
    val name = readlnOrNull()

    if (name != null) {
        println("Hola, $name")
    } else {
        println("No se ha recibido ningún nombre")
    }
}
```

Como su resultado puede ser `null`, su tipo de retorno es `String?`. Por tanto, debemos tener en cuenta las reglas de Null Safety que hemos estudiado.

En los ejercicios habituales de lectura interactiva utilizaremos `readln()`.

---

## 9.4. Interpolación de cadenas (String Templates)

La interpolación de cadenas permite insertar variables y expresiones directamente dentro de una cadena de texto.

En Kotlin utilizamos el símbolo `$` para indicar que queremos insertar el valor de una variable o propiedad.

### Interpolar una variable

Para insertar una variable basta con escribir `$` seguido de su nombre.

```kotlin
fun main() {
    val name = "Laura"
    val age = 22

    println("Me llamo $name")
    println("Tengo $age años")
}
```

Salida:

```text
Me llamo Laura
Tengo 22 años
```

El compilador sustituye cada referencia por el valor correspondiente.

Esta característica permite construir mensajes de forma mucho más sencilla y legible que concatenando cadenas.

Por ejemplo, estas dos instrucciones producen el mismo resultado:

```kotlin
println("Hola, " + name + ". Tienes " + age + " años.")

println("Hola, $name. Tienes $age años.")
```

La segunda alternativa resulta más cómoda y facilita la lectura del código.

### Interpolar propiedades

También podemos acceder a propiedades de un objeto utilizando la interpolación.

```kotlin
fun main() {
    val name = "Laura"
    val length = name.length

    println("El nombre $name tiene $length caracteres")
}
```

Salida:

```text
El nombre Laura tiene 5 caracteres
```

### Interpolar expresiones

Cuando queremos insertar una expresión, y no solamente una variable o propiedad, debemos utilizar `${...}`.

Dentro de las llaves podemos escribir una expresión Kotlin.

```kotlin
fun main() {
    val price = 25.0
    val quantity = 3

    println("Precio unitario: $price euros")
    println("Unidades: $quantity")
    println("Importe total: ${price * quantity} euros")
}
```

Salida:

```text
Precio unitario: 25.0 euros
Unidades: 3
Importe total: 75.0 euros
```

También podemos realizar operaciones:

```kotlin
fun main() {
    val age = 20

    println("El año que viene tendrás ${age + 1} años")
    println("Dentro de cinco años tendrás ${age + 5} años")
}
```

### Cuándo utilizar `$` y cuándo `${...}`

Podemos resumir las dos posibilidades de esta manera:

| Sintaxis | Utilización | Ejemplo |
|---|---|---|
| `$variable` | Insertar una variable | `"Hola, $name"` |
| `${expression}` | Insertar una expresión | `"Total: ${price * quantity}"` |

Debemos utilizar las llaves cuando queramos insertar una expresión o cuando necesitemos delimitar claramente dónde termina el nombre de una variable.

Por ejemplo:

```kotlin
fun main() {
    val name = "Laura"

    println("$nameSmith")
    println("${name}Smith")
}
```

En la primera instrucción, Kotlin interpreta `nameSmith` como el nombre de la variable.

En la segunda, las llaves delimitan el nombre de la variable y permiten añadir el texto `Smith` a continuación.

---

## 9.5. Formateo de cadenas

La interpolación permite insertar valores dentro de una cadena, pero no ofrece por sí misma un control preciso sobre cómo se representan.

Por ejemplo, si queremos mostrar un precio con exactamente dos cifras decimales, podríamos utilizar:

```kotlin
fun main() {
    val price = 19.5

    println("Precio: $price euros")
}
```

Salida:

```text
Precio: 19.5 euros
```

Sin embargo, quizá queramos mostrar siempre dos cifras decimales:

```text
Precio: 19.50 euros
```

Para conseguirlo podemos utilizar el formateo de cadenas.

En Kotlin/JVM disponemos de la función de extensión `format()` para las cadenas, que permite construir un texto aplicando especificadores de formato a los valores proporcionados.

### Utilización de `format()`

La sintaxis básica es:

```kotlin
"cadena con especificadores".format(values)
```

Los especificadores indican cómo debe representarse cada valor.

Por ejemplo:

```kotlin
fun main() {
    val price = 19.5

    val message = "Precio: %.2f euros".format(price)

    println(message)
}
```

Salida:

```text
Precio: 19.50 euros
```

El especificador `%.2f` indica que queremos representar un número decimal con dos cifras después del separador decimal.

También podemos utilizar directamente el resultado de `format()` sin almacenarlo previamente:

```kotlin
fun main() {
    val price = 19.5

    println("Precio: %.2f euros".format(price))
}
```

### Especificadores de formato

Los especificadores más habituales son:

| Especificador | Significado | Ejemplo |
|---|---|---|
| `%s` | Cadena de texto | `"Nombre: %s"` |
| `%d` | Número entero decimal | `"Edad: %d"` |
| `%f` | Número decimal | `"Precio: %f"` |
| `%c` | Carácter | `"Letra: %c"` |
| `%b` | Valor booleano | `"Activo: %b"` |

Ejemplo:

```kotlin
fun main() {
    val name = "Laura"
    val age = 22
    val height = 1.68
    val initial = 'L'
    val isStudent = true

    println("Nombre: %s".format(name))
    println("Edad: %d".format(age))
    println("Altura: %f".format(height))
    println("Inicial: %c".format(initial))
    println("Estudiante: %b".format(isStudent))
}
```

Salida:

```text
Nombre: Laura
Edad: 22
Altura: 1.680000
Inicial: L
Estudiante: true
```

### Controlar el número de decimales

Podemos indicar cuántas cifras decimales queremos mostrar mediante un número situado entre el punto y la letra `f`.

Por ejemplo:

| Especificador | Resultado para `12.34567` |
|---|---|
| `%f` | `12.345670` |
| `%.1f` | `12.3` |
| `%.2f` | `12.35` |
| `%.3f` | `12.346` |

Ejemplo:

```kotlin
fun main() {
    val number = 12.34567

    println("Sin especificar decimales: %f".format(number))
    println("Un decimal: %.1f".format(number))
    println("Dos decimales: %.2f".format(number))
    println("Tres decimales: %.3f".format(number))
}
```

Salida:

```text
Sin especificar decimales: 12.345670
Un decimal: 12.3
Dos decimales: 12.35
Tres decimales: 12.346
```

Observa que el formateo redondea el valor mostrado; no modifica el valor original almacenado en la variable.

### Controlar la anchura del texto

También podemos establecer una anchura mínima para el espacio que ocupará un valor.

Por ejemplo, `%10s` indica que la cadena debe ocupar al menos diez caracteres.

```kotlin
fun main() {
    val name = "Laura"
    val age = 22

    println("|%10s|".format(name))
    println("|%10d|".format(age))
}
```

Salida:

```text
|     Laura|
|        22|
```

Por defecto, el contenido se alinea a la derecha.

Podemos utilizar el carácter `-` para alinearlo a la izquierda:

```kotlin
fun main() {
    val name = "Laura"

    println("|%10s|".format(name))
    println("|%-10s|".format(name))
}
```

Salida:

```text
|     Laura|
|Laura     |
```

La anchura indicada es mínima: si el contenido ocupa más caracteres, no se recorta.

### Combinar varios especificadores

Podemos utilizar varios especificadores en una misma cadena. Los valores se proporcionan en el mismo orden en el que aparecen.

```kotlin
fun main() {
    val name = "Laura"
    val age = 22
    val average = 8.756

    val message = "Nombre: %s | Edad: %d | Nota: %.2f".format(
        name,
        age,
        average
    )

    println(message)
}
```

Salida:

```text
Nombre: Laura | Edad: 22 | Nota: 8.76
```

Cada especificador se corresponde con el argumento situado en la misma posición.

### Formateo y configuración regional

El separador decimal utilizado por `format()` depende de la configuración regional (*Locale*) que se utilice.

Por ejemplo, podemos indicar explícitamente que queremos utilizar la configuración regional española:

```kotlin
import java.util.Locale

fun main() {
    val price = 19.5

    println("%.2f".format(Locale.forLanguageTag("es-ES"), price))
}
```

Salida:

```text
19,50
```

En cambio, con una configuración regional que utilice el punto como separador decimal, el resultado sería:

```text
19.50
```

Esto es importante cuando queremos presentar números siguiendo las convenciones de un país determinado.

---

## 9.6. Interpolación y formateo: diferencias

Aunque ambas técnicas permiten construir cadenas con valores dinámicos, tienen objetivos diferentes.

**Interpolación de cadenas:**

- Inserta variables y expresiones dentro de una cadena.
- Utiliza `$variable` y `${expression}`.
- Es una característica propia de la sintaxis de Kotlin.
- Resulta especialmente cómoda para construir mensajes.

**Formateo de cadenas:**

- Permite controlar cómo se representan los valores.
- Utiliza especificadores como `%s`, `%d` y `%.2f`.
- Permite controlar decimales, anchuras y alineaciones.
- Resulta especialmente útil para presentar información numérica de forma uniforme.

Podemos utilizar ambas técnicas según nuestras necesidades:

```kotlin
fun main() {
    val name = "Laura"
    val price = 19.5

    println("Hola, $name")
    println("El precio es %.2f euros".format(price))
}
```

Salida:

```text
Hola, Laura
El precio es 19,50 euros
```

El separador decimal dependerá de la configuración regional utilizada.

---

## 9.7. Resumen

| Operación | Función o sintaxis | Descripción |
|---|---|---|
| Mostrar texto sin salto de línea | `print()` | Escribe en la misma línea |
| Mostrar texto con salto de línea | `println()` | Escribe y pasa a la siguiente línea |
| Leer una línea | `readln()` | Devuelve un `String` |
| Leer una línea o recibir `null` | `readlnOrNull()` | Devuelve un `String?` |
| Insertar una variable | `$variable` | Interpolación |
| Insertar una expresión | `${expression}` | Interpolación |
| Formatear una cadena | `"%.2f".format(value)` | Aplica especificadores de formato |

### Ideas fundamentales

- `print()` y `println()` permiten mostrar información por consola.
- `readln()` permite leer una línea de texto introducida por el usuario.
- Para leer números debemos convertir el texto obtenido mediante métodos como `toInt()` o `toDouble()`.
- La interpolación permite insertar variables y expresiones utilizando `$` y `${...}`.
- El método `format()` permite controlar la representación de los valores mediante especificadores.
- La interpolación y el formateo son herramientas complementarias, pero no equivalentes.