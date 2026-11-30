# Diagrama de clases final — Hangman

**Fecha:** 28/11/2026  
**Estado:** corresponde al código entregado.  
**Diseño inicial:** [diagrama-clases-inicial.md](diagrama-clases-inicial.md).

## Diagrama

```mermaid
classDiagram
    direction LR

    class Launcher {
        +main(String[] args) void
    }

    class HangmanApp {
        +start(Stage stage) void
    }

    class HangmanController {
        -TextField nombreField
        -HBox cajasPalabra
        -Label intentosLabel
        -Label mensajeLabel
        -ListView~String~ historialLista
        -RepositorioPalabras repositorioPalabras
        -RepositorioHistorial repositorioHistorial
        -Partida partidaActual
        -initialize() void
        -iniciarPartida() void
        +procesarTecla(KeyEvent evento) void
        -verHistorial() void
        -finalizarPartida(String mensaje) void
        -dibujarCasillas() void
        -actualizarTablero() void
        -mostrarMensaje(String texto) void
    }

    class Partida {
        +int MAX_ERRORES = 6
        -String jugador
        -String palabra
        -Set~Character~ letrasProbadas
        -int errores
        +Partida(String jugador, String palabra)
        +probarLetra(char letra) ResultadoJugada
        +estaRevelada(int posicion) boolean
        +estaTerminada() boolean
        +estaGanada() boolean
        +comoLineaHistorial() String
        +getJugador() String
        +getPalabra() String
        +getErrores() int
        +getIntentosRestantes() int
    }

    class ResultadoJugada {
        <<enumeration>>
        ACIERTO
        FALLO
        REPETIDA
        INVALIDA
        VICTORIA
        DERROTA
        TERMINADA
    }

    class ValidadorNombre {
        +error(String nombre) String
    }

    class RepositorioPalabras {
        -Path archivo
        +RepositorioPalabras(Path archivo)
        +leer() List~String~
    }

    class RepositorioHistorial {
        -Path archivo
        +RepositorioHistorial(Path archivo)
        +agregar(String linea) void
        +leer() List~String~
    }

    class VistaFXML {
        <<view>>
        hangman-view.fxml
        hangman.css
    }

    Launcher ..> HangmanApp : lanza
    HangmanApp ..> VistaFXML : carga
    HangmanApp ..> HangmanController : obtiene controlador y registra KEY_TYPED
    VistaFXML ..> HangmanController : inyecta controles
    HangmanController ..> VistaFXML : actualiza controles
    HangmanController "1" *-- "0..1" Partida : partidaActual
    HangmanController "1" *-- "1" RepositorioPalabras : usa
    HangmanController "1" *-- "1" RepositorioHistorial : usa
    HangmanController ..> ResultadoJugada : interpreta
    HangmanController ..> ValidadorNombre : valida el nombre
    Partida ..> ResultadoJugada : devuelve

    note for Partida "No conoce JavaFX ni los archivos:<br/>las reglas se prueban por separado."
    note for ValidadorNombre "Centraliza la validación del nombre<br/>para poder probarla sin la interfaz."
    note for VistaFXML "La vista es FXML + CSS.<br/>El controlador recibe los controles con @FXML."
    note for RepositorioPalabras "Lee palabras.txt"
    note for RepositorioHistorial "Agrega y lee historial.txt"
```

## Cambios respecto al diseño inicial

1. **Se agregó `ValidadorNombre`.** La validación de nombre vacío o con coma salió del controlador para poder probarla sin JavaFX.
2. **`finalizarPartida()` reemplazó a `guardarResultado()`.** El cierre de la partida, la reactivación del nombre y el guardado del historial quedaron en un solo método privado.
3. **`RepositorioHistorial.leer()` devuelve una lista vacía si el archivo no existe.** Así el controlador muestra «No hay partidas guardadas» sin tratar la ausencia como un error.
4. **El historial se guarda una sola vez.** `finalizarPartida()` solo se invoca desde los casos `VICTORIA` y `DERROTA`, y `procesarTecla()` retorna si `Partida.estaTerminada()`.
5. **No se agregó una clase de estado.** `Partida` deriva victoria y derrota de las letras reveladas y del contador de errores.
6. **La vista mantiene el nombre `VistaFXML` como artefacto.** No hay una clase Java de vista; el FXML y el CSS son la vista y el controlador recibe los controles con `@FXML`.
