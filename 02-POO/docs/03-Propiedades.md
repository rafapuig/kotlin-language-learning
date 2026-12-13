# Propiedades en Kotlin

## 1. Introducción a las propiedades

En programación orientada a objetos, los objetos tienen un estado que viene determinado por los datos que almacenan.

En Java, tradicionalmente representamos estos datos mediante atributos o campos (`fields`). Para controlar su acceso, normalmente los declaramos como `private` y proporcionamos métodos getters y setters.

Kotlin introduce el concepto de **propiedad (`property`)**, que permite representar datos asociados a una clase de una forma más concisa y expresiva.

Una propiedad no es simplemente un campo con otro nombre. Es una característica del lenguaje que puede proporcionar acceso a un valor almacenado, calcularlo dinámicamente o controlar cómo se consulta y modifica.

Por ejemplo, en Java podríamos escribir:

```java
public class Person {

    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
```

En Kotlin podemos expresar la misma idea de una forma mucho más sencilla:

```kotlin
class Person {
    var name: String = ""
    var age: Int = 0
}
```

Las propiedades `name` y `age` permiten almacenar información de cada objeto y proporcionan automáticamente los mecanismos necesarios para consultar y modificar sus valores.

Podemos utilizarlas directamente:

```kotlin
fun main() {
    val person = Person()

    person.name = "Ana"
    person.age = 25

    println(person.name)
    println(person.age)
}
```

En Kotlin, por tanto, trabajamos directamente con propiedades, sin necesidad de invocar explícitamente métodos como `getName()` o `setName()`.

## 2. Declaración de propiedades

Las propiedades se pueden declarar dentro del cuerpo de una clase mediante las palabras reservadas `val` o `var`.

La sintaxis básica es:

```kotlin
class ClassName {
    val propertyName: Type = initialValue
    var anotherProperty: Type = initialValue
}
```

Por ejemplo:

```kotlin
class Person {
    val id: Int = 1001
    var name: String = "Ana"
    var age: Int = 25
}
```

En este ejemplo, la clase `Person` define tres propiedades:

- `id` es una propiedad de solo lectura.
- `name` es una propiedad mutable.
- `age` es una propiedad mutable.

### 2.1. Propiedades `val` y `var`

La diferencia entre `val` y `var` es la misma que hemos estudiado al trabajar con variables:

- `val` declara una propiedad de solo lectura.
- `var` declara una propiedad mutable.

Por ejemplo:

```kotlin
class Person {
    val id: Int = 1001
    var name: String = "Ana"
}
```

Podemos consultar ambas propiedades:

```kotlin
val person = Person()

println(person.id)
println(person.name)
```

Sin embargo, solamente podemos modificar `name`:

```kotlin
person.name = "Laura"
```

La siguiente asignación produciría un error de compilación:

```kotlin
person.id = 2002
```

Una propiedad declarada con `val` no permite reasignar su valor después de su inicialización.

Es importante recordar que `val` no implica necesariamente que el objeto referenciado sea inmutable. Si una propiedad contiene una referencia a un objeto mutable, podremos modificar el estado de ese objeto aunque no podamos sustituir la referencia.

### 2.2. Inferencia de tipos

Al igual que ocurre con las variables locales, Kotlin puede inferir el tipo de una propiedad a partir de su valor inicial.

Por ejemplo:

```kotlin
class Person {
    val id = 1001
    var name = "Ana"
    var age = 25
}
```

El compilador deduce los siguientes tipos:

- `id`: `Int`.
- `name`: `String`.
- `age`: `Int`.

También podemos declarar los tipos explícitamente:

```kotlin
class Person {
    val id: Int = 1001
    var name: String = "Ana"
    var age: Int = 25
}
```

Ambas formas son válidas.

### 2.3. Inicialización de propiedades

Las propiedades de una clase deben quedar inicializadas antes de que pueda utilizarse el objeto.

Una posibilidad es proporcionar un valor inicial directamente en su declaración:

