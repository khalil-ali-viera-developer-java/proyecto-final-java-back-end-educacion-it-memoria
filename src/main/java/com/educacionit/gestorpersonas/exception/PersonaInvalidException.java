package com.educacionit.gestorpersonas.exception;

// DATOS INVALIDOS AL CREAR/MODIFICAR UNA PERSONA;

public class PersonaInvalidException extends Exception { // INICIO CLASE PERSONAINVALIDEXCEPTION;

    public PersonaInvalidException() {

    }

    public PersonaInvalidException(String mensaje) {
        super(mensaje);
    }

} // FINAL CLASE PERSONAINVALIDEXCEPTION;
