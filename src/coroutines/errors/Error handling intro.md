# Manejo de errores en corrutinas

El manejo de errores está profundamente interrelacionado con la concurrencia estructurada.
Por tanto, hay que aprender como una excepción no controlada (capturada)  producida dentro de una corrutina se propaga y maneja a traves de una jerarquía de corrutinas.

Una corrutina hija siempre propaga una excepción que no controla a su corrutina padre.

## Propagación de errores

La concurrencia estructurada influye en que ocurre en la corrutina padre cuando en una corrutina hija se lanza una excepción y no la controla.

Hay dos formas de dividir el trabajo entre las hijas, y con ello, dos formas diferentes de manejar errores que diferencian en sí el fallo de una hija debe conllevar al fallo del padre.

### Descomposición del trabajo

Cuando se usan corrutinas para hacer una descomposición concurrente del trabajo, el fallo de una corrutina hija significa que ya no será posible obtener el resultado final.

La corrutina padre debe terminar con una excepción y el resto de corrutinas hijas que todavía estén trabajando deben ser canceladas para evitar realizar un trabajo que ya no sirve.

__El fallo de una corrutina hija conduce al fallo del padre__

![imagen](../../../assets/runningconf.png)

### Supervisión

En este caso, el fallo de una corrutina hija no conlleva el fallo
en común. 
El padre está supervisando la ejecución de sus hijos.

Típicamente, las corrutinas supervisoras viven en la cima de una jerarquía de corrutinas.

La forma en que son manejadas por el padre las corrutinas hijas depende de si el padre tiene un __Job__ normal o es un supervisor (__SupervisorJob__)