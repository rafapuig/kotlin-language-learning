# Data classes (clases de datos) en Kotlin

## 1. Introducción a las data classes

En programación orientada a objetos no todas las clases tienen como finalidad representar entidades con comportamientos complejos.

En muchas ocasiones necesitamos clases cuyo objetivo principal es **almacenar y transportar datos**.

Por ejemplo, podemos necesitar representar:

- Una persona con su nombre, edad y correo electrónico.
- Un producto con su identificador, descripción y precio.
- Un punto mediante sus coordenadas.
- Un pedido con su número, fecha e importe.

Podríamos implementar estas clases de forma convencional, pero tendríamos que escribir manualmente métodos como `equals()`, `hashCode()` y `toString()` cuando necesitásemos ese comportamiento.

Kotlin proporciona las **data classes**, que permiten declarar clases destinadas principalmente a almacenar datos y generan automáticamente varias operaciones habituales.

Veamos primero una clase convencional:

```kotlin
class Person(
    val name: String,
    val age: Int
)
```

Si creamos dos objetos con los mismos valores:

```kotlin
fun main() {
    val firstPerson = Person("Ana", 25)
    val secondPerson = Person("Ana", 25)

    println(firstPerson)
    println(firstPerson == secondPerson)
}
```

Obtendremos una representación textual similar a:

```text
Person@5a07e868
false
```

La clase convencional hereda de `Any` una implementación de `toString()` que no muestra sus propiedades y una implementación de `equals()` basada en la identidad de los objetos.

Si queremos comparar su contenido, debemos implementar estos métodos manualmente.

Con una data class, Kotlin proporciona automáticamente ese comportamiento.

## 2. Declaración de una data class

Para declarar una clase de datos utilizamos la palabra reservada `data` delante de `class`.

```kotlin
data class Person(
    val name: String,
    val age: Int
)
```

La sintaxis es muy similar a la de una clase convencional, pero Kotlin genera automáticamente varios métodos.

Podemos utilizarla de la siguiente manera:

```kotlin
fun main() {
    val firstPerson = Person("Ana", 25)
    val secondPerson = Person("Ana", 25)

    println(firstPerson)
    println(firstPerson == secondPerson)
}
```

Salida:

```text
Person(name=Ana, age=25)
true
```

Observamos dos diferencias importantes:

- `toString()` muestra automáticamente los valores de las propiedades.
- `equals()` compara los datos de ambos objetos.

No hemos tenido que implementar ninguno de estos métodos.

### 2.1. Requisitos de una data class

Una data class debe cumplir determinadas condiciones:

- Se declara mediante `data class`.
- Debe tener un constructor primario con al menos un parámetro.
- Todos los parámetros del constructor primario deben declararse como propiedades mediante `val` o `var`.
- No puede ser `abstract`, `open`, `sealed` ni `inner`.

Por ejemplo:

```kotlin
data class Product(
    val name: String,
    val price: Double
)
```

La siguiente declaración no es válida:

```kotlin
// Error: el parámetro no está declarado como propiedad.
data class Product(
    val name: String,
    price: Double
)
```

Todos los parámetros del constructor primario deben ser propiedades.

Podemos declarar propiedades adicionales dentro del cuerpo de la clase:

```kotlin
data class Product(
    val name: String,
    val price: Double
) {
    var stock: Int = 0
}
```

En este caso, `name` y `price` forman parte del constructor primario, mientras que `stock` es una propiedad adicional.

Esta diferencia será importante cuando estudiemos los métodos generados automáticamente.

## 3. Métodos generados automáticamente

Una data class genera automáticamente determinados métodos a partir de las propiedades declaradas en su constructor primario.

Los principales son:

- `toString()`
- `equals()`
- `hashCode()`
- `componentN()`
- `copy()`

Vamos a estudiar cada uno.

### 3.1. `toString()`

El método `toString()` devuelve una representación textual del objeto que incluye los nombres y valores de las propiedades del constructor primario.

```kotlin
data class Person(
    val name: String,
    val age: Int,
    val city: String
)

fun main() {
    val person = Person("Ana", 25, "Valencia")

    println(person.toString())
}
```

Salida:

```text
Person(name=Ana, age=25, city=Valencia)
```

No necesitamos sobrescribir el método para obtener esta representación.

Además, podemos utilizar directamente el objeto en una interpolación de cadenas:

