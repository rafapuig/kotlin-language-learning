package coroutines.structured_concurrency.cancellation

/**
 * La cancelación se refiere a detener la ejecución del código antes de que este se haya completado.
 *
 * La cancelación previene la realización de trabajo innecesario.
 *
 * (Por ejemplo si un usuario inicia una solicitud de red o un cálculo y mientras cierra la ventana
 * o navega a otra)
 * (Otro ejemplo sería al iniciar varios cálculos y que alguno de ellos falle con lo cual no podemos
 * obtener un resultado global, con lo que ya no tiene sentido terminar los que quedan pendientes)
 *
 * La cancelación también ayuda a evitar fugas de memoria o recursos.
 * (sin cancelaciones sería fácil que alguna corrutina quedase colgando con algún recurso o referencia
 * a algún objeto o estructura de datos en memoria, evitando ser recolectada por el Garbage Collector)
 */