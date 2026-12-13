# Introducción a la programación orientada a objetos

## 1. ¿Qué es la programación orientada a objetos?

La **programación orientada a objetos (POO)** es un paradigma de programación que organiza los programas en torno a objetos que representan entidades o conceptos de un determinado dominio.

Un objeto reúne en una misma unidad:

- **Datos**, que representan su estado.
- **Operaciones**, que permiten consultar o modificar ese estado y realizar determinadas acciones.

Por ejemplo, en una aplicación bancaria podemos identificar objetos que representan cuentas bancarias. Cada cuenta tiene información propia, como su titular y su saldo, y ofrece operaciones como ingresar dinero, retirar dinero o consultar el saldo.

En lugar de organizar el programa únicamente como una sucesión de instrucciones y funciones, la POO permite estructurarlo mediante objetos que colaboran entre sí.

## 2. Programación imperativa y programación orientada a objetos

En la programación imperativa, el programa se organiza principalmente como una secuencia de instrucciones que modifican los datos y controlan el flujo de ejecución.

Por ejemplo, podemos representar una cuenta bancaria mediante variables independientes:

```kotlin
var balance = 1000.0

fun deposit(amount: Double) {
    balance += amount
}

fun withdraw(amount: Double) {
    if (amount <= balance) {
        balance -= amount
    }
}
```

En este ejemplo, los datos y las operaciones se encuentran separados. La variable `balance` representa el saldo y las funciones permiten modificarlo.

En programación orientada a objetos, podemos agrupar los datos y las operaciones relacionadas dentro de un mismo objeto:

```kotlin
class BankAccount {
    var balance = 1000.0

    fun deposit(amount: Double) {
        balance += amount
    }

    fun withdraw(amount: Double) {
        if (amount <= balance) {
            balance -= amount
        }
    }
}
```

Ahora, el saldo y las operaciones que trabajan con él forman parte de una misma unidad: una cuenta bancaria.

Esta organización permite que cada objeto mantenga su propio estado y proporcione las operaciones necesarias para trabajar con él.

Ambos enfoques pueden utilizarse conjuntamente. La programación orientada a objetos no elimina la programación imperativa, sino que proporciona una forma diferente de organizar y estructurar los programas.

## 3. Clases y objetos

En POO es fundamental distinguir entre **clase** y **objeto**.

### 3.1. Clase

Una clase es una definición que describe las características y el comportamiento que tendrán los objetos creados a partir de ella.

Podemos entender una clase como una plantilla que establece:

- Qué datos tendrá cada objeto.
- Qué operaciones podrá realizar cada objeto.

Por ejemplo:

```kotlin
class Person {
    var name = ""
    var age = 0

    fun introduce() {
        println("Hola, me llamo $name y tengo $age años.")
    }
}
```

La clase `Person` define dos propiedades (`name` y `age`) y una función miembro (`introduce`).

Sin embargo, definir una clase no significa que ya exista un objeto de esa clase.

### 3.2. Objeto

Un objeto es una entidad concreta creada a partir de una clase.

Cada objeto dispone de sus propios datos y puede ejecutar las operaciones definidas por su clase.

En Kotlin podemos crear objetos de una clase utilizando su nombre:

```kotlin
val firstPerson = Person()
val secondPerson = Person()

firstPerson.name = "Ana"
firstPerson.age = 25

secondPerson.name = "Luis"
secondPerson.age = 30

firstPerson.introduce()
secondPerson.introduce()
```

Aunque ambos objetos se han creado a partir de la misma clase, cada uno mantiene sus propios valores.

La clase define cómo serán los objetos, mientras que cada objeto representa una instancia concreta de esa definición.

## 4. Estado y comportamiento de los objetos

Los objetos combinan dos conceptos fundamentales: **estado** y **comportamiento**.

### 4.1. Estado

El estado de un objeto está determinado por los valores de sus propiedades en un momento determinado.

Por ejemplo, una cuenta bancaria puede tener las siguientes propiedades:

- Titular.
- Número de cuenta.
- Saldo.

Dos objetos de la clase `BankAccount` pueden tener estados diferentes, aunque compartan la misma definición.

### 4.2. Comportamiento

El comportamiento de un objeto está formado por las operaciones que puede realizar.

Estas operaciones se implementan mediante funciones miembro, que permiten consultar o modificar el estado del objeto o realizar otras acciones.