```kotlin
println("Persona: $person")
```

Kotlin invoca automáticamente `toString()`.

**Importante:** solamente se incluyen en esta representación las propiedades declaradas en el constructor primario. Las propiedades adicionales del cuerpo de la clase no se incluyen automáticamente.

### 3.2. `equals()`

El método `equals()` permite comparar dos objetos según los valores de las propiedades del constructor primario.

```kotlin
data class Person(
    val name: String,
    val age: Int
)

fun main() {
    val firstPerson = Person("Ana", 25)
    val secondPerson = Person("Ana", 25)
    val thirdPerson = Person("Luis", 25)

    println(firstPerson == secondPerson)
    println(firstPerson == thirdPerson)
}
```

Salida:

```text
true
false
```

Los dos primeros objetos se consideran iguales porque tienen los mismos valores en sus propiedades del constructor primario.

El tercer objeto es diferente porque su nombre no coincide.

Recordemos que el operador `==` utiliza `equals()` para realizar la comparación estructural.

### 3.3. `hashCode()`

Kotlin también genera automáticamente `hashCode()` a partir de las propiedades del constructor primario.

Esto permite utilizar data classes en colecciones basadas en tablas hash, como `HashSet` y `HashMap`.

Recordemos la regla fundamental:

> Si dos objetos son iguales mediante `equals()`, deben tener el mismo código hash.

Las data classes respetan automáticamente este contrato.

Por ejemplo:

```kotlin
data class Person(
    val name: String,
    val age: Int
)

fun main() {
    val firstPerson = Person("Ana", 25)
    val secondPerson = Person("Ana", 25)

    println(firstPerson == secondPerson)
    println(firstPerson.hashCode() == secondPerson.hashCode())
}
```

Salida:

```text
true
true
```

### 3.4. Las propiedades del cuerpo de la clase no participan

Es importante recordar que los métodos generados automáticamente utilizan exclusivamente las propiedades declaradas en el constructor primario.

Veamos un ejemplo:

```kotlin
data class Person(
    val name: String,
    val age: Int
) {
    var city: String = "Valencia"
}

fun main() {
    val firstPerson = Person("Ana", 25)
    val secondPerson = Person("Ana", 25)

    secondPerson.city = "Madrid"

    println(firstPerson == secondPerson)
    println(firstPerson)
    println(secondPerson)
}
```

Salida:

```text
true
Person(name=Ana, age=25)
Person(name=Ana, age=25)
```

Aunque los objetos tienen ciudades diferentes, se consideran iguales.

La propiedad `city` no participa en la implementación automática de `equals()`, `hashCode()` ni `toString()`.

Por tanto, debemos decidir cuidadosamente qué propiedades colocamos en el constructor primario.

Si una propiedad debe participar en la identidad lógica del objeto según la igualdad de la data class, debe formar parte de ese constructor.

## 4. Desestructuración de objetos

Las data classes permiten descomponer un objeto en sus propiedades mediante una declaración de desestructuración.

Esta característica utiliza los métodos `componentN()` que Kotlin genera automáticamente.

Por ejemplo:

```kotlin
data class Person(
    val name: String,
    val age: Int,
    val city: String
)

fun main() {
    val person = Person("Ana", 25, "Valencia")

    val (name, age, city) = person

    println("Nombre: $name")
    println("Edad: $age")
    println("Ciudad: $city")
}
```

Salida:

```text
Nombre: Ana
Edad: 25
Ciudad: Valencia
```

La declaración:

```kotlin
val (name, age, city) = person
```

es una forma abreviada de obtener los valores mediante las funciones de componente:

```kotlin
val name = person.component1()
val age = person.component2()
val city = person.component3()
```

Kotlin genera estas funciones automáticamente para las propiedades del constructor primario.

### 4.1. Orden de las propiedades

El orden de los componentes depende del orden de las propiedades declaradas en el constructor primario.

```kotlin
data class Point(
    val x: Int,
    val y: Int
)

fun main() {
    val point = Point(10, 20)

    val (first, second) = point

    println("Primera coordenada: $first")
    println("Segunda coordenada: $second")
}
```

Salida:

```text
Primera coordenada: 10
Segunda coordenada: 20
```

El primer componente corresponde a `x` y el segundo a `y`.

### 4.2. Omitir componentes

Podemos utilizar `_` para ignorar los componentes que no necesitamos.