```kotlin
class Person {
    var name: String = "Desconocido"
    var age: Int = 0
}
```

También podemos utilizar inicializadores que calculen el valor:

```kotlin
class Circle {
    val radius: Double = 5.0
    val area: Double = Math.PI * radius * radius
}
```

En este ejemplo, `area` se inicializa utilizando el valor de `radius`.

Hay que tener en cuenta que esta inicialización se realiza cuando se crea el objeto. Si posteriormente modificamos `radius`, el valor almacenado en `area` no se actualizará automáticamente.

Más adelante veremos otras formas de inicializar propiedades, incluyendo la inicialización tardía y la inicialización perezosa.

## 3. Propiedades frente a campos y métodos de acceso en Java

Para comprender bien el modelo de propiedades de Kotlin, debemos distinguir entre tres conceptos:

- **Campo (`field`):** espacio de almacenamiento asociado a una clase o a un objeto.
- **Getter:** método que permite consultar un valor.
- **Setter:** método que permite modificar un valor.

En Java, estos elementos suelen aparecer separados:

```java
public class Product {

    private String name;
    private double price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
```

En Kotlin, una propiedad agrupa conceptualmente el acceso a un valor y sus posibles mecanismos de lectura y escritura.

```kotlin
class Product {
    var name: String = ""
    var price: Double = 0.0
}
```

Aunque escribimos `product.name`, el acceso a una propiedad está gestionado por sus accesores.

Esto es importante porque una propiedad puede tener un comportamiento mucho más complejo que el de un simple campo.

### 3.1. Las propiedades y la JVM

En la JVM, las propiedades Kotlin suelen traducirse en campos y métodos de acceso.

Por ejemplo:

```kotlin
class Product {
    var name: String = ""
}
```

De forma simplificada, su representación en Java sería similar a:

```java
public final class Product {

    private String name = "";

    public final String getName() {
        return name;
    }

    public final void setName(String name) {
        this.name = name;
    }
}
```

Por tanto, una propiedad Kotlin no implica necesariamente que exista un campo público directamente accesible.

El lenguaje proporciona una sintaxis propia para trabajar con propiedades, mientras que la interoperabilidad con Java se basa habitualmente en métodos de acceso generados para la JVM.

## 4. Getters y setters

Toda propiedad Kotlin dispone de uno o dos accesores, dependiendo de si es de solo lectura o mutable.

Los accesores son:

- **Getter:** permite obtener el valor de una propiedad.
- **Setter:** permite asignar un nuevo valor a una propiedad mutable.

### 4.1. Getter automático

Las propiedades declaradas con `val` o `var` disponen automáticamente de un getter.

Por ejemplo:

```kotlin
class Person {
    val name: String = "Ana"
}
```

Cuando escribimos:

```kotlin
val person = Person()

println(person.name)
```

Kotlin utiliza el getter de la propiedad para obtener su valor.

No necesitamos escribir explícitamente:

```kotlin
person.getName()
```

De hecho, esa no es la sintaxis habitual de acceso a una propiedad Kotlin.

### 4.2. Setter automático

Las propiedades declaradas con `var` disponen también de un setter.

Por ejemplo:

```kotlin
class Person {
    var name: String = "Ana"
}
```

Podemos modificar su valor mediante una asignación:

```kotlin
val person = Person()

person.name = "Laura"
```

Esta operación utiliza el setter generado automáticamente por Kotlin.

En cambio, una propiedad declarada con `val` no dispone de setter.

### 4.3. Diferencias con Java

| Operación | Java | Kotlin |
|---|---|---|
| Consultar el nombre | `person.getName()` | `person.name` |
| Modificar el nombre | `person.setName("Ana")` | `person.name = "Ana"` |
| Getter | Método explícito o generado por herramientas | Accesor de la propiedad |
| Setter | Método explícito o generado por herramientas | Accesor automático si es `var` |