Por ejemplo, una cuenta bancaria puede ofrecer las siguientes operaciones:

- Ingresar dinero.
- Retirar dinero.
- Consultar el saldo.

```kotlin
class BankAccount {
    var balance = 0.0

    fun deposit(amount: Double) {
        balance += amount
    }

    fun getBalance(): Double {
        return balance
    }
}
```

El comportamiento de un objeto está relacionado con su estado: las operaciones pueden utilizar los valores de sus propiedades y modificarlos.

## 5. Identidad de los objetos

Cada objeto es una instancia independiente, con una identidad propia.

Esto significa que dos objetos pueden tener exactamente los mismos valores en sus propiedades y, aun así, seguir siendo objetos diferentes.

Por ejemplo:

```kotlin
class Person {
    var name = ""
    var age = 0
}

val firstPerson = Person()
val secondPerson = Person()

firstPerson.name = "Ana"
firstPerson.age = 25

secondPerson.name = "Ana"
secondPerson.age = 25

println(firstPerson === secondPerson)
```

El operador `===` comprueba si dos referencias apuntan exactamente al mismo objeto.

En este ejemplo, el resultado es `false`, porque se han creado dos objetos diferentes, aunque sus propiedades tengan los mismos valores.

Por tanto, debemos distinguir entre:

- **Identidad:** determina si estamos hablando del mismo objeto.
- **Estado:** describe los valores que tiene un objeto.
- **Comportamiento:** describe las operaciones que puede realizar.

## 6. Abstracción

La **abstracción** consiste en representar una entidad teniendo en cuenta sus características y operaciones relevantes para el problema que estamos resolviendo, dejando de lado los detalles que no necesitamos.

Cuando modelamos una cuenta bancaria, podemos considerar relevantes su titular, su saldo y las operaciones de ingreso y retirada de dinero.

En cambio, probablemente no necesitemos representar detalles internos del sistema bancario que no intervienen en nuestro programa.

La abstracción permite trabajar con modelos simplificados de entidades reales o conceptuales.

Por ejemplo, una clase `Car` podría representar un automóvil mediante algunas propiedades y operaciones:

```kotlin
class Car {
    var speed = 0

    fun accelerate() {
        speed += 10
    }

    fun brake() {
        speed = 0
    }
}
```

No estamos intentando reproducir todos los mecanismos físicos de un automóvil. Únicamente representamos aquellos aspectos que necesita nuestra aplicación.

## 7. Encapsulación

La **encapsulación** consiste en reunir dentro de una misma unidad los elementos que están relacionados entre sí, formando una entidad con identidad y significado propios.

En programación orientada a objetos, una clase permite encapsular los datos y las operaciones que trabajan sobre ellos.

Por ejemplo, una cuenta bancaria agrupa la información relacionada con la cuenta y las operaciones que permiten trabajar con ella:

```kotlin
class BankAccount {
    var balance = 0.0

    fun deposit(amount: Double) {
        balance += amount
    }

    fun withdraw(amount: Double) {
        if (amount <= balance) {
            balance -= amount
        }
    }
}
```

La propiedad `balance` y las funciones `deposit()` y `withdraw()` forman parte de una misma unidad: la cuenta bancaria.

Esta agrupación permite que el programa se organice en componentes con responsabilidades concretas.

### 7.1. Ocultación de información

La encapsulación también está relacionada con la posibilidad de controlar el acceso a los elementos internos de una clase.

No siempre interesa que cualquier parte del programa pueda consultar o modificar directamente todos los datos de un objeto.

Por ejemplo, permitir que cualquier código modifique libremente el saldo de una cuenta podría provocar estados incorrectos.

Podemos restringir el acceso a la propiedad utilizando modificadores de visibilidad:

```kotlin
class BankAccount {
    var balance = 0.0
        private set

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
        }
    }

    fun withdraw(amount: Double) {
        if (amount > 0 && amount <= balance) {
            balance -= amount
        }
    }
}
```

En este ejemplo:

- El saldo puede consultarse desde fuera de la clase.
- Su modificación directa está restringida.
- Los cambios en el saldo deben realizarse mediante las operaciones proporcionadas por la clase.

De esta manera, la clase puede controlar cómo se modifica su propio estado.

La ocultación de información permite proteger los detalles internos de una clase y establecer una forma controlada de interactuar con sus objetos.

