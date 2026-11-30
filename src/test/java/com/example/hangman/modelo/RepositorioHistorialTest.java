package com.example.hangman.modelo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RepositorioHistorialTest {

    @TempDir
    Path tempDir;

    @Test
    void agregaUnaLineaPorPartidaYSinBorrarLasAnteriores() throws IOException {
        Path archivo = tempDir.resolve("historial.txt");
        RepositorioHistorial repositorio = new RepositorioHistorial(archivo);

        repositorio.agregar("Sara,palabra,Victoria,2");
        repositorio.agregar("Luis,java,Derrota,6");

        assertEquals(List.of("Sara,palabra,Victoria,2", "Luis,java,Derrota,6"), repositorio.leer());
    }

    @Test
    void archivoInexistenteDevuelveListaVacia() throws IOException {
        Path archivo = tempDir.resolve("historial.txt");

        assertTrue(new RepositorioHistorial(archivo).leer().isEmpty());
    }

    @Test
    void noPuedeAgregarSiLaRutaEsUnDirectorio() throws IOException {
        Path archivo = tempDir.resolve("historial.txt");
        Files.createDirectory(archivo);
        RepositorioHistorial repositorio = new RepositorioHistorial(archivo);

        assertThrows(IOException.class, () -> repositorio.agregar("Sara,palabra,Victoria,2"));
    }
}
