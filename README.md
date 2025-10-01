# Semana08_Excepciones_Hilos

## Ejecución con métodos sincronizados
Cuando los métodos `depositar` y `retirar` de la clase `CuentaBancaria` están marcados como `synchronized`, solo un hilo puede ejecutar estos métodos a la vez sobre la misma instancia. Esto evita condiciones de carrera y asegura que el saldo nunca sea inconsistente, incluso si varios cajeros intentan retirar al mismo tiempo.

**Ejemplo de salida:**
```
Cajero-1 intenta retirar 50.0
Cajero-1 retiró 50.0. Saldo actual: 50.0
Cajero-2 intenta retirar 50.0
Cajero-2 retiró 50.0. Saldo actual: 0.0
Cajero-3 intenta retirar 50.0
Cajero-3: Saldo insuficiente para retirar 50.0. Saldo actual: 0.0
Saldo final: 0.0
```

## ¿Qué ocurre si NO se sincronizan los métodos?
Si se eliminan los `synchronized`, varios hilos pueden leer y modificar el saldo al mismo tiempo. Esto puede provocar que dos o más cajeros retiren dinero "al mismo tiempo", resultando en un saldo negativo o en retiros no válidos, ya que la comprobación y la actualización del saldo no son atómicas.

**Posibles problemas:**
- Saldo negativo.
- Más retiros exitosos de los que permite el saldo.
- Resultados inconsistentes entre ejecuciones.

**Conclusión:**
La sincronización es esencial para mantener la integridad de los datos compartidos entre hilos.

