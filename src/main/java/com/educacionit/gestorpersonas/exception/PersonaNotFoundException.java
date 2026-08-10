package com.educacionit.gestorpersonas.exception;

// PERSONA INEXISTENTE;

public class PersonaNotFoundException extends Exception { // INICIO PERSONANOTFOUNDEXCEPTION;

    public PersonaNotFoundException() {

    }

    public PersonaNotFoundException(String mensaje) {
        super(mensaje);
    }

} // FINAL PERSONANOTFOUNDEXCEPTION;