La sintaxis de Kotlin permite trabajar con las propiedades de forma más natural, manteniendo la posibilidad de controlar cómo se realizan las operaciones de lectura y escritura.

## 5. Getters y setters personalizados

Aunque Kotlin proporciona accesores automáticos, también podemos definir nuestros propios getters y setters.

Esto permite controlar qué sucede cuando se consulta o modifica una propiedad.

### 5.1. Getter personalizado

Podemos definir un getter mediante la palabra reservada `get`.

Por ejemplo:

```kotlin
class Person {
    var firstName: String = "Ana"
    var lastName: String = "García"

    val fullName: String
        get() = "$firstName $lastName"
}
```

La propiedad `fullName` no almacena directamente un nombre completo. Su getter construye el resultado cada vez que se consulta.

```kotlin
fun main() {
    val person = Person()

    println(person.fullName)

    person.firstName = "Laura"

    println(person.fullName)
}
```

La salida será:

```text
Ana García
Laura García
```

El getter utiliza los valores actuales de `firstName` y `lastName`.

Por tanto, `fullName` refleja automáticamente los cambios realizados en esas propiedades.

### 5.2. Setter personalizado

Podemos definir un setter mediante la palabra reservada `set`.

El setter recibe el nuevo valor a través del parámetro especial `value`.

Por ejemplo:

```kotlin
class Person {
    var age: Int = 0
        set(value) {
            if (value >= 0) {
                field = value
            }
        }
}
```

En este caso, el setter comprueba que la edad no sea negativa antes de modificar la propiedad.

Podemos utilizarlo de la forma habitual:

```kotlin
fun main() {
    val person = Person()

    person.age = 25
    println(person.age)

    person.age = -10
    println(person.age)
}
```

La salida será:

```text
25
25
```

Cuando intentamos asignar un valor negativo, el setter no modifica la propiedad.

### 5.3. Uso de `value`

Dentro de un setter personalizado, `value` representa el valor que se está intentando asignar a la propiedad.

Por ejemplo:

```kotlin
class Product {
    var price: Double = 0.0
        set(value) {
            if (value >= 0.0) {
                field = value
            }
        }
}
```

Cuando ejecutamos:

```kotlin
product.price = 19.95
```

El valor `19.95` estará disponible dentro del setter mediante `value`.

### 5.4. Validación y transformación de valores

Los setters personalizados no tienen por qué limitarse a aceptar o rechazar valores. También pueden transformarlos antes de almacenarlos.

Por ejemplo:

```kotlin
class Person {
    var name: String = ""
        set(value) {
            field = value.trim()
        }
}
```

En este caso, eliminamos los espacios en blanco al principio y al final del nombre antes de almacenarlo.

Si hacemos:

```kotlin
val person = Person()

person.name = "  Ana García  "

println(person.name)
```

Obtendremos:

```text
Ana García
```

Los setters personalizados permiten establecer reglas para mantener la consistencia del estado de los objetos.

## 6. Backing fields

Cuando una propiedad necesita almacenar un valor, Kotlin puede generar un campo de respaldo denominado **backing field**.

Dentro de los accesores personalizados podemos acceder a ese campo mediante el identificador especial `field`.

Por ejemplo:

```kotlin
class Person {
    var age: Int = 0
        set(value) {
            if (value >= 0) {
                field = value
            }
        }
}
```

Aquí:

- `age` es la propiedad.
- `field` representa el campo de respaldo utilizado para almacenar su valor.

### 6.1. ¿Por qué necesitamos `field`?

Dentro de un getter o setter personalizado, no debemos utilizar directamente el nombre de la propiedad para acceder a su almacenamiento.

Por ejemplo, esta implementación sería incorrecta:

```kotlin
class Person {
    var age: Int = 0
        set(value) {
            if (value >= 0) {
                age = value
            }
        }
}
```

La asignación `age = value` vuelve a invocar el setter, provocando una llamada recursiva.

Para acceder directamente al valor almacenado debemos utilizar `field`:

