# Matriz de pruebas — Hangman

**Fecha:** 28/11/2026  
**Comando:** `.\mvnw.cmd test`  
**Resultado:** 13 pruebas, 0 fallos, 0 errores.

Esta matriz solo incluye las pruebas programadas en `src/test`. No se usan capturas como evidencia; la evidencia es el test ejecutado y su resultado en Surefire.

| # | Condiciones iniciales | Acción | Resultado esperado | Resultado observado | Evidencia |
|---|---|---|---|---|---|
| 1 | `Partida("Sara", "palabra")` | `probarLetra('a')` | Devuelve `ACIERTO`; revela las posiciones 1, 3 y 6; conserva 6 intentos | Aprobado | `PartidaTest.letraCorrectaRevelaTodasSusPosiciones` |
| 2 | `Partida("Sara", "palabra")` | `probarLetra('z')`, repetir `'z'`, luego `probarLetra('1')` | El primer fallo baja a 5 intentos; repetida e inválida conservan 5 | Aprobado | `PartidaTest.falloRepetidaEInvalidaManejanLosIntentos` |
| 3 | `Partida("Sara", "sol")` | Probar `s`, `o`, `l` y después `x` | Devuelve `VICTORIA`; la partida termina; `x` devuelve `TERMINADA`; línea `Sara,sol,Victoria,0` | Aprobado | `PartidaTest.victoriaAlRevelarTodasLasLetras` |
| 4 | `Partida("Sara", "sol")` | Fallar con `x`, `z`, `q`, `w`, `k`, `j` y después probar `s` | El sexto error devuelve `DERROTA`; quedan 0 intentos; `s` devuelve `TERMINADA`; línea `Sara,sol,Derrota,6` | Aprobado | `PartidaTest.derrotaAlSextoError` |
| 5 | Archivo `palabras.txt` con una sola palabra: `palabra` | Leer el archivo, crear la partida y probar `a` | Devuelve `ACIERTO`; revela las posiciones 1, 3 y 6 | Aprobado | `PartidaDesdeArchivoTest.archivoDeUnaPalabraRevelaTodasLasPosicionesDeUnaLetra` |
| 6 | Archivo con `palabra`, una línea vacía y `java` | `RepositorioPalabras.leer()` | Devuelve `[palabra, java]` e ignora la línea vacía | Aprobado | `RepositorioPalabrasTest.leePalabrasEIgnoraLineasVacias` |
| 7 | Archivo de palabras vacío | `RepositorioPalabras.leer()` | Devuelve una lista vacía | Aprobado | `RepositorioPalabrasTest.archivoVacioDevuelveListaVacia` |
| 8 | Archivo de palabras inexistente | `RepositorioPalabras.leer()` | Lanza `IOException` | Aprobado | `RepositorioPalabrasTest.archivoInexistenteLanzaIOException` |
| 9 | Ruta de palabras que es un directorio | `RepositorioPalabras.leer()` | Lanza `IOException` | Aprobado | `RepositorioPalabrasTest.rutaQueNoEsArchivoLanzaIOException` |
| 10 | Archivo de historial inexistente | Agregar `Sara,palabra,Victoria,2` y luego `Luis,java,Derrota,6` | El archivo conserva las dos líneas, en orden | Aprobado | `RepositorioHistorialTest.agregaUnaLineaPorPartidaYSinBorrarLasAnteriores` |
| 11 | Archivo de historial inexistente | `RepositorioHistorial.leer()` | Devuelve una lista vacía | Aprobado | `RepositorioHistorialTest.archivoInexistenteDevuelveListaVacia` |
| 12 | Ruta de historial que es un directorio | `RepositorioHistorial.agregar(...)` | Lanza `IOException` | Aprobado | `RepositorioHistorialTest.noPuedeAgregarSiLaRutaEsUnDirectorio` |
| 13 | Nombres `"   "`, `"Sara, Pérez"` y `"Sara"` | `ValidadorNombre.error(...)` | Devuelve el mensaje de vacío, el de coma y `null` respectivamente | Aprobado | `ValidadorNombreTest.validaNombreVacioComaYValido` |

## Evidencia de ejecución

```text
Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Los reportes generados están en `target/surefire-reports/`. Las comprobaciones visuales de la interfaz, como que el resultado siga visible después de un fallo de guardado, se realizan manualmente y no forman parte de esta matriz.
