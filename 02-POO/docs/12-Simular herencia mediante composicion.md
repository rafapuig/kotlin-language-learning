# Simular la herencia mediante composición en Kotlin

## 1. Introducción

La herencia permite que una clase reutilice las propiedades y funciones de otra clase. Sin embargo, no es la única manera de reutilizar código y compartir comportamientos entre objetos.

También podemos conseguirlo mediante la **composición**, haciendo que una clase contenga un objeto de otra clase y delegue en él determinadas responsabilidades.

Esta técnica permite construir objetos más complejos a partir de otros objetos, sin necesidad de establecer una relación de herencia.

La idea fundamental es distinguir entre dos tipos de relaciones:

- **Herencia:** una clase es una especialización de otra. Relación «es un» (*is-a*).
- **Composición:** una clase contiene o utiliza objetos de otras clases. Relación «tiene un» (*has-a*).

En ocasiones, podemos utilizar la composición para conseguir un resultado parecido al que obtendríamos mediante herencia. A esto podemos llamarlo informalmente simular la herencia mediante composición.

Vamos a estudiar ambas soluciones utilizando el mismo ejemplo.

---

## 2. Primera solución: utilizar herencia

Imaginemos que queremos representar un coche.

Un coche es un vehículo, por lo que podemos establecer una relación de herencia entre las clases `Car` y `Vehicle`.

```kotlin
open class Vehicle {
    fun start() {
        println("El vehículo ha arrancado")
    }

    fun stop() {
        println("El vehículo se ha detenido")
    }
}

class Car : Vehicle() {
    fun drive() {
        println("El coche está circulando")
    }
}
```

La clase `Vehicle` proporciona dos funciones:

- `start()`: arranca el vehículo.
- `stop()`: detiene el vehículo.

La clase `Car` hereda ambas funciones y añade su propio comportamiento mediante `drive()`.

Podemos utilizarla de la siguiente manera:

```kotlin
fun main() {
    val car = Car()

    car.start()
    car.drive()
    car.stop()
}
```

Salida:

```text
El vehículo ha arrancado
El coche está circulando
El vehículo se ha detenido
```

Observa que no hemos tenido que implementar `start()` ni `stop()` en `Car`. Las hemos heredado directamente de `Vehicle`.

La relación entre ambas clases es de especialización: un coche es un vehículo.

---

## 3. Segunda solución: utilizar composición

Ahora vamos a resolver el mismo problema sin utilizar herencia.

En lugar de establecer que `Car` es un `Vehicle`, vamos a hacer que `Car` contenga un objeto `Vehicle`.

```kotlin
class Vehicle {
    fun start() {
        println("El vehículo ha arrancado")
    }

    fun stop() {
        println("El vehículo se ha detenido")
    }
}

class Car {
    private val vehicle = Vehicle()

    fun start() {
        vehicle.start()
    }

    fun stop() {
        vehicle.stop()
    }

    fun drive() {
        println("El coche está circulando")
    }
}
```

La clase `Car` tiene una propiedad privada llamada `vehicle`, que contiene un objeto de la clase `Vehicle`.

Las funciones `start()` y `stop()` de `Car` no implementan realmente el comportamiento. Simplemente delegan su ejecución en el objeto `vehicle`.

Este mecanismo se denomina **delegación de responsabilidades**.

Podemos utilizar el coche exactamente igual que en el ejemplo anterior:

```kotlin
fun main() {
    val car = Car()

    car.start()
    car.drive()
    car.stop()
}
```

Salida:

```text
El vehículo ha arrancado
El coche está circulando
El vehículo se ha detenido
```

Desde el punto de vista de quien utiliza `Car`, el resultado es prácticamente el mismo que con la herencia.

Sin embargo, la estructura interna ha cambiado:

- En la solución con herencia, `Car` recibe directamente los miembros heredados de `Vehicle`.
- En la solución con composición, `Car` contiene un objeto `Vehicle` y delega en él determinadas operaciones.

### 3.1. Comparación de las dos soluciones

| Herencia | Composición |
|---|---|
| `Car` es un `Vehicle`. | `Car` tiene un `Vehicle`. |
| Se declara `class Car : Vehicle()`. | Se declara una propiedad de tipo `Vehicle`. |
| Los miembros se heredan. | Las operaciones se delegan. |
| La clase derivada depende de su clase base. | La clase contenedora depende del objeto colaborador. |

La composición permite reutilizar comportamientos sin establecer una relación de herencia.

---

## 4. Inyectar el objeto mediante el constructor

En el ejemplo anterior, `Car` crea internamente su propio objeto `Vehicle`:

```kotlin
class Car {
    private val vehicle = Vehicle()
}
```

Esta solución funciona, pero tiene una limitación: siempre utiliza un objeto de la clase `Vehicle` creado por la propia clase `Car`.

Podemos mejorar el diseño haciendo que el objeto `Vehicle` se reciba desde el exterior mediante el constructor.

```kotlin
class Vehicle {
    fun start() {
        println("El vehículo ha arrancado")
    }

    fun stop() {
        println("El vehículo se ha detenido")
    }
}

class Car(
    private val vehicle: Vehicle
) {
    fun start() {
        vehicle.start()
    }

    fun stop() {
        vehicle.stop()
    }

    fun drive() {
        println("El coche está circulando")
    }
}
```

Ahora `Car` no crea el objeto `Vehicle`. Recibe una referencia a un objeto que ya existe.

Podemos crear y utilizar los objetos de la siguiente manera:

```kotlin
fun main() {
    val vehicle = Vehicle()
    val car = Car(vehicle)

    car.start()
    car.drive()
    car.stop()
}
```

La clase `Car` sigue delegando las operaciones en `vehicle`, pero ahora el objeto colaborador se proporciona desde el exterior.

