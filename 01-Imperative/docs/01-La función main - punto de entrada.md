# 2. La función main: punto de entrada de un programa

En Kotlin, la función `main` es el punto de entrada de una aplicación. Cuando ejecutamos un programa, la máquina virtual busca esta función para comenzar su ejecución.

A diferencia de Java, donde la función de entrada debe declararse dentro de una clase, Kotlin permite definir funciones directamente en un archivo, sin necesidad de crear una clase que las contenga.

## 2.1. Sintaxis básica

La forma más sencilla de definir la función `main` es la siguiente:

```kotlin
fun main() {
    println("¡Hola, Kotlin!")
}
```

Analicemos sus elementos:

- `fun`: palabra reservada que permite declarar una función.
- `main`: nombre de la función que actúa como punto de entrada.
- `()`: paréntesis que contienen los parámetros de la función. En este caso no recibe ninguno.
- `{ }`: delimitan el cuerpo de la función, donde escribimos las instrucciones que se ejecutarán.

Al ejecutar el programa, se mostrará el siguiente mensaje:

```text
¡Hola, Kotlin!
```

Observa que no necesitamos declarar una clase ni escribir una función `main` dentro de ella.

## 2.2. La función main con parámetros

También podemos declarar la función `main` para que reciba argumentos desde la línea de comandos.

Para ello utilizamos un parámetro de tipo `Array<String>`:

```kotlin
fun main(args: Array<String>) {
    println("Número de argumentos: ${args.size}")

    for (argument in args) {
        println(argument)
    }
}
```

El parámetro `args` contiene un array de cadenas de texto con los argumentos proporcionados al ejecutar el programa.

Por ejemplo, si ejecutamos el programa con los argumentos:

```text
Kotlin Java Android
```

La salida será:

```text
Número de argumentos: 3
Kotlin
Java
Android
```

Los argumentos recibidos son cadenas de texto, por lo que, si necesitamos utilizarlos como números, tendremos que convertirlos previamente.

## 2.3. Diferencias respecto a Java

En Java, la función de entrada debe declararse dentro de una clase y utilizar una sintaxis específica:

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("¡Hola, Java!");
    }
}
```

En Kotlin, en cambio, podemos escribir directamente:

```kotlin
fun main() {
    println("¡Hola, Kotlin!")
}
```

Las principales diferencias son:

- No necesitamos declarar una clase para contener la función `main`.
- No necesitamos utilizar los modificadores `public` ni `static`.
- No necesitamos indicar explícitamente el tipo de retorno `void`.
- La palabra reservada `fun` se utiliza para declarar funciones.

Esta simplificación es posible porque Kotlin incorpora mecanismos propios del lenguaje y del compilador que permiten generar el código necesario para su ejecución.

## 2.4. Resumen

La función `main` constituye el punto de entrada de los programas Kotlin.

Podemos utilizar dos formas principales:

Sin argumentos:

```kotlin
fun main() {
    println("Inicio del programa")
}
```

Con argumentos:

```kotlin
fun main(args: Array<String>) {
    println("Inicio del programa")
}
```

En ambos casos, el cuerpo de la función contiene las instrucciones que se ejecutarán al iniciar la aplicación.