package com.example.hangman.modelo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class RepositorioHistorial {
    private final Path archivo;

    public RepositorioHistorial(Path archivo) {
        this.archivo = archivo;
    }

    public void agregar(String linea) throws IOException {
        Files.writeString(archivo, linea + System.lineSeparator(), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public List<String> leer() throws IOException {
        if (Files.notExists(archivo)) {
            return new ArrayList<>();
        }
        return Files.readAllLines(archivo, StandardCharsets.UTF_8);
    }
}
