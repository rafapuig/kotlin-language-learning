# Kotlin: Introducción al lenguaje

## 1. ¿Qué es Kotlin?

Kotlin es un lenguaje de programación moderno, de tipado estático y propósito general, desarrollado por JetBrains.

Está diseñado para ejecutarse principalmente sobre la máquina virtual de Java (JVM), aunque también permite generar código nativo y código JavaScript.

Una de sus características más importantes es su interoperabilidad con Java. Esto significa que ambos lenguajes pueden convivir dentro de un mismo proyecto y utilizar sus clases y bibliotecas mutuamente.

Kotlin ha adquirido una especial relevancia en el desarrollo de aplicaciones Android, donde Google lo reconoce como uno de los lenguajes principales para esta plataforma.

## 2. Ventajas de Kotlin respecto a Java

Aunque Java es un lenguaje consolidado, con una enorme comunidad y un ecosistema de bibliotecas muy amplio, Kotlin incorpora características que permiten desarrollar aplicaciones de forma más concisa, segura y expresiva.

### 2.1. Menos código y mayor legibilidad

Kotlin permite expresar muchas operaciones utilizando menos código que Java.

El lenguaje incorpora mecanismos que reducen la necesidad de escribir código repetitivo (*boilerplate*), como la inferencia de tipos, las propiedades, las expresiones y las clases de datos.

Por ejemplo, en Java podemos necesitar una clase completa para almacenar información:

```java
public class Student {
    private final String name;
    private final int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
```

En Kotlin podemos conseguir un resultado equivalente mediante una clase de datos:

```kotlin
data class Student(
    val name: String,
    val age: Int
)
```

Kotlin genera automáticamente métodos como `equals()`, `hashCode()`, `toString()` y `copy()`, además de los componentes necesarios para la desestructuración.

### 2.2. Seguridad frente a valores nulos

Una de las características más destacadas de Kotlin es su sistema de tipos, que diferencia explícitamente entre variables que pueden contener valores nulos y variables que no pueden hacerlo.

En Java, cualquier variable que almacene una referencia puede contener `null`, lo que puede provocar errores como `NullPointerException`.

En Kotlin, los tipos no admiten valores nulos por defecto:

```kotlin
var name: String = "Ana"
```

La siguiente asignación no está permitida:

```kotlin
name = null
```

Si necesitamos que una variable pueda contener `null`, debemos indicarlo explícitamente utilizando el operador `?`:

```kotlin
var name: String? = null
```

El compilador obliga a tener en cuenta esta posibilidad antes de utilizar el valor, reduciendo considerablemente los errores relacionados con referencias nulas.

### 2.3. Inferencia de tipos

Kotlin puede deducir automáticamente el tipo de una variable a partir del valor con el que se inicializa.

```kotlin
val age = 20
val name = "Laura"
val average = 8.5
```

El compilador deduce que las variables son de tipo `Int`, `String` y `Double`, respectivamente.

No es necesario escribir explícitamente sus tipos, aunque podemos hacerlo cuando queramos:

```kotlin
val age: Int = 20
```

Esto permite escribir código más conciso sin renunciar al tipado estático.

### 2.4. Inmutabilidad y seguridad

Kotlin diferencia entre variables cuyo valor puede modificarse y variables cuyo valor no puede reasignarse.

Para declarar una variable utilizamos:

- `val`: declara una referencia de solo lectura, que no puede reasignarse.
- `var`: declara una variable cuyo valor puede modificarse.

```kotlin
val name = "Carlos"
var age = 25

age = 26
```

La utilización de `val` siempre que sea posible favorece la inmutabilidad y ayuda a evitar modificaciones accidentales del estado del programa.

### 2.5. Programación funcional

Kotlin incorpora características propias de la programación funcional que facilitan trabajar con colecciones y transformar datos.

Entre ellas encontramos:

- Funciones como valores.
- Expresiones lambda.
- Funciones de orden superior.
- Funciones de extensión.
- Operaciones funcionales sobre colecciones.

Por ejemplo, podemos obtener una nueva lista con los números pares de otra lista:

```kotlin
val numbers = listOf(1, 2, 3, 4, 5, 6)

val evenNumbers = numbers.filter { it % 2 == 0 }
```

El resultado será una lista que contiene los valores `2`, `4` y `6`.

### 2.6. Corrutinas y programación asíncrona

Kotlin dispone de soporte para programación asíncrona mediante corrutinas, una solución que permite realizar operaciones que pueden consumir tiempo sin bloquear innecesariamente los hilos de ejecución.

Las corrutinas facilitan tareas como:

- Realizar peticiones a servicios web.
- Acceder a bases de datos.
- Leer y escribir archivos.
- Ejecutar operaciones en segundo plano.

Aunque Java también dispone de mecanismos para trabajar de forma asíncrona, como los hilos, los ejecutores y `CompletableFuture`, las corrutinas proporcionan una abstracción especialmente cómoda para este tipo de operaciones.

### 2.7. Interoperabilidad con Java

Kotlin es completamente interoperable con Java.

Esto significa que podemos utilizar desde Kotlin clases y bibliotecas desarrolladas en Java y, del mismo modo, utilizar desde Java clases desarrolladas en Kotlin.

Esta característica resulta especialmente importante en Android, donde existen numerosos proyectos que utilizan bibliotecas y componentes escritos originalmente en Java.

Por tanto, adoptar Kotlin no obliga a reescribir todo el código Java de una aplicación.

## 3. Kotlin y Java: comparación

| Característica | Java | Kotlin |
|---|---|---|
| Tipado | Estático | Estático |
| Inferencia de tipos | Limitada mediante `var` | Integrada en el lenguaje |
| Valores nulos | Admitidos en referencias | Control explícito mediante tipos anulables |
| Inmutabilidad | `final` | `val` |
| Clases de datos | Requieren código adicional o herramientas | `data class` |
| Funciones lambda | Sí | Sí |
| Funciones de extensión | No nativas | Sí |
| Corrutinas | No nativas | Soporte mediante bibliotecas |
| Interoperabilidad | Con Kotlin | Con Java |
| Ejecución en JVM | Sí | Sí |

## 4. ¿Por qué aprender Kotlin?

Kotlin permite aprovechar el ecosistema Java y, al mismo tiempo, utilizar un lenguaje con características modernas que facilitan el desarrollo de aplicaciones.

Su importancia es especialmente evidente en Android, donde se ha convertido en una tecnología fundamental.

Además, aprender Kotlin permite conocer conceptos importantes de programación, como la inmutabilidad, las expresiones lambda, las funciones de orden superior y la programación asíncrona.

En definitiva, Kotlin ofrece una sintaxis más concisa, mecanismos adicionales de seguridad y herramientas que facilitan la escritura y el mantenimiento del código, sin renunciar a las ventajas del ecosistema Java.