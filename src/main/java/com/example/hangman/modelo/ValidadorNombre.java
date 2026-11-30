package com.example.hangman.modelo;

public final class ValidadorNombre {
    private ValidadorNombre() {
    }

    public static String error(String nombre) {
        String limpio = nombre.trim();
        if (limpio.isEmpty()) {
            return "Escriba un nombre para iniciar la partida.";
        }
        if (limpio.contains(",")) {
            return "El nombre no puede contener comas.";
        }
        return null;
    }
}