```kotlin
data class Person(
    val name: String,
    val age: Int,
    val city: String
)

fun main() {
    val person = Person("Ana", 25, "Valencia")

    val (name, _, city) = person

    println("Nombre: $name")
    println("Ciudad: $city")
}
```

Salida:

```text
Nombre: Ana
Ciudad: Valencia
```

El segundo componente se ignora y no se crea una variable para él.

### 4.3. Desestructuración de clases convencionales

La desestructuración no es exclusiva de las data classes.

También podemos implementarla en una clase convencional declarando funciones `componentN()` con el operador `operator`.

```kotlin
class Point(
    val x: Int,
    val y: Int
) {
    operator fun component1(): Int {
        return x
    }

    operator fun component2(): Int {
        return y
    }
}

fun main() {
    val point = Point(10, 20)

    val (x, y) = point

    println("X: $x")
    println("Y: $y")
}
```

Sin embargo, las data classes generan automáticamente estas funciones, lo que simplifica considerablemente su utilización.

## 5. Copias de objetos mediante `copy()`

Una de las características más interesantes de las data classes es el método `copy()`.

Este método permite crear un nuevo objeto a partir de otro, conservando sus valores y modificando opcionalmente algunas propiedades.

Por ejemplo:

```kotlin
data class Person(
    val name: String,
    val age: Int,
    val city: String
)

fun main() {
    val firstPerson = Person("Ana", 25, "Valencia")

    val secondPerson = firstPerson.copy()

    println(firstPerson)
    println(secondPerson)
    println(firstPerson === secondPerson)
}
```

Salida:

```text
Person(name=Ana, age=25, city=Valencia)
Person(name=Ana, age=25, city=Valencia)
false
```

Aunque ambos objetos contienen los mismos datos, son instancias diferentes.

El método `copy()` crea un objeto nuevo.

### 5.1. Modificar determinadas propiedades

Podemos indicar qué propiedades queremos modificar durante la copia.

```kotlin
data class Person(
    val name: String,
    val age: Int,
    val city: String
)

fun main() {
    val firstPerson = Person("Ana", 25, "Valencia")

    val secondPerson = firstPerson.copy(
        age = 26
    )

    println(firstPerson)
    println(secondPerson)
}
```

Salida:

```text
Person(name=Ana, age=25, city=Valencia)
Person(name=Ana, age=26, city=Valencia)
```

Solamente hemos modificado la edad.

El resto de propiedades conservan los valores del objeto original.

Podemos modificar varias propiedades simultáneamente:

```kotlin
val updatedPerson = firstPerson.copy(
    age = 26,
    city = "Madrid"
)
```

También podemos modificar todas las propiedades:

```kotlin
val anotherPerson = firstPerson.copy(
    name = "Luis",
    age = 30,
    city = "Sevilla"
)
```

### 5.2. Argumentos con nombre

El método `copy()` utiliza parámetros con nombre, por lo que podemos indicar únicamente las propiedades que queremos modificar sin tener que proporcionar las anteriores.

Esto resulta especialmente útil cuando una data class tiene muchas propiedades.

Por ejemplo:

```kotlin
data class Product(
    val name: String,
    val price: Double,
    val stock: Int,
    val category: String
)

fun main() {
    val product = Product(
        name = "Teclado",
        price = 49.99,
        stock = 20,
        category = "Periféricos"
    )

    val updatedProduct = product.copy(
        price = 44.99
    )

    println(updatedProduct)
}
```

Salida:

```text
Product(name=Teclado, price=44.99, stock=20, category=Periféricos)
```

El resto de los valores se conservan automáticamente.

## 6. Copia superficial y copia profunda

Es fundamental comprender qué tipo de copia realiza `copy()`.

El método `copy()` realiza una **copia superficial** (*shallow copy*).

Esto significa que crea un nuevo objeto, pero no duplica recursivamente los objetos a los que apuntan sus propiedades.

Cuando una propiedad contiene una referencia a otro objeto, la copia conserva esa misma referencia.

### 6.1. Ejemplo de copia superficial

Veamos un ejemplo:

```kotlin
data class Address(
    var city: String
)

data class Person(
    val name: String,
    val address: Address
)

fun main() {
    val firstPerson = Person(
        name = "Ana",
        address = Address("Valencia")
    )

    val secondPerson = firstPerson.copy()

    println(firstPerson === secondPerson)
    println(firstPerson.address === secondPerson.address)
}
```