## 8. Relaciones y colaboración entre objetos

En una aplicación orientada a objetos, los objetos no suelen trabajar de forma aislada. Habitualmente colaboran entre sí para resolver problemas.

Por ejemplo, en una aplicación bancaria podemos encontrar objetos que representan:

- Clientes.
- Cuentas bancarias.
- Tarjetas.
- Transferencias.

Un cliente puede tener varias cuentas y una transferencia puede implicar dos cuentas bancarias.

Estas relaciones permiten construir modelos más complejos a partir de objetos más sencillos.

### 8.1. Composición

La composición representa una relación en la que un objeto está formado por otros objetos que constituyen partes de él.

Por ejemplo, un objeto que representa un automóvil puede contener objetos que representan su motor y sus ruedas.

```kotlin
class Engine {
    fun start() {
        println("Motor arrancado.")
    }
}

class Car {
    val engine = Engine()

    fun start() {
        engine.start()
    }
}
```

En este ejemplo, el automóvil contiene un objeto `Engine` y utiliza su comportamiento.

### 8.2. Herencia

La herencia permite definir una clase a partir de otra, aprovechando y especializando sus características y comportamiento.

Por ejemplo, podemos tener una clase general `Animal` y crear clases más específicas, como `Dog` y `Cat`.

```kotlin
open class Animal {
    fun eat() {
        println("El animal está comiendo.")
    }
}

class Dog : Animal()

class Cat : Animal()
```

En este ejemplo, `Dog` y `Cat` heredan de `Animal`, por lo que pueden utilizar la función `eat()`.

La herencia permite establecer relaciones de especialización entre clases.

La composición y la herencia son mecanismos diferentes para establecer relaciones entre elementos de un programa. La composición permite construir objetos a partir de otros objetos, mientras que la herencia permite definir nuevas clases a partir de otras.

## 9. Ventajas de la programación orientada a objetos

La programación orientada a objetos ofrece diversas ventajas a la hora de desarrollar aplicaciones:

- **Organización:** permite dividir el programa en unidades con responsabilidades concretas.
- **Modularidad:** facilita separar las distintas partes de una aplicación.
- **Reutilización:** permite aprovechar clases y componentes en diferentes partes del programa.
- **Mantenimiento:** facilita localizar y modificar el código relacionado con una determinada responsabilidad.
- **Extensibilidad:** permite ampliar el comportamiento de una aplicación mediante nuevas clases y relaciones entre ellas.
- **Modelado:** facilita representar entidades y conceptos del dominio del problema.

Estas ventajas resultan especialmente importantes en aplicaciones de cierta complejidad, donde organizar adecuadamente el código facilita su desarrollo y evolución.

## 10. Programación orientada a objetos en Kotlin

Kotlin es un lenguaje que proporciona soporte completo para la programación orientada a objetos.

Entre sus características destacan:

- Clases y objetos.
- Propiedades y funciones miembro.
- Constructores e inicialización.
- Modificadores de visibilidad.
- Herencia y sobrescritura.
- Clases abstractas e interfaces.
- Polimorfismo.
- Data classes.
- Enumeraciones.
- Objetos y objetos asociados (`companion object`).
- Clases anidadas e internas.
- Clases selladas.
- Delegación.

A lo largo de este tema estudiaremos estos mecanismos y aprenderemos a utilizarlos para diseñar programas organizados mediante clases y objetos.

---

## Resumen

La programación orientada a objetos es un paradigma que organiza los programas mediante objetos que combinan datos y operaciones.

Sus conceptos fundamentales son:

| Concepto | Descripción |
|---|---|
| Clase | Define las características y el comportamiento de un conjunto de objetos. |
| Objeto | Es una instancia concreta de una clase. |
| Estado | Está determinado por los valores de las propiedades de un objeto. |
| Comportamiento | Está formado por las operaciones que puede realizar un objeto. |
| Identidad | Permite distinguir un objeto de otros objetos, incluso si tienen el mismo estado. |
| Abstracción | Representa los aspectos relevantes de una entidad, omitiendo detalles innecesarios. |
| Encapsulación | Agrupa elementos relacionados dentro de una unidad y permite controlar el acceso a sus componentes. |
| Composición | Permite construir objetos a partir de otros objetos. |
| Herencia | Permite definir clases especializadas a partir de otras clases. |