Esta técnica se denomina **inyección de dependencias mediante constructor** (*Constructor Injection*).

### 4.1. ¿Qué ventajas tiene?

Recibir el objeto mediante el constructor permite:

- Evitar que `Car` tenga que crear internamente sus dependencias.
- Sustituir el objeto colaborador por otro compatible.
- Facilitar las pruebas, utilizando objetos preparados para simular determinados comportamientos.
- Reducir el acoplamiento entre las clases.

Sin embargo, todavía tenemos una limitación: `Car` depende directamente de la clase concreta `Vehicle`.

Podemos mejorar todavía más el diseño utilizando interfaces, que estudiaremos en el siguiente apartado del temario.

---

## 5. Composición mediante una abstracción

Supongamos que queremos que `Car` pueda utilizar diferentes tipos de vehículos.

En lugar de depender directamente de la clase `Vehicle`, podemos definir una interfaz que establezca las operaciones que necesita.

```kotlin
interface Vehicle {
    fun start()
    fun stop()
}
```

Ahora podemos crear diferentes implementaciones:

```kotlin
class BasicVehicle : Vehicle {
    override fun start() {
        println("El vehículo ha arrancado")
    }

    override fun stop() {
        println("El vehículo se ha detenido")
    }
}

class ElectricVehicle : Vehicle {
    override fun start() {
        println("El vehículo eléctrico ha arrancado")
    }

    override fun stop() {
        println("El vehículo eléctrico se ha detenido")
    }
}
```

La clase `Car` ya no necesita conocer las clases concretas. Solamente necesita un objeto que implemente `Vehicle`.

```kotlin
class Car(
    private val vehicle: Vehicle
) {
    fun start() {
        vehicle.start()
    }

    fun stop() {
        vehicle.stop()
    }

    fun drive() {
        println("El coche está circulando")
    }
}
```

Podemos proporcionar diferentes implementaciones:

```kotlin
fun main() {
    val basicCar = Car(BasicVehicle())
    val electricCar = Car(ElectricVehicle())

    basicCar.start()
    basicCar.drive()
    basicCar.stop()

    println()

    electricCar.start()
    electricCar.drive()
    electricCar.stop()
}
```

Salida:

```text
El vehículo ha arrancado
El coche está circulando
El vehículo se ha detenido

El vehículo eléctrico ha arrancado
El coche está circulando
El vehículo eléctrico se ha detenido
```

La clase `Car` no necesita modificarse para trabajar con diferentes implementaciones de `Vehicle`.

Esta solución combina:

- Composición: `Car` contiene una referencia a otro objeto.
- Delegación: `Car` delega determinadas operaciones en ese objeto.
- Inyección de dependencias: el objeto colaborador se recibe mediante el constructor.
- Abstracción: `Car` depende de una interfaz y no de una implementación concreta.

---

## 6. ¿Cuándo utilizar herencia y cuándo composición?

La herencia y la composición son mecanismos diferentes que permiten reutilizar código y organizar las responsabilidades de una aplicación.

No debemos elegir la herencia simplemente porque queremos aprovechar las funciones de otra clase.

Antes de establecer una relación de herencia, debemos preguntarnos si realmente existe una relación de especialización.

### 6.1. Cuándo utilizar herencia

La herencia resulta apropiada cuando existe una relación clara de tipo «es un».

Por ejemplo:

- Un coche es un vehículo.
- Un perro es un animal.
- Un estudiante es una persona.

En estos casos, la clase derivada representa un tipo especializado de la clase base.

### 6.2. Cuándo utilizar composición

La composición resulta apropiada cuando una clase necesita utilizar las responsabilidades de otros objetos.

Por ejemplo:

- Un coche tiene un motor.
- Un ordenador tiene un procesador.
- Una impresora utiliza un mecanismo de impresión.
- Un pedido contiene una colección de productos.

En estos casos, no tiene sentido establecer una relación de herencia entre las clases.

### 6.3. Ventajas de la composición

La composición puede proporcionar algunas ventajas frente a la herencia:

- **Menor acoplamiento:** las clases pueden depender de abstracciones en lugar de implementaciones concretas.
- **Mayor flexibilidad:** podemos sustituir los objetos colaboradores sin modificar la clase que los utiliza.
- **Reutilización:** un mismo objeto puede utilizarse desde diferentes clases.
- **Separación de responsabilidades:** cada clase se ocupa de una tarea concreta.
- **Facilidad de pruebas:** podemos proporcionar implementaciones alternativas para comprobar el comportamiento de una clase.

Por estas razones, es habitual encontrar la recomendación de favorecer la composición frente a la herencia cuando ambas soluciones son posibles.

Esto no significa que la herencia sea incorrecta ni que debamos evitarla. Significa que debemos utilizar cada mecanismo cuando represente adecuadamente el diseño que queremos construir.

---

## 7. Resumen

La composición permite reutilizar comportamientos sin necesidad de utilizar herencia.

Los conceptos fundamentales son:

- **Herencia:** permite que una clase derive de otra y herede sus miembros.
- **Composición:** permite construir una clase utilizando objetos de otras clases.
- **Delegación:** permite que un objeto encargue a otro la ejecución de determinadas operaciones.
- **Inyección de dependencias:** permite proporcionar a una clase los objetos que necesita desde el exterior.
- **Abstracción:** permite depender de contratos, como las interfaces, en lugar de depender de implementaciones concretas.

Debemos recordar especialmente la diferencia entre las relaciones «es un» y «tiene un»:

- Si una clase representa una especialización de otra, podemos utilizar herencia.
- Si una clase necesita utilizar los servicios de otra, podemos utilizar composición y delegación.

**La herencia no es la única forma de reutilizar código. En muchos diseños, la composición permite construir soluciones más flexibles y con menor acoplamiento.**