Salida:

```text
false
true
```

Observamos que:

- `firstPerson` y `secondPerson` son objetos diferentes.
- Ambos objetos contienen una referencia al mismo objeto `Address`.

El método `copy()` ha creado una nueva instancia de `Person`, pero no ha creado una nueva instancia de `Address`.

### 6.2. Consecuencias de compartir referencias

Esta característica puede provocar que los cambios realizados a través de una referencia sean visibles desde el otro objeto.

```kotlin
fun main() {
    val firstPerson = Person(
        name = "Ana",
        address = Address("Valencia")
    )

    val secondPerson = firstPerson.copy()

    secondPerson.address.city = "Madrid"

    println(firstPerson.address.city)
    println(secondPerson.address.city)
}
```

Salida:

```text
Madrid
Madrid
```

Aunque hemos modificado la dirección desde `secondPerson`, también observamos el cambio al acceder a través de `firstPerson`.

Esto ocurre porque ambas propiedades `address` apuntan al mismo objeto.

La propiedad `address` está declarada como `val`, pero eso no significa que el objeto al que apunta sea inmutable.

`val` impide sustituir la referencia por otra, pero no impide modificar el estado del objeto referenciado cuando este permite modificaciones.

### 6.3. Realizar una copia más profunda

Si queremos que la nueva persona tenga también una dirección independiente, debemos crear explícitamente una nueva instancia de `Address`.

```kotlin
fun main() {
    val firstPerson = Person(
        name = "Ana",
        address = Address("Valencia")
    )

    val secondPerson = firstPerson.copy(
        address = firstPerson.address.copy()
    )

    secondPerson.address.city = "Madrid"

    println(firstPerson.address.city)
    println(secondPerson.address.city)
}
```

Salida:

```text
Valencia
Madrid
```

Ahora cada persona tiene su propio objeto `Address`.

En este ejemplo hemos realizado manualmente una copia más profunda del objeto.

Debemos tener en cuenta que, si una clase contiene referencias a otros objetos que a su vez contienen referencias a otros objetos, una copia profunda puede requerir duplicar toda esa estructura.

Por tanto, `copy()` no realiza automáticamente una copia profunda.

### 6.4. Diferencias entre ambos tipos de copia

| Copia superficial | Copia profunda |
|---|---|
| Crea un nuevo objeto principal. | Crea un nuevo objeto principal. |
| Conserva las referencias a los objetos contenidos. | Duplica también los objetos contenidos, según la profundidad definida. |
| Puede compartir estado mutable. | Permite mantener estructuras independientes. |
| Es la que realiza `copy()`. | Debe implementarse cuando sea necesaria. |

No debemos asumir que una copia de un objeto implica que toda su estructura interna se haya duplicado.

## 7. Data classes y mutabilidad

Las data classes pueden contener propiedades declaradas con `val` o `var`.

Por tanto, podemos diseñar clases de datos cuyos valores no puedan modificarse o que permitan determinadas modificaciones.

### 7.1. Propiedades inmutables

```kotlin
data class Person(
    val name: String,
    val age: Int
)
```

No podemos modificar directamente las propiedades:

```kotlin
val person = Person("Ana", 25)

// Error de compilación
// person.age = 26
```

Si necesitamos representar una persona con otra edad, podemos crear una copia:

```kotlin
val updatedPerson = person.copy(age = 26)
```

Este enfoque permite trabajar con objetos cuyo estado no cambia después de su creación.

### 7.2. Propiedades mutables

También podemos utilizar `var`:

```kotlin
data class Person(
    var name: String,
    var age: Int
)

fun main() {
    val person = Person("Ana", 25)

    person.age = 26

    println(person)
}
```

Salida:

```text
Person(name=Ana, age=26)
```

Aunque la variable `person` está declarada con `val`, podemos modificar sus propiedades porque estas están declaradas con `var`.

Debemos distinguir entre:

- `val` aplicado a una variable: impide reasignar esa variable.
- `var` aplicado a una propiedad: permite modificar el valor de esa propiedad.

### 7.3. Inmutabilidad y referencias compartidas

Como hemos visto anteriormente, declarar una propiedad con `val` no garantiza que el objeto referenciado sea inmutable.

