package com.example.hangman.modelo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PartidaDesdeArchivoTest {

    @TempDir
    Path tempDir;

    @Test
    void archivoDeUnaPalabraRevelaTodasLasPosicionesDeUnaLetra() throws IOException {
        Path archivo = tempDir.resolve("palabras.txt");
        Files.writeString(archivo, "palabra\n");

        List<String> palabras = new RepositorioPalabras(archivo).leer();
        Partida partida = new Partida("Sara", palabras.get(0));

        assertEquals(ResultadoJugada.ACIERTO, partida.probarLetra('a'));
        assertTrue(partida.estaRevelada(1));
        assertTrue(partida.estaRevelada(3));
        assertTrue(partida.estaRevelada(6));
    }
}