```kotlin
field = value
```

De forma similar, en un getter podemos utilizar:

```kotlin
get() = field
```

### 6.2. Backing fields y propiedades sin almacenamiento

No todas las propiedades necesitan un campo de respaldo.

Por ejemplo:

```kotlin
class Rectangle {
    var width: Double = 10.0
    var height: Double = 5.0

    val area: Double
        get() = width * height
}
```

La propiedad `area` no necesita almacenar ningún valor. Su getter calcula el resultado utilizando las otras propiedades.

Por tanto, no necesita un backing field.

En cambio, `width` y `height` sí necesitan almacenar sus respectivos valores.

## 7. Propiedades almacenadas, calculadas y valores en caché

Una cuestión importante al trabajar con propiedades es determinar si necesitamos almacenar un valor, calcularlo cada vez que se consulta o conservar el resultado de un cálculo para reutilizarlo.

Estas estrategias tienen comportamientos diferentes.

### 7.1. Propiedades almacenadas

Una propiedad almacenada conserva un valor asociado al objeto.

Por ejemplo:

```kotlin
class Rectangle {
    var width: Double = 10.0
    var height: Double = 5.0

    var area: Double = width * height
}
```

Cuando se crea un objeto `Rectangle`, la propiedad `area` se inicializa utilizando los valores actuales de `width` y `height`.

Sin embargo, si posteriormente modificamos alguna de esas propiedades, `area` no se actualiza automáticamente.

```kotlin
fun main() {
    val rectangle = Rectangle()

    println(rectangle.area)

    rectangle.width = 20.0

    println(rectangle.area)
}
```

La salida será:

```text
50.0
50.0
```

El valor de `area` se calculó durante la inicialización del objeto y permanece almacenado hasta que se modifica explícitamente.

### 7.2. Propiedades calculadas

Una propiedad calculada obtiene su valor mediante un getter personalizado.

No necesita almacenar el resultado del cálculo.

Por ejemplo:

```kotlin
class Rectangle {
    var width: Double = 10.0
    var height: Double = 5.0

    val area: Double
        get() = width * height
}
```

Ahora, cada vez que consultamos `area`, se ejecuta su getter y se calcula el resultado utilizando los valores actuales de `width` y `height`.

```kotlin
fun main() {
    val rectangle = Rectangle()

    println(rectangle.area)

    rectangle.width = 20.0

    println(rectangle.area)
}
```

La salida será:

```text
50.0
100.0
```

La propiedad siempre refleja los valores actuales de las dimensiones del rectángulo.

Es importante entender que el getter se ejecuta cada vez que se consulta la propiedad.

### 7.3. Propiedades calculadas con almacenamiento en caché

En determinadas situaciones, calcular un valor puede resultar costoso y no queremos repetir el cálculo cada vez que consultamos una propiedad.

En esos casos podemos almacenar el resultado para reutilizarlo posteriormente.

Una posibilidad es utilizar `lazy`, que estudiaremos más adelante:

```kotlin
class Rectangle {
    var width: Double = 10.0
    var height: Double = 5.0

    val area: Double by lazy {
        width * height
    }
}
```

La primera vez que se consulta `area`, se ejecuta el bloque de inicialización y se almacena el resultado.

Las siguientes consultas devuelven el valor almacenado sin volver a ejecutar el cálculo.

Sin embargo, debemos tener cuidado: si modificamos `width` o `height` después de calcular `area`, el resultado almacenado no se actualizará automáticamente.

### 7.4. Comparación de las estrategias

| Característica | Propiedad almacenada | Propiedad calculada | Propiedad con `lazy` |
|---|---|---|---|
| Almacena el resultado | Sí | No | Sí |
| Cuándo se calcula | Durante su inicialización | En cada acceso | En el primer acceso |
| Repite el cálculo | No | Sí | No |
| Refleja cambios en los datos de origen | No automáticamente | Sí | No automáticamente |
| Necesita getter personalizado | No necesariamente | Sí | No, utiliza un delegado |