```kotlin
data class Team(
    val name: String,
    val members: MutableList<String>
)

fun main() {
    val team = Team(
        name = "Developers",
        members = mutableListOf("Ana", "Luis")
    )

    team.members.add("Marta")

    println(team.members)
}
```

Salida:

```text
[Ana, Luis, Marta]
```

No podemos sustituir directamente la lista:

```kotlin
// Error de compilación
// team.members = mutableListOf()
```

Pero sí podemos modificar su contenido porque `MutableList` permite realizar modificaciones.

Por este motivo, debemos prestar atención a las referencias mutables cuando diseñamos data classes.

En general, cuando los datos representan valores, suele ser conveniente favorecer propiedades `val` y evitar compartir innecesariamente objetos mutables.

## 8. Data classes frente a clases convencionales

Las data classes y las clases convencionales tienen finalidades diferentes.

Una clase convencional permite definir cualquier tipo de comportamiento y estructura.

Una data class está especialmente pensada para representar datos y proporciona automáticamente determinadas operaciones.

Veamos una comparación:

| Característica | Clase convencional | Data class |
|---|---|---|
| Declaración | `class` | `data class` |
| Propiedades | Sí | Sí |
| Métodos propios | Sí | Sí |
| `toString()` automático con propiedades | No | Sí |
| `equals()` estructural automático | No | Sí |
| `hashCode()` basado en propiedades | No | Sí |
| `componentN()` automático | No | Sí |
| `copy()` automático | No | Sí |
| Herencia de clases | Puede ser `open` | No puede ser `open` ni `abstract` |

Debemos recordar que una data class sigue siendo una clase.

Puede tener:

- Propiedades.
- Métodos.
- Bloques `init`.
- Constructores secundarios.
- Implementación de interfaces.

Por ejemplo:

```kotlin
data class Product(
    val name: String,
    val price: Double
) {
    fun calculatePriceWithTax(tax: Double): Double {
        return price * (1 + tax)
    }
}
```

No estamos limitados a almacenar datos: también podemos incorporar comportamientos relacionados con ellos.

Sin embargo, su finalidad principal debe seguir siendo representar información.

## 9. Comparación con Java

En Java existen diferentes alternativas para representar clases destinadas principalmente a almacenar datos.

Podemos utilizar clases convencionales, clases con métodos generados mediante herramientas o, desde Java 16, los `record`.

### 9.1. Implementación mediante una clase convencional

En Java, una clase convencional necesita implementar manualmente los métodos correspondientes si queremos disponer de igualdad estructural, una representación textual y un código hash basado en sus propiedades.

```java
import java.util.Objects;

public class Person {
    private final String name;
    private final int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (!(other instanceof Person person)) {
            return false;
        }

        return age == person.age
                && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
```

En esta implementación hemos tenido que escribir bastante código para una clase que únicamente representa una persona.

En Kotlin, podemos obtener un comportamiento equivalente con:

```kotlin
data class Person(
    val name: String,
    val age: Int
)
```

Esta es una de las ventajas más evidentes de las data classes.

### 9.2. Records en Java

Java incorpora los `record`, que permiten declarar de forma concisa clases destinadas principalmente a representar datos.

Por ejemplo:

```java
public record Person(
    String name,
    int age
) {
}
```

El compilador genera automáticamente:

- Constructor canónico.
- Métodos de acceso a los componentes.
- `equals()`.
- `hashCode()`.
- `toString()`.

En Kotlin podemos obtener una funcionalidad similar mediante:

```kotlin
data class Person(
    val name: String,
    val age: Int
)
```

### 9.3. Diferencias entre data classes y records

Aunque tienen una finalidad parecida, existen diferencias importantes.

| Característica | Kotlin `data class` | Java `record` |
|---|---|---|
| Finalidad | Representar datos. | Representar datos. |
| Propiedades principales | Parámetros `val` o `var`. | Componentes del record. |
| Mutabilidad | Puede utilizar `var`. | Los componentes son finales. |
| Constructor | Puede tener constructor primario y secundarios. | Tiene constructor canónico y puede declarar constructores adicionales. |
| `equals()` | Generado automáticamente. | Generado automáticamente. |
| `hashCode()` | Generado automáticamente. | Generado automáticamente. |
| `toString()` | Generado automáticamente. | Generado automáticamente. |
| Copia mediante `copy()` | Sí. | No existe un método equivalente generado automáticamente. |
| Desestructuración | Sí, mediante `componentN()`. | No dispone de una característica equivalente integrada en el lenguaje. |
| Herencia de clases | No puede heredar de otras clases. | No puede heredar de otras clases. |
| Interfaces | Puede implementar interfaces. | Puede implementar interfaces. |

