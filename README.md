# Hangman · El ahorcado

Juego de Hangman en JavaFX con arquitectura MVC. El computador elige una palabra de `palabras.txt` y el jugador debe descubrirla antes de cometer seis errores.

## Requisitos

- JDK 21 o superior.
- Maven Wrapper incluido en el proyecto.

## Ejecutar

Desde la raíz del proyecto:

```powershell
.\mvnw.cmd javafx:run
```

Para ejecutar las pruebas:

```powershell
.\mvnw.cmd test
```

> Los archivos `palabras.txt` e `historial.txt` se buscan en el directorio desde el que se ejecuta la aplicación. Ejecuta siempre desde la raíz del proyecto.

## Cómo jugar

1. Escribe el nombre del jugador (no puede estar vacío ni contener comas).
2. Pulsa **Nueva partida**.
3. Teclea las letras directamente, sin escribir en un campo ni confirmar.
4. Un acierto revela todas las posiciones de la letra; un fallo nuevo descuenta un intento.
5. Las letras repetidas o los datos inválidos muestran un mensaje y no descuentan intentos.
6. Ganas al revelar toda la palabra y pierdes al sexto error. En ambos casos se revela la palabra.
7. **Ver historial** muestra las partidas guardadas.

## Archivos de datos

| Archivo | Uso |
|---|---|
| `palabras.txt` | Una palabra por línea, en minúsculas y sin tildes. Se lee al iniciar cada partida. |
| `historial.txt` | Se crea al terminar la primera partida. Formato: `nombre,palabra,resultado,errores`. Se conservan las líneas anteriores. |

`historial.txt` está en `.gitignore` porque se genera en tiempo de ejecución. Si necesitas versionarlo como evidencia, puedes agregarlo con `git add -f historial.txt`.

## Estructura MVC

```text
src/main/java/com/example/hangman/
  HangmanApp.java                 Arranque de JavaFX y filtro de teclado
  Launcher.java                   Punto de entrada
  modelo/
    Partida.java                  Reglas de la partida
    ResultadoJugada.java          Resultado de cada letra
    ValidadorNombre.java          Validación del nombre del jugador
    RepositorioPalabras.java      Lectura de palabras.txt
    RepositorioHistorial.java     Lectura y escritura de historial.txt
  controlador/
    HangmanController.java        Eventos, estado y actualización de la vista
src/main/resources/com/example/hangman/vista/
  hangman-view.fxml               Vista
  hangman.css                     Estilos
```

## Documentación

- [Diagrama de clases inicial](docs/diagrama-clases-inicial.md)
- [Diagrama de clases final](docs/diagrama-clases-final.md)
- [Matriz de pruebas manuales](docs/matriz-pruebas.md)
