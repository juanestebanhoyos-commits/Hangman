package com.example.hangman.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ValidadorNombreTest {

    @Test
    void validaNombreVacioComaYValido() {
        assertEquals("Escriba un nombre para iniciar la partida.", ValidadorNombre.error("   "));
        assertEquals("El nombre no puede contener comas.", ValidadorNombre.error("Sara, Pérez"));
        assertNull(ValidadorNombre.error("Sara"));
    }
}