Una diferencia especialmente importante es que los componentes de un `record` son finales, mientras que una data class puede utilizar propiedades `var`.

Además, Kotlin proporciona `copy()` y la desestructuración de forma integrada.

Por tanto, aunque ambos mecanismos resuelven problemas similares, no son exactamente equivalentes.

---

## 10. Ejemplos prácticos

Vamos a reunir las características estudiadas en algunos ejemplos.

### 10.1. Representar productos

```kotlin
data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val stock: Int
)

fun main() {
    val firstProduct = Product(
        id = 1,
        name = "Teclado",
        price = 49.99,
        stock = 20
    )

    val secondProduct = firstProduct.copy(
        price = 44.99,
        stock = 15
    )

    println("Producto original: $firstProduct")
    println("Producto actualizado: $secondProduct")
}
```

Salida:

```text
Producto original: Product(id=1, name=Teclado, price=49.99, stock=20)
Producto actualizado: Product(id=1, name=Teclado, price=44.99, stock=15)
```

### 10.2. Eliminar elementos duplicados

Las data classes implementan automáticamente `equals()` y `hashCode()`, por lo que podemos utilizarlas con colecciones que eliminan duplicados.

```kotlin
data class Person(
    val name: String,
    val age: Int
)

fun main() {
    val people = setOf(
        Person("Ana", 25),
        Person("Luis", 30),
        Person("Ana", 25),
        Person("Marta", 22)
    )

    for (person in people) {
        println(person)
    }
}
```

Salida:

```text
Person(name=Ana, age=25)
Person(name=Luis, age=30)
Person(name=Marta, age=22)
```

El conjunto `Set` no almacena dos elementos que considera iguales.

Como las data classes generan automáticamente `equals()` y `hashCode()`, no necesitamos implementar manualmente estos métodos para conseguir este comportamiento.

### 10.3. Desestructurar una lista de objetos

Podemos combinar data classes, colecciones y desestructuración:

```kotlin
data class Product(
    val name: String,
    val price: Double
)

fun main() {
    val products = listOf(
        Product("Teclado", 49.99),
        Product("Ratón", 19.99),
        Product("Monitor", 199.99)
    )

    for ((name, price) in products) {
        println("$name: $price euros")
    }
}
```

Salida:

```text
Teclado: 49.99 euros
Ratón: 19.99 euros
Monitor: 199.99 euros
```

En cada iteración, Kotlin desestructura automáticamente el objeto `Product` en sus dos propiedades.

---

## 11. Resumen

Las data classes son clases diseñadas principalmente para representar y almacenar datos.

Sus características principales son:

- Se declaran mediante `data class`.
- Necesitan un constructor primario con al menos una propiedad.
- Todos los parámetros del constructor primario deben declararse como `val` o `var`.
- Pueden tener propiedades y métodos adicionales.
- No pueden ser `abstract`, `open`, `sealed` ni `inner`.

Kotlin genera automáticamente los siguientes métodos:

- `toString()`: representación textual del objeto.
- `equals()`: comparación estructural.
- `hashCode()`: código hash coherente con la igualdad.
- `componentN()`: funciones que permiten desestructurar el objeto.
- `copy()`: creación de una nueva instancia a partir de otra.

También hemos aprendido que:

- La desestructuración respeta el orden de las propiedades del constructor primario.
- `copy()` permite modificar determinadas propiedades sin alterar directamente el objeto original.
- `copy()` realiza una copia superficial, no una copia profunda.
- Las propiedades adicionales del cuerpo de la clase no participan en los métodos generados automáticamente.
- Las propiedades `val` impiden reasignar la referencia, pero no garantizan que el objeto referenciado sea inmutable.
- Los `record` de Java tienen una finalidad parecida, aunque presentan diferencias respecto a las data classes.

Las data classes son especialmente útiles para representar entidades de datos, resultados, configuraciones, elementos de colecciones y objetos que necesitamos comparar o copiar.

Su principal ventaja es que nos permiten evitar código repetitivo y centrarnos en la información que realmente queremos representar.