### 7.5. ¿Cuándo utilizar cada estrategia?

**Propiedad almacenada**

Cuando necesitamos conservar un dato cuyo valor puede modificarse independientemente de otros datos.

Por ejemplo, el nombre de una persona o el precio de un producto.

**Propiedad calculada**

Cuando el valor depende de otras propiedades y queremos que siempre refleje sus valores actuales.

Por ejemplo, el área de un rectángulo calculada a partir de su anchura y altura.

**Propiedad con almacenamiento en caché**

Cuando el cálculo es costoso y podemos reutilizar su resultado sin necesidad de volver a calcularlo.

Por ejemplo, la carga y el procesamiento de determinados datos que no cambian durante la vida del objeto.

Es importante recordar que una caché no se actualiza automáticamente cuando cambian los datos de los que depende. Si necesitamos mantenerla sincronizada, tendremos que implementar un mecanismo de invalidación o actualización.

## 8. Backing properties

Una backing property es una propiedad privada que permite almacenar un valor y controlar cómo se expone mediante otra propiedad pública.

Esta técnica resulta especialmente útil cuando queremos permitir que otros objetos consulten una propiedad, pero restringir quién puede modificarla.

Por ejemplo:

```kotlin
class BankAccount {
    private var _balance: Double = 0.0

    val balance: Double
        get() = _balance

    fun deposit(amount: Double) {
        if (amount > 0) {
            _balance += amount
        }
    }

    fun withdraw(amount: Double) {
        if (amount > 0 && amount <= _balance) {
            _balance -= amount
        }
    }
}
```

En este ejemplo:

- `_balance` es la propiedad privada que almacena el saldo.
- `balance` es la propiedad pública que permite consultar el saldo.
- Las operaciones de ingreso y retirada son las únicas que modifican el saldo.

Desde fuera de la clase podemos consultar el saldo:

```kotlin
val account = BankAccount()

account.deposit(100.0)

println(account.balance)
```

Pero no podemos modificarlo directamente:

```kotlin
account.balance = 500.0
```

Esta asignación produce un error de compilación porque `balance` es una propiedad de solo lectura.

La convención habitual consiste en utilizar el mismo nombre que la propiedad pública, precedido de un guion bajo, para la propiedad privada.

### 8.1. Backing properties y encapsulación

Las backing properties permiten separar la forma en que se almacena un dato de la forma en que se ofrece al exterior.

Esto resulta especialmente útil para:

- Proteger el estado interno de los objetos.
- Restringir las operaciones de escritura.
- Controlar cuándo se modifican determinados valores.
- Exponer propiedades de solo lectura cuyo contenido puede cambiar internamente.

También permiten evitar que los consumidores de una clase puedan modificar directamente sus datos internos.

## 9. Inicialización tardía con `lateinit`

Normalmente, todas las propiedades de una clase deben estar inicializadas antes de que termine la construcción del objeto.

Sin embargo, hay situaciones en las que no conocemos el valor inicial de una propiedad en el momento de crear el objeto, pero sabemos que será inicializada antes de utilizarla.

Para estos casos Kotlin proporciona el modificador `lateinit`.

Por ejemplo:

```kotlin
class User {
    lateinit var name: String
}
```

La propiedad `name` no se inicializa en su declaración. Podemos asignarle un valor posteriormente:

```kotlin
fun main() {
    val user = User()

    user.name = "Ana"

    println(user.name)
}
```

### 9.1. Restricciones de `lateinit`

El modificador `lateinit` tiene algunas limitaciones:

- Solamente puede utilizarse con propiedades declaradas mediante `var`.
- No puede utilizarse con tipos primitivos JVM como `Int`, `Double` o `Boolean`.
- No puede utilizarse con tipos nullable.
- La propiedad debe inicializarse antes de acceder a ella.

Por ejemplo, estas declaraciones no son válidas:

```kotlin
lateinit var age: Int
lateinit var name: String?
lateinit val address: String
```

### 9.2. Acceso antes de la inicialización

Si intentamos acceder a una propiedad `lateinit` antes de asignarle un valor, se producirá una excepción `UninitializedPropertyAccessException`.

```kotlin
class User {
    lateinit var name: String
}

fun main() {
    val user = User()

    println(user.name)
}
```

El programa fallará porque `name` todavía no ha sido inicializada.

### 9.3. Comprobar si una propiedad está inicializada

Podemos comprobar si una propiedad `lateinit` ha recibido un valor utilizando `isInitialized`:

```kotlin
class User {
    lateinit var name: String

    fun printName() {
        if (::name.isInitialized) {
            println(name)
        } else {
            println("El nombre todavía no está inicializado.")
        }
    }
}
```

La expresión `::name` obtiene una referencia a la propiedad y permite consultar su estado de inicialización.

### 9.4. Diferencias entre `lateinit` y las propiedades nullable

Podríamos pensar que una propiedad nullable resuelve el mismo problema:

```kotlin
class User {
    var name: String? = null
}
```

Sin embargo, existe una diferencia importante.

Con `lateinit`, la propiedad representa un valor que todavía no ha sido inicializado, pero que se espera que exista antes de utilizarlo.

Con una propiedad nullable, el valor puede ser realmente `null` durante toda la vida del objeto.

Por tanto, no son mecanismos equivalentes.

## 10. Inicialización perezosa con `by lazy`

Kotlin permite retrasar la inicialización de una propiedad hasta el momento en que se consulta por primera vez.

Este mecanismo se denomina **inicialización perezosa** y se implementa mediante el delegado `lazy`.

Por ejemplo:

```kotlin
class DataManager {
    val data: List<String> by lazy {
        println("Cargando datos...")

        listOf("Ana", "Luis", "Marta")
    }
}
```

El bloque asociado a `lazy` no se ejecuta cuando creamos el objeto `DataManager`, sino cuando consultamos por primera vez la propiedad `data`.

```kotlin
fun main() {
    val manager = DataManager()

    println("Objeto creado.")

    println(manager.data)
    println(manager.data)
}
```

La salida será:

```text
Objeto creado.
Cargando datos...
[Ana, Luis, Marta]
[Ana, Luis, Marta]
```

Observamos que:

1. La creación del objeto no ejecuta el bloque `lazy`.
2. El primer acceso a `data` ejecuta el bloque de inicialización.
3. El resultado se almacena.
4. Los accesos posteriores reutilizan el resultado almacenado.

### 10.1. Características de `lazy`

Las propiedades inicializadas mediante `lazy` tienen las siguientes características:

- Se declaran normalmente con `val`.
- El valor se calcula en el primer acceso.
- El resultado se almacena para posteriores accesos.
- El bloque de inicialización se ejecuta una sola vez si la inicialización termina correctamente.
- Por defecto, su inicialización es segura frente a accesos concurrentes mediante sincronización.

### 10.2. Diferencias entre `lateinit` y `lazy`

Aunque ambos mecanismos permiten retrasar la inicialización de una propiedad, su funcionamiento es diferente.

| Característica | `lateinit` | `lazy` |
|---|---|---|
| Declaración | `var` | Normalmente `val` |
| Inicialización | Se realiza mediante una asignación posterior. | Se realiza automáticamente al primer acceso. |
| Tipo de propiedad | Tipos no nullable compatibles. | Puede utilizar distintos tipos. |
| Requiere asignación explícita | Sí | No |
| Almacena el valor | Sí | Sí |
| Se inicializa automáticamente | No | Sí |

Utilizaremos `lateinit` cuando necesitamos asignar un valor posteriormente y `lazy` cuando queremos retrasar un cálculo o una inicialización hasta el primer acceso.

---

## 11. Interoperabilidad de las propiedades Kotlin con Java

Kotlin está diseñado para interoperar con Java, por lo que las propiedades Kotlin pueden utilizarse desde código Java.

Para comprender esta interoperabilidad debemos recordar que las propiedades Kotlin suelen generar métodos de acceso en el bytecode de la JVM.

Por ejemplo:

```kotlin
class Person {
    var name: String = ""
    val age: Int = 0
}
```

Desde Java podremos acceder a esas propiedades mediante los métodos generados:

```java
Person person = new Person();

person.setName("Ana");

System.out.println(person.getName());
System.out.println(person.getAge());
```

En este caso:

- `name` genera un getter y un setter.
- `age` genera únicamente un getter.

### 11.1. Convenciones de nombres

Los nombres de los accesores generados siguen las convenciones habituales de Java.

Por ejemplo:

| Propiedad Kotlin | Accesor Java |
|---|---|
| `name` | `getName()` |
| `age` | `getAge()` |
| `active` | `isActive()` / `setActive()` |

Las propiedades booleanas cuyo nombre comienza por `is` siguen una convención especial.

Por ejemplo:

```kotlin
class User {
    var isActive: Boolean = true
}
```

Desde Java se generan los métodos:

```java
user.isActive();
user.setActive(false);
```

### 11.2. La anotación `@JvmField`

En determinados casos podemos utilizar `@JvmField` para exponer un campo directamente a Java, evitando que se generen los accesores habituales para esa propiedad.

Por ejemplo:

```kotlin
class Configuration {
    @JvmField
    val version: Int = 1
}
```

Desde Java podremos acceder directamente al campo:

```java
Configuration configuration = new Configuration();

System.out.println(configuration.version);
```

Esta anotación tiene restricciones y no debe utilizarse indiscriminadamente. La utilizaremos únicamente cuando necesitemos una forma concreta de interoperabilidad con Java.

---

## 12. Resumen

Las propiedades constituyen uno de los elementos más importantes de Kotlin y permiten trabajar con los datos de los objetos de una forma más expresiva que mediante los campos y métodos de acceso tradicionales de Java.

| Concepto | Descripción |
|---|---|
| Propiedad `val` | Propiedad de solo lectura. |
| Propiedad `var` | Propiedad mutable. |
| Getter | Accesor que permite consultar una propiedad. |
| Setter | Accesor que permite modificar una propiedad mutable. |
| Getter personalizado | Permite definir cómo se obtiene el valor de una propiedad. |
| Setter personalizado | Permite controlar cómo se modifica una propiedad. |
| `value` | Valor recibido por un setter personalizado. |
| `field` | Identificador que permite acceder al campo de respaldo. |
| Backing field | Campo de almacenamiento asociado a una propiedad. |
| Backing property | Propiedad auxiliar que permite controlar el acceso a un valor. |
| Propiedad calculada | Propiedad cuyo getter obtiene el valor mediante un cálculo. |
| `lateinit` | Permite retrasar la inicialización de determinadas propiedades. |
| `by lazy` | Permite inicializar una propiedad en su primer acceso y almacenar el resultado. |
| `@JvmField` | Permite exponer un campo directamente a Java en los casos compatibles. |

## 13. Ideas fundamentales

- Kotlin utiliza propiedades para representar datos asociados a los objetos.
- Las propiedades pueden ser de solo lectura (`val`) o mutables (`var`).
- Los getters y setters permiten controlar el acceso a las propiedades.
- Los accesores pueden ser automáticos o personalizados.
- `field` permite acceder al campo de respaldo desde un accesor personalizado.
- Una propiedad puede almacenar un valor o calcularlo cada vez que se consulta.
- Una propiedad con almacenamiento en caché conserva el resultado para reutilizarlo.
- `lateinit` permite inicializar determinadas propiedades posteriormente.
- `lazy` retrasa la inicialización hasta el primer acceso.
- Las propiedades Kotlin se traducen habitualmente en campos y métodos de acceso en la JVM, facilitando la interoperabilidad con